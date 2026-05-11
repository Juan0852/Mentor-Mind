package com.mentormindapp.mentormind.ui.screens.publish

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar.CutoutButton
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropDialog
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.components.publish.PublishCategorySelector
import com.mentormindapp.mentormind.ui.components.publish.PublishCourseCreationSection
import com.mentormindapp.mentormind.ui.components.publish.PublishDescriptionInput
import com.mentormindapp.mentormind.ui.components.publish.PublishImagePickerBox
import com.mentormindapp.mentormind.ui.components.publish.PublishPostTypeDialog
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindTextField
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.screens.publish.PublishCourseClassForm
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType
import com.mentormindapp.mentormind.ui.screens.publish.seeders.PublishSeeders
import com.mentormindapp.mentormind.ui.theme.HorizontalSpacerS
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerL
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerM
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerS

@Composable
fun PublishScreen(
    uiState: PublishUiState,
    onBackClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onTitleChanged: (String) -> Unit,
    onCategoryExpandedChange: (Boolean) -> Unit,
    onCategorySelected: (PublishCategory) -> Unit,
    onImageSelected: (String) -> Unit,
    onImageCropChanged: (ImageCropUiModel) -> Unit,
    onPriceChanged: (String) -> Unit,
    onMaxParticipantsChanged: (String) -> Unit,
    onAddCourseClassClick: () -> Unit,
    onRemoveCourseClassClick: (String) -> Unit,
    onCourseClassChanged: (PublishCourseClassForm) -> Unit,
    onDescriptionChanged: (String) -> Unit,
    onPostTypeSelected: (PublishPostType) -> Unit,
    onPostTypeDismissed: () -> Unit = {},
    onPublishAction: () -> Unit,
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val form = uiState.form
    val showCategorySelector = !form.isCourseAnnouncement
    var showImageCropDialog by rememberSaveable { mutableStateOf(false) }
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            onImageSelected(uri.toString())
            showImageCropDialog = true
        }
    }

    if (uiState.showPostTypeSelector) {
        PublishPostTypeDialog(
            onPostTypeSelected = onPostTypeSelected,
            onDismissWithoutSelection = onPostTypeDismissed
        )
    }

    if (showImageCropDialog && form.imageUrl.isNotBlank()) {
        ImageCropDialog(
            imageUri = form.imageUrl,
            crop = form.imageCrop,
            onCropChange = onImageCropChanged,
            onDismissRequest = {
                showImageCropDialog = false
            },
            onConfirmClick = {
                showImageCropDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Publicar",
                showBackButton = true,
                onBackClicked = onBackClick,
                showShoppingCartButton = true,
                shoppingCartButtonSize = 42.dp,
                shoppingCartButtonEnabled = false,
                onShoppingCartClicked = onCartClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = Spacing.M)
                    .padding(bottom = 116.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                VerticalSpacerM()

                MentorMindTextField(
                    value = form.title,
                    onValueChange = onTitleChanged,
                    placeholder = if (form.isCourseAnnouncement) {
                        "Título del curso"
                    } else {
                        "Título"
                    }
                )

                if (form.isCourseAnnouncement) {
                    VerticalSpacerM()

                    PublishCourseCreationSection(
                        form = form,
                        imageUri = form.imageUrl,
                        imageCrop = form.imageCrop,
                        onImageClick = {
                            if (form.imageUrl.isBlank()) {
                                imagePickerLauncher.launch("image/*")
                            } else {
                                showImageCropDialog = true
                            }
                        },
                        onChangeImageClick = {
                            imagePickerLauncher.launch("image/*")
                        },
                        description = form.description,
                        onDescriptionChanged = onDescriptionChanged,
                        onPriceChanged = onPriceChanged,
                        onMaxParticipantsChanged = onMaxParticipantsChanged,
                        onAddCourseClassClick = onAddCourseClassClick,
                        onRemoveCourseClassClick = onRemoveCourseClassClick,
                        onCourseClassChanged = onCourseClassChanged,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                VerticalSpacerS()

                if (showCategorySelector) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PublishCategorySelector(
                            categories = PublishCategory.entries,
                            selectedCategory = form.category,
                            expanded = uiState.isCategoryExpanded,
                            onExpandedChange = onCategoryExpandedChange,
                            onCategorySelected = onCategorySelected,
                            modifier = Modifier.weight(1f)
                        )

                        HorizontalSpacerS()

                        PublishImagePickerBox(
                            imageUri = form.imageUrl,
                            crop = form.imageCrop,
                            onClick = {
                                if (form.imageUrl.isBlank()) {
                                    imagePickerLauncher.launch("image/*")
                                } else {
                                    showImageCropDialog = true
                                }
                            },
                            onChangeImageClick = {
                                imagePickerLauncher.launch("image/*")
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (!form.isCourseAnnouncement) {
                    VerticalSpacerS()

                    PublishDescriptionInput(
                        value = form.description,
                        onValueChange = onDescriptionChanged,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                VerticalSpacerL()

                uiState.errorMessage?.let { message ->
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = Spacing.S)
                    )
                }

                MentorMindButton(
                    text = if (uiState.isPublishing) {
                        "ENVIANDO..."
                    } else if (form.isCourseAnnouncement) {
                        "CREAR"
                    } else {
                        "PUBLICAR"
                    },
                    type = MMButtonType.Primary,
                    enabled = form.isValid && !uiState.isPublishing,
                    modifier = Modifier.fillMaxWidth(
                        if (form.isCourseAnnouncement) 0.34f else 0.45f
                    ),
                    onClick = onPublishAction
                )
            }

            BottomNavFourActionsPanel(
                isFabSelected = true,
                onFabClick = onCreatePostClick,
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = false,
                        onClick = onHomeClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = false,
                        onClick = onCoursesClick
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = false,
                        onClick = onNotificationsClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = false,
                        onClick = onProfileClick
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PublishScreenPreview() {
    MentorMindTheme {
        PublishScreen(
            uiState = PublishSeeders.courseAnnouncement,
            onTitleChanged = {},
            onCategoryExpandedChange = {},
            onCategorySelected = {},
            onImageSelected = {},
            onImageCropChanged = {},
            onPriceChanged = {},
            onMaxParticipantsChanged = {},
            onAddCourseClassClick = {},
            onRemoveCourseClassClick = {},
            onCourseClassChanged = {},
            onDescriptionChanged = {},
            onPostTypeSelected = {},
            onPostTypeDismissed = {},
            onPublishAction = {}
        )
    }
}
