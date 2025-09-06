package compose.project.demo

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.copy
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import composedemo.composeapp.generated.resources.AlibabaPuHuiTi_3_35_Thin
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.TextField
import composedemo.composeapp.generated.resources.Res
import composedemo.composeapp.generated.resources.compose_multiplatform
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Font
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.vector.ImageVector
import composedemo.composeapp.generated.resources.show_date_time_button
import composedemo.composeapp.generated.resources.tab_chats
import composedemo.composeapp.generated.resources.tab_contacts
import composedemo.composeapp.generated.resources.tab_me
import kotlinx.datetime.IllegalTimeZoneException
import kotlinx.datetime.LocalTime
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
@OptIn(ExperimentalResourceApi::class)
@Composable
fun rememberAppFontFamily(): FontFamily {
    return FontFamily(
        Font(Res.font.AlibabaPuHuiTi_3_35_Thin, weight = FontWeight.Thin)
        // If you have NotoSansSC-VariableFont_wght.ttf as well and want to use it:
        // Font(Res.font.NotoSansSC_VariableFont_wght, weight = FontWeight.Normal)
    )
}

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val appFontFamily = rememberAppFontFamily()

    // Access the current MaterialTheme.typography for M3
    val currentTypography = MaterialTheme.typography

    val appTypography = Typography(
        displayLarge = currentTypography.displayLarge.copy(fontFamily = appFontFamily),
        displayMedium = currentTypography.displayMedium.copy(fontFamily = appFontFamily),
        displaySmall = currentTypography.displaySmall.copy(fontFamily = appFontFamily),
        headlineLarge = currentTypography.headlineLarge.copy(fontFamily = appFontFamily),
        headlineMedium = currentTypography.headlineMedium.copy(fontFamily = appFontFamily),
        headlineSmall = currentTypography.headlineSmall.copy(fontFamily = appFontFamily),
        titleLarge = currentTypography.titleLarge.copy(fontFamily = appFontFamily),
        titleMedium = currentTypography.titleMedium.copy(fontFamily = appFontFamily),
        titleSmall = currentTypography.titleSmall.copy(fontFamily = appFontFamily),
        bodyLarge = currentTypography.bodyLarge.copy(fontFamily = appFontFamily),
        bodyMedium = currentTypography.bodyMedium.copy(fontFamily = appFontFamily),
        bodySmall = currentTypography.bodySmall.copy(fontFamily = appFontFamily),
        labelLarge = currentTypography.labelLarge.copy(fontFamily = appFontFamily),
        labelMedium = currentTypography.labelMedium.copy(fontFamily = appFontFamily),
        labelSmall = currentTypography.labelSmall.copy(fontFamily = appFontFamily)
    )

    MaterialTheme(
        // colorScheme = ..., // You would define your M3 color scheme here
        typography = appTypography,
        content = content
    )
}
@Composable
@Preview
fun App() {
    var location by remember { mutableStateOf("Europe/Paris") }

    AppTheme {
    var timeAtLocation by remember { mutableStateOf("未选择地点") }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding() // <<--- ADD THIS MODIFIER
//                .padding(16.dp),      // Optional: your own content padding within the safe area
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
        ) {
            Text(timeAtLocation)
            TextField(value = location, onValueChange = { location = it })

            Button(onClick = { timeAtLocation = currentTimeAt(location) ?: "无效地点" }) {
                Text(stringResource(Res.string.show_date_time_button))

            }
    }
}
}
fun todaysDate(): String {
    fun LocalDateTime.format() = toString().substringBefore('T')

    val now = Clock.System.now()
    val zone = TimeZone.currentSystemDefault()
    return now.toLocalDateTime(zone).format()
}
fun currentTimeAt(location: String): String? {
    fun LocalTime.formatted() = "$hour:$minute:$second"

    return try {
        val time = Clock.System.now()
        val zone = TimeZone.of(location)
        val localTime = time.toLocalDateTime(zone).time
        "location的当前时间是${localTime.formatted()}"
    } catch (ex: IllegalTimeZoneException) {
        null
    }
}
// 可以放在 App.kt 文件的顶部，或者单独的 data/model 文件中
sealed class Screen(val route: String, val titleResId: StringResource, val icon: ImageVector) {
    object Chats : Screen("chats", Res.string.tab_chats, Icons.Filled.Chat) // 假设有这些资源
    object Contacts : Screen("contacts", Res.string.tab_contacts, Icons.Filled.Contacts)
    object Discover : Screen("discover", Res.string.tab_discover, Icons.Filled.Explore)
    object Me : Screen("me", Res.string.tab_me, Icons.Filled.AccountCircle)
}
