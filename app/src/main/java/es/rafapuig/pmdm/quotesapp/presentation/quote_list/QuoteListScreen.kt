package es.rafapuig.pmdm.quotesapp.presentation.quote_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.quote_list.components.QuotesTopAppBar
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuoteListScreen(
    modifier: Modifier = Modifier,
    onSelectedQuote: (Quote) -> Unit = {},
    onRandomQuote: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            QuotesTopAppBar(
                onRandom = onRandomQuote
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding))
    }

}

@Preview(showSystemUi = true)
@Composable
private fun QuoteListScreenPreview() {
    QuotesAppTheme(darkTheme = true) {
        QuoteListScreen()
    }
}