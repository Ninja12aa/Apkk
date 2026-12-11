package io.flutter.plugins.firebase.messaging;

import java.util.Map;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10115S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Map f10116T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10117U;

    public /* synthetic */ d(Map map, C1498k c1498k, int i5) {
        this.f10115S = i5;
        this.f10116T = map;
        this.f10117U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10115S) {
            case 0:
                FlutterFirebaseMessagingPlugin.lambda$unsubscribeFromTopic$5(this.f10116T, this.f10117U);
                break;
            case 1:
                FlutterFirebaseMessagingPlugin.lambda$setDeliveryMetricsExportToBigQuery$8(this.f10116T, this.f10117U);
                break;
            case 2:
                FlutterFirebaseMessagingPlugin.lambda$subscribeToTopic$4(this.f10116T, this.f10117U);
                break;
            default:
                FlutterFirebaseMessagingPlugin.lambda$sendMessage$6(this.f10116T, this.f10117U);
                break;
        }
    }
}
