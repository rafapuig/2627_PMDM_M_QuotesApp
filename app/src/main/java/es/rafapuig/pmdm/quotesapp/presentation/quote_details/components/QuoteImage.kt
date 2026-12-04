package es.rafapuig.pmdm.quotesapp.presentation.quote_details.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImagePainter
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.AsyncImageWithPreview
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider

@Composable
fun QuoteImage(
    quote: Quote,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier.aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {

        val density = LocalDensity.current

        val widthPx = with(density) {
            maxWidth.roundToPx()
        }

        val request = ImageRequest
            .Builder(LocalContext.current)
            .data("https://picsum.photos/id/${quote.id + 200}/$widthPx")
            .crossfade(true)
            .build()

        SubcomposeAsyncImage(
            model = request,
            contentDescription = null
        ) {
            val state
                    by painter.state.collectAsStateWithLifecycle()

            when (state) {
                AsyncImagePainter.State.Empty -> Unit

                is AsyncImagePainter.State.Error -> {
                    Text("Error en la carga")
                }

                is AsyncImagePainter.State.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(
                                minOf(
                                    this@BoxWithConstraints.maxWidth, 
                                    this@BoxWithConstraints.maxHeight) * 0.5f
                            ),
                        strokeWidth = 12.dp
                    )
                }

                is AsyncImagePainter.State.Success -> {
                    Image(
                        painter = painter,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun QuoteImagePreview(
    @PreviewParameter(QuoteParameterProvider::class, 1)
    quote: Quote
) {
    AsyncImageWithPreview {
        QuoteImage(
            quote = quote,
            modifier = Modifier.fillMaxWidth(.9f)
        )
    }
}