package com.google.firebase.crashlytics.internal.common;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8104S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ CrashlyticsCore f8105T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f8106U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String f8107V;

    public /* synthetic */ f(CrashlyticsCore crashlyticsCore, String str, String str2, int i5) {
        this.f8104S = i5;
        this.f8105T = crashlyticsCore;
        this.f8106U = str;
        this.f8107V = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8104S) {
            case 0:
                this.f8105T.lambda$setCustomKey$5(this.f8106U, this.f8107V);
                break;
            default:
                this.f8105T.lambda$setInternalKey$7(this.f8106U, this.f8107V);
                break;
        }
    }
}
