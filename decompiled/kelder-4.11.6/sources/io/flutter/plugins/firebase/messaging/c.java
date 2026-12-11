package io.flutter.plugins.firebase.messaging;

import android.content.Intent;
import com.google.firebase.FirebaseApp;
import java.util.concurrent.CountDownLatch;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10112S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10113T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10114U;

    public /* synthetic */ c(int i5, Object obj, Object obj2) {
        this.f10112S = i5;
        this.f10113T = obj;
        this.f10114U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10112S) {
            case 0:
                FlutterFirebaseMessagingBackgroundService.lambda$onHandleWork$0((Intent) this.f10113T, (CountDownLatch) this.f10114U);
                break;
            default:
                FlutterFirebaseMessagingPlugin.lambda$getPluginConstantsForFirebaseApp$15((FirebaseApp) this.f10113T, (C1498k) this.f10114U);
                break;
        }
    }
}
