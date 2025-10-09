package GreenerAIr.Hplus.MeaLog.resources

import GreenerAIr.Hplus.MeaLog.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import java.util.Locale

private val LightColorScheme = MealColourScheme(
    primary = Color(0xFFDD3A44),
    background = Color(0xFFEFE6DE),
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black,

    dessertLight = Color(0xFFFEEDAC),
    dessertDark = Color(0xFF3E2723),
    meatLight = Color(0xFFFDF9F2),
    meatDark = Color(0xFF7A051F),
    veggiesLight = Color(0xFFDAE2CB),
    veggiesDark = Color(0xFF0F2E15),
    fishLight = Color(0xFFA7D5F2),
    fishDark = Color(0xFF024059),
    pastaLight = Color(0xFFF0EAE2),
    pastaDark = Color(0xFFB7694A),
    riceLight = Color(0xFFCABAB0),
    riceDark = Color(0xFF605E5C),
    )

private val DarkColorScheme = MealColourScheme(
    primary = Color(0xFFEFE6DE),
    background = Color(0xFFDD3A44),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,

    dessertLight = Color(0xFF3E2723),
    dessertDark = Color(0xFFFEEDAC),
    meatLight = Color(0xFF7A051F),
    meatDark = Color(0xFFFDF9F2),
    veggiesLight = Color(0xFF0F2E15),
    veggiesDark = Color(0xFFDAE2CB),
    fishLight = Color(0xFF024059),
    fishDark = Color(0xFFA7D5F2),
    pastaLight = Color(0xFFB7694A),
    pastaDark = Color(0xFFF0EAE2),
    riceLight = Color(0xFF605E5C),
    riceDark = Color(0xFFCABAB0),
)

val LocalMealColorScheme = compositionLocalOf<MealColourScheme> {
    error("No MealColourScheme provided")
}

@Composable
fun MeaLogTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val configuration = LocalConfiguration.current
    var currentLanguage by remember { mutableStateOf(getSystemLanguage()) }

    DisposableEffect(configuration) {
        currentLanguage = getSystemLanguage()
        onDispose { }
    }

    val stringRepository = remember { StringRepository() }
    val languageState = remember(currentLanguage) {
        LanguageState(currentLanguage, stringRepository)
    }

    val mealColorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    val materialColorScheme = if (darkTheme) {
        androidx.compose.material3.darkColorScheme(
            primary = mealColorScheme.primary,
            onPrimary = mealColorScheme.onPrimary,
            background = mealColorScheme.background,
            onBackground = mealColorScheme.onBackground,
            surface = mealColorScheme.surface,
            onSurface = mealColorScheme.onSurface,
        )
    } else {
        androidx.compose.material3.lightColorScheme(
            primary = mealColorScheme.primary,
            onPrimary = mealColorScheme.onPrimary,
            background = mealColorScheme.background,
            onBackground = mealColorScheme.onBackground,
            surface = mealColorScheme.surface,
            onSurface = mealColorScheme.onSurface,
        )
    }

    CompositionLocalProvider(
        LocalLanguageState provides languageState,
        LocalMealColorScheme provides mealColorScheme
    ) {
        MaterialTheme(
            colorScheme = materialColorScheme, // Use standard Material ColorScheme here
            typography = MaterialTheme.typography,
        ) {
            ThemeAwareBackground(content = content)
        }
    }
}

@Composable
fun ThemeAwareBackground(content: @Composable () -> Unit) {
    val isDarkTheme = isSystemInDarkTheme()

    val backgroundResId = if (isDarkTheme) {
        R.drawable.drkback
    } else {
        R.drawable.lightback
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Image(
            painter = painterResource(id = backgroundResId),
            contentDescription = "App Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.9f
        )
        content()
    }
}

private fun getSystemLanguage(): String {
    return Locale.getDefault().language
}
