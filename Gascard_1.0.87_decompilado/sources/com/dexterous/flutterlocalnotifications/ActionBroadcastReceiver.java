package com.dexterous.flutterlocalnotifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import c0.N;
import e3.m;
import g5.C1013g;
import io.flutter.view.FlutterCallbackInformation;
import java.util.ArrayList;
import java.util.Map;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static V0.a f6458b;

    /* renamed from: c, reason: collision with root package name */
    public static W4.c f6459c;

    /* renamed from: a, reason: collision with root package name */
    public E2.b f6460a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!"com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED".equalsIgnoreCase(intent.getAction())) {
            return;
        }
        E2.b bVar = this.f6460a;
        if (bVar == null) {
            bVar = new E2.b(context);
        }
        this.f6460a = bVar;
        Map<String, Object> extractNotificationResponseMap = FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent);
        if (intent.getBooleanExtra("cancelNotification", false)) {
            int intValue = ((Integer) extractNotificationResponseMap.get("notificationId")).intValue();
            Object obj = extractNotificationResponseMap.get("notificationTag");
            if (obj instanceof String) {
                new N(context).a(intValue, (String) obj);
            } else {
                new N(context).a(intValue, null);
            }
        }
        if (f6458b == null) {
            f6458b = new V0.a(7);
        }
        V0.a aVar = f6458b;
        C1013g c1013g = (C1013g) aVar.f4559M;
        if (c1013g != null) {
            c1013g.b(extractNotificationResponseMap);
        } else {
            ((ArrayList) aVar.f4558L).add(extractNotificationResponseMap);
        }
        if (f6459c != null) {
            Log.e("ActionBroadcastReceiver", "Engine is already initialised");
            return;
        }
        a5.d dVar = (a5.d) C1567k.B().f12438L;
        dVar.e(context);
        dVar.a(context, null);
        f6459c = new W4.c(context, null);
        FlutterCallbackInformation lookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f6460a.f899a.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", -1L));
        if (lookupCallbackInformation == null) {
            Log.w("ActionBroadcastReceiver", "Callback information could not be retrieved");
            return;
        }
        X4.b bVar2 = f6459c.f4929c;
        new m(bVar2.f5183X, "dexterous.com/flutter/local_notifications/actions").U(f6458b);
        bVar2.b(new C1567k(context.getAssets(), (String) dVar.f5515e.f3251c, lookupCallbackInformation, 21));
    }
}
