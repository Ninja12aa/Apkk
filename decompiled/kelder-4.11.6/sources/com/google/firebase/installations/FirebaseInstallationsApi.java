package com.google.firebase.installations;

import com.google.firebase.annotations.DeferredApi;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;
import k3.AbstractC1497j;

/* loaded from: classes.dex */
public interface FirebaseInstallationsApi {
    void clearFidCache();

    AbstractC1497j delete();

    AbstractC1497j getId();

    AbstractC1497j getToken(boolean z2);

    @DeferredApi
    FidListenerHandle registerFidListener(FidListener fidListener);
}
