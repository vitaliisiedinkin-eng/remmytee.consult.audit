package remmytee.consult.audit.data.repository

import remmytee.consult.audit.data.datastore.ZPOHSOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ZPOHSOnboardingRepo(
    private val zpohsOnboardingStoreManager: ZPOHSOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return zpohsOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            zpohsOnboardingStoreManager.setOnboardedState(state)
        }
    }
}