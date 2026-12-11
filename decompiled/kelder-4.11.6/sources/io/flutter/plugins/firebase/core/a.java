package io.flutter.plugins.firebase.core;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10080S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f10081T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Boolean f10082U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1498k f10083V;

    public /* synthetic */ a(String str, Boolean bool, C1498k c1498k, int i5) {
        this.f10080S = i5;
        this.f10081T = str;
        this.f10082U = bool;
        this.f10083V = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10080S) {
            case 0:
                FlutterFirebaseCorePlugin.lambda$setAutomaticResourceManagementEnabled$7(this.f10081T, this.f10082U, this.f10083V);
                break;
            default:
                FlutterFirebaseCorePlugin.lambda$setAutomaticDataCollectionEnabled$6(this.f10081T, this.f10082U, this.f10083V);
                break;
        }
    }
}
