package io.flutter.plugins.firebase.messaging;

import O2.AbstractC0242i7;
import O2.AbstractC0252j7;
import O3.w;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import androidx.lifecycle.B;
import io.flutter.plugins.googlemaps.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import m5.g;
import m5.n;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FlutterFirebaseMessagingReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f7998a = new HashMap();

    /* JADX WARN: Type inference failed for: r10v3, types: [m5.g, androidx.lifecycle.B] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z3;
        Context context2;
        Log.d("FLTFireMsgReceiver", "broadcast received for message");
        if (AbstractC0242i7.f2952a == null) {
            if (context.getApplicationContext() != null) {
                context2 = context.getApplicationContext();
            } else {
                context2 = context;
            }
            Log.d("FLTFireContextHolder", "received application context.");
            AbstractC0242i7.f2952a = context2;
        }
        if (intent.getExtras() == null) {
            Log.d("FLTFireMsgReceiver", "broadcast received but intent contained no extras to process RemoteMessage. Operation cancelled.");
            return;
        }
        w wVar = new w(intent.getExtras());
        if (wVar.d() != null) {
            f7998a.put(wVar.c(), wVar);
            r y2 = r.y();
            y2.getClass();
            y2.F().edit().putString(wVar.c(), new JSONObject(AbstractC0252j7.b(wVar)).toString()).apply();
            String str = y2.F().getString("notification_ids", "") + wVar.c() + ",";
            ArrayList arrayList = new ArrayList(Arrays.asList(str.split(",")));
            if (arrayList.size() > 100) {
                String str2 = (String) arrayList.get(0);
                y2.F().edit().remove(str2).apply();
                str = str.replace(str2 + ",", "");
            }
            y2.F().edit().putString("notification_ids", str).apply();
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if ((keyguardManager == null || !keyguardManager.isKeyguardLocked()) && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                    if (g.f11778l == null) {
                        g.f11778l = new B();
                    }
                    g.f11778l.i(wVar);
                    return;
                }
            }
        }
        Intent intent2 = new Intent(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
        Parcel obtain = Parcel.obtain();
        wVar.writeToParcel(obtain, 0);
        intent2.putExtra("notification", obtain.marshall());
        Bundle bundle = wVar.f3280H;
        String string = bundle.getString("google.original_priority");
        if (string == null) {
            string = bundle.getString("google.priority");
        }
        if ("high".equals(string)) {
            z3 = true;
        } else {
            "normal".equals(string);
            z3 = false;
        }
        List list = FlutterFirebaseMessagingBackgroundService.f7996a0;
        ComponentName componentName = new ComponentName(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
        synchronized (a.f7999Y) {
            n b6 = a.b(context, componentName, true, 2020, z3);
            b6.b(2020);
            try {
                b6.a(intent2);
            } catch (IllegalStateException e5) {
                if (z3) {
                    a.b(context, componentName, true, 2020, false).a(intent2);
                } else {
                    throw e5;
                }
            }
        }
    }
}
