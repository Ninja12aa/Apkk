package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8109b;

    public /* synthetic */ g(int i5, Object obj) {
        this.f8108a = i5;
        this.f8109b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean lambda$checkForPreviousCrash$10;
        Void deleteFirebaseInstallationId;
        switch (this.f8108a) {
            case 0:
                lambda$checkForPreviousCrash$10 = ((CrashlyticsCore) this.f8109b).lambda$checkForPreviousCrash$10();
                return lambda$checkForPreviousCrash$10;
            case 1:
                deleteFirebaseInstallationId = ((FirebaseInstallations) this.f8109b).deleteFirebaseInstallationId();
                return deleteFirebaseInstallationId;
            default:
                return ((ConfigStorageClient) this.f8109b).read();
        }
    }
}
