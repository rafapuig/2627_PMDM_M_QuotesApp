package es.rafapuig.pmdm.quotesapp.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme
import kotlin.math.sinh

@Composable
fun SearchBar(
    query: String,
    hint: String,
    modifier: Modifier = Modifier,
    onQueryCharge: (String) -> Unit = {}
) {
    TextField(
        value = query,
        onValueChange = onQueryCharge,
        placeholder = { Text(hint) },
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.outline_search_24),
                contentDescription = null
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryCharge("") }) {
                    Icon(
                        painter = painterResource(R.drawable.close_fill1_24px),
                        contentDescription = null
                    )
                }
            }
        },
        modifier = modifier.padding(8.dp).fillMaxWidth(),
        singleLine = true,
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )

    )
}

@Preview
@Composable
private fun SearchBarPreview() {
    QuotesAppTheme(darkTheme = true) {

        var query by remember { mutableStateOf("") }

        SearchBar(
            query,
            "Buscar...",
            onQueryCharge = { query = it }
        )
    }

}