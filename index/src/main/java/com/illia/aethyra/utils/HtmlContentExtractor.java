package com.illia.aethyra.utils;

import com.illia.aethyra.model.ContentSection;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class HtmlContentExtractor {

    private static final int TIMEOUT_MS = 10_000;
    private static final String TITLE_SEPARATOR = " → ";

    public List<ContentSection> extract(String url) {
        try {
            Document doc = Jsoup.connect(url)
                    .timeout(TIMEOUT_MS)
                    .userAgent("Mozilla/5.0 (compatible; AethyraBot/1.0)")
                    .get();

            cleanDocument(doc);

            String documentIntro = extractDocumentIntro(doc);
            List<ContentSection> sections = new ArrayList<>();

            // Each <h2> defines exactly one logical document
            Elements h2Sections = doc.select("h2");

            for (Element h2 : h2Sections) {
                String sectionTitle = h2.text();
                String fullTitle = buildFullTitle(documentIntro, sectionTitle);

                String content = extractSectionContent(h2);

                if (!content.isBlank()) {
                    sections.add(new ContentSection(
                            fullTitle,
                            content
                    ));
                }
            }

            // Fallback if no semantic structure exists
            if (sections.isEmpty()) {
                sections.add(new ContentSection(
                        documentIntro != null ? documentIntro : "Document",
                        doc.body().text()
                ));
            }

            return sections;

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to fetch or parse URL: " + url, e
            );
        }
    }

    /**
     * Removes non-content elements that pollute embeddings
     */
    private void cleanDocument(Document doc) {
        doc.select(
                "script, style, nav, footer, header, aside, form, noscript"
        ).remove();
    }

    /**
     * Extracts the <h1> as the document-level semantic intro
     */
    private String extractDocumentIntro(Document doc) {
        Element h1 = doc.selectFirst("h1");
        return h1 != null ? h1.text().trim() : null;
    }

    /**
     * Extracts all readable content until the next heading
     */
    private String extractSectionContent(Element h2) {
        StringBuilder content = new StringBuilder();
        Element sibling = h2.nextElementSibling();

        while (sibling != null && !isHeading(sibling)) {

            switch (sibling.tagName()) {
                case "p" -> content.append(sibling.text()).append("\n");

                case "ul", "ol" -> {
                    for (Element li : sibling.select("li")) {
                        content.append("- ").append(li.text()).append("\n");
                    }
                }

                case "div", "section", "article" -> content.append(sibling.text()).append("\n");
            }

            sibling = sibling.nextElementSibling();
        }

        return content.toString().trim();
    }

    /**
     * Any heading stops section parsing
     */
    private boolean isHeading(Element element) {
        return element.tagName().matches("h[1-6]");
    }

    /**
     * Builds hierarchical metadata title:
     * "Document Intro → Section Title"
     */
    private String buildFullTitle(String intro, String sectionTitle) {
        if (intro == null || intro.isBlank()) {
            return sectionTitle;
        }
        return intro + TITLE_SEPARATOR + sectionTitle;
    }
}
