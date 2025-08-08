package com.nursingassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nursingassistant.R
import com.nursingassistant.util.LocaleManager

@Composable
fun SettingsScreen(context: android.content.Context, onLanguageChanged: () -> Unit) {
    var selectedLang by remember { mutableStateOf(LocaleManager.getCurrentLanguage(context)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Настройки", style = MaterialTheme.typography.headlineMedium)

        Text("Язык", style = MaterialTheme.typography.titleMedium)

        RadioButtonGroup(
            options = mapOf("ru" to "Русский", "en" to "English"),
            selected = selectedLang
        ) { lang ->
            selectedLang = lang
            LocaleManager.setLanguage(context, lang)
            onLanguageChanged()
        }
    }
}

@Composable
private fun RadioButtonGroup(
    options: Map<String, String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    options.forEach { (key, value) ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onSelected(key) },
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected == key,
                onClick = { onSelected(key) }
            )
            Text(text = value, modifier = Modifier.padding(start = 8.dp))
        }
    }
}