package com.google.firebase.installations;

import com.google.firebase.installations.local.PersistedInstallationEntry;
import k3.C1498k;

/* loaded from: classes.dex */
class GetIdListener implements StateListener {
    final C1498k taskCompletionSource;

    public GetIdListener(C1498k c1498k) {
        this.taskCompletionSource = c1498k;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onException(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onStateReached(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.isUnregistered() && !persistedInstallationEntry.isRegistered() && !persistedInstallationEntry.isErrored()) {
            return false;
        }
        this.taskCompletionSource.d(persistedInstallationEntry.getFirebaseInstallationId());
        return true;
    }
}
