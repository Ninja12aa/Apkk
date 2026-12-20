package com.vinneren.lacomer;

import B.r;
import I9.a;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p155jc.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p183l7.f;
import p183l7.k;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/vinneren/lacomer/MainActivity;", "Lio/flutter/embedding/android/FlutterFragmentActivity;", "<init>", "()V", "CHANNEL", "", "TAG", "latestFcmToken", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "createNotificationChannels", "configureFlutterEngine", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "initializeSDK", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "updateSession", "updateSessionPaymentInfo", "updateSessionCardInfo", "authenticatePayer", "app_cityRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivity extends FlutterFragmentActivity {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f26368x = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final String f26369u = "com.vinneren.lacomer/amex_payment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f26370v = "AmexPayment";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public String f26371w;

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, io.flutter.embedding.android.FlutterEngineConfigurator
    public final void configureFlutterEngine(@NonNull @NotNull FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        Log.d(this.f26370v, "Configuring Flutter Engine and setting up MethodChannel");
        super.configureFlutterEngine(flutterEngine);
        WebView.setWebContentsDebuggingEnabled(true);
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), this.f26369u).setMethodCallHandler(new r(this, 28));
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "com.vinneren.lacomer/emarsys_push").setMethodCallHandler(new a(this, 19));
        MethodChannel methodChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "com.constructor.sdk/bridge");
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        methodChannel.setMethodCallHandler(new p155jc.a(applicationContext));
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.ActivityC1473j, p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onCreate(@Nullable Bundle savedInstanceState) {
        FirebaseMessaging firebaseMessaging;
        k kVarA;
        super.onCreate(savedInstanceState);
        try {
            String packageName = getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String lowerCase = packageName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (f.getApps(this).isEmpty()) {
                if (StringsKt.B(lowerCase, "fresko", false)) {
                    k.b bVar = new k.b();
                    bVar.b("AIzaSyA-txBVUWAZBSCkS9BIDWiwrh358bINMOo");
                    bVar.c("1:84089549154:android:4cf624923869e21b04fc3b");
                    bVar.f33099h = "fresko-c5fcd";
                    bVar.f33096e = "84089549154";
                    kVarA = bVar.a();
                } else if (StringsKt.B(lowerCase, "sumesa", false)) {
                    k.b bVar2 = new k.b();
                    bVar2.b("AIzaSyBR5X6JcJ4uPLx1SrB85hVJxlOhxAYflcU");
                    bVar2.c("1:500688298206:android:bcfd8bcb8e41047942a24f");
                    bVar2.f33099h = "sumesa-66edc";
                    bVar2.f33096e = "500688298206";
                    kVarA = bVar2.a();
                } else if (StringsKt.B(lowerCase, "citymarket", false)) {
                    k.b bVar3 = new k.b();
                    bVar3.b("AIzaSyD5zWwSmFq6qoR90IjEQUOzeLG7fDCS_x0");
                    bVar3.c("1:616165459745:android:d728e28b2959bce520e060");
                    bVar3.f33099h = "citymarket-eb249";
                    bVar3.f33096e = "616165459745";
                    kVarA = bVar3.a();
                } else if (StringsKt.B(lowerCase, "lacomer", false)) {
                    k.b bVar4 = new k.b();
                    bVar4.b("AIzaSyAbrXxM-INJdsaUOwON1cmLke6fvu2ppsA");
                    bVar4.c("1:696785319560:android:3dc4f8da88a0fbe9e7d13d");
                    bVar4.f33099h = "lacomer-4e171";
                    bVar4.f33096e = "696785319560";
                    kVarA = bVar4.a();
                } else {
                    k.b bVar5 = new k.b();
                    bVar5.b("AIzaSyCyIczKvIcH4wi4kmMqb0H7G_3Gz17aZx8");
                    bVar5.c("1:749203383247:android:ec26806569afedb82de8ba");
                    bVar5.f33099h = "lacomervtex";
                    bVar5.f33096e = "749203383247";
                    kVarA = bVar5.a();
                }
                f.j(this, "[DEFAULT]", kVarA);
            }
            NotificationChannel notificationChannel = new NotificationChannel("default_channel", "Notificaciones", 4);
            notificationChannel.setDescription("Canal de notificaciones push de Emarsys");
            notificationChannel.enableLights(true);
            notificationChannel.enableVibration(true);
            Object systemService = getSystemService("notification");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
            if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
            }
            E e10 = FirebaseMessaging.f22232n;
            synchronized (FirebaseMessaging.class) {
                firebaseMessaging = FirebaseMessaging.getInstance(f.e());
            }
            Intrinsics.c(firebaseMessaging.d().addOnCompleteListener(new h(this, 0)));
        } catch (Exception e11) {
            Log.e("EmarsysPush", "Error initializing Firebase", e11);
        }
    }
}
