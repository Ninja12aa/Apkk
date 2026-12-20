package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.datatransport.Priority;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MessagingAnalytics.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    public static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            p183l7.f.e();
            p183l7.f fVarE = p183l7.f.e();
            fVarE.a();
            Context context = fVarE.f33069a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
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

    /* JADX WARN: Code duplicated, block: B:121:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0178  */
    /* JADX WARN: Code duplicated, block: B:95:0x0191  */
    /* JADX WARN: Code duplicated, block: B:97:0x019a  */
    /* JADX WARN: Code duplicated, block: B:98:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Intent intent) {
        int iIntValue;
        Object[] objArr;
        long j10;
        p183l7.f fVarE;
        p183l7.k kVar;
        String str;
        String str2;
        String[] strArrSplit;
        String str3;
        if (d(intent)) {
            c(intent.getExtras(), "_nr");
        }
        int i10 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : a()) {
            MessagingClientEvent.Event event = MessagingClientEvent.Event.MESSAGE_DELIVERED;
            U4.j jVar = FirebaseMessaging.f22233o.get();
            if (jVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            MessagingClientEvent messagingClientEventA = null;
            str = null;
            String str4 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                int i11 = MessagingClientEvent.f22364p;
                MessagingClientEvent.a aVar = new MessagingClientEvent.a();
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else if (obj instanceof String) {
                    try {
                        iIntValue = Integer.parseInt((String) obj);
                    } catch (NumberFormatException unused) {
                        Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                aVar.f22388i = iIntValue;
                aVar.f22390k = event;
                String string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    try {
                        string = (String) W5.m.a(com.google.firebase.installations.a.f(p183l7.f.e()).getId());
                    } catch (InterruptedException | ExecutionException e10) {
                        throw new RuntimeException(e10);
                    }
                }
                aVar.f22382c = string;
                p183l7.f fVarE2 = p183l7.f.e();
                fVarE2.a();
                aVar.f22385f = fVarE2.f33069a.getPackageName();
                aVar.f22384e = MessagingClientEvent.SDKPlatform.ANDROID;
                aVar.f22383d = t.k(extras) ? MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION : MessagingClientEvent.MessageType.DATA_MESSAGE;
                String string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i10 = 5;
                } else if (objArr == 1) {
                    i10 = 10;
                }
                aVar.f22387h = i10;
                String string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    aVar.f22381b = string3;
                }
                String string4 = extras.getString("from");
                if (string4 != null && string4.startsWith("/topics/")) {
                    str4 = string4;
                }
                if (str4 != null) {
                    aVar.f22389j = str4;
                }
                String string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    aVar.f22386g = string5;
                }
                String string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    aVar.f22391l = string6;
                }
                String string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    aVar.f22392m = string7;
                }
                if (extras.containsKey("google.c.sender.id")) {
                    try {
                        j10 = Long.parseLong(extras.getString("google.c.sender.id"));
                    } catch (NumberFormatException e11) {
                        Log.w("FirebaseMessaging", "error parsing project number", e11);
                        fVarE = p183l7.f.e();
                        fVarE.a();
                        kVar = fVarE.f33071c;
                        str = kVar.f33088e;
                        if (str != null) {
                            try {
                                j10 = Long.parseLong(str);
                            } catch (NumberFormatException e12) {
                                Log.w("FirebaseMessaging", "error parsing sender ID", e12);
                                fVarE.a();
                                str2 = kVar.f33085b;
                                if (str2.startsWith("1:")) {
                                    strArrSplit = str2.split(":");
                                    if (strArrSplit.length < 2) {
                                        j10 = 0;
                                    } else {
                                        str3 = strArrSplit[1];
                                        if (str3.isEmpty()) {
                                            j10 = 0;
                                        } else {
                                            try {
                                                j10 = Long.parseLong(str3);
                                            } catch (NumberFormatException e13) {
                                                Log.w("FirebaseMessaging", "error parsing app ID", e13);
                                                j10 = 0;
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        j10 = Long.parseLong(str2);
                                    } catch (NumberFormatException e14) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e14);
                                        j10 = 0;
                                    }
                                }
                            }
                        } else {
                            fVarE.a();
                            str2 = kVar.f33085b;
                            if (str2.startsWith("1:")) {
                                j10 = Long.parseLong(str2);
                            } else {
                                strArrSplit = str2.split(":");
                                if (strArrSplit.length < 2) {
                                    j10 = 0;
                                } else {
                                    str3 = strArrSplit[1];
                                    if (str3.isEmpty()) {
                                        j10 = 0;
                                    } else {
                                        j10 = Long.parseLong(str3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    fVarE = p183l7.f.e();
                    fVarE.a();
                    kVar = fVarE.f33071c;
                    str = kVar.f33088e;
                    if (str != null) {
                        j10 = Long.parseLong(str);
                    } else {
                        fVarE.a();
                        str2 = kVar.f33085b;
                        if (str2.startsWith("1:")) {
                            j10 = Long.parseLong(str2);
                        } else {
                            strArrSplit = str2.split(":");
                            if (strArrSplit.length < 2) {
                                j10 = 0;
                            } else {
                                str3 = strArrSplit[1];
                                if (str3.isEmpty()) {
                                    j10 = 0;
                                } else {
                                    j10 = Long.parseLong(str3);
                                }
                            }
                        }
                    }
                }
                if (j10 > 0) {
                    aVar.f22380a = j10;
                }
                messagingClientEventA = aVar.a();
            }
            if (messagingClientEventA == null) {
                return;
            }
            try {
                U4.b bVar = new U4.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                X4.p pVarA = jVar.a("FCM_CLIENT_EVENT_LOGGING", U4.c.a("proto"), new C1443e(11));
                int i12 = U7.a.f8331b;
                U7.a.C0111a c0111a = new U7.a.C0111a();
                c0111a.f8333a = messagingClientEventA;
                pVarA.b(new U4.a(null, new U7.a(c0111a.f8333a), Priority.DEFAULT, bVar, null));
            } catch (RuntimeException e15) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e15);
            }
        }
    }

    public static void c(Bundle bundle, String str) {
        try {
            p183l7.f.e();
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
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e11) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            String str2 = t.k(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            p213n7.a aVar = (p213n7.a) p183l7.f.e().c(p213n7.a.class);
            if (aVar != null) {
                aVar.a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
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
