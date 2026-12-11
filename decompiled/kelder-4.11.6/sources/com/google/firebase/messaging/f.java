package com.google.firebase.messaging;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8162S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f8163T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f8164U;

    public /* synthetic */ f(FirebaseMessaging firebaseMessaging, C1498k c1498k, int i5) {
        this.f8162S = i5;
        this.f8163T = firebaseMessaging;
        this.f8164U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8162S) {
            case 0:
                this.f8163T.lambda$deleteToken$9(this.f8164U);
                break;
            case 1:
                this.f8163T.lambda$getToken$7(this.f8164U);
                break;
            default:
                this.f8163T.lambda$deleteToken$8(this.f8164U);
                break;
        }
    }
}
