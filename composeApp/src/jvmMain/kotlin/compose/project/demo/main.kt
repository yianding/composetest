package compose.project.demo
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState


fun main() = application {
    val state = rememberWindowState(
//        size = DpSize(400.dp, 250.dp),
        placement = WindowPlacement.Maximized,
//        position = WindowPosition(0.dp, 300.dp)
        position = WindowPosition.Aligned(Alignment.Center)
    )
    Window(title = "本地时间应用", onCloseRequest = ::exitApplication, state = state) {
        App()
    }
}