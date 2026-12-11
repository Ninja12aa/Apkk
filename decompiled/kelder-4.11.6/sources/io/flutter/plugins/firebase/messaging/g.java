package io.flutter.plugins.firebase.messaging;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10121S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1498k f10122T;

    public /* synthetic */ g(int i5, C1498k c1498k) {
        this.f10121S = i5;
        this.f10122T = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10121S) {
            case 0:
                this.f10122T.b(null);
                break;
            default:
                FlutterFirebaseMessagingPlugin.lambda$deleteToken$2(this.f10122T);
                break;
        }
    }
}
