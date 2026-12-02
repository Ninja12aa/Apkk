package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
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
import com.google.android.gms.internal.measurement.zzcf;
import com.onesignal.outcomes.OSOutcomeConstants;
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
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ba extends q5 {

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f8151g = {"firebase_", "google_", "ga_"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f8152h = {"_err"};

    /* renamed from: c, reason: collision with root package name */
    private SecureRandom f8153c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicLong f8154d;

    /* renamed from: e, reason: collision with root package name */
    private int f8155e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f8156f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(v4 v4Var) {
        super(v4Var);
        this.f8156f = null;
        this.f8154d = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean W(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("_")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean X(String str) {
        t1.e.g(str);
        if (str.charAt(0) == '_' && !str.equals("_ep")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean Y(Context context) {
        ActivityInfo receiverInfo;
        t1.e.m(context);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean Z(Context context, boolean z6) {
        t1.e.m(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return i0(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return i0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean a0(String str) {
        if (f8152h[0].equals(str)) {
            return false;
        }
        return true;
    }

    static final boolean d0(Bundle bundle, int i6) {
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", i6);
            return true;
        }
        return false;
    }

    static final boolean e0(String str) {
        t1.e.m(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final int f0(String str) {
        if ("_ldl".equals(str)) {
            this.f8546a.z();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f8546a.z();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f8546a.z();
            return 100;
        }
        this.f8546a.z();
        return 36;
    }

    private final Object g0(int i6, Object obj, boolean z6, boolean z7) {
        long j6;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Long)) {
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
                if (true != ((Boolean) obj).booleanValue()) {
                    j6 = 0;
                } else {
                    j6 = 1;
                }
                return Long.valueOf(j6);
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).doubleValue());
            }
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                if (!z7 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (parcelable instanceof Bundle) {
                        Bundle u02 = u0((Bundle) parcelable);
                        if (!u02.isEmpty()) {
                            arrayList.add(u02);
                        }
                    }
                }
                return arrayList.toArray(new Bundle[arrayList.size()]);
            }
            return r(obj.toString(), i6, z6);
        }
        return obj;
    }

    private static boolean h0(String str, String[] strArr) {
        t1.e.m(strArr);
        for (String str2 : strArr) {
            if (aa.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean i0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long q0(byte[] bArr) {
        boolean z6;
        t1.e.m(bArr);
        int length = bArr.length;
        int i6 = 0;
        if (length > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.q(z6);
        long j6 = 0;
        for (int i7 = length - 1; i7 >= 0 && i7 >= bArr.length - 8; i7--) {
            j6 += (bArr[i7] & 255) << i6;
            i6 += 8;
        }
        return j6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MessageDigest t() {
        MessageDigest messageDigest;
        for (int i6 = 0; i6 < 2; i6++) {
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

    public static ArrayList v(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzac zzacVar = (zzac) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(OSOutcomeConstants.APP_ID, zzacVar.f8888b);
            bundle.putString("origin", zzacVar.f8889e);
            bundle.putLong("creation_timestamp", zzacVar.f8891g);
            bundle.putString("name", zzacVar.f8890f.f8905e);
            r5.b(bundle, t1.e.m(zzacVar.f8890f.t0()));
            bundle.putBoolean("active", zzacVar.f8892h);
            String str = zzacVar.f8893i;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzaw zzawVar = zzacVar.f8894j;
            if (zzawVar != null) {
                bundle.putString("timed_out_event_name", zzawVar.f8900b);
                zzau zzauVar = zzawVar.f8901e;
                if (zzauVar != null) {
                    bundle.putBundle("timed_out_event_params", zzauVar.v0());
                }
            }
            bundle.putLong("trigger_timeout", zzacVar.f8895k);
            zzaw zzawVar2 = zzacVar.f8896l;
            if (zzawVar2 != null) {
                bundle.putString("triggered_event_name", zzawVar2.f8900b);
                zzau zzauVar2 = zzawVar2.f8901e;
                if (zzauVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzauVar2.v0());
                }
            }
            bundle.putLong("triggered_timestamp", zzacVar.f8890f.f8906f);
            bundle.putLong("time_to_live", zzacVar.f8897m);
            zzaw zzawVar3 = zzacVar.f8898n;
            if (zzawVar3 != null) {
                bundle.putString("expired_event_name", zzawVar3.f8900b);
                zzau zzauVar3 = zzawVar3.f8901e;
                if (zzauVar3 != null) {
                    bundle.putBundle("expired_event_params", zzauVar3.v0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void y(f7 f7Var, Bundle bundle, boolean z6) {
        if (bundle != null && f7Var != null) {
            if (bundle.containsKey("_sc") && !z6) {
                z6 = false;
            } else {
                String str = f7Var.f8255a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = f7Var.f8256b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", f7Var.f8257c);
                return;
            }
        }
        if (bundle != null && f7Var == null && z6) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A(n3 n3Var, int i6) {
        int i7 = 0;
        for (String str : new TreeSet(n3Var.f8459d.keySet())) {
            if (X(str) && (i7 = i7 + 1) > i6) {
                this.f8546a.b().s().c("Event can't contain more than " + i6 + " params", this.f8546a.D().d(n3Var.f8456a), this.f8546a.D().b(n3Var.f8459d));
                d0(n3Var.f8459d, 5);
                n3Var.f8459d.remove(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B(zzlg zzlgVar, String str, int i6, String str2, String str3, int i7) {
        Bundle bundle = new Bundle();
        d0(bundle, i6);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i6 == 6 || i6 == 7 || i6 == 2) {
            bundle.putLong("_el", i7);
        }
        zzlgVar.a(str, "_err", bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C(Bundle bundle, String str, Object obj) {
        String str2;
        if (bundle != null) {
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
            } else if (str != null) {
                if (obj != null) {
                    str2 = obj.getClass().getSimpleName();
                } else {
                    str2 = null;
                }
                this.f8546a.b().x().c("Not putting event parameter. Invalid value type. name, type", this.f8546a.D().e(str), str2);
            }
        }
    }

    public final void D(zzcf zzcfVar, boolean z6) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z6);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning boolean value to wrapper", e6);
        }
    }

    public final void E(zzcf zzcfVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning bundle list to wrapper", e6);
        }
    }

    public final void F(zzcf zzcfVar, Bundle bundle) {
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning bundle value to wrapper", e6);
        }
    }

    public final void G(zzcf zzcfVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning byte array to wrapper", e6);
        }
    }

    public final void H(zzcf zzcfVar, int i6) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i6);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning int value to wrapper", e6);
        }
    }

    public final void I(zzcf zzcfVar, long j6) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j6);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning long value to wrapper", e6);
        }
    }

    public final void J(zzcf zzcfVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8546a.b().w().b("Error returning string value to wrapper", e6);
        }
    }

    final void K(String str, String str2, String str3, Bundle bundle, List list, boolean z6) {
        int i6;
        int i7;
        int i8;
        String str4;
        List list2 = list;
        if (bundle != null) {
            this.f8546a.z();
            int i9 = 0;
            for (String str5 : new TreeSet(bundle.keySet())) {
                if (list2 != null && list2.contains(str5)) {
                    i7 = 0;
                } else {
                    if (!z6) {
                        i6 = m0(str5);
                    } else {
                        i6 = 0;
                    }
                    if (i6 == 0) {
                        i6 = l0(str5);
                    }
                    i7 = i6;
                }
                if (i7 != 0) {
                    if (i7 == 3) {
                        str4 = str5;
                    } else {
                        str4 = null;
                    }
                    x(bundle, i7, str5, str5, str4);
                    bundle.remove(str5);
                } else {
                    Bundle bundle2 = bundle;
                    if (U(bundle2.get(str5))) {
                        this.f8546a.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                        i8 = 22;
                    } else {
                        int O = O(str, str2, str5, bundle2.get(str5), bundle2, list2, z6, false);
                        bundle2 = bundle2;
                        i8 = O;
                    }
                    if (i8 != 0 && !"_ev".equals(str5)) {
                        x(bundle2, i8, str5, str5, bundle2.get(str5));
                        bundle2.remove(str5);
                    } else if (X(str5) && !h0(str5, t5.f8662d) && (i9 = i9 + 1) > 0) {
                        this.f8546a.b().s().c("Item cannot contain custom parameters", this.f8546a.D().d(str2), this.f8546a.D().b(bundle2));
                        d0(bundle2, 23);
                        bundle2.remove(str5);
                    }
                }
                list2 = list;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean L(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!e0(str)) {
                if (this.f8546a.q()) {
                    this.f8546a.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", m3.z(str));
                }
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (!e0(str2)) {
                this.f8546a.b().s().b("Invalid admob_app_id. Analytics disabled.", m3.z(str2));
                return false;
            }
            return true;
        }
        if (this.f8546a.q()) {
            this.f8546a.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean M(String str, int i6, String str2) {
        if (str2 == null) {
            this.f8546a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) > i6) {
            this.f8546a.b().s().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i6), str2);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean N(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f8546a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        t1.e.m(str2);
        String[] strArr3 = f8151g;
        for (int i6 = 0; i6 < 3; i6++) {
            if (str2.startsWith(strArr3[i6])) {
                this.f8546a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr != null && h0(str2, strArr)) {
            if (strArr2 == null || !h0(str2, strArr2)) {
                this.f8546a.b().s().c("Name is reserved. Type, name", str, str2);
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int O(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z6, boolean z7) {
        int i6;
        int i7;
        Object obj2;
        int size;
        h();
        if (U(obj)) {
            if (z7) {
                if (!h0(str3, t5.f8661c)) {
                    return 20;
                }
                n8 L = this.f8546a.L();
                L.h();
                L.i();
                if (L.B() && L.f8546a.N().o0() < 200900) {
                    return 25;
                }
                this.f8546a.z();
                boolean z8 = obj instanceof Parcelable[];
                if (z8) {
                    size = ((Parcelable[]) obj).length;
                } else if (obj instanceof ArrayList) {
                    size = ((ArrayList) obj).size();
                }
                if (size > 200) {
                    this.f8546a.b().x().d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                    this.f8546a.z();
                    i6 = 17;
                    if (z8) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        if (parcelableArr.length > 200) {
                            bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        if (arrayList.size() > 200) {
                            bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                        }
                    }
                    if (W(str2) && !W(str3)) {
                        this.f8546a.z();
                        i7 = 100;
                    } else {
                        this.f8546a.z();
                        i7 = 256;
                    }
                    if (!P("param", str3, i7, obj)) {
                        if (z7) {
                            if (obj instanceof Bundle) {
                                K(str, str2, str3, (Bundle) obj, list, z6);
                                return i6;
                            }
                            if (obj instanceof Parcelable[]) {
                                for (Parcelable parcelable : (Parcelable[]) obj) {
                                    if (!(parcelable instanceof Bundle)) {
                                        this.f8546a.b().x().c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                                        return 4;
                                    }
                                    K(str, str2, str3, (Bundle) parcelable, list, z6);
                                }
                            } else if (obj instanceof ArrayList) {
                                ArrayList arrayList2 = (ArrayList) obj;
                                int size2 = arrayList2.size();
                                for (int i8 = 0; i8 < size2; i8++) {
                                    Object obj3 = arrayList2.get(i8);
                                    if (!(obj3 instanceof Bundle)) {
                                        k3 x6 = this.f8546a.b().x();
                                        if (obj3 != null) {
                                            obj2 = obj3.getClass();
                                        } else {
                                            obj2 = "null";
                                        }
                                        x6.c("All ArrayList elements must be of type Bundle. Value type, name", obj2, str3);
                                        return 4;
                                    }
                                    K(str, str2, str3, (Bundle) obj3, list, z6);
                                }
                            } else {
                                return 4;
                            }
                        } else {
                            return 4;
                        }
                    }
                    return i6;
                }
            } else {
                return 21;
            }
        }
        i6 = 0;
        if (W(str2)) {
        }
        this.f8546a.z();
        i7 = 256;
        if (!P("param", str3, i7, obj)) {
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean P(String str, String str2, int i6, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String obj2 = obj.toString();
            if (obj2.codePointCount(0, obj2.length()) > i6) {
                this.f8546a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean Q(String str, String str2) {
        if (str2 == null) {
            this.f8546a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f8546a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt == 95) {
                codePointAt = 95;
            } else {
                this.f8546a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.f8546a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean R(String str, String str2) {
        if (str2 == null) {
            this.f8546a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f8546a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            this.f8546a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.f8546a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean S(String str) {
        h();
        if (c2.c.a(this.f8546a.f()).a(str) == 0) {
            return true;
        }
        this.f8546a.b().q().b("Permission not granted", str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean T(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String u6 = this.f8546a.z().u();
        this.f8546a.d();
        return u6.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean U(Object obj) {
        if (!(obj instanceof Parcelable[]) && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean V(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo e6 = c2.c.a(context).e(str, 64);
            if (e6 != null && (signatureArr = e6.signatures) != null && signatureArr.length > 0) {
                return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
            }
            return true;
        } catch (PackageManager.NameNotFoundException e7) {
            this.f8546a.b().r().b("Package name not found", e7);
            return true;
        } catch (CertificateException e8) {
            this.f8546a.b().r().b("Error obtaining certificate", e8);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b0(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            t1.e.m(str);
            if (!str.equals(str2)) {
                return true;
            }
            return false;
        }
        if (isEmpty && isEmpty2) {
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                if (!str3.equals(str4)) {
                    return true;
                }
                return false;
            }
            if (!TextUtils.isEmpty(str4)) {
                return true;
            }
            return false;
        }
        if (!isEmpty) {
            if (TextUtils.isEmpty(str4)) {
                return false;
            }
            if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
                return true;
            }
            return false;
        }
        if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] c0(Parcelable parcelable) {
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

    @Override // com.google.android.gms.measurement.internal.q5
    protected final void i() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                this.f8546a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.f8154d.set(nextLong);
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int j0(String str, Object obj) {
        boolean P;
        if ("_ldl".equals(str)) {
            P = P("user property referrer", str, f0(str), obj);
        } else {
            P = P("user property", str, f0(str), obj);
        }
        if (P) {
            return 0;
        }
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int k0(String str) {
        if (!Q("event", str)) {
            return 2;
        }
        if (!N("event", s5.f8636a, s5.f8637b, str)) {
            return 13;
        }
        this.f8546a.z();
        if (!M("event", 40, str)) {
            return 2;
        }
        return 0;
    }

    final int l0(String str) {
        if (!Q("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.f8546a.z();
        if (!M("event param", 40, str)) {
            return 3;
        }
        return 0;
    }

    final int m0(String str) {
        if (!R("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.f8546a.z();
        if (!M("event param", 40, str)) {
            return 3;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int n0(String str) {
        if (!Q("user property", str)) {
            return 6;
        }
        if (!N("user property", u5.f8684a, null, str)) {
            return 15;
        }
        this.f8546a.z();
        if (!M("user property", 24, str)) {
            return 6;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object o(String str, Object obj) {
        int i6 = 256;
        if ("_ev".equals(str)) {
            this.f8546a.z();
            return g0(256, obj, true, true);
        }
        if (W(str)) {
            this.f8546a.z();
        } else {
            this.f8546a.z();
            i6 = 100;
        }
        return g0(i6, obj, false, true);
    }

    public final int o0() {
        if (this.f8156f == null) {
            this.f8156f = Integer.valueOf(com.google.android.gms.common.b.h().b(this.f8546a.f()) / 1000);
        }
        return this.f8156f.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object p(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return g0(f0(str), obj, true, false);
        }
        return g0(f0(str), obj, false, false);
    }

    public final int p0(int i6) {
        return com.google.android.gms.common.b.h().j(this.f8546a.f(), com.google.android.gms.common.d.f7322a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String q() {
        byte[] bArr = new byte[16];
        u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final String r(String str, int i6, boolean z6) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) > i6) {
            if (!z6) {
                return null;
            }
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i6))).concat("...");
        }
        return str;
    }

    public final long r0() {
        long andIncrement;
        long j6;
        if (this.f8154d.get() == 0) {
            synchronized (this.f8154d) {
                long nextLong = new Random(System.nanoTime() ^ this.f8546a.c().a()).nextLong();
                int i6 = this.f8155e + 1;
                this.f8155e = i6;
                j6 = nextLong + i6;
            }
            return j6;
        }
        synchronized (this.f8154d) {
            this.f8154d.compareAndSet(-1L, 1L);
            andIncrement = this.f8154d.getAndIncrement();
        }
        return andIncrement;
    }

    public final URL s(long j6, String str, String str2, long j7) {
        try {
            t1.e.g(str2);
            t1.e.g(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 73000L, Integer.valueOf(o0())), str2, str, Long.valueOf(j7));
            if (str.equals(this.f8546a.z().v())) {
                format = format.concat("&ddl_test=1");
            }
            return new URL(format);
        } catch (IllegalArgumentException e6) {
            e = e6;
            this.f8546a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e7) {
            e = e7;
            this.f8546a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    public final long s0(long j6, long j7) {
        return (j6 + (j7 * RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS)) / 86400000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Bundle t0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str = uri.getQueryParameter("utm_campaign");
                    str2 = uri.getQueryParameter("utm_source");
                    str3 = uri.getQueryParameter("utm_medium");
                    str4 = uri.getQueryParameter("gclid");
                    str5 = uri.getQueryParameter("utm_id");
                    str6 = uri.getQueryParameter("dclid");
                    str7 = uri.getQueryParameter("srsltid");
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                }
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7)) {
                    return null;
                }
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
                String queryParameter = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("term", queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("content", queryParameter2);
                }
                String queryParameter3 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("aclid", queryParameter3);
                }
                String queryParameter4 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("cp1", queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("anid", queryParameter5);
                }
                if (!TextUtils.isEmpty(str5)) {
                    bundle.putString("campaign_id", str5);
                }
                if (!TextUtils.isEmpty(str6)) {
                    bundle.putString("dclid", str6);
                }
                String queryParameter6 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("source_platform", queryParameter6);
                }
                String queryParameter7 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("creative_format", queryParameter7);
                }
                String queryParameter8 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("marketing_tactic", queryParameter8);
                }
                if (!TextUtils.isEmpty(str7)) {
                    bundle.putString("srsltid", str7);
                }
                return bundle;
            } catch (UnsupportedOperationException e6) {
                this.f8546a.b().w().b("Install referrer url isn't a hierarchical URI", e6);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SecureRandom u() {
        h();
        if (this.f8153c == null) {
            this.f8153c = new SecureRandom();
        }
        return this.f8153c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Bundle u0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object o6 = o(str, bundle.get(str));
                if (o6 == null) {
                    this.f8546a.b().x().b("Param value can't be null", this.f8546a.D().e(str));
                } else {
                    C(bundle2, str, o6);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Bundle v0(String str, String str2, Bundle bundle, List list, boolean z6) {
        int i6;
        String str3;
        String str4;
        String str5 = str2;
        List list2 = list;
        boolean h02 = h0(str5, s5.f8639d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int m6 = this.f8546a.z().m();
        int i7 = 0;
        for (String str6 : new TreeSet(bundle.keySet())) {
            if (list2 != null && list2.contains(str6)) {
                i6 = 0;
            } else {
                if (!z6) {
                    i6 = m0(str6);
                } else {
                    i6 = 0;
                }
                if (i6 == 0) {
                    i6 = l0(str6);
                }
            }
            if (i6 != 0) {
                if (i6 == 3) {
                    str4 = str6;
                } else {
                    str4 = null;
                }
                x(bundle2, i6, str6, str6, str4);
                bundle2.remove(str6);
            } else {
                Bundle bundle3 = bundle2;
                String str7 = str5;
                int O = O(str, str7, str6, bundle.get(str6), bundle3, list2, z6, h02);
                str5 = str7;
                bundle2 = bundle3;
                if (O == 17) {
                    x(bundle2, 17, str6, str6, Boolean.FALSE);
                } else if (O != 0 && !"_ev".equals(str6)) {
                    if (O == 21) {
                        str3 = str5;
                    } else {
                        str3 = str6;
                    }
                    x(bundle2, O, str3, str6, bundle.get(str6));
                    bundle2.remove(str6);
                }
                if (X(str6) && (i7 = i7 + 1) > m6) {
                    this.f8546a.b().s().c("Event can't contain more than " + m6 + " params", this.f8546a.D().d(str5), this.f8546a.D().b(bundle));
                    d0(bundle2, 5);
                    bundle2.remove(str6);
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void w(Bundle bundle, long j6) {
        long j7 = bundle.getLong("_et");
        if (j7 != 0) {
            this.f8546a.b().w().b("Params already contained engagement", Long.valueOf(j7));
        } else {
            j7 = 0;
        }
        bundle.putLong("_et", j6 + j7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzaw w0(String str, String str2, Bundle bundle, String str3, long j6, boolean z6, boolean z7) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (k0(str2) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = bundle2;
            bundle3.putString("_o", str3);
            Bundle v02 = v0(str, str2, bundle3, a2.e.a("_o"), true);
            if (z6) {
                v02 = u0(v02);
            }
            t1.e.m(v02);
            return new zzaw(str2, new zzau(v02), str3, j6);
        }
        this.f8546a.b().r().b("Invalid conditional property event name", this.f8546a.D().f(str2));
        throw new IllegalArgumentException();
    }

    final void x(Bundle bundle, int i6, String str, String str2, Object obj) {
        if (d0(bundle, i6)) {
            this.f8546a.z();
            bundle.putString("_ev", r(str, 40, true));
            if (obj != null) {
                t1.e.m(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                if (!bundle.containsKey(str)) {
                    this.f8546a.N().C(bundle, str, bundle2.get(str));
                }
            }
        }
    }
}
