package compose.project.demo

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import org.w3c.dom.HTMLStyleElement

//@OptIn(ExperimentalComposeUiApi::class)
//fun main() {
//    ComposeViewport(document.body!!) {
//        App()
//    }
//}
@JsModule("@js-joda/timezone")
external object JsJodaTimeZoneModule

private val jsJodaTz = JsJodaTimeZoneModule
@OptIn(ExperimentalComposeUiApi::class)
fun main() {

    ComposeViewport(viewportContainerId = "composeApplication") {

        App()
    }

}

@OptIn(ExperimentalJsExport::class)
@JsExport
fun applyFont() {
    val style = document.createElement("style") as HTMLStyleElement
    style.type = "text/css"
    style.innerHTML = """
            @font-face {
                font-family: 'AlibabaPuHuiTi-3-35-Thin';
                src: url('fonts/AlibabaPuHuiTi-3-35-Thin.woff') format('woff');
            }
            body {
                font-family: 'AlibabaPuHuiTi-3-35-Thin', sans-serif;
            }
        """.trimIndent()
    document.head?.appendChild(style)
}