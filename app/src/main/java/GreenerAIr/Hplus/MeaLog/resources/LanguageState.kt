package GreenerAIr.Hplus.MeaLog.resources

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

data class LanguageState(
    val currentLanguage: String,
    val stringRepository: StringRepository
)

val LocalLanguageState = compositionLocalOf<LanguageState> {
    error("No LanguageState provided")
}

@Composable
fun stringResource(key: String): String {
    val languageState = LocalLanguageState.current
    val strings = languageState.stringRepository
    val currentLanguage = languageState.currentLanguage
    return strings.getString(key, currentLanguage)
}

@Composable
fun stringResource(key: String, vararg args: Any): String {
    val languageState = LocalLanguageState.current
    val strings = languageState.stringRepository
    val currentLanguage = languageState.currentLanguage
    return strings.getString(key, currentLanguage, *args)
}