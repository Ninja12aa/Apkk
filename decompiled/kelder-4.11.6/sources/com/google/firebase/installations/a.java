package com.google.firebase.installations;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8146S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FirebaseInstallations f8147T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ boolean f8148U;

    public /* synthetic */ a(FirebaseInstallations firebaseInstallations, boolean z2, int i5) {
        this.f8146S = i5;
        this.f8147T = firebaseInstallations;
        this.f8148U = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8146S) {
            case 0:
                this.f8147T.lambda$doRegistrationOrRefresh$3(this.f8148U);
                break;
            default:
                this.f8147T.lambda$getToken$2(this.f8148U);
                break;
        }
    }
}
