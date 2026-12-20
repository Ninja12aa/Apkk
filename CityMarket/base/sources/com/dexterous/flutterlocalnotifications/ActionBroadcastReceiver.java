package com.dexterous.flutterlocalnotifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.Keep;
import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.plugin.common.EventChannel;
import io.flutter.view.FlutterCallbackInformation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p238p0.E;

/* JADX INFO: loaded from: classes.dex */
public class ActionBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f16932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FlutterEngine f16933c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p113h2.a f16934a;

    public static class b implements EventChannel.StreamHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f16935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public EventChannel.EventSink f16936b;

        private b() {
            this.f16935a = new ArrayList();
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public final void onCancel(Object obj) {
            this.f16936b = null;
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public final void onListen(Object obj, EventChannel.EventSink eventSink) {
            ArrayList arrayList = this.f16935a;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eventSink.success((Map) it.next());
            }
            arrayList.clear();
            this.f16936b = eventSink;
        }
    }

    @Keep
    public ActionBroadcastReceiver() {
    }

    public ActionBroadcastReceiver(p113h2.a aVar) {
        this.f16934a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED".equalsIgnoreCase(intent.getAction())) {
            p113h2.a aVar = this.f16934a;
            if (aVar == null) {
                aVar = new p113h2.a(context);
            }
            this.f16934a = aVar;
            Map<String, Object> mapExtractNotificationResponseMap = FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent);
            if (intent.getBooleanExtra("cancelNotification", false)) {
                int iIntValue = ((Integer) mapExtractNotificationResponseMap.get("notificationId")).intValue();
                Object obj = mapExtractNotificationResponseMap.get("notificationTag");
                if (obj instanceof String) {
                    E.b(context).a(iIntValue, (String) obj);
                } else {
                    E.b(context).a(iIntValue, null);
                }
            }
            if (f16932b == null) {
                f16932b = new b();
            }
            b bVar = f16932b;
            EventChannel.EventSink eventSink = bVar.f16936b;
            if (eventSink != null) {
                eventSink.success(mapExtractNotificationResponseMap);
            } else {
                bVar.f16935a.add(mapExtractNotificationResponseMap);
            }
            if (f16933c != null) {
                Log.e("ActionBroadcastReceiver", "Engine is already initialised");
                return;
            }
            FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
            flutterLoader.startInitialization(context);
            flutterLoader.ensureInitializationComplete(context, null);
            f16933c = new FlutterEngine(context);
            FlutterCallbackInformation flutterCallbackInformationLookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f16934a.f28648a.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", -1L));
            if (flutterCallbackInformationLookupCallbackInformation == null) {
                Log.w("ActionBroadcastReceiver", "Callback information could not be retrieved");
                return;
            }
            DartExecutor dartExecutor = f16933c.getDartExecutor();
            new EventChannel(dartExecutor.getBinaryMessenger(), "dexterous.com/flutter/local_notifications/actions").setStreamHandler(f16932b);
            dartExecutor.executeDartCallback(new DartExecutor.DartCallback(context.getAssets(), flutterLoader.findAppBundlePath(), flutterCallbackInformationLookupCallbackInformation));
        }
    }
}
