package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.onesignal.OneSignalDbContract;
import g4.a;
import g4.b;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g0 {
    public static boolean A(Intent intent) {
        if (intent != null && !r(intent)) {
            return B(intent.getExtras());
        }
        return false;
    }

    public static boolean B(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            FirebaseApp.k();
            Context j6 = FirebaseApp.k().j();
            SharedPreferences sharedPreferences = j6.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = j6.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(j6.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    static g4.a b(a.b bVar, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        a.C0136a p6 = g4.a.p();
        p6.m(p(extras));
        p6.e(bVar);
        p6.f(f(extras));
        p6.i(m());
        p6.k(a.d.ANDROID);
        p6.h(k(extras));
        String h6 = h(extras);
        if (h6 != null) {
            p6.g(h6);
        }
        String o6 = o(extras);
        if (o6 != null) {
            p6.l(o6);
        }
        String c7 = c(extras);
        if (c7 != null) {
            p6.c(c7);
        }
        String i6 = i(extras);
        if (i6 != null) {
            p6.b(i6);
        }
        String e6 = e(extras);
        if (e6 != null) {
            p6.d(e6);
        }
        long n6 = n(extras);
        if (n6 > 0) {
            p6.j(n6);
        }
        return p6.a();
    }

    static String c(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    static String d(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    static String e(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    static String f(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) com.google.android.gms.tasks.f.a(com.google.firebase.installations.f.o(FirebaseApp.k()).getId());
        } catch (InterruptedException | ExecutionException e6) {
            throw new RuntimeException(e6);
        }
    }

    static String g(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    static String h(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        if (string == null) {
            return bundle.getString(OneSignalDbContract.InAppMessageTable.COLUMN_NAME_MESSAGE_ID);
        }
        return string;
    }

    static String i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    static String j(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    static a.c k(Bundle bundle) {
        if (bundle != null && i0.t(bundle)) {
            return a.c.DISPLAY_NOTIFICATION;
        }
        return a.c.DATA_MESSAGE;
    }

    static String l(Bundle bundle) {
        if (true != i0.t(bundle)) {
            return "data";
        }
        return "display";
    }

    static String m() {
        return FirebaseApp.k().j().getPackageName();
    }

    static long n(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException e6) {
                Log.w("FirebaseMessaging", "error parsing project number", e6);
            }
        }
        FirebaseApp k6 = FirebaseApp.k();
        String d6 = k6.m().d();
        if (d6 != null) {
            try {
                return Long.parseLong(d6);
            } catch (NumberFormatException e7) {
                Log.w("FirebaseMessaging", "error parsing sender ID", e7);
            }
        }
        String c7 = k6.m().c();
        if (!c7.startsWith("1:")) {
            try {
                return Long.parseLong(c7);
            } catch (NumberFormatException e8) {
                Log.w("FirebaseMessaging", "error parsing app ID", e8);
            }
        } else {
            String[] split = c7.split(":");
            if (split.length < 2) {
                return 0L;
            }
            String str = split[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e9) {
                Log.w("FirebaseMessaging", "error parsing app ID", e9);
            }
        }
        return 0L;
    }

    static String o(Bundle bundle) {
        String string = bundle.getString("from");
        if (string != null && string.startsWith("/topics/")) {
            return string;
        }
        return null;
    }

    static int p(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException unused) {
                Log.w("FirebaseMessaging", "Invalid TTL: ".concat(String.valueOf(obj)));
                return 0;
            }
        }
        return 0;
    }

    static String q(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    private static boolean r(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    public static void s(Intent intent) {
        x("_nd", intent.getExtras());
    }

    public static void t(Intent intent) {
        x("_nf", intent.getExtras());
    }

    public static void u(Bundle bundle) {
        y(bundle);
        x("_no", bundle);
    }

    public static void v(Intent intent) {
        if (A(intent)) {
            x("_nr", intent.getExtras());
        }
        if (z(intent)) {
            w(a.b.MESSAGE_DELIVERED, intent, FirebaseMessaging.j());
        }
    }

    private static void w(a.b bVar, Intent intent, TransportFactory transportFactory) {
        if (transportFactory == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        g4.a b7 = b(bVar, intent);
        if (b7 == null) {
            return;
        }
        try {
            Transport a7 = transportFactory.a("FCM_CLIENT_EVENT_LOGGING", g4.b.class, c1.b.b("proto"), new Transformer() { // from class: com.google.firebase.messaging.f0
                @Override // com.google.android.datatransport.Transformer
                public final Object apply(Object obj) {
                    return ((g4.b) obj).c();
                }
            });
            b.a b8 = g4.b.b();
            b8.b(b7);
            a7.a(c1.c.d(b8.a()));
        } catch (RuntimeException e6) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e6);
        }
    }

    static void x(String str, Bundle bundle) {
        try {
            FirebaseApp.k();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String d6 = d(bundle);
            if (d6 != null) {
                bundle2.putString("_nmid", d6);
            }
            String e6 = e(bundle);
            if (e6 != null) {
                bundle2.putString("_nmn", e6);
            }
            String i6 = i(bundle);
            if (!TextUtils.isEmpty(i6)) {
                bundle2.putString("label", i6);
            }
            String g6 = g(bundle);
            if (!TextUtils.isEmpty(g6)) {
                bundle2.putString("message_channel", g6);
            }
            String o6 = o(bundle);
            if (o6 != null) {
                bundle2.putString("_nt", o6);
            }
            String j6 = j(bundle);
            if (j6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(j6));
                } catch (NumberFormatException e7) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e7);
                }
            }
            String q6 = q(bundle);
            if (q6 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(q6));
                } catch (NumberFormatException e8) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e8);
                }
            }
            String l6 = l(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", l6);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                new StringBuilder(str.length() + 37 + bundle2.toString().length());
            }
            AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.k().i(AnalyticsConnector.class);
            if (analyticsConnector != null) {
                analyticsConnector.a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    private static void y(Bundle bundle) {
        if (bundle != null && "1".equals(bundle.getString("google.c.a.tc"))) {
            AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.k().i(AnalyticsConnector.class);
            if (analyticsConnector != null) {
                String string = bundle.getString("google.c.a.c_id");
                analyticsConnector.b("fcm", "_ln", string);
                Bundle bundle2 = new Bundle();
                bundle2.putString("source", "Firebase");
                bundle2.putString("medium", OneSignalDbContract.NotificationTable.TABLE_NAME);
                bundle2.putString("campaign", string);
                analyticsConnector.a("fcm", "_cmp", bundle2);
                return;
            }
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
        }
    }

    public static boolean z(Intent intent) {
        if (intent != null && !r(intent)) {
            return a();
        }
        return false;
    }
}
