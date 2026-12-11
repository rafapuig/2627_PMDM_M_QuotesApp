package es.rafapuig.pmdm.quotesapp.presentation.components

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun SearchBar(
    query: String,
    modifier: Modifier = Modifier,
    hint: String = "",
) {

}

@Preview
@Composable
private fun SearchBarPreview() {
    QuotesAppTheme(darkTheme = true) {
        SearchBar(
            query = ""
        )
    }
}