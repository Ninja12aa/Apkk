package com.dexterous.flutterlocalnotifications;

import I.T;
import Z6.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.Keep;
import io.flutter.view.FlutterCallbackInformation;
import java.util.ArrayList;
import java.util.Map;
import s3.k;

/* loaded from: classes.dex */
public class ActionBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static a f9880b;

    /* renamed from: c, reason: collision with root package name */
    public static P6.b f9881c;

    /* renamed from: a, reason: collision with root package name */
    public K0.b f9882a;

    @Keep
    public ActionBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED".equalsIgnoreCase(intent.getAction())) {
            K0.b bVar = this.f9882a;
            if (bVar == null) {
                bVar = new K0.b(context);
            }
            this.f9882a = bVar;
            Map<String, Object> extractNotificationResponseMap = FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent);
            if (intent.getBooleanExtra("cancelNotification", false)) {
                int intValue = ((Integer) extractNotificationResponseMap.get("notificationId")).intValue();
                Object obj = extractNotificationResponseMap.get("notificationTag");
                if (obj instanceof String) {
                    new T(context).a(intValue, (String) obj);
                } else {
                    new T(context).a(intValue, null);
                }
            }
            if (f9880b == null) {
                f9880b = new a();
            }
            a aVar = f9880b;
            Z6.h hVar = (Z6.h) aVar.f9888c;
            if (hVar != null) {
                hVar.b(extractNotificationResponseMap);
            } else {
                ((ArrayList) aVar.f9887b).add(extractNotificationResponseMap);
            }
            if (f9881c != null) {
                Log.e("ActionBroadcastReceiver", "Engine is already initialised");
                return;
            }
            T6.e eVar = (T6.e) p2.b.v().f14912b;
            eVar.d(context);
            eVar.a(context, null);
            f9881c = new P6.b(context, null);
            FlutterCallbackInformation lookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f9882a.f4028a.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", -1L));
            if (lookupCallbackInformation == null) {
                Log.w("ActionBroadcastReceiver", "Callback information could not be retrieved");
                return;
            }
            Q6.b bVar2 = f9881c.f5321c;
            new j((L5.c) bVar2.f5473f, "dexterous.com/flutter/local_notifications/actions").a(f9880b);
            bVar2.c(new k(context.getAssets(), (String) eVar.f6539d.f3946c, lookupCallbackInformation, 15));
        }
    }
}
