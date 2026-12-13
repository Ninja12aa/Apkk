package o4;

import D4.B;
import E0.x;
import J2.N;
import R2.C0249c;
import V0.r;
import Y2.o;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.datastore.preferences.protobuf.AbstractC0373i;
import c.C0452b;
import c.InterfaceC0451a;
import c.InterfaceC0454d;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import q.C1124m;
import q2.C1156a;
import q2.C1164i;
import r2.AbstractC1198l;
import u.BinderC1274b;
import u7.C1313c;
import u7.C1315e;
import x7.C1499h;

/* renamed from: o4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1032b {

    /* renamed from: a, reason: collision with root package name */
    public static C1036f f14623a;

    /* renamed from: b, reason: collision with root package name */
    public static a5.j f14624b;

    /* renamed from: c, reason: collision with root package name */
    public static a5.j f14625c;

    /* renamed from: d, reason: collision with root package name */
    public static a5.j f14626d;

    /* renamed from: e, reason: collision with root package name */
    public static a5.k f14627e;

    /* renamed from: f, reason: collision with root package name */
    public static Executor f14628f;

    public static C1499h D(I7.a initializer) {
        kotlin.jvm.internal.k.f(initializer, "initializer");
        return new C1499h(initializer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void E(Intent intent) {
        int parseInt;
        int i9;
        String string;
        String string2;
        Object[] objArr;
        String string3;
        String string4;
        long parseLong;
        String str;
        String str2;
        if (V(intent)) {
            F("_nr", intent.getExtras());
        }
        int i10 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : o()) {
            V2.e eVar = (V2.e) FirebaseMessaging.m.get();
            if (eVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            K5.d dVar = null;
            r4 = null;
            String str3 = null;
            if (intent != null) {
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
                    i9 = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            Q4.i f9 = Q4.i.f();
                            try {
                                Object obj2 = C5.e.m;
                                string = (String) Tasks.await(((C5.e) f9.d(C5.f.class)).c());
                            } catch (InterruptedException e9) {
                                e = e9;
                                throw new RuntimeException(e);
                            }
                        } catch (InterruptedException | ExecutionException e10) {
                            e = e10;
                        }
                    }
                    String str4 = string;
                    Q4.i f10 = Q4.i.f();
                    f10.b();
                    String packageName = f10.f5448a.getPackageName();
                    K5.b bVar = !x.B(extras) ? K5.b.DISPLAY_NOTIFICATION : K5.b.DATA_MESSAGE;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 == null) {
                        if (!"1".equals(extras.getString("google.priority_reduced"))) {
                            string2 = extras.getString("google.priority");
                        }
                        objArr = 2;
                        if (objArr == 2) {
                            i10 = 5;
                        } else if (objArr == 1) {
                            i10 = 10;
                        }
                        int i11 = i10;
                        string3 = extras.getString("google.message_id");
                        if (string3 == null) {
                            string3 = extras.getString("message_id");
                        }
                        String str5 = string3 != null ? string3 : StringUtils.EMPTY;
                        string4 = extras.getString("from");
                        if (string4 != null && string4.startsWith("/topics/")) {
                            str3 = string4;
                        }
                        String str6 = str3 != null ? str3 : StringUtils.EMPTY;
                        String string5 = extras.getString("collapse_key");
                        String str7 = string5 != null ? string5 : StringUtils.EMPTY;
                        String string6 = extras.getString("google.c.a.m_l");
                        String str8 = string6 != null ? string6 : StringUtils.EMPTY;
                        String string7 = extras.getString("google.c.a.c_l");
                        String str9 = string7 != null ? string7 : StringUtils.EMPTY;
                        if (extras.containsKey("google.c.sender.id")) {
                            try {
                                parseLong = Long.parseLong(extras.getString("google.c.sender.id"));
                            } catch (NumberFormatException e11) {
                                Log.w("FirebaseMessaging", "error parsing project number", e11);
                            }
                            dVar = new K5.d(parseLong > 0 ? parseLong : 0L, str5, str4, bVar, packageName, str7, i11, i9, str6, str8, str9);
                        }
                        Q4.i f11 = Q4.i.f();
                        f11.b();
                        Q4.l lVar = f11.f5450c;
                        str = lVar.f5462e;
                        if (str != null) {
                            try {
                                parseLong = Long.parseLong(str);
                            } catch (NumberFormatException e12) {
                                Log.w("FirebaseMessaging", "error parsing sender ID", e12);
                            }
                            dVar = new K5.d(parseLong > 0 ? parseLong : 0L, str5, str4, bVar, packageName, str7, i11, i9, str6, str8, str9);
                        }
                        f11.b();
                        str2 = lVar.f5459b;
                        if (str2.startsWith("1:")) {
                            String[] split = str2.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                            if (split.length >= 2) {
                                String str10 = split[1];
                                if (!str10.isEmpty()) {
                                    try {
                                        parseLong = Long.parseLong(str10);
                                    } catch (NumberFormatException e13) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e13);
                                    }
                                }
                            }
                            parseLong = 0;
                        } else {
                            try {
                                parseLong = Long.parseLong(str2);
                            } catch (NumberFormatException e14) {
                                Log.w("FirebaseMessaging", "error parsing app ID", e14);
                            }
                        }
                        dVar = new K5.d(parseLong > 0 ? parseLong : 0L, str5, str4, bVar, packageName, str7, i11, i9, str6, str8, str9);
                    }
                    if ("high".equals(string2)) {
                        if (!"normal".equals(string2)) {
                            objArr = 0;
                        }
                        objArr = 2;
                    } else {
                        objArr = 1;
                    }
                    if (objArr == 2) {
                    }
                    int i112 = i10;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                    }
                    if (string3 != null) {
                    }
                    string4 = extras.getString("from");
                    if (string4 != null) {
                        str3 = string4;
                    }
                    if (str3 != null) {
                    }
                    String string52 = extras.getString("collapse_key");
                    if (string52 != null) {
                    }
                    String string62 = extras.getString("google.c.a.m_l");
                    if (string62 != null) {
                    }
                    String string72 = extras.getString("google.c.a.c_l");
                    if (string72 != null) {
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                    }
                    Q4.i f112 = Q4.i.f();
                    f112.b();
                    Q4.l lVar2 = f112.f5450c;
                    str = lVar2.f5462e;
                    if (str != null) {
                    }
                    f112.b();
                    str2 = lVar2.f5459b;
                    if (str2.startsWith("1:")) {
                    }
                    dVar = new K5.d(parseLong > 0 ? parseLong : 0L, str5, str4, bVar, packageName, str7, i112, i9, str6, str8, str9);
                }
                i9 = parseInt;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                }
                String str42 = string;
                Q4.i f102 = Q4.i.f();
                f102.b();
                String packageName2 = f102.f5448a.getPackageName();
                K5.b bVar2 = !x.B(extras) ? K5.b.DISPLAY_NOTIFICATION : K5.b.DATA_MESSAGE;
                string2 = extras.getString("google.delivered_priority");
                if (string2 == null) {
                }
                if ("high".equals(string2)) {
                }
                if (objArr == 2) {
                }
                int i1122 = i10;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                }
                if (string3 != null) {
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                }
                if (str3 != null) {
                }
                String string522 = extras.getString("collapse_key");
                if (string522 != null) {
                }
                String string622 = extras.getString("google.c.a.m_l");
                if (string622 != null) {
                }
                String string722 = extras.getString("google.c.a.c_l");
                if (string722 != null) {
                }
                if (extras.containsKey("google.c.sender.id")) {
                }
                Q4.i f1122 = Q4.i.f();
                f1122.b();
                Q4.l lVar22 = f1122.f5450c;
                str = lVar22.f5462e;
                if (str != null) {
                }
                f1122.b();
                str2 = lVar22.f5459b;
                if (str2.startsWith("1:")) {
                }
                dVar = new K5.d(parseLong > 0 ? parseLong : 0L, str5, str42, bVar2, packageName2, str7, i1122, i9, str6, str8, str9);
            }
            if (dVar == null) {
                return;
            }
            try {
                V2.b bVar3 = new V2.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                V2.c cVar = new V2.c("proto");
                B b9 = new B(17);
                o oVar = (o) eVar;
                Set set = oVar.f7879a;
                if (!set.contains(cVar)) {
                    throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
                }
                new s3.k(oVar.f7880b, cVar, b9, oVar.f7881c).T(new V2.a(new K5.e(dVar), bVar3));
            } catch (RuntimeException e15) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e15);
            }
        }
    }

    public static void F(String str, Bundle bundle) {
        try {
            Q4.i.f();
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
                } catch (NumberFormatException e9) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e9);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e10);
                }
            }
            String str2 = x.B(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            if (Q4.i.f().d(R4.a.class) != null) {
                throw new ClassCastException();
            }
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static void G(Uri uri) {
        K();
        C0249c.f5732d.lock();
        C1035e c1035e = C0249c.f5731c;
        if (c1035e != null) {
            Bundle bundle = new Bundle();
            try {
                ((C0452b) ((InterfaceC0454d) c1035e.f14637a)).d((BinderC1274b) c1035e.f14638b, uri, bundle);
            } catch (RemoteException unused) {
            }
        }
        C0249c.f5732d.unlock();
    }

    public static String H(String str) {
        if (TextUtils.isEmpty(str)) {
            return StringUtils.EMPTY;
        }
        if (!str.startsWith("/") && !str.endsWith("/") && !str.contains("//")) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split("/", -1)) {
            if (!TextUtils.isEmpty(str2)) {
                if (sb.length() > 0) {
                    sb.append("/");
                    sb.append(str2);
                } else {
                    sb.append(str2);
                }
            }
        }
        return sb.toString();
    }

    public static void K() {
        l5.g gVar;
        C1035e c1035e;
        C0249c.f5732d.lock();
        if (C0249c.f5731c == null && (gVar = C0249c.f5730b) != null) {
            BinderC1274b binderC1274b = new BinderC1274b();
            binderC1274b.attachInterface(binderC1274b, InterfaceC0451a.f9479g);
            new Handler(Looper.getMainLooper());
            InterfaceC0454d interfaceC0454d = (InterfaceC0454d) gVar.f14178b;
            if (((C0452b) interfaceC0454d).e(binderC1274b)) {
                c1035e = new C1035e(interfaceC0454d, binderC1274b, (ComponentName) gVar.f14179c);
                C0249c.f5731c = c1035e;
            }
            c1035e = null;
            C0249c.f5731c = c1035e;
        }
        C0249c.f5732d.unlock();
    }

    public static boolean L(int i9, Parcel parcel) {
        a0(parcel, i9, 4);
        return parcel.readInt() != 0;
    }

    public static Double M(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        if (R8 == 0) {
            return null;
        }
        b0(parcel, R8, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static int N(int i9, Parcel parcel) {
        a0(parcel, i9, 4);
        return parcel.readInt();
    }

    public static Integer O(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        if (R8 == 0) {
            return null;
        }
        b0(parcel, R8, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long P(int i9, Parcel parcel) {
        a0(parcel, i9, 8);
        return parcel.readLong();
    }

    public static Long Q(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        if (R8 == 0) {
            return null;
        }
        b0(parcel, R8, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int R(int i9, Parcel parcel) {
        return (i9 & (-65536)) != -65536 ? (char) (i9 >> 16) : parcel.readInt();
    }

    public static void T(Z6.f binaryMessenger, final C1313c c1313c) {
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        C1499h c1499h = C1315e.f16665b;
        Object obj = null;
        J5.B b9 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", c1499h.getValue(), obj, 16);
        if (c1313c != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.d
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    switch (i9) {
                        case 0:
                            C1313c c1313c2 = c1313c;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            Long l = (Long) obj3;
                            long longValue = l.longValue();
                            try {
                                c1313c2.f();
                                Object e9 = c1313c2.e(longValue);
                                if (e9 instanceof Z) {
                                    ((Z) e9).destroy();
                                }
                                c1313c2.f16655d.remove(l);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        default:
                            C1313c c1313c3 = c1313c;
                            try {
                                c1313c3.f16653b.clear();
                                c1313c3.f16654c.clear();
                                c1313c3.f16655d.clear();
                                c1313c3.f16657f.clear();
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", c1499h.getValue(), obj, 16);
        if (c1313c == null) {
            b10.F(null);
        } else {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.d
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    switch (i10) {
                        case 0:
                            C1313c c1313c2 = c1313c;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            Long l = (Long) obj3;
                            long longValue = l.longValue();
                            try {
                                c1313c2.f();
                                Object e9 = c1313c2.e(longValue);
                                if (e9 instanceof Z) {
                                    ((Z) e9).destroy();
                                }
                                c1313c2.f16655d.remove(l);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        default:
                            C1313c c1313c3 = c1313c;
                            try {
                                c1313c3.f16653b.clear();
                                c1313c3.f16654c.clear();
                                c1313c3.f16655d.clear();
                                c1313c3.f16657f.clear();
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                    }
                }
            });
        }
    }

    public static boolean V(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static void W(int i9, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + R(i9, parcel));
    }

    public static int Y(Parcel parcel) {
        int readInt = parcel.readInt();
        int R8 = R(readInt, parcel);
        char c3 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c3 != 20293) {
            throw new B6.b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i9 = R8 + dataPosition;
        if (i9 >= dataPosition && i9 <= parcel.dataSize()) {
            return i9;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i9).length());
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i9);
        throw new B6.b(sb.toString(), parcel);
    }

    public static ArrayList Z(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof m7.m) {
            m7.m mVar = (m7.m) th;
            arrayList.add(mVar.f14309a);
            arrayList.add(mVar.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static void a0(Parcel parcel, int i9, int i10) {
        int R8 = R(i9, parcel);
        if (R8 == i10) {
            return;
        }
        String hexString = Integer.toHexString(R8);
        int length = String.valueOf(i10).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(R8).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i10);
        sb.append(" got ");
        sb.append(R8);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new B6.b(sb.toString(), parcel);
    }

    public static void b0(Parcel parcel, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        String hexString = Integer.toHexString(i9);
        int length = String.valueOf(i10).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i9).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i10);
        sb.append(" got ");
        sb.append(i9);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new B6.b(sb.toString(), parcel);
    }

    public static BigDecimal d(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + R8);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static Bundle e(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + R8);
        return readBundle;
    }

    public static byte[] f(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + R8);
        return createByteArray;
    }

    public static W0.h g(r rVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = rVar.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (rVar.b(i10, elapsedRealtime)) {
                i9++;
            }
        }
        return new W0.h(1, 0, length, i9);
    }

    public static int[] h(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + R8);
        return createIntArray;
    }

    public static String i(Object value, String str) {
        kotlin.jvm.internal.k.f(value, "value");
        return str + " value: " + value;
    }

    public static Parcelable j(Parcel parcel, int i9, Parcelable.Creator creator) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + R8);
        return parcelable;
    }

    public static String k(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + R8);
        return readString;
    }

    public static ArrayList l(int i9, Parcel parcel) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + R8);
        return createStringArrayList;
    }

    public static Object[] m(Parcel parcel, int i9, Parcelable.Creator creator) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + R8);
        return createTypedArray;
    }

    public static ArrayList n(Parcel parcel, int i9, Parcelable.Creator creator) {
        int R8 = R(i9, parcel);
        int dataPosition = parcel.dataPosition();
        if (R8 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + R8);
        return createTypedArrayList;
    }

    public static boolean o() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            Q4.i.f();
            Q4.i f9 = Q4.i.f();
            f9.b();
            Context context = f9.f5448a;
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

    public static void p(int i9, Parcel parcel) {
        if (parcel.dataPosition() == i9) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i9);
        throw new B6.b(sb.toString(), parcel);
    }

    public static final C7.b q(Enum[] entries) {
        kotlin.jvm.internal.k.f(entries, "entries");
        return new C7.b(entries);
    }

    public static String r(AbstractC0373i abstractC0373i) {
        StringBuilder sb = new StringBuilder(abstractC0373i.size());
        for (int i9 = 0; i9 < abstractC0373i.size(); i9++) {
            byte i10 = abstractC0373i.i(i9);
            if (i10 == 34) {
                sb.append("\\\"");
            } else if (i10 == 39) {
                sb.append("\\'");
            } else if (i10 != 92) {
                switch (i10) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (i10 < 32 || i10 > 126) {
                            sb.append('\\');
                            sb.append((char) (((i10 >>> 6) & 3) + 48));
                            sb.append((char) (((i10 >>> 3) & 7) + 48));
                            sb.append((char) ((i10 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) i10);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void s() {
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        if (o8 == null) {
            return;
        }
        if (E2.e.r()) {
            N.q(new C1124m(), o8.f15483e);
        } else {
            C1164i.f15544f.q().a(null, true);
        }
    }

    public abstract boolean A(float f9);

    public abstract boolean B(View view);

    public abstract boolean C(float f9, float f10);

    public abstract void I(Throwable th);

    public abstract void J(J5.B b9);

    public abstract AbstractC1032b S(String str, I7.l lVar);

    public abstract boolean U(View view, float f9);

    public abstract void X(ViewGroup.MarginLayoutParams marginLayoutParams, int i9, int i10);

    public abstract int a(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float b(int i9);

    public abstract Object c();

    public abstract int t();

    public abstract int u();

    public abstract int v();

    public abstract int w();

    public abstract int x(View view);

    public abstract int y(CoordinatorLayout coordinatorLayout);

    public abstract int z();
}
