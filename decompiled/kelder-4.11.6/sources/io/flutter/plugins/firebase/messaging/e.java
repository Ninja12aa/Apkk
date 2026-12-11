package io.flutter.plugins.firebase.messaging;

import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.messaging.FlutterFirebasePermissionManager;
import java.util.HashMap;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements FlutterFirebasePermissionManager.RequestPermissionsSuccessCallback, InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Object f10118S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10119T;

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f10118S = obj;
        this.f10119T = obj2;
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        ((FlutterFirebaseMessagingPlugin) this.f10118S).lambda$onMethodCall$14((MethodChannel.Result) this.f10119T, abstractC1497j);
    }

    @Override // io.flutter.plugins.firebase.messaging.FlutterFirebasePermissionManager.RequestPermissionsSuccessCallback
    public void onSuccess(int i5) {
        FlutterFirebaseMessagingPlugin.lambda$requestPermissions$10((HashMap) this.f10118S, (C1498k) this.f10119T, i5);
    }
}
