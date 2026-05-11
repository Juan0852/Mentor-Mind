package com.mentormindapp.mentormind.data.di

import android.content.Context
import com.mentormindapp.mentormind.data.local.session.SessionLocalDataSource
import com.mentormindapp.mentormind.data.remote.MentorMindNetworkModule
import com.mentormindapp.mentormind.data.remote.api.AuthApi
import com.mentormindapp.mentormind.data.remote.api.CartApi
import com.mentormindapp.mentormind.data.remote.api.CourseApi
import com.mentormindapp.mentormind.data.remote.api.MessageApi
import com.mentormindapp.mentormind.data.remote.api.NotificationApi
import com.mentormindapp.mentormind.data.remote.api.PostApi
import com.mentormindapp.mentormind.data.remote.api.ProfileApi
import com.mentormindapp.mentormind.data.remote.interceptor.DataStoreAuthTokenProvider
import com.mentormindapp.mentormind.data.repository.RemoteAuthRepository
import com.mentormindapp.mentormind.data.repository.RemoteCartRepository
import com.mentormindapp.mentormind.data.repository.RemoteCourseRepository
import com.mentormindapp.mentormind.data.repository.RemoteMessageRepository
import com.mentormindapp.mentormind.data.repository.RemoteNotificationRepository
import com.mentormindapp.mentormind.data.repository.RemotePostRepository
import com.mentormindapp.mentormind.data.repository.RemoteProfileRepository
import com.mentormindapp.mentormind.domain.repository.AuthRepository
import com.mentormindapp.mentormind.domain.repository.CartRepository
import com.mentormindapp.mentormind.domain.repository.CourseRepository
import com.mentormindapp.mentormind.domain.repository.MessageRepository
import com.mentormindapp.mentormind.domain.repository.NotificationRepository
import com.mentormindapp.mentormind.domain.repository.PostRepository
import com.mentormindapp.mentormind.domain.repository.ProfileRepository

class MentorMindAppContainer private constructor(
    val sessionLocalDataSource: SessionLocalDataSource,
    val authRepository: AuthRepository,
    val postRepository: PostRepository,
    val courseRepository: CourseRepository,
    val profileRepository: ProfileRepository,
    val messageRepository: MessageRepository,
    val notificationRepository: NotificationRepository,
    val cartRepository: CartRepository
) {
    companion object {
        fun create(context: Context): MentorMindAppContainer {
            val sessionLocalDataSource = SessionLocalDataSource(context)
            val tokenProvider = DataStoreAuthTokenProvider(sessionLocalDataSource)
            val retrofit = MentorMindNetworkModule.createRetrofit(
                okHttpClient = MentorMindNetworkModule.createOkHttpClient(
                    tokenProvider = tokenProvider
                )
            )
            val authApi = retrofit.create(AuthApi::class.java)
            val postApi = retrofit.create(PostApi::class.java)
            val courseApi = retrofit.create(CourseApi::class.java)
            val profileApi = retrofit.create(ProfileApi::class.java)
            val messageApi = retrofit.create(MessageApi::class.java)
            val notificationApi = retrofit.create(NotificationApi::class.java)
            val cartApi = retrofit.create(CartApi::class.java)

            return MentorMindAppContainer(
                sessionLocalDataSource = sessionLocalDataSource,
                authRepository = RemoteAuthRepository(
                    authApi = authApi,
                    sessionLocalDataSource = sessionLocalDataSource
                ),
                postRepository = RemotePostRepository(postApi),
                courseRepository = RemoteCourseRepository(courseApi),
                profileRepository = RemoteProfileRepository(profileApi),
                messageRepository = RemoteMessageRepository(messageApi),
                notificationRepository = RemoteNotificationRepository(notificationApi),
                cartRepository = RemoteCartRepository(cartApi)
            )
        }
    }
}
