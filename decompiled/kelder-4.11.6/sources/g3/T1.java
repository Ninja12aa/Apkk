package g3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.Y2;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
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
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes.dex */
public final class T1 extends AbstractC1416x0 {

    /* renamed from: a0, reason: collision with root package name */
    public static final String[] f9328a0 = {"firebase_", "google_", "ga_"};

    /* renamed from: b0, reason: collision with root package name */
    public static final String[] f9329b0 = {"_err"};

    /* renamed from: U, reason: collision with root package name */
    public SecureRandom f9330U;

    /* renamed from: V, reason: collision with root package name */
    public final AtomicLong f9331V;

    /* renamed from: W, reason: collision with root package name */
    public int f9332W;

    /* renamed from: X, reason: collision with root package name */
    public W0.d f9333X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f9334Y;

    /* renamed from: Z, reason: collision with root package name */
    public Integer f9335Z;

    public T1(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9335Z = null;
        this.f9331V = new AtomicLong(0L);
    }

    public static boolean C0(String str) {
        F2.C.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean E0(Intent intent) {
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

    public static String J(int i5, String str, boolean z2) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i5) {
            return str;
        }
        if (z2) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i5))).concat("...");
        }
        return null;
    }

    public static boolean O0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static void U(S1 s1, String str, int i5, String str2, String str3, int i6) {
        Bundle bundle = new Bundle();
        a0(i5, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i5 == 6 || i5 == 7 || i5 == 2) {
            bundle.putLong("_el", i6);
        }
        s1.zza(str, "_err", bundle);
    }

    public static MessageDigest V() {
        MessageDigest messageDigest;
        for (int i5 = 0; i5 < 2; i5++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static long W(byte[] bArr) {
        F2.C.h(bArr);
        int length = bArr.length;
        int i5 = 0;
        F2.C.j(length > 0);
        long j = 0;
        for (int i6 = length - 1; i6 >= 0 && i6 >= bArr.length - 8; i6--) {
            j += (bArr[i6] & 255) << i5;
            i5 += 8;
        }
        return j;
    }

    public static boolean X(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static final boolean a0(int i5, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i5);
        return true;
    }

    public static boolean d0(String str, String[] strArr) {
        F2.C.h(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public static boolean g0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static byte[] l0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList w0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1359e c1359e = (C1359e) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c1359e.f9515S);
            bundle.putString(FirebaseAnalytics.Param.ORIGIN, c1359e.f9516T);
            bundle.putLong("creation_timestamp", c1359e.f9518V);
            bundle.putString(Constants.NAME, c1359e.f9517U.f9292T);
            Object a3 = c1359e.f9517U.a();
            F2.C.h(a3);
            D0.c(bundle, a3);
            bundle.putBoolean("active", c1359e.f9519W);
            String str = c1359e.f9520X;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C1406u c1406u = c1359e.f9521Y;
            if (c1406u != null) {
                bundle.putString("timed_out_event_name", c1406u.f9773S);
                C1403t c1403t = c1406u.f9774T;
                if (c1403t != null) {
                    bundle.putBundle("timed_out_event_params", c1403t.f());
                }
            }
            bundle.putLong("trigger_timeout", c1359e.f9522Z);
            C1406u c1406u2 = c1359e.f9523a0;
            if (c1406u2 != null) {
                bundle.putString("triggered_event_name", c1406u2.f9773S);
                C1403t c1403t2 = c1406u2.f9774T;
                if (c1403t2 != null) {
                    bundle.putBundle("triggered_event_params", c1403t2.f());
                }
            }
            bundle.putLong("triggered_timestamp", c1359e.f9517U.f9293U);
            bundle.putLong("time_to_live", c1359e.f9524b0);
            C1406u c1406u3 = c1359e.f9525c0;
            if (c1406u3 != null) {
                bundle.putString("expired_event_name", c1406u3.f9773S);
                C1403t c1403t3 = c1406u3.f9774T;
                if (c1403t3 != null) {
                    bundle.putBundle("expired_event_params", c1403t3.f());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean x0(Context context) {
        ActivityInfo receiverInfo;
        F2.C.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void y0(C1352b1 c1352b1, Bundle bundle, boolean z2) {
        if (bundle != null && c1352b1 != null) {
            if (!bundle.containsKey("_sc") || z2) {
                String str = c1352b1.f9445a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c1352b1.f9446b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c1352b1.f9447c);
                return;
            }
            z2 = false;
        }
        if (bundle != null && c1352b1 == null && z2) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public final long A0() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.f9331V;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f9331V;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long nanoTime = System.nanoTime();
            ((C1396q0) this.f2277S).f9718c0.getClass();
            long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
            int i5 = this.f9332W + 1;
            this.f9332W = i5;
            j = nextLong + i5;
        }
        return j;
    }

    public final SecureRandom B0() {
        C();
        if (this.f9330U == null) {
            this.f9330U = new SecureRandom();
        }
        return this.f9330U;
    }

    @Override // g3.AbstractC1416x0
    public final boolean D() {
        return true;
    }

    public final Bundle D0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str = uri.getQueryParameter("utm_campaign");
                    str2 = uri.getQueryParameter("utm_source");
                    str3 = uri.getQueryParameter("utm_medium");
                    str4 = uri.getQueryParameter("gclid");
                    str5 = uri.getQueryParameter("gbraid");
                    str6 = uri.getQueryParameter("utm_id");
                    str7 = uri.getQueryParameter("dclid");
                    str8 = uri.getQueryParameter("srsltid");
                    str9 = uri.getQueryParameter("sfmc_id");
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    str8 = null;
                    str9 = null;
                }
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5) || !TextUtils.isEmpty(str6) || !TextUtils.isEmpty(str7) || !TextUtils.isEmpty(str8) || !TextUtils.isEmpty(str9)) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(str)) {
                        bundle.putString("campaign", str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        bundle.putString("source", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString("medium", str3);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        bundle.putString("gclid", str4);
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        bundle.putString("gbraid", str5);
                    }
                    String queryParameter = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("gad_source", queryParameter);
                    }
                    String queryParameter2 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString(FirebaseAnalytics.Param.TERM, queryParameter2);
                    }
                    String queryParameter3 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString(FirebaseAnalytics.Param.CONTENT, queryParameter3);
                    }
                    String queryParameter4 = uri.getQueryParameter(FirebaseAnalytics.Param.ACLID);
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString(FirebaseAnalytics.Param.ACLID, queryParameter4);
                    }
                    String queryParameter5 = uri.getQueryParameter(FirebaseAnalytics.Param.CP1);
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString(FirebaseAnalytics.Param.CP1, queryParameter5);
                    }
                    String queryParameter6 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("anid", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        bundle.putString(FirebaseAnalytics.Param.CAMPAIGN_ID, str6);
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        bundle.putString("dclid", str7);
                    }
                    String queryParameter7 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString(FirebaseAnalytics.Param.SOURCE_PLATFORM, queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString(FirebaseAnalytics.Param.CREATIVE_FORMAT, queryParameter8);
                    }
                    String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString(FirebaseAnalytics.Param.MARKETING_TACTIC, queryParameter9);
                    }
                    if (!TextUtils.isEmpty(str8)) {
                        bundle.putString("srsltid", str8);
                    }
                    if (!TextUtils.isEmpty(str9)) {
                        bundle.putString("sfmc_id", str9);
                    }
                    for (String str10 : uri.getQueryParameterNames()) {
                        if (str10.startsWith("gad_")) {
                            String queryParameter10 = uri.getQueryParameter(str10);
                            if (!TextUtils.isEmpty(queryParameter10)) {
                                bundle.putString(str10, queryParameter10);
                            }
                        }
                    }
                    if (c1396q0.f9711V.N(null, G.f9112a1)) {
                        String uri2 = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                        c1396q0.f9711V.getClass();
                        int max = Math.max(500, 256);
                        if (uri2.length() > max) {
                            uri2 = J(max - 3, uri2, true);
                        }
                        if (!TextUtils.isEmpty(uri2)) {
                            bundle.putString("deep_link_url", uri2);
                        }
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e6) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(e6, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        }
        return null;
    }

    public final boolean F0(String str, String str2) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str2 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9397Z.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9397Z.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9397Z.c(str, "Name must start with a letter. Type, name", str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                X x9 = c1396q0.f9713X;
                C1396q0.i(x9);
                x9.f9397Z.c(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final boolean G(String str, String str2, int i5, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String obj2 = obj.toString();
        if (obj2.codePointCount(0, obj2.length()) > i5) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9400c0.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
            return false;
        }
        return true;
    }

    public final boolean G0(String str, String str2) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str2 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9397Z.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9397Z.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                X x8 = c1396q0.f9713X;
                C1396q0.i(x8);
                x8.f9397Z.c(str, "Name must start with a letter or _ (underscore). Type, name", str2);
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                X x9 = c1396q0.f9713X;
                C1396q0.i(x9);
                x9.f9397Z.c(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final void H(String str, String str2, Bundle bundle, List list, boolean z2) {
        int M02;
        X x6;
        int K5;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        T1 t12 = ((C1396q0) c1396q0.f9711V.f2277S).f9716a0;
        C1396q0.g(t12);
        int i5 = true != t12.m0(231100000) ? 0 : 35;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i6 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (list2 == null || !list2.contains(str3)) {
                M02 = !z2 ? M0(str3) : 0;
                if (M02 == 0) {
                    M02 = N0(str3);
                }
            } else {
                M02 = 0;
            }
            if (M02 != 0) {
                Q(bundle, M02, str3, M02 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                boolean O02 = O0(bundle.get(str3));
                X x7 = c1396q0.f9713X;
                if (O02) {
                    C1396q0.i(x7);
                    x7.f9400c0.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    K5 = 22;
                    x6 = x7;
                } else {
                    x6 = x7;
                    K5 = K(str, str3, bundle.get(str3), bundle, list2, z2, false);
                }
                if (K5 != 0 && !"_ev".equals(str3)) {
                    Q(bundle, K5, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (C0(str3) && !d0(str3, D0.f9041k)) {
                    i6++;
                    boolean m0 = m0(231100000);
                    S s6 = c1396q0.f9717b0;
                    if (m0) {
                        X x8 = x6;
                        if (i6 > i5) {
                            if (!z6) {
                                C1396q0.i(x8);
                                StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 55);
                                sb.append("Item can't contain more than ");
                                sb.append(i5);
                                sb.append(" item-scoped custom params");
                                x8.f9397Z.c(s6.a(str), sb.toString(), s6.e(bundle));
                            }
                            a0(28, bundle);
                            bundle.remove(str3);
                            list2 = list;
                            z6 = true;
                        }
                    } else {
                        C1396q0.i(x6);
                        x6.f9397Z.c(s6.a(str), "Item array not supported on client's version of Google Play Services (Android Only)", s6.e(bundle));
                        a0(23, bundle);
                        bundle.remove(str3);
                    }
                }
            }
            list2 = list;
        }
    }

    public final boolean H0(String str, String[] strArr, String[] strArr2, String str2) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str2 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9397Z.b(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f9328a0;
        for (int i5 = 0; i5 < 3; i5++) {
            if (str2.startsWith(strArr3[i5])) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9397Z.c(str, "Name starts with reserved prefix. Type, name", str2);
                return false;
            }
        }
        if (strArr == null || !d0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && d0(str2, strArr2)) {
            return true;
        }
        X x8 = c1396q0.f9713X;
        C1396q0.i(x8);
        x8.f9397Z.c(str, "Name is reserved. Type, name", str2);
        return false;
    }

    public final boolean I(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (isEmpty) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9397Z.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        F2.C.h(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        X x7 = c1396q0.f9713X;
        C1396q0.i(x7);
        x7.f9397Z.b(X.K(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final boolean I0(int i5, String str, String str2) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str2 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9397Z.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i5) {
            return true;
        }
        X x7 = c1396q0.f9713X;
        C1396q0.i(x7);
        x7.f9397Z.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i5), str2);
        return false;
    }

    public final int J0(String str) {
        if (!G0("event", str)) {
            return 2;
        }
        if (H0("event", D0.f9032a, ((C1396q0) this.f2277S).f9711V.N(null, G.f9127f1) ? D0.f9034c : D0.f9033b, str)) {
            return !I0(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int K(java.lang.String r13, java.lang.String r14, java.lang.Object r15, android.os.Bundle r16, java.util.List r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.T1.K(java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final boolean K0(String str) {
        return ((C1396q0) this.f2277S).f9711V.N(null, G.f9127f1) ? d0(str, D0.f9036e) : d0(str, D0.f9035d);
    }

    public final Object L(Object obj, String str) {
        boolean equals = "_ev".equals(str);
        int i5 = 500;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (equals) {
            c1396q0.f9711V.getClass();
            return b0(Math.max(500, 256), obj, true, true);
        }
        if (g0(str)) {
            c1396q0.f9711V.getClass();
            i5 = Math.max(500, 256);
        } else {
            c1396q0.f9711V.getClass();
        }
        return b0(i5, obj, false, true);
    }

    public final int L0(String str) {
        if (!G0("user property", str)) {
            return 6;
        }
        if (!H0("user property", D0.f9042l, null, str)) {
            return 15;
        }
        ((C1396q0) this.f2277S).getClass();
        return !I0(24, "user property", str) ? 6 : 0;
    }

    public final Bundle M(String str, Bundle bundle, List list, boolean z2) {
        int M02;
        List list2 = list;
        boolean d02 = d0(str, D0.f9038g);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        T1 t12 = ((C1396q0) c1396q0.f9711V.f2277S).f9716a0;
        C1396q0.g(t12);
        int i5 = t12.m0(201500000) ? 100 : 25;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i6 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (list2 == null || !list2.contains(str2)) {
                M02 = !z2 ? M0(str2) : 0;
                if (M02 == 0) {
                    M02 = N0(str2);
                }
            } else {
                M02 = 0;
            }
            if (M02 != 0) {
                Q(bundle2, M02, str2, M02 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int K5 = K(str, str2, bundle.get(str2), bundle2, list2, z2, d02);
                if (K5 == 17) {
                    Q(bundle2, 17, str2, Boolean.FALSE);
                } else if (K5 != 0 && !"_ev".equals(str2)) {
                    Q(bundle2, K5, K5 == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (C0(str2) && (i6 = i6 + 1) > i5) {
                    if (!z6) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 37);
                        sb.append("Event can't contain more than ");
                        sb.append(i5);
                        sb.append(" params");
                        String sb2 = sb.toString();
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        S s6 = c1396q0.f9717b0;
                        x6.f9397Z.c(s6.a(str), sb2, s6.e(bundle));
                    }
                    a0(5, bundle2);
                    bundle2.remove(str2);
                    z6 = true;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    public final int M0(String str) {
        if (!F0("event param", str)) {
            return 3;
        }
        if (!H0("event param", null, null, str)) {
            return 14;
        }
        ((C1396q0) this.f2277S).getClass();
        return !I0(40, "event param", str) ? 3 : 0;
    }

    public final void N(Y y6, int i5) {
        Bundle bundle = y6.f9408e;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i6 = 0;
        boolean z2 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (C0(str) && (i6 = i6 + 1) > i5) {
                if (!z2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i5);
                    sb.append(" params");
                    String sb2 = sb.toString();
                    C1396q0 c1396q0 = (C1396q0) this.f2277S;
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    String str2 = y6.f9404a;
                    S s6 = c1396q0.f9717b0;
                    x6.f9397Z.c(s6.a(str2), sb2, s6.e(bundle));
                    a0(5, bundle);
                }
                bundle.remove(str);
                z2 = true;
            }
        }
    }

    public final int N0(String str) {
        if (!G0("event param", str)) {
            return 3;
        }
        if (!H0("event param", null, null, str)) {
            return 14;
        }
        ((C1396q0) this.f2277S).getClass();
        return !I0(40, "event param", str) ? 3 : 0;
    }

    public final void O(Parcelable[] parcelableArr, int i5) {
        F2.C.h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i6 = 0;
            boolean z2 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (C0(str) && !d0(str, D0.f9041k) && (i6 = i6 + 1) > i5) {
                    if (!z2) {
                        C1396q0 c1396q0 = (C1396q0) this.f2277S;
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i5);
                        sb.append(" item-scoped custom parameters");
                        String sb2 = sb.toString();
                        S s6 = c1396q0.f9717b0;
                        x6.f9397Z.c(s6.b(str), sb2, s6.e(bundle));
                    }
                    a0(28, bundle);
                    bundle.remove(str);
                    z2 = true;
                }
            }
        }
    }

    public final void P(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                T1 t12 = ((C1396q0) this.f2277S).f9716a0;
                C1396q0.g(t12);
                t12.T(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void Q(Bundle bundle, int i5, String str, Object obj) {
        if (a0(i5, bundle)) {
            ((C1396q0) this.f2277S).getClass();
            bundle.putString("_ev", J(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int R(Object obj, String str) {
        return "_ldl".equals(str) ? G("user property referrer", str, c0(str), obj) : G("user property", str, c0(str), obj) ? 0 : 7;
    }

    public final Object S(Object obj, String str) {
        return "_ldl".equals(str) ? b0(c0(str), obj, true, false) : b0(c0(str), obj, false, false);
    }

    public final void T(Bundle bundle, String str, Object obj) {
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
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9400c0.c(c1396q0.f9717b0.b(str), "Not putting event parameter. Invalid value type. name, type", simpleName);
        }
    }

    public final W0.d Y() {
        X0.e eVar;
        Object obj;
        if (this.f9333X == null) {
            Context context = ((C1396q0) this.f2277S).f9708S;
            kotlin.jvm.internal.l.f(context, "context");
            StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
            int i5 = Build.VERSION.SDK_INT;
            U0.b bVar = U0.b.f3132a;
            sb.append(i5 >= 33 ? bVar.a() : 0);
            Log.d("MeasurementManager", sb.toString());
            if ((i5 >= 33 ? bVar.a() : 0) >= 5) {
                Object systemService = context.getSystemService((Class<Object>) J1.a.p());
                kotlin.jvm.internal.l.e(systemService, "context.getSystemService…ementManager::class.java)");
                eVar = new X0.b(J1.a.h(systemService));
            } else {
                U0.a aVar = U0.a.f3131a;
                if (((i5 == 31 || i5 == 32) ? aVar.a() : 0) >= 9) {
                    try {
                        obj = new U.e(context, 1).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                        int i6 = Build.VERSION.SDK_INT;
                        sb2.append((i6 == 31 || i6 == 32) ? aVar.a() : 0);
                        Log.d("MeasurementManager", sb2.toString());
                        obj = null;
                    }
                    eVar = (X0.e) obj;
                } else {
                    eVar = null;
                }
            }
            this.f9333X = eVar != null ? new W0.d(eVar) : null;
        }
        return this.f9333X;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long Z() {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.T1.Z():long");
    }

    public final Object b0(int i5, Object obj, boolean z2, boolean z6) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return obj;
        }
        if (obj instanceof Double) {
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
            return J(i5, obj.toString(), z2);
        }
        if (!z6) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle i02 = i0((Bundle) parcelable);
                if (!i02.isEmpty()) {
                    arrayList.add(i02);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int c0(String str) {
        boolean equals = "_ldl".equals(str);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (equals) {
            c1396q0.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            c1396q0.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            c1396q0.getClass();
            return 100;
        }
        c1396q0.getClass();
        return 36;
    }

    public final boolean f0(String str) {
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (N2.b.a(c1396q0.f9708S).f1789a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9402e0.b(str, "Permission not granted");
        return false;
    }

    public final boolean h0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((C1396q0) this.f2277S).f9711V.G("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle i0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object L5 = L(bundle.get(str), str);
                if (L5 == null) {
                    C1396q0 c1396q0 = (C1396q0) this.f2277S;
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9400c0.b(c1396q0.f9717b0.b(str), "Param value can't be null");
                } else {
                    T(bundle2, str, L5);
                }
            }
        }
        return bundle2;
    }

    public final C1406u j0(String str, Bundle bundle, String str2, long j, long j6, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (J0(str) != 0) {
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(c1396q0.f9717b0.c(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle M5 = M(str, bundle2, Collections.singletonList("_o"), true);
        if (z2) {
            M5 = i0(M5);
        }
        F2.C.h(M5);
        return new C1406u(str, new C1403t(M5), str2, j, j6);
    }

    public final boolean k0(Context context, String str) {
        Signature[] signatureArr;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo d4 = N2.b.a(context).d(64, str);
            if (d4 == null || (signatureArr = d4.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e6) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(e6, "Package name not found");
            return true;
        } catch (CertificateException e7) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e7, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean m0(int i5) {
        Boolean bool = ((C1396q0) this.f2277S).m().f9686W;
        if (n0() < i5 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int n0() {
        if (this.f9335Z == null) {
            C2.g gVar = C2.g.f822b;
            Context context = ((C1396q0) this.f2277S).f9708S;
            gVar.getClass();
            this.f9335Z = Integer.valueOf(C2.g.a(context) / 1000);
        }
        return this.f9335Z.intValue();
    }

    public final void o0(Bundle bundle, long j) {
        long j6 = bundle.getLong("_et");
        if (j6 != 0) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(Long.valueOf(j6), "Params already contained engagement");
        } else {
            j6 = 0;
        }
        bundle.putLong("_et", j + j6);
    }

    public final void p0(String str, Y2 y22) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning string value to wrapper");
        }
    }

    public final void q0(Y2 y22, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning long value to wrapper");
        }
    }

    public final void r0(Y2 y22, int i5) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i5);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning int value to wrapper");
        }
    }

    public final void s0(Y2 y22, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning byte array to wrapper");
        }
    }

    public final void t0(Y2 y22, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z2);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning boolean value to wrapper");
        }
    }

    public final void u0(Y2 y22, Bundle bundle) {
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning bundle value to wrapper");
        }
    }

    public final void v0(Y2 y22, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning bundle list to wrapper");
        }
    }

    public final String z0() {
        byte[] bArr = new byte[16];
        B0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }
}
