# Things To Do

This document tracks visual issues, pending improvements, and small things to revisit later.

## Publish

### Functional Improvements

- Add a real image file picker.
- Replace the current mock image preview with a real `Uri` or backend image URL.
- Define whether `imageUrl` is optional or required for each post type.
- Add proper validation states for the title, category, image, price, and description fields.
- Add a snackbar or visual message when the user tries to publish an invalid form.
- Add loading state while publishing.
- Connect the screen with the backend `POST /posts` endpoint.
- Create the request mapper for:
  - `COMMUNITY_POST`
  - `COURSE_ANNOUNCEMENT`
- Make sure `COURSE_ANNOUNCEMENT` sends `price`.
- Make sure `COMMUNITY_POST` does not send `price`.

### Visual Improvements

- Refine the `PublishPostTypeDialog`; it works, but it can look more custom and less like a default Material dialog.
- Review responsive behavior for the row that contains:
  - Category selector
  - Image picker
  - Price input
- Improve spacing in the image visualizer/preview; the right side currently looks visually awkward.
- Polish the image preview container once real images are supported.
- Fine-tune the description placeholder copy if the final product tone changes.
- Review the bottom bar spacing after more screens start using it.

### Technical Notes

- `PublishPostType` currently models the backend post types:
  - `COMMUNITY_POST`
  - `COURSE_ANNOUNCEMENT`
- `PublishCategory` currently mirrors the backend categories:
  - `GENERAL`
  - `ACHIEVEMENT`
  - `QUESTION`
  - `PROJECT`
  - `RESOURCE`
  - `COURSE`
  - `ANNOUNCEMENT`
- The current image preview is intentionally temporary and uses a mock drawable.
- The publish flow is ready as an MVP UI, but backend and file upload integration are still pending.

## Shopping Cart Button

### Visual Improvements

- The cart counter/badge does not look convincing yet.
- Revisit its position, size, color, and typography because it currently feels visually awkward.
