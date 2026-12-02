package com.google.firebase.messaging;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f11017a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final NotificationCompat.d f11018a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11019b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11020c = 0;

        a(NotificationCompat.d dVar, String str, int i6) {
            this.f11018a = dVar;
            this.f11019b = str;
        }
    }

    private static PendingIntent a(Context context, i0 i0Var, String str, PackageManager packageManager) {
        Intent f6 = f(str, i0Var, packageManager);
        if (f6 == null) {
            return null;
        }
        f6.addFlags(67108864);
        f6.putExtras(i0Var.y());
        if (q(i0Var)) {
            f6.putExtra("gcm.n.analytics_data", i0Var.x());
        }
        return PendingIntent.getActivity(context, g(), f6, l(1073741824));
    }

    private static PendingIntent b(Context context, i0 i0Var) {
        if (!q(i0Var)) {
            return null;
        }
        return c(context, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(i0Var.x()));
    }

    private static PendingIntent c(Context context, Intent intent) {
        return PendingIntent.getBroadcast(context, g(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), l(1073741824));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(Context context, i0 i0Var) {
        Bundle j6 = j(context.getPackageManager(), context.getPackageName());
        return e(context, context.getPackageName(), i0Var, k(context, i0Var.k(), j6), context.getResources(), context.getPackageManager(), j6);
    }

    public static a e(Context context, String str, i0 i0Var, String str2, Resources resources, PackageManager packageManager, Bundle bundle) {
        NotificationCompat.d dVar = new NotificationCompat.d(context, str2);
        String n6 = i0Var.n(resources, str, "gcm.n.title");
        if (!TextUtils.isEmpty(n6)) {
            dVar.m(n6);
        }
        String n7 = i0Var.n(resources, str, "gcm.n.body");
        if (!TextUtils.isEmpty(n7)) {
            dVar.l(n7);
            dVar.C(new NotificationCompat.b().h(n7));
        }
        dVar.A(m(packageManager, resources, str, i0Var.p("gcm.n.icon"), bundle));
        Uri n8 = n(str, i0Var, resources);
        if (n8 != null) {
            dVar.B(n8);
        }
        dVar.k(a(context, i0Var, str, packageManager));
        PendingIntent b7 = b(context, i0Var);
        if (b7 != null) {
            dVar.o(b7);
        }
        Integer h6 = h(context, i0Var.p("gcm.n.color"), bundle);
        if (h6 != null) {
            dVar.i(h6.intValue());
        }
        dVar.g(!i0Var.a("gcm.n.sticky"));
        dVar.v(i0Var.a("gcm.n.local_only"));
        String p6 = i0Var.p("gcm.n.ticker");
        if (p6 != null) {
            dVar.D(p6);
        }
        Integer m6 = i0Var.m();
        if (m6 != null) {
            dVar.y(m6.intValue());
        }
        Integer r6 = i0Var.r();
        if (r6 != null) {
            dVar.F(r6.intValue());
        }
        Integer l6 = i0Var.l();
        if (l6 != null) {
            dVar.w(l6.intValue());
        }
        Long j6 = i0Var.j("gcm.n.event_time");
        if (j6 != null) {
            dVar.z(true);
            dVar.G(j6.longValue());
        }
        long[] q6 = i0Var.q();
        if (q6 != null) {
            dVar.E(q6);
        }
        int[] e6 = i0Var.e();
        if (e6 != null) {
            dVar.u(e6[0], e6[1], e6[2]);
        }
        dVar.n(i(i0Var));
        return new a(dVar, o(i0Var), 0);
    }

    private static Intent f(String str, i0 i0Var, PackageManager packageManager) {
        String p6 = i0Var.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(p6)) {
            Intent intent = new Intent(p6);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri f6 = i0Var.f();
        if (f6 != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(f6);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int g() {
        return f11017a.incrementAndGet();
    }

    private static Integer h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56);
                sb.append("Color is invalid: ");
                sb.append(str);
                sb.append(". Notification will use default color.");
                Log.w("FirebaseMessaging", sb.toString());
            }
        }
        int i6 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i6 != 0) {
            try {
                return Integer.valueOf(ContextCompat.c(context, i6));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int i(i0 i0Var) {
        boolean a7 = i0Var.a("gcm.n.default_sound");
        ?? r02 = a7;
        if (i0Var.a("gcm.n.default_vibrate_timings")) {
            r02 = (a7 ? 1 : 0) | 2;
        }
        if (i0Var.a("gcm.n.default_light_settings")) {
            return r02 | 4;
        }
        return r02;
    }

    private static Bundle j(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (PackageManager.NameNotFoundException e6) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: ".concat(e6.toString()));
        }
        return Bundle.EMPTY;
    }

    public static String k(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(str)) {
                    if (notificationManager.getNotificationChannel(str) != null) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 122);
                    sb.append("Notification Channel requested (");
                    sb.append(str);
                    sb.append(") has not been created by the app. Manifest configuration, or default, value will be used.");
                    Log.w("FirebaseMessaging", sb.toString());
                }
                String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(string2)) {
                    if (notificationManager.getNotificationChannel(string2) != null) {
                        return string2;
                    }
                    Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                } else {
                    Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                }
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = context.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(p1.c.a("fcm_fallback_notification_channel", string, 3));
                }
                return "fcm_fallback_notification_channel";
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    private static int l(int i6) {
        return 1140850688;
    }

    private static int m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && p(resources, identifier2)) {
                return identifier2;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 61);
            sb.append("Icon resource ");
            sb.append(str2);
            sb.append(" not found. Notification will use default icon.");
            Log.w("FirebaseMessaging", sb.toString());
        }
        int i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i6 == 0 || !p(resources, i6)) {
            try {
                i6 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e6) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: ".concat(e6.toString()));
            }
        }
        if (i6 == 0 || !p(resources, i6)) {
            return R.drawable.sym_def_app_icon;
        }
        return i6;
    }

    private static Uri n(String str, i0 i0Var, Resources resources) {
        String o6 = i0Var.o();
        if (TextUtils.isEmpty(o6)) {
            return null;
        }
        if (!"default".equals(o6) && resources.getIdentifier(o6, "raw", str) != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24 + String.valueOf(o6).length());
            sb.append("android.resource://");
            sb.append(str);
            sb.append("/raw/");
            sb.append(o6);
            return Uri.parse(sb.toString());
        }
        return RingtoneManager.getDefaultUri(2);
    }

    private static String o(i0 i0Var) {
        String p6 = i0Var.p("gcm.n.tag");
        if (!TextUtils.isEmpty(p6)) {
            return p6;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sb = new StringBuilder(37);
        sb.append("FCM-Notification:");
        sb.append(uptimeMillis);
        return sb.toString();
    }

    private static boolean p(Resources resources, int i6) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!com.google.firebase.messaging.a.a(resources.getDrawable(i6, null))) {
                return true;
            }
            StringBuilder sb = new StringBuilder(77);
            sb.append("Adaptive icons cannot be used in notifications. Ignoring icon id: ");
            sb.append(i6);
            Log.e("FirebaseMessaging", sb.toString());
            return false;
        } catch (Resources.NotFoundException unused) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Couldn't find resource ");
            sb2.append(i6);
            sb2.append(", treating it as an invalid icon");
            Log.e("FirebaseMessaging", sb2.toString());
            return false;
        }
    }

    static boolean q(i0 i0Var) {
        return i0Var.a("google.c.a.e");
    }
}
