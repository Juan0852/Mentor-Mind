package com.mentormindapp.mentormind.ui.components.feedPostCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassTimeline
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun FeedPostLightbox(
    post: FeedPostUi,
    onDismissRequest: () -> Unit,
    openAtComments: Boolean = false,
    onHireClick: () -> Unit = {},
    onCommentSubmit: (String) -> Unit = {},
    onAuthorClick: () -> Unit = {}
) {
    val commentsHeaderIndex = 3 +
        (if (post.coursePlan.isNotEmpty()) 2 else 0)
    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = if (openAtComments) commentsHeaderIndex else 0
    )
    var commentDraft by rememberSaveable(post.author, post.timeAgo) {
        mutableStateOf("")
    }

    LaunchedEffect(openAtComments, post) {
        if (openAtComments) {
            listState.scrollToItem(commentsHeaderIndex)
        }
    }

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(Spacing.M),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.88f),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        state = listState,
                        contentPadding = PaddingValues(
                            start = Spacing.M,
                            end = Spacing.M,
                            top = Spacing.M,
                            bottom = if (post.isCourseAnnouncement) 92.dp else Spacing.L
                        ),
                        verticalArrangement = Arrangement.spacedBy(Spacing.M)
                    ) {
                        item {
                            FeedPostLightboxHeader(post = post, onAuthorClick = onAuthorClick)
                        }

                        item {
                            Text(
                                text = post.content,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        item {
                            Image(
                                painter = painterResource(id = post.imageRes),
                                contentDescription = "Imagen de publicacion",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(6f / 5f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentScale = ContentScale.Crop
                            )
                        }

                        if (post.coursePlan.isNotEmpty()) {
                            item {
                                Text(
                                    text = "Plan de estudio",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            item {
                                FeedPostLightboxCoursePlan(classes = post.coursePlan)
                            }
                        }

                        item {
                            Text(
                                text = "Comentarios",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (post.detailComments.isEmpty()) {
                            item {
                                FeedPostLightboxEmptyComments()
                            }
                        } else {
                            items(post.detailComments) { comment ->
                                FeedPostLightboxComment(comment = comment)
                            }
                        }

                        item {
                            FeedPostLightboxCommentInput(
                                value = commentDraft,
                                onValueChange = { value ->
                                    commentDraft = value
                                },
                                onSubmit = {
                                    val cleanComment = commentDraft.trim()

                                    if (cleanComment.isNotBlank()) {
                                        onCommentSubmit(cleanComment)
                                        commentDraft = ""
                                    }
                                }
                            )
                        }
                    }

                    IconButton(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(Spacing.S)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surface),
                        onClick = onDismissRequest
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar publicacion",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (post.isCourseAnnouncement) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(Spacing.M)
                        ) {
                            MentorMindButton(
                                text = "CONTRATAR",
                                type = MMButtonType.Secondary,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = onHireClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeedPostLightboxCoursePlan(classes: List<CourseClassUiModel>) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)
        )
    ) {
        Column(
            modifier = Modifier.padding(Spacing.M),
            verticalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            CourseClassTimeline(
                classes = classes.map { courseClass ->
                    courseClass.copy(isReached = true)
                },
                highlightColor = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Composable
private fun FeedPostLightboxCommentInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit
) {
    val commentContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.38f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(commentContainerColor)
            .padding(Spacing.XS),
        horizontalArrangement = Arrangement.spacedBy(Spacing.XXS),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            placeholder = {
                Text(text = "Escribe un comentario")
            },
            maxLines = 3,
            shape = MaterialTheme.shapes.large,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.24f),
                unfocusedContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.24f),
                disabledContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.14f),
                focusedIndicatorColor = MaterialTheme.colorScheme.tertiary,
                unfocusedIndicatorColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.65f)
            )
        )

        IconButton(
            enabled = value.isNotBlank(),
            onClick = onSubmit
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Enviar comentario",
                modifier = Modifier.size(20.dp),
                tint = if (value.isNotBlank()) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Composable
private fun FeedPostLightboxHeader(
    post: FeedPostUi,
    onAuthorClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onAuthorClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = post.avatarRes),
            contentDescription = "Avatar de ${post.author}",
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.tertiary,
                    shape = CircleShape
                ),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.width(Spacing.S))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = post.author,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(Spacing.XS))

                FeedAuthorRoleIcon(role = post.role)
            }

            Text(
                text = post.timeAgo,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (!post.isCourseAnnouncement && post.categoryLabel != null) {
                Spacer(Modifier.size(Spacing.XS))
                FeedPostLightboxCategoryChip(label = post.categoryLabel)
            }
        }
    }
}

@Composable
private fun FeedPostLightboxEmptyComments() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f))
            .padding(Spacing.M),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Sé la primera persona en comentar.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun FeedPostLightboxCategoryChip(label: String) {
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

@Composable
private fun FeedPostLightboxComment(
    comment: FeedPostCommentUi
) {
    val commentContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.38f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(commentContainerColor)
            .padding(Spacing.XS),
        verticalAlignment = Alignment.Top
    ) {
        Image(
            painter = painterResource(id = comment.avatarRes),
            contentDescription = "Avatar de ${comment.authorName}",
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(Spacing.S))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = comment.authorName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(Spacing.XS))

                Text(
                    text = comment.timeAgo,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = comment.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedPostLightboxPreview() {
    MentorMindTheme {
        FeedPostLightbox(
            post = FeedPostUi(
                author = "MentorMind Team",
                role = FeedAuthorRole.TEACHER,
                timeAgo = "Hace 5 min",
                content = "Curso nuevo para construir interfaces modernas con estado, navegacion, previews y componentes reutilizables.",
                imageRes = R.drawable.image_feed_kotlin_challenge_seeder,
                avatarRes = R.drawable.ic_profile,
                commentsCount = 2,
                starsCount = 42,
                isCourseAnnouncement = true,
                coursePlan = listOf(
                    CourseClassUiModel("Fundamentos de Kotlin", isReached = true),
                    CourseClassUiModel("Estado y recomposicion"),
                    CourseClassUiModel("Navegacion", isMainClass = false)
                ),
                detailComments = listOf(
                    FeedPostCommentUi(
                        authorName = "Laura",
                        timeAgo = "Hace 2 min",
                        body = "Me encanta este temario, se ve super claro.",
                        avatarRes = R.drawable.image_product
                    )
                )
            ),
            onDismissRequest = {}
        )
    }
}
