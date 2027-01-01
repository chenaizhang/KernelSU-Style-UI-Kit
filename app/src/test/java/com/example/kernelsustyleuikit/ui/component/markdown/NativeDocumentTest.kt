package com.example.kernelsustyleuikit.ui.component.markdown

import org.jsoup.nodes.Element
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NativeDocumentTest {
    @Test
    fun parsesReleaseNotesWithTasksTablesAndCode() {
        val document = NativeDocument.parse(
            """
            # Release

            - [x] Updated

            | Version |
            | --- |
            | 0.2.0 |

            ```kotlin
            val version = 200
            ```
            """.trimIndent(),
            isMarkdown = true,
        )
        val blocks = document.blocks.flatten().filterIsInstance<Element>()
        assertEquals(listOf("h1", "ul", "table", "pre"), blocks.map { it.normalName() })
        assertTrue(blocks[1].select("input[checked]").isNotEmpty())
        assertEquals("0.2.0", blocks[2].select("td").text())
        assertEquals("val version = 200", blocks[3].select("code").text())
    }

    @Test
    fun indexesFoldedAnchorsButDiscardsEmbeddedContent() {
        val document = NativeDocument.parse(
            """<script id="script">ignored</script><iframe id="frame"></iframe>
               <details><summary id="title">Notes</summary><p id="change">New</p></details>""",
            isMarkdown = false,
        )
        assertEquals(setOf("title", "change"), document.anchors.keys)
        assertTrue(document.anchors.getValue("title").disclosures.isEmpty())
        assertEquals("details", document.anchors.getValue("change").disclosures.single().normalName())
    }
}
