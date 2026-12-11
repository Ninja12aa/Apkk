package io.flutter.plugins.firebase.messaging;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10123S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseMessagingPlugin f10124T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10125U;

    public /* synthetic */ h(FlutterFirebaseMessagingPlugin flutterFirebaseMessagingPlugin, C1498k c1498k, int i5) {
        this.f10123S = i5;
        this.f10124T = flutterFirebaseMessagingPlugin;
        this.f10125U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10123S) {
            case 0:
                this.f10124T.lambda$requestPermissions$12(this.f10125U);
                break;
            case 1:
                this.f10124T.lambda$getToken$3(this.f10125U);
                break;
            case 2:
                this.f10124T.lambda$getPermissions$13(this.f10125U);
                break;
            default:
                this.f10124T.lambda$getInitialMessage$9(this.f10125U);
                break;
        }
    }
}
