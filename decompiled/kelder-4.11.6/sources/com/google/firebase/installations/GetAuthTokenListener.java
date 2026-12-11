package com.google.firebase.installations;

import com.google.firebase.installations.local.PersistedInstallationEntry;
import k3.C1498k;

/* loaded from: classes.dex */
class GetAuthTokenListener implements StateListener {
    private final C1498k resultTaskCompletionSource;
    private final Utils utils;

    public GetAuthTokenListener(Utils utils, C1498k c1498k) {
        this.utils = utils;
        this.resultTaskCompletionSource = c1498k;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onException(Exception exc) {
        this.resultTaskCompletionSource.c(exc);
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onStateReached(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.isRegistered() || this.utils.isAuthTokenExpired(persistedInstallationEntry)) {
            return false;
        }
        this.resultTaskCompletionSource.b(InstallationTokenResult.builder().setToken(persistedInstallationEntry.getAuthToken()).setTokenExpirationTimestamp(persistedInstallationEntry.getExpiresInSecs()).setTokenCreationTimestamp(persistedInstallationEntry.getTokenCreationEpochInSecs()).build());
        return true;
    }
}
