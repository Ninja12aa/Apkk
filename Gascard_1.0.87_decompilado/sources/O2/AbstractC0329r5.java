package O2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.ExecutionException;
import u3.InterfaceC1813a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.r5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0329r5 {
    public static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            t3.f.d();
            t3.f d6 = t3.f.d();
            d6.a();
            Context context = d6.f13051a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Intent intent) {
        boolean z3;
        int parseInt;
        int i6;
        String string;
        P3.b bVar;
        String string2;
        char c6;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        long parseLong;
        Y1.f fVar;
        String str5;
        P3.d dVar;
        String str6;
        String str7;
        if (d(intent)) {
            c("_nr", intent.getExtras());
        }
        int i7 = 0;
        if (intent != null && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) {
            z3 = a();
        } else {
            z3 = false;
        }
        if (z3) {
            P3.a aVar = P3.a.MESSAGE_DELIVERED;
            Y1.f fVar2 = (Y1.f) FirebaseMessaging.f7087m.get();
            if (fVar2 == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            if (intent == null) {
                fVar = fVar2;
                str5 = "FirebaseMessaging";
                dVar = null;
            } else {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    parseInt = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            parseInt = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                        }
                    }
                    i6 = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            t3.f d6 = t3.f.d();
                            try {
                                Object obj2 = I3.e.f1484m;
                                d6.a();
                                string = (String) AbstractC0291n6.a(((I3.e) d6.f13054d.a(I3.f.class)).c());
                            } catch (InterruptedException e5) {
                                e = e5;
                                throw new RuntimeException(e);
                            }
                        } catch (InterruptedException | ExecutionException e6) {
                            e = e6;
                        }
                    }
                    String str8 = string;
                    t3.f d7 = t3.f.d();
                    d7.a();
                    String packageName = d7.f13051a.getPackageName();
                    P3.c cVar = P3.c.ANDROID;
                    if (!Q3.c.z(extras)) {
                        bVar = P3.b.DISPLAY_NOTIFICATION;
                    } else {
                        bVar = P3.b.DATA_MESSAGE;
                    }
                    P3.b bVar2 = bVar;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 == null) {
                        if (!"1".equals(extras.getString("google.priority_reduced"))) {
                            string2 = extras.getString("google.priority");
                        }
                        c6 = 2;
                        if (c6 == 2) {
                            i7 = 5;
                        } else if (c6 == 1) {
                            i7 = 10;
                        }
                        int i8 = i7;
                        string3 = extras.getString("google.message_id");
                        if (string3 == null) {
                            string3 = extras.getString("message_id");
                        }
                        String str9 = "";
                        if (string3 == null) {
                            str = "";
                        } else {
                            str = string3;
                        }
                        string4 = extras.getString("from");
                        if (string4 == null && string4.startsWith("/topics/")) {
                            str2 = string4;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        string5 = extras.getString("collapse_key");
                        if (string5 == null) {
                            str3 = "";
                        } else {
                            str3 = string5;
                        }
                        string6 = extras.getString("google.c.a.m_l");
                        if (string6 == null) {
                            str4 = "";
                        } else {
                            str4 = string6;
                        }
                        string7 = extras.getString("google.c.a.c_l");
                        if (string7 != null) {
                            str9 = string7;
                        }
                        long j = 0;
                        if (extras.containsKey("google.c.sender.id")) {
                            try {
                                parseLong = Long.parseLong(extras.getString("google.c.sender.id"));
                            } catch (NumberFormatException e7) {
                                Log.w("FirebaseMessaging", "error parsing project number", e7);
                            }
                            fVar = fVar2;
                            if (parseLong > 0) {
                                j = parseLong;
                            }
                            str5 = "FirebaseMessaging";
                            dVar = new P3.d(j, str, str8, bVar2, cVar, packageName, str3, i8, i6, str2, aVar, str4, str9);
                        }
                        t3.f d8 = t3.f.d();
                        t3.h hVar = d8.f13053c;
                        d8.a();
                        str6 = hVar.f13064e;
                        if (str6 != null) {
                            try {
                                parseLong = Long.parseLong(str6);
                                fVar = fVar2;
                            } catch (NumberFormatException e8) {
                                fVar = fVar2;
                                Log.w("FirebaseMessaging", "error parsing sender ID", e8);
                            }
                            if (parseLong > 0) {
                            }
                            str5 = "FirebaseMessaging";
                            dVar = new P3.d(j, str, str8, bVar2, cVar, packageName, str3, i8, i6, str2, aVar, str4, str9);
                        } else {
                            fVar = fVar2;
                        }
                        d8.a();
                        str7 = hVar.f13061b;
                        if (!str7.startsWith("1:")) {
                            try {
                                parseLong = Long.parseLong(str7);
                            } catch (NumberFormatException e9) {
                                Log.w("FirebaseMessaging", "error parsing app ID", e9);
                            }
                        } else {
                            String[] split = str7.split(":");
                            if (split.length >= 2) {
                                String str10 = split[1];
                                if (!str10.isEmpty()) {
                                    try {
                                        parseLong = Long.parseLong(str10);
                                    } catch (NumberFormatException e10) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e10);
                                    }
                                }
                            }
                            parseLong = 0;
                        }
                        if (parseLong > 0) {
                        }
                        str5 = "FirebaseMessaging";
                        dVar = new P3.d(j, str, str8, bVar2, cVar, packageName, str3, i8, i6, str2, aVar, str4, str9);
                    }
                    if (!"high".equals(string2)) {
                        c6 = 1;
                    } else {
                        if (!"normal".equals(string2)) {
                            c6 = 0;
                        }
                        c6 = 2;
                    }
                    if (c6 == 2) {
                    }
                    int i82 = i7;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                    }
                    String str92 = "";
                    if (string3 == null) {
                    }
                    string4 = extras.getString("from");
                    if (string4 == null) {
                    }
                    str2 = null;
                    if (str2 == null) {
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 == null) {
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 == null) {
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                    }
                    long j6 = 0;
                    if (extras.containsKey("google.c.sender.id")) {
                    }
                    t3.f d82 = t3.f.d();
                    t3.h hVar2 = d82.f13053c;
                    d82.a();
                    str6 = hVar2.f13064e;
                    if (str6 != null) {
                    }
                    d82.a();
                    str7 = hVar2.f13061b;
                    if (!str7.startsWith("1:")) {
                    }
                    if (parseLong > 0) {
                    }
                    str5 = "FirebaseMessaging";
                    dVar = new P3.d(j6, str, str8, bVar2, cVar, packageName, str3, i82, i6, str2, aVar, str4, str92);
                }
                i6 = parseInt;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                }
                String str82 = string;
                t3.f d72 = t3.f.d();
                d72.a();
                String packageName2 = d72.f13051a.getPackageName();
                P3.c cVar2 = P3.c.ANDROID;
                if (!Q3.c.z(extras)) {
                }
                P3.b bVar22 = bVar;
                string2 = extras.getString("google.delivered_priority");
                if (string2 == null) {
                }
                if (!"high".equals(string2)) {
                }
                if (c6 == 2) {
                }
                int i822 = i7;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                }
                String str922 = "";
                if (string3 == null) {
                }
                string4 = extras.getString("from");
                if (string4 == null) {
                }
                str2 = null;
                if (str2 == null) {
                }
                string5 = extras.getString("collapse_key");
                if (string5 == null) {
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 == null) {
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                }
                long j62 = 0;
                if (extras.containsKey("google.c.sender.id")) {
                }
                t3.f d822 = t3.f.d();
                t3.h hVar22 = d822.f13053c;
                d822.a();
                str6 = hVar22.f13064e;
                if (str6 != null) {
                }
                d822.a();
                str7 = hVar22.f13061b;
                if (!str7.startsWith("1:")) {
                }
                if (parseLong > 0) {
                }
                str5 = "FirebaseMessaging";
                dVar = new P3.d(j62, str, str82, bVar22, cVar2, packageName2, str3, i822, i6, str2, aVar, str4, str922);
            }
            if (dVar != null) {
                try {
                    ((b2.o) fVar).a("FCM_CLIENT_EVENT_LOGGING", new Y1.c("proto"), new B1.a(15)).a(new Y1.a(new P3.e(dVar), Y1.d.DEFAULT, new Y1.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                } catch (RuntimeException e11) {
                    Log.w(str5, "Failed to send big query analytics payload.", e11);
                }
            }
        }
    }

    public static void c(String str, Bundle bundle) {
        String str2;
        try {
            t3.f.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            String str3 = null;
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e5) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e5);
                }
            }
            if (bundle.containsKey("google.c.a.udt")) {
                str3 = bundle.getString("google.c.a.udt");
            }
            if (str3 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(str3));
                } catch (NumberFormatException e6) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e6);
                }
            }
            if (Q3.c.z(bundle)) {
                str2 = "display";
            } else {
                str2 = "data";
            }
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            t3.f d6 = t3.f.d();
            d6.a();
            if (d6.f13054d.a(InterfaceC1813a.class) == null) {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
                return;
            }
            throw new ClassCastException();
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static boolean d(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }
}
