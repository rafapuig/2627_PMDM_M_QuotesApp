package es.rafapuig.pmdm.quotesapp.presentation.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import es.rafapuig.pmdm.quotesapp.data.QuoteProvider
import es.rafapuig.pmdm.quotesapp.domain.model.Quote

class QuoteListParameterProvider : PreviewParameterProvider<List<Quote>> {

    override val values: Sequence<List<Quote>>
        get() = sequenceOf(QuoteProvider.programmingQuotes)

}