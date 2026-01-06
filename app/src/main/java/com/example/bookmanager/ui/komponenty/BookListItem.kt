package com.example.bookmanager.ui.komponenty

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.bookmanager.data.model.Work

@Composable
fun Modifier.BookListItem1(
    work: Work,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        work.cover_id?.let { coverId ->
            AsyncImage(
                model = "https://covers.openlibrary.org/b/id/$coverId-M.jpg",
                contentDescription = "Okładka",
                modifier = Modifier.width(60.dp).height(90.dp),
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                ),
                error = ColorPainter(
                    MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
                )
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = work.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            work.authors?.firstOrNull()?.let { author ->
                Text(
                    text = author.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


