package com.google.firebase.messaging;

import W5.C1246k;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.firebase.messaging.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: classes.dex */
public class C2466e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f22328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f22329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f22330c;

    public C2466e(Context context, t tVar, ExecutorService executorService) {
        this.f22328a = executorService;
        this.f22329b = context;
        this.f22330c = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0372  */
    /* JADX WARN: Code duplicated, block: B:227:0x0364 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x0124  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v149 */
    /* JADX WARN: Type inference failed for: r0v150 */
    /* JADX WARN: Type inference failed for: r0v84 */
    public final boolean a() {
        Bundle bundle;
        int i10;
        int identifier;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        char c10;
        int i11;
        int identifier2;
        String string;
        int i12 = 2;
        if (this.f22330c.a("gcm.n.noui")) {
            return true;
        }
        Context context = this.f22329b;
        if (!((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        q qVarB = q.b(this.f22330c.i("gcm.n.image"));
        if (qVarB != null) {
            ExecutorService executorService = this.f22328a;
            C1246k c1246k = new C1246k();
            qVarB.f22362b = executorService.submit(new com.google.firebase.crashlytics.internal.common.A(i12, qVarB, c1246k));
            qVarB.f22363c = c1246k.f8920a;
        }
        Context context2 = this.f22329b;
        t tVar = this.f22330c;
        AtomicInteger atomicInteger = C2464c.f22323a;
        try {
            ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
        }
        Bundle bundle2 = bundle;
        String strI = tVar.i("gcm.n.android_channel_id");
        try {
            if (context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 0).targetSdkVersion < 26) {
                strI = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strI)) {
                    strI = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strI)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strI) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strI = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = context2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = context2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strI) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strI + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strI = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strI)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strI) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strI = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = context2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = context2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        p238p0.w wVar = new p238p0.w(context2, strI);
        String strH = tVar.h(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strH)) {
            wVar.f34319e = p238p0.w.b(strH);
        }
        String strH2 = tVar.h(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strH2)) {
            wVar.f34320f = p238p0.w.b(strH2);
            p238p0.u uVar = new p238p0.u();
            uVar.f34283e = p238p0.w.b(strH2);
            wVar.h(uVar);
        }
        String strI2 = tVar.i("gcm.n.icon");
        if (TextUtils.isEmpty(strI2)) {
            i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i10 != 0 || !C2464c.a(resources, i10)) {
                try {
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.w("FirebaseMessaging", "Couldn't get own application info: " + e11);
                }
            }
            if (i10 == 0 && C2464c.a(resources, i10)) {
                identifier = i10;
            } else {
                identifier = 17301651;
            }
        } else {
            identifier = resources.getIdentifier(strI2, "drawable", packageName);
            if ((identifier == 0 || !C2464c.a(resources, identifier)) && ((identifier = resources.getIdentifier(strI2, "mipmap", packageName)) == 0 || !C2464c.a(resources, identifier))) {
                Log.w("FirebaseMessaging", "Icon resource " + strI2 + " not found. Notification will use default icon.");
                i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                i10 = i10 != 0 ? packageManager.getApplicationInfo(packageName, 0).icon : packageManager.getApplicationInfo(packageName, 0).icon;
                if (i10 == 0) {
                    identifier = 17301651;
                } else {
                    identifier = 17301651;
                }
            }
        }
        wVar.f34311N.icon = identifier;
        String strI3 = tVar.i("gcm.n.sound2");
        if (TextUtils.isEmpty(strI3)) {
            strI3 = tVar.i("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strI3)) {
            defaultUri = null;
        } else if ("default".equals(strI3) || resources.getIdentifier(strI3, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strI3);
        }
        if (defaultUri != null) {
            wVar.g(defaultUri);
        }
        String strI4 = tVar.i("gcm.n.click_action");
        if (TextUtils.isEmpty(strI4)) {
            String strI5 = tVar.i("gcm.n.link_android");
            if (TextUtils.isEmpty(strI5)) {
                strI5 = tVar.i("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strI5) ? Uri.parse(strI5) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(strI4);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        AtomicInteger atomicInteger2 = C2464c.f22323a;
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle3 = tVar.f22398a;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (tVar.a("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", tVar.l());
            }
            activity = PendingIntent.getActivity(context2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        wVar.f34321g = activity;
        PendingIntent broadcast = !tVar.a("google.c.a.e") ? null : PendingIntent.getBroadcast(context2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(tVar.l())), 1140850688);
        if (broadcast != null) {
            wVar.f34311N.deleteIntent = broadcast;
        }
        String strI6 = tVar.i("gcm.n.color");
        if (TextUtils.isEmpty(strI6)) {
            i11 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i11 != 0) {
                numValueOf = Integer.valueOf(r0.a.b.a(context2, i11));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strI6));
            } catch (IllegalArgumentException unused2) {
                Log.w("FirebaseMessaging", "Color is invalid: " + strI6 + ". Notification will use default color.");
                i11 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i11 != 0) {
                    try {
                        numValueOf = Integer.valueOf(r0.a.b.a(context2, i11));
                    } catch (Resources.NotFoundException unused3) {
                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            wVar.f34300C = numValueOf.intValue();
        }
        wVar.d(16, !tVar.a("gcm.n.sticky"));
        wVar.f34338x = tVar.a("gcm.n.local_only");
        CharSequence charSequenceI = tVar.i("gcm.n.ticker");
        if (charSequenceI != null) {
            wVar.i(charSequenceI);
        }
        Integer numB = tVar.b("gcm.n.notification_priority");
        if (numB == null) {
            numB = null;
        } else if (numB.intValue() < -2 || numB.intValue() > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB + ". Skipping setting notificationPriority.");
            numB = null;
        }
        if (numB != null) {
            wVar.f34326l = numB.intValue();
        }
        Integer numB2 = tVar.b("gcm.n.visibility");
        if (numB2 == null) {
            numB2 = null;
        } else if (numB2.intValue() < -1 || numB2.intValue() > 1) {
            Log.w("NotificationParams", "visibility is invalid: " + numB2 + ". Skipping setting visibility.");
            numB2 = null;
        }
        if (numB2 != null) {
            wVar.f34301D = numB2.intValue();
        }
        Integer numB3 = tVar.b("gcm.n.notification_count");
        if (numB3 == null) {
            numB3 = null;
        } else if (numB3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB3 + ". Skipping setting notificationCount.");
            numB3 = null;
        }
        if (numB3 != null) {
            wVar.f34325k = numB3.intValue();
        }
        Long lG = tVar.g();
        if (lG != null) {
            wVar.f34327m = true;
            wVar.f34311N.when = lG.longValue();
        }
        long[] jArrJ = tVar.j();
        if (jArrJ != null) {
            wVar.f34311N.vibrate = jArrJ;
        }
        int[] iArrD = tVar.d();
        if (iArrD != null) {
            c10 = 2;
            wVar.f(iArrD[0], iArrD[1], iArrD[2]);
        } else {
            c10 = 2;
        }
        boolean zA = tVar.a("gcm.n.default_sound");
        ?? r10 = zA;
        if (tVar.a("gcm.n.default_vibrate_timings")) {
            r10 = (zA ? 1 : 0) | c10;
        }
        int i13 = r10;
        if (tVar.a("gcm.n.default_light_settings")) {
            i13 = (r10 == true ? 1 : 0) | 4;
        }
        wVar.c(i13);
        String strI7 = tVar.i("gcm.n.tag");
        if (TextUtils.isEmpty(strI7)) {
            strI7 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        C2464c.a aVar = new C2464c.a(wVar, strI7, 0);
        p238p0.w wVar2 = aVar.f22324a;
        if (qVarB != null) {
            try {
                W5.K k10 = qVarB.f22363c;
                C3247p.h(k10);
                Bitmap bitmap = (Bitmap) W5.m.b(k10, 5L, TimeUnit.SECONDS);
                wVar2.e(bitmap);
                p238p0.t tVar2 = new p238p0.t();
                tVar2.f34279e = bitmap == null ? null : IconCompat.c(bitmap);
                tVar2.i(null);
                wVar2.h(tVar2);
            } catch (InterruptedException unused4) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                qVarB.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e12) {
                Log.w("FirebaseMessaging", "Failed to download image: " + e12.getCause());
            } catch (TimeoutException unused5) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                qVarB.close();
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f22329b.getSystemService("notification")).notify(aVar.f22325b, aVar.f22326c, aVar.f22324a.a());
        return true;
    }
}
