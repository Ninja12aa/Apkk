package io.flutter.plugins.firebase.core;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10084S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseCorePlugin f10085T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10086U;

    public /* synthetic */ b(FlutterFirebaseCorePlugin flutterFirebaseCorePlugin, C1498k c1498k, int i5) {
        this.f10084S = i5;
        this.f10085T = flutterFirebaseCorePlugin;
        this.f10086U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10084S) {
            case 0:
                this.f10085T.lambda$optionsFromResource$5(this.f10086U);
                break;
            default:
                this.f10085T.lambda$initializeCore$4(this.f10086U);
                break;
        }
    }
}
