package S5;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.internal.measurement.Q6;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import p227o5.C3129f;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z6 extends W3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f7849g = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f7850h = Arrays.asList("currency", CommonCode.MapKey.TRANSACTION_ID, "value");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f7851i = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f7852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f7853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f7855f;

    public z6(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7855f = null;
        this.f7853d = new AtomicLong(0L);
    }

    public static void A(x6 x6Var, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        H(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        x6Var.b(str, "_err", bundle);
    }

    public static MessageDigest B() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long C(byte[] bArr) {
        C3247p.h(bArr);
        int length = bArr.length;
        int i10 = 0;
        C3247p.k(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (((long) bArr[i11]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    public static boolean D(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean E(String str) {
        return G((String) C1198v2.f7673F0.a(null), str);
    }

    public static boolean G(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public static final boolean H(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static boolean L(String str, String[] strArr) {
        C3247p.h(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final String M(int i10) {
        if (i10 == 3) {
            return "invalid_param_name";
        }
        if (i10 == 4) {
            return "invalid_param_value";
        }
        if (i10 == 5) {
            return "too_many_params";
        }
        if (i10 == 14) {
            return "invalid_param_name";
        }
        if (i10 == 17) {
            return "too_many_params";
        }
        if (i10 == 25) {
            return "invalid_param_value";
        }
        if (i10 == 28) {
            return "too_many_params";
        }
        switch (i10) {
            case 20:
            case 21:
                return "invalid_param_name";
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                return "invalid_param_value";
            default:
                return "";
        }
    }

    public static boolean N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(BundleUtil.UNDERLINE_TAG);
    }

    public static byte[] S(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList d0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1102i c1102i = (C1102i) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, c1102i.f7366a);
            bundle.putString("origin", c1102i.f7367b);
            bundle.putLong("creation_timestamp", c1102i.f7369d);
            bundle.putString(Constants.NAME, c1102i.f7368c.f7652b);
            Object objZza = c1102i.f7368c.zza();
            C3247p.h(objZza);
            Y3.a(bundle, objZza);
            bundle.putBoolean("active", c1102i.f7370e);
            String str = c1102i.f7371f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C c10 = c1102i.f7372g;
            if (c10 != null) {
                bundle.putString("timed_out_event_name", c10.f6771a);
                C1223z c1223z = c10.f6772b;
                if (c1223z != null) {
                    bundle.putBundle("timed_out_event_params", c1223z.y());
                }
            }
            bundle.putLong("trigger_timeout", c1102i.f7373h);
            C c11 = c1102i.f7374i;
            if (c11 != null) {
                bundle.putString("triggered_event_name", c11.f6771a);
                C1223z c1223z2 = c11.f6772b;
                if (c1223z2 != null) {
                    bundle.putBundle("triggered_event_params", c1223z2.y());
                }
            }
            bundle.putLong("triggered_timestamp", c1102i.f7368c.f7653c);
            bundle.putLong("time_to_live", c1102i.f7375j);
            C c12 = c1102i.f7376k;
            if (c12 != null) {
                bundle.putString("expired_event_name", c12.f6771a);
                C1223z c1223z3 = c12.f6772b;
                if (c1223z3 != null) {
                    bundle.putBundle("expired_event_params", c1223z3.y());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean h0(Context context) {
        ActivityInfo receiverInfo;
        C3247p.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void i0(C1574b7 c1574b7, Bundle bundle, boolean z10) {
        if (bundle != null && c1574b7 != null) {
            if (!bundle.containsKey("_sc") || z10) {
                String str = c1574b7.f17901a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c1574b7.f17902b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c1574b7.f17903c);
                return;
            }
            z10 = false;
        }
        if (bundle != null && c1574b7 == null && z10) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static boolean l0(String str) {
        C3247p.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean m(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean o0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String q(int i10, String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    public final boolean F(String str) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        if (p402z5.d.a(c1178s3.f7575a).f38254a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.b(str, "Permission not granted");
        return false;
    }

    public final Object I(int i10, Object obj, boolean z10, boolean z11) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return q(i10, obj.toString(), z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleP = P((Bundle) parcelable);
                if (!bundleP.isEmpty()) {
                    arrayList.add(bundleP);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void J(Bundle bundle, int i10, String str, Object obj) {
        if (H(i10, bundle)) {
            this.f7124a.getClass();
            bundle.putString("_ev", q(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int K(String str) {
        boolean zEquals = "_ldl".equals(str);
        C1178s3 c1178s3 = this.f7124a;
        if (zEquals) {
            c1178s3.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            c1178s3.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            c1178s3.getClass();
            return 100;
        }
        c1178s3.getClass();
        return 36;
    }

    public final boolean O(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f7124a.f7578d.k("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle P(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objS = s(bundle.get(str), str);
                if (objS == null) {
                    C1178s3 c1178s3 = this.f7124a;
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f7000k.b(c1178s3.f7584j.b(str), "Param value can't be null");
                } else {
                    z(bundle2, objS, str);
                }
            }
        }
        return bundle2;
    }

    public final C Q(String str, String str2, Bundle bundle, String str3, long j10, long j11, boolean z10, Q6 q10) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (t0(str2) != 0) {
            C1178s3 c1178s3 = this.f7124a;
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(c1178s3.f7584j.c(str2), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleT = t(str, str2, bundle2, Collections.singletonList("_o"), true, q10);
        if (z10) {
            bundleT = P(bundleT);
        }
        C3247p.h(bundleT);
        return new C(str2, new C1223z(bundleT), str3, j10, j11);
    }

    public final boolean R(Context context, String str) {
        Signature[] signatureArr;
        C1178s3 c1178s3 = this.f7124a;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = p402z5.d.a(context).b(64, str);
            if (packageInfoB == null || (signatureArr = packageInfoB.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e10, "Package name not found");
            return true;
        } catch (CertificateException e11) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e11, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean T(int i10) {
        Boolean bool = this.f7124a.q().f6901e;
        if (U() < i10 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int U() {
        if (this.f7855f == null) {
            C3129f c3129f = C3129f.f33903b;
            Context context = this.f7124a.f7575a;
            c3129f.getClass();
            this.f7855f = Integer.valueOf(C3129f.a(context) / 1000);
        }
        return this.f7855f.intValue();
    }

    public final void V(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(Long.valueOf(j11), "Params already contained engagement");
        } else {
            j11 = 0;
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final void W(String str, InterfaceC1809p5 interfaceC1809p5) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning string value to wrapper");
        }
    }

    public final void X(InterfaceC1809p5 interfaceC1809p5, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning long value to wrapper");
        }
    }

    public final void Y(InterfaceC1809p5 interfaceC1809p5, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning int value to wrapper");
        }
    }

    public final void Z(InterfaceC1809p5 interfaceC1809p5, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning byte array to wrapper");
        }
    }

    public final void a0(InterfaceC1809p5 interfaceC1809p5, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning boolean value to wrapper");
        }
    }

    public final void b0(InterfaceC1809p5 interfaceC1809p5, Bundle bundle) {
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning bundle value to wrapper");
        }
    }

    public final void c0(InterfaceC1809p5 interfaceC1809p5, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error returning bundle list to wrapper");
        }
    }

    public final URL e0(long j10, String str, String str2, String str3) {
        C1178s3 c1178s3 = this.f7124a;
        try {
            C3247p.e(str2);
            C3247p.e(str);
            String strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v192000." + U()) + "&rdid=" + str2 + "&bundleid=" + str + "&retry=" + j10;
            if (str.equals(c1178s3.f7578d.k("debug.deferred.deeplink"))) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat(ContainerUtils.FIELD_DELIMITER);
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e10) {
            e = e10;
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
            return null;
        } catch (MalformedURLException e11) {
            e = e11;
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
            return null;
        }
    }

    public final boolean f0(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = this.f7124a.f7575a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final void g0(String str, double d10) {
        C1178s3 c1178s3 = this.f7124a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = c1178s3.f7575a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Double.doubleToRawLongBits(d10));
            if (editorEdit.commit()) {
                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                int i10 = android.os.Build.VERSION.SDK_INT;
                Context context = c1178s3.f7575a;
                if (i10 < 34) {
                    context.sendBroadcast(intent);
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                }
            }
        } catch (RuntimeException e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e10, "Failed to persist Deferred Deep Link. exception");
        }
    }

    @Override // S5.W3
    public final boolean h() {
        return true;
    }

    public final long j0() {
        long andIncrement;
        long j10;
        AtomicLong atomicLong = this.f7853d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f7853d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            this.f7124a.f7585k.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i10 = this.f7854e + 1;
            this.f7854e = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    public final int k(String str) {
        if (!p0("event param", str)) {
            return 3;
        }
        if (!r0("event param", null, null, str)) {
            return 14;
        }
        this.f7124a.getClass();
        return !s0(40, "event param", str) ? 3 : 0;
    }

    public final SecureRandom k0() {
        g();
        if (this.f7852c == null) {
            this.f7852c = new SecureRandom();
        }
        return this.f7852c;
    }

    public final int l(String str) {
        if (!q0("event param", str)) {
            return 3;
        }
        if (!r0("event param", null, null, str)) {
            return 14;
        }
        this.f7124a.getClass();
        return !s0(40, "event param", str) ? 3 : 0;
    }

    public final void m0(Bundle bundle, Uri uri, boolean z10) {
        String string;
        if (uri == null) {
            return;
        }
        try {
            if (!uri.isHierarchical() || uri.getScheme() == null || uri.getAuthority() == null) {
                string = "";
            } else {
                String scheme = uri.getScheme();
                String authority = uri.getAuthority();
                String path = uri.getPath();
                StringBuilder sb2 = new StringBuilder(String.valueOf(scheme).length() + 3 + String.valueOf(authority).length() + String.valueOf(path).length());
                sb2.append(scheme);
                sb2.append("://");
                sb2.append(authority);
                sb2.append(path);
                string = sb2.toString();
            }
        } catch (UnsupportedOperationException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Install referrer url isn't a hierarchical URI");
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("_dlurl", string.substring(0, Math.min(500, string.length())));
        }
        String query = uri.getQuery();
        String str = query != null ? query : "";
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("_dlqp", str.substring(0, Math.min(500, str.length())));
        }
        if (z10) {
            return;
        }
        bundle.putLong("_dlee", 1L);
    }

    public final boolean n(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i10) {
                N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f7000k.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    public final Bundle n0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        C1178s3 c1178s3 = this.f7124a;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("gbraid");
                    queryParameter6 = uri.getQueryParameter("utm_id");
                    queryParameter7 = uri.getQueryParameter("dclid");
                    queryParameter8 = uri.getQueryParameter("srsltid");
                    queryParameter9 = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("gbraid", queryParameter5);
                }
                String queryParameter10 = uri.getQueryParameter("gad_source");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("gad_source", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("term", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("content", queryParameter12);
                }
                String queryParameter13 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter13)) {
                    bundle.putString("aclid", queryParameter13);
                }
                String queryParameter14 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter14)) {
                    bundle.putString("cp1", queryParameter14);
                }
                String queryParameter15 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter15)) {
                    bundle.putString("anid", queryParameter15);
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("campaign_id", queryParameter6);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("dclid", queryParameter7);
                }
                String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter16)) {
                    bundle.putString("source_platform", queryParameter16);
                }
                String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter17)) {
                    bundle.putString("creative_format", queryParameter17);
                }
                String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter18)) {
                    bundle.putString("marketing_tactic", queryParameter18);
                }
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("srsltid", queryParameter8);
                }
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("sfmc_id", queryParameter9);
                }
                for (String str : uri.getQueryParameterNames()) {
                    if (str.startsWith("gad_")) {
                        String queryParameter19 = uri.getQueryParameter(str);
                        if (!TextUtils.isEmpty(queryParameter19)) {
                            bundle.putString(str, queryParameter19);
                        }
                    }
                }
                String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                c1178s3.f7578d.getClass();
                int iMax = Math.max(500, 256);
                if (string.length() > iMax) {
                    string = q(iMax - 3, string, true);
                }
                if (!TextUtils.isEmpty(string)) {
                    bundle.putString("deep_link_url", string);
                }
                return bundle;
            } catch (UnsupportedOperationException e10) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.b(e10, "Install referrer url isn't a hierarchical URI");
            }
        }
        return null;
    }

    public final void o(String str, String str2, String str3, Bundle bundle, List list, boolean z10, Q6 q10) {
        int iK;
        int iR;
        String str4;
        C1178s3 c1178s3;
        int i10;
        if (bundle == null) {
            return;
        }
        C1178s3 c1178s4 = this.f7124a;
        String str5 = null;
        boolean zQ = c1178s4.f7578d.q(null, C1198v2.f7699S0);
        z6 z6Var = c1178s4.f7578d.f7124a.f7583i;
        C1178s3.k(z6Var);
        int i11 = 231100000;
        boolean z11 = true;
        int i12 = true != z6Var.T(231100000) ? 0 : 35;
        int i13 = 0;
        boolean z12 = false;
        for (String str6 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str6)) {
                iK = !z10 ? k(str6) : 0;
                if (iK == 0) {
                    iK = l(str6);
                }
            } else {
                iK = 0;
            }
            if (iK != 0) {
                J(bundle, iK, str6, iK == 3 ? str6 : str5);
                bundle.remove(str6);
                if (zQ) {
                    q10.a(str, M(iK));
                }
                i10 = i12;
                z11 = z11;
                i11 = i11;
                str5 = str5;
                c1178s3 = c1178s4;
            } else {
                boolean zM = m(bundle.get(str6));
                N2 n10 = c1178s4.f7580f;
                if (zM) {
                    C1178s3.m(n10);
                    n10.f7000k.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str6);
                    iR = 22;
                } else {
                    iR = r(str, str2, str6, bundle.get(str6), bundle, list, z10, false, q10);
                }
                if (iR != 0) {
                    str4 = str6;
                    if (!"_ev".equals(str4)) {
                        J(bundle, iR, str4, bundle.get(str4));
                        bundle.remove(str4);
                        if (zQ) {
                            q10.a(str, M(iR));
                        }
                    }
                    i10 = i12;
                    c1178s3 = c1178s4;
                } else {
                    str4 = str6;
                }
                if (!l0(str4) || L(str4, C1043a4.f7212d)) {
                    i10 = i12;
                    c1178s3 = c1178s4;
                } else {
                    int i14 = i13 + 1;
                    boolean zT = T(i11);
                    c1178s3 = c1178s4;
                    F2 f10 = c1178s3.f7584j;
                    if (zT) {
                        i10 = i12;
                        if (i14 > i10) {
                            if (!z12) {
                                C1178s3.m(n10);
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 55);
                                sb2.append("Item can't contain more than ");
                                sb2.append(i10);
                                sb2.append(" item-scoped custom params");
                                n10.f6997h.c(f10.a(str2), f10.e(bundle), sb2.toString());
                            }
                            H(28, bundle);
                            bundle.remove(str4);
                            if (zQ) {
                                q10.a(str, M(28));
                            }
                            i13 = i14;
                            i12 = i10;
                            c1178s4 = c1178s3;
                            i11 = i11;
                            z11 = z11;
                            z12 = z11;
                        }
                        str5 = str5;
                    } else {
                        C1178s3.m(n10);
                        n10.f6997h.c(f10.a(str2), f10.e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        H(23, bundle);
                        bundle.remove(str4);
                        if (zQ) {
                            q10.a(str, M(23));
                        }
                        i10 = i12;
                    }
                    i13 = i14;
                }
            }
            i12 = i10;
            c1178s4 = c1178s3;
            i11 = i11;
            z11 = z11;
            str5 = str5;
        }
    }

    public final boolean p(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C1178s3 c1178s3 = this.f7124a;
        if (zIsEmpty) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6997h.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        C3247p.h(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        N2 n11 = c1178s3.f7580f;
        C1178s3.m(n11);
        n11.f6997h.b(N2.p(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final boolean p0(String str, String str2) {
        C1178s3 c1178s3 = this.f7124a;
        if (str2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6997h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6997h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6997h.c(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                N2 n13 = c1178s3.f7580f;
                C1178s3.m(n13);
                n13.f6997h.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean q0(String str, String str2) {
        C1178s3 c1178s3 = this.f7124a;
        if (str2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6997h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6997h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                N2 n12 = c1178s3.f7580f;
                C1178s3.m(n12);
                n12.f6997h.c(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                N2 n13 = c1178s3.f7580f;
                C1178s3.m(n13);
                n13.f6997h.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    public final int r(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z10, boolean z11, Q6 q10) {
        int i10;
        int size;
        g();
        boolean zM = m(obj);
        C1178s3 c1178s3 = this.f7124a;
        if (!zM) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!L(str3, C1043a4.f7211c)) {
                return 20;
            }
            H5 h5Q = c1178s3.q();
            h5Q.g();
            h5Q.h();
            if (h5Q.n()) {
                z6 z6Var = h5Q.f7124a.f7583i;
                C1178s3.k(z6Var);
                if (z6Var.U() < 200900) {
                    return 25;
                }
            }
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7000k.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, MlKitException.CODE_SCANNER_UNAVAILABLE));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, MlKitException.CODE_SCANNER_UNAVAILABLE)));
                    }
                }
                i10 = 17;
            } else {
                i10 = 0;
            }
        }
        int iMax = 500;
        if (N(str2) || N(str3)) {
            c1178s3.f7578d.getClass();
            iMax = Math.max(500, 256);
        } else {
            c1178s3.f7578d.getClass();
        }
        if (n("param", str3, iMax, obj)) {
            return i10;
        }
        if (!z11) {
            return 4;
        }
        if (obj instanceof Bundle) {
            o(str, str2, str3, (Bundle) obj, list, z10, q10);
        } else if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f7000k.c(parcelable.getClass(), str3, "All Parcelable[] elements must be of type Bundle. Value type, name");
                    return 4;
                }
                o(str, str2, str3, (Bundle) parcelable, list, z10, q10);
            }
        } else {
            if (!(obj instanceof ArrayList)) {
                return 4;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj2 = arrayList2.get(i11);
                if (!(obj2 instanceof Bundle)) {
                    N2 n12 = c1178s3.f7580f;
                    C1178s3.m(n12);
                    n12.f7000k.c(obj2 != null ? obj2.getClass() : "null", str3, "All ArrayList elements must be of type Bundle. Value type, name");
                    return 4;
                }
                o(str, str2, str3, (Bundle) obj2, list, z10, q10);
            }
        }
        return i10;
    }

    public final boolean r0(String str, String[] strArr, String[] strArr2, String str2) {
        C1178s3 c1178s3 = this.f7124a;
        if (str2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6997h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f7849g;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6997h.c(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !L(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && L(str2, strArr2)) {
            return true;
        }
        N2 n12 = c1178s3.f7580f;
        C1178s3.m(n12);
        n12.f6997h.c(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final Object s(Object obj, String str) {
        boolean zEquals = "_ev".equals(str);
        int iMax = 500;
        C1178s3 c1178s3 = this.f7124a;
        if (zEquals) {
            c1178s3.f7578d.getClass();
            return I(Math.max(500, 256), obj, true, true);
        }
        if (N(str)) {
            c1178s3.f7578d.getClass();
            iMax = Math.max(500, 256);
        } else {
            c1178s3.f7578d.getClass();
        }
        return I(iMax, obj, false, true);
    }

    public final boolean s0(int i10, String str, String str2) {
        C1178s3 c1178s3 = this.f7124a;
        if (str2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6997h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        N2 n11 = c1178s3.f7580f;
        C1178s3.m(n11);
        n11.f6997h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    public final Bundle t(String str, String str2, Bundle bundle, List list, boolean z10, Q6 q10) {
        int iK;
        int i10;
        int i11;
        ArrayList arrayList;
        int i12;
        Bundle bundle2;
        String str3;
        String str4;
        String str5;
        String str6;
        C1178s3 c1178s3;
        String str7 = str2;
        String str8 = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle3 = new Bundle(bundle);
        C1178s3 c1178s4 = this.f7124a;
        z6 z6Var = c1178s4.f7578d.f7124a.f7583i;
        C1178s3.k(z6Var);
        int i13 = z6Var.T(201500000) ? 100 : 25;
        boolean zQ = c1178s4.f7578d.q(null, C1198v2.f7699S0);
        ArrayList arrayList2 = new ArrayList(bundle.keySet());
        Collections.sort(arrayList2, new y6(f7850h));
        int size = arrayList2.size();
        int i14 = 0;
        int i15 = 0;
        boolean z11 = false;
        while (i14 < size) {
            String str9 = (String) arrayList2.get(i14);
            boolean zL = L(str7, Z3.f7177e);
            if (list == 0 || !list.contains(str9)) {
                iK = !z10 ? k(str9) : 0;
                if (iK == 0) {
                    iK = l(str9);
                }
            } else {
                iK = 0;
            }
            if (iK != 0) {
                J(bundle3, iK, str9, iK == 3 ? str9 : str8);
                bundle3.remove(str9);
                if (zQ) {
                    q10.a(str, M(iK));
                }
                i10 = i14;
                i11 = size;
                arrayList = arrayList2;
                i12 = i13;
                c1178s3 = c1178s4;
                str3 = str8;
                str6 = str7;
                bundle2 = bundle3;
            } else {
                i10 = i14;
                i11 = size;
                arrayList = arrayList2;
                i12 = i13;
                C1178s3 c1178s5 = c1178s4;
                bundle2 = bundle3;
                str3 = str8;
                int iR = r(str, str2, str9, bundle.get(str9), bundle3, list, z10, zL, q10);
                if (iR == 17) {
                    str4 = str9;
                    J(bundle2, 17, str4, Boolean.FALSE);
                } else {
                    if (iR != 0 && !"_ev".equals(str4)) {
                        if (iR == 21) {
                            str4 = str9;
                            str5 = str2;
                        } else {
                            str4 = str9;
                            str5 = str4;
                        }
                        J(bundle2, iR, str5, bundle.get(str4));
                        bundle2.remove(str4);
                        if (zQ) {
                            q10.a(str, M(iR));
                        }
                    }
                    str6 = str2;
                    c1178s3 = c1178s5;
                }
                str4 = str9;
                str4 = str9;
                if (l0(str4)) {
                    int i16 = i15 + 1;
                    if (i16 > i12) {
                        if (z11) {
                            str6 = str2;
                            c1178s3 = c1178s5;
                        } else {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 37);
                            sb2.append("Event can't contain more than ");
                            sb2.append(i12);
                            sb2.append(" params");
                            String string = sb2.toString();
                            N2 n10 = c1178s5.f7580f;
                            C1178s3.m(n10);
                            F2 f10 = c1178s5.f7584j;
                            c1178s3 = c1178s5;
                            str6 = str2;
                            n10.f6997h.c(f10.a(str6), f10.e(bundle), string);
                        }
                        H(5, bundle2);
                        bundle2.remove(str4);
                        z11 = true;
                        if (zQ) {
                            q10.a(str, "too_many_params");
                        }
                    } else {
                        str6 = str2;
                        c1178s3 = c1178s5;
                    }
                    i15 = i16;
                } else {
                    str6 = str2;
                    c1178s3 = c1178s5;
                }
            }
            c1178s4 = c1178s3;
            bundle3 = bundle2;
            i13 = i12;
            str8 = str3;
            arrayList2 = arrayList;
            size = i11;
            str7 = str6;
            i14 = i10 + 1;
        }
        return bundle3;
    }

    public final int t0(String str) {
        if (!q0("event", str)) {
            return 2;
        }
        if (!r0("event", Z3.f7173a, Z3.f7174b, str)) {
            return 13;
        }
        this.f7124a.getClass();
        return !s0(40, "event", str) ? 2 : 0;
    }

    public final void u(O2 o10, int i10) {
        Bundle bundle = o10.f7017e;
        int i11 = 0;
        boolean z10 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (l0(str) && (i11 = i11 + 1) > i10) {
                if (!z10) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 37);
                    sb2.append("Event can't contain more than ");
                    sb2.append(i10);
                    sb2.append(" params");
                    String string = sb2.toString();
                    C1178s3 c1178s3 = this.f7124a;
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    String str2 = o10.f7013a;
                    F2 f10 = c1178s3.f7584j;
                    n10.f6997h.c(f10.a(str2), f10.e(bundle), string);
                    H(5, bundle);
                }
                bundle.remove(str);
                z10 = true;
            }
        }
    }

    public final boolean u0(String str) {
        return L(str, Z3.f7175c);
    }

    public final void v(Parcelable[] parcelableArr, int i10) {
        C3247p.h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            boolean z10 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (l0(str) && !L(str, C1043a4.f7212d) && (i11 = i11 + 1) > i10) {
                    if (!z10) {
                        C1178s3 c1178s3 = this.f7124a;
                        N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 60);
                        sb2.append("Param can't contain more than ");
                        sb2.append(i10);
                        sb2.append(" item-scoped custom parameters");
                        String string = sb2.toString();
                        F2 f10 = c1178s3.f7584j;
                        n10.f6997h.c(f10.b(str), f10.e(bundle), string);
                    }
                    H(28, bundle);
                    bundle.remove(str);
                    z10 = true;
                }
            }
        }
    }

    public final int v0(String str) {
        if (!q0("user property", str)) {
            return 6;
        }
        if (!r0("user property", Y3.f7158a, null, str)) {
            return 15;
        }
        this.f7124a.getClass();
        return !s0(24, "user property", str) ? 6 : 0;
    }

    public final void w(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                z6 z6Var = this.f7124a.f7583i;
                C1178s3.k(z6Var);
                z6Var.z(bundle, bundle2.get(str), str);
            }
        }
    }

    public final int x(Object obj, String str) {
        return "_ldl".equals(str) ? n("user property referrer", str, K(str), obj) : n("user property", str, K(str), obj) ? 0 : 7;
    }

    public final Object y(Object obj, String str) {
        return "_ldl".equals(str) ? I(K(str), obj, true, false) : I(K(str), obj, false, false);
    }

    public final void z(Bundle bundle, Object obj, String str) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            C1178s3 c1178s3 = this.f7124a;
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7000k.c(c1178s3.f7584j.b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }
}
