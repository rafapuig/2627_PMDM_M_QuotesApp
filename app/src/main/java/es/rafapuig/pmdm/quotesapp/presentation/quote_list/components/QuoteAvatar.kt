package es.rafapuig.pmdm.quotesapp.presentation.quote_list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.utils.avatarColor
import es.rafapuig.pmdm.quotesapp.presentation.utils.avatarInitials
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

private val robotoCondensedFont = FontFamily(
    Font(
        R.font.roboto_condensed_bold,
        weight = FontWeight.Bold
    )
)

@Composable
fun QuoteAvatar(
    quote: Quote,
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    //color: Color = Color.Cyan
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(quote.author.avatarColor()),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = quote.author.avatarInitials(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontFamily = robotoCondensedFont,
            letterSpacing = (0).sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun QuoteAvatarPreview(
    @PreviewParameter(
        QuoteParameterProvider::class,
        limit = 10
    ) quote: Quote
) {
    QuotesAppTheme {
        QuoteAvatar(
            quote = quote,
            //color = quote.author.avatarColor()
        )
    }
}