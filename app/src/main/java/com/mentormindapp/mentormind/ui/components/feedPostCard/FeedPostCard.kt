package com.mentormindapp.mentormind.ui.components.feedPostCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.feedPostCard.feedPostStatistic.FeedPostCommentStat
import com.mentormindapp.mentormind.ui.components.feedPostCard.feedPostStatistic.FeedPostStarStat
import com.mentormindapp.mentormind.ui.components.feedPostCard.reportPostButton.ReportPostButton
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun FeedPostCard(
    post: FeedPostUi,
    onPostClick: () -> Unit = {},
    onHireClick: () -> Unit = {},
    onCommentClick: () -> Unit = {},
    onStarClick: () -> Unit = {},
    onReportClick: () -> Unit = {},
    onAuthorClick: () -> Unit = {},
    isStarClicked: Boolean = false,
    isReported: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.tertiary)
        )
    ) {
        Column(
            modifier = Modifier.padding(Spacing.M),
            verticalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(onClick = onAuthorClick)
                ) {
                    Image(
                        painter = painterResource(id = post.avatarRes),
                        contentDescription = "Avatar de ${post.author}",
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.tertiary,
                                shape = CircleShape
                            ),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.size(Spacing.XS))

                    Text(
                        text = post.author,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.size(Spacing.XXS))

                    FeedAuthorRoleIcon(role = post.role)
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.XS)
                ) {
                    Text(
                        text = post.timeAgo,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    ReportPostButton(
                        isReported = isReported,
                        onClick = onReportClick
                    )
                }
            }

            if (!post.isCourseAnnouncement && post.categoryLabel != null) {
                FeedPostCategoryChip(label = post.categoryLabel)
            }

            Text(
                text = post.content,
                modifier = Modifier.clickable(onClick = onPostClick),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(6f / 5f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable(onClick = onPostClick)
            ) {
                Image(
                    painter = painterResource(id = post.imageRes),
                    contentDescription = "Post image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (post.isCourseAnnouncement) {
                    MentorMindButton(
                        text = "Contratar",
                        type = MMButtonType.Secondary,
                        modifier = Modifier.widthIn(min = 132.dp),
                        onClick = onHireClick
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.S),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FeedPostCommentStat(
                        count = post.commentsCount,
                        onClick = onCommentClick
                    )
                    FeedPostStarStat(
                        count = post.starsCount,
                        isClicked = isStarClicked,
                        onClick = onStarClick
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedPostCategoryChip(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f))
            .padding(horizontal = Spacing.S, vertical = Spacing.XXS)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedPostCardPreview() {
    MentorMindTheme {
        FeedPostCard(
            post = FeedPostUi(
                author = "MentorMind Team",
                role = FeedAuthorRole.TEACHER,
                timeAgo = "Hace 5 min",
                content = "Nuevo reto de Kotlin publicado para esta semana. ¿Te animas?",
                imageRes = R.drawable.image_product,
                avatarRes = R.drawable.ic_profile,
                categoryLabel = null,
                commentsCount = 18,
                starsCount = 42,
                isCourseAnnouncement = true
            ),
            onHireClick = {},
            onCommentClick = {},
            onStarClick = {},
            onReportClick = {},
            isStarClicked = true
        )
    }
}
