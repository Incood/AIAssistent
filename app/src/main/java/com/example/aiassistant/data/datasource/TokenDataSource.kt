    package com.example.aiassistant.data.datasource

    import android.content.Context
    import androidx.datastore.core.DataStore
    import androidx.datastore.preferences.core.*
    import androidx.datastore.preferences.preferencesDataStore
    import com.example.aiassistant.data.models.response.TokenResponse
    import dagger.hilt.android.qualifiers.ApplicationContext
    import kotlinx.coroutines.flow.first
    import kotlinx.coroutines.flow.map
    import javax.inject.Inject
    import javax.inject.Singleton

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "token_prefs")

    @Singleton
    class TokenDataSource @Inject constructor(
        @ApplicationContext private val context: Context
    ) {
        private val dataStore = context.dataStore

        companion object {
            private val KEY_ACCESS_TOKEN = stringPreferencesKey("access_token")
            private val KEY_EXPIRES_AT = longPreferencesKey("expires_at")
            private const val BUFFER_MILLIS = 300_000L
        }

        suspend fun saveToken(token: TokenResponse) {
            dataStore.edit { prefs ->
                prefs[KEY_ACCESS_TOKEN] = token.accessToken
                prefs[KEY_EXPIRES_AT] = token.expiresAt
            }
        }

        suspend fun getAccessToken(): String? = dataStore.data.map { it[KEY_ACCESS_TOKEN] }.first()

        suspend fun getExpiresAt(): Long = dataStore.data.map { it[KEY_EXPIRES_AT] ?: 0L }.first()

        suspend fun isTokenValid(): Boolean {
            val token = getAccessToken()
            val expiresAt = getExpiresAt()
            if (token.isNullOrEmpty()) return false

            return System.currentTimeMillis() < (expiresAt - BUFFER_MILLIS)
        }
    }