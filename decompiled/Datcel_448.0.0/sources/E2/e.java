package E2;

import J2.N;
import P7.p;
import R2.C;
import U.Q;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import android.widget.EditText;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.p002firebaseauthapi.zzagd;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import k.AbstractActivityC0897g;
import l0.AbstractActivityC0918A;
import l0.C0938V;
import org.apache.tika.metadata.ClimateForcast;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.C1156a;
import q2.C1159d;
import q2.EnumC1160e;
import q2.m;
import q2.s;
import q2.w;
import q2.z;
import t.x;
import t.y;
import u2.i;
import y0.AbstractC1527v;
import y0.C1521p;
import z7.C1569c;
import z7.InterfaceC1575i;
import z7.InterfaceC1576j;
import z7.k;
import z7.l;

/* loaded from: classes.dex */
public abstract class e implements Q {

    /* renamed from: a, reason: collision with root package name */
    public static Context f2049a;

    /* renamed from: b, reason: collision with root package name */
    public static Handler f2050b;

    public static void B(Runnable runnable) {
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
            return;
        }
        if (f2050b == null) {
            f2050b = new Handler(Looper.getMainLooper());
        }
        f2050b.post(runnable);
    }

    public static k C(InterfaceC1575i interfaceC1575i, k context) {
        kotlin.jvm.internal.k.f(context, "context");
        return context == l.f18074a ? interfaceC1575i : (k) context.fold(interfaceC1575i, new C1569c(1));
    }

    public static final JSONObject D(String str) {
        File p9 = p();
        if (p9 == null) {
            return null;
        }
        try {
            return new JSONObject(N.K(new FileInputStream(new File(p9, str))));
        } catch (Exception unused) {
            j(str);
            return null;
        }
    }

    public static long E(C1521p c1521p, int i9, int i10) {
        c1521p.J(i9);
        if (c1521p.a() < 5) {
            return -9223372036854775807L;
        }
        int k2 = c1521p.k();
        if ((8388608 & k2) != 0 || ((2096896 & k2) >> 8) != i10 || (k2 & 32) == 0 || c1521p.x() < 7 || c1521p.a() < 7 || (c1521p.x() & 16) != 16) {
            return -9223372036854775807L;
        }
        c1521p.i(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static final void F(a x8) {
        if (O2.a.b(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            float[] fArr = x8.f2025c;
            int length = fArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                if (fArr[i9] < 0.0f) {
                    fArr[i9] = 0.0f;
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, e.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void G(AbstractActivityC0918A abstractActivityC0918A, String... strArr) {
        boolean z8;
        boolean isInstance;
        Class<?> cls;
        int i9 = 0;
        v8.a aVar = abstractActivityC0918A instanceof AbstractActivityC0897g ? new v8.a((AbstractActivityC0897g) abstractActivityC0918A, 1) : new v8.a(abstractActivityC0918A, i9);
        String string = aVar.c().getString(R.string.ok);
        String string2 = aVar.c().getString(R.string.cancel);
        String[] strArr2 = (String[]) strArr.clone();
        Context c3 = aVar.c();
        String[] strArr3 = (String[]) strArr2.clone();
        if (c3 == null) {
            throw new IllegalArgumentException("Can't check permissions for null context");
        }
        int length = strArr3.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z8 = true;
                break;
            } else {
                if (J.d.a(c3, strArr3[i10]) != 0) {
                    z8 = false;
                    break;
                }
                i10++;
            }
        }
        if (!z8) {
            String[] strArr4 = (String[]) strArr2.clone();
            int length2 = strArr4.length;
            while (i9 < length2) {
                if (aVar.i(strArr4[i9])) {
                    aVar.j("Bluetooth requires location permission!!!", string, string2, -1, strArr4);
                    return;
                }
                i9++;
            }
            aVar.b(1452, strArr4);
            return;
        }
        String[] strArr5 = (String[]) strArr2.clone();
        int[] iArr = new int[strArr5.length];
        for (int i11 = 0; i11 < strArr5.length; i11++) {
            iArr[i11] = 0;
        }
        Object[] objArr = {(Activity) aVar.f10757a};
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < strArr5.length; i12++) {
            String str = strArr5[i12];
            if (iArr[i12] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        Object obj = objArr[0];
        arrayList.isEmpty();
        arrayList2.isEmpty();
        if (arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return;
        }
        Class<?> cls2 = obj.getClass();
        if (obj.getClass().getSimpleName().endsWith("_")) {
            try {
                isInstance = Class.forName("org.androidannotations.api.view.HasViews").isInstance(obj);
            } catch (ClassNotFoundException unused) {
            }
            if (isInstance) {
                cls2 = cls2.getSuperclass();
            }
            for (cls = cls2; cls != null; cls = cls.getSuperclass()) {
                for (Method method : cls.getDeclaredMethods()) {
                    u8.a aVar2 = (u8.a) method.getAnnotation(u8.a.class);
                    if (aVar2 != null && aVar2.value() == 1452) {
                        if (method.getParameterTypes().length > 0) {
                            throw new RuntimeException("Cannot execute method " + method.getName() + " because it is non-void method and/or has input parameters.");
                        }
                        try {
                            if (!method.isAccessible()) {
                                method.setAccessible(true);
                            }
                            method.invoke(obj, new Object[0]);
                        } catch (IllegalAccessException e9) {
                            Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e9);
                        } catch (InvocationTargetException e10) {
                            Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e10);
                        }
                    }
                }
            }
        }
        isInstance = false;
        if (isInstance) {
        }
        while (cls != null) {
        }
    }

    public static int H(float f9) {
        return (int) (f9 + (f9 < 0.0f ? -0.5f : 0.5f));
    }

    public static final void I(String str, JSONArray jSONArray, w wVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject o8 = N.o();
            if (o8 != null) {
                Iterator<String> keys = o8.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, o8.get(next));
                }
            }
            String str2 = z.f15587j;
            C1073K.v(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{s.b()}, 1)), jSONObject, wVar).d();
        } catch (JSONException unused) {
        }
    }

    public static final void J(a x8) {
        if (O2.a.b(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            int[] iArr = x8.f2023a;
            int i9 = iArr[0];
            int i10 = iArr[1];
            float[] fArr = x8.f2025c;
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = i11 * i10;
                int i13 = i12 + i10;
                float f9 = Float.MIN_VALUE;
                for (int i14 = i12; i14 < i13; i14++) {
                    float f10 = fArr[i14];
                    if (f10 > f9) {
                        f9 = f10;
                    }
                }
                float f11 = 0.0f;
                for (int i15 = i12; i15 < i13; i15++) {
                    float exp = (float) Math.exp(fArr[i15] - f9);
                    fArr[i15] = exp;
                    f11 += exp;
                }
                while (i12 < i13) {
                    fArr[i12] = fArr[i12] / f11;
                    i12++;
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, e.class);
        }
    }

    public static int K(int[] iArr) {
        int i9 = 0;
        for (int i10 : iArr) {
            i9 += i10;
        }
        return i9;
    }

    public static long L(long j9, long j10, long j11, int i9) {
        String str = AbstractC1527v.f17731a;
        return j9 + AbstractC1527v.U(j10 - j11, 1000000L, i9, RoundingMode.DOWN);
    }

    public static final a M(a aVar) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f2023a;
            int i9 = iArr[0];
            int i10 = iArr[1];
            a aVar2 = new a(new int[]{i10, i9});
            float[] fArr = aVar.f2025c;
            float[] fArr2 = aVar2.f2025c;
            for (int i11 = 0; i11 < i9; i11++) {
                for (int i12 = 0; i12 < i10; i12++) {
                    fArr2[(i12 * i9) + i11] = fArr[(i11 * i10) + i12];
                }
            }
            return aVar2;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static final a N(a aVar) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f2023a;
            int i9 = iArr[0];
            int i10 = iArr[1];
            int i11 = iArr[2];
            a aVar2 = new a(new int[]{i11, i10, i9});
            float[] fArr = aVar.f2025c;
            float[] fArr2 = aVar2.f2025c;
            for (int i12 = 0; i12 < i9; i12++) {
                for (int i13 = 0; i13 < i10; i13++) {
                    for (int i14 = 0; i14 < i11; i14++) {
                        fArr2[(i13 * i9) + (i14 * i9 * i10) + i12] = fArr[(i13 * i11) + (i12 * i10 * i11) + i14];
                    }
                }
            }
            return aVar2;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static BiometricPrompt.CryptoObject O(C0938V c0938v) {
        IdentityCredential identityCredential;
        if (c0938v == null) {
            return null;
        }
        Cipher cipher = (Cipher) c0938v.f13833b;
        if (cipher != null) {
            return y.b(cipher);
        }
        Signature signature = (Signature) c0938v.f13832a;
        if (signature != null) {
            return y.a(signature);
        }
        Mac mac = (Mac) c0938v.f13834c;
        if (mac != null) {
            return y.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) c0938v.f13835d) == null) {
            return null;
        }
        return t.z.a(identityCredential);
    }

    public static final void P(String str, String str2) {
        File p9 = p();
        if (p9 == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(p9, str));
            byte[] bytes = str2.getBytes(P7.a.f5348a);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static final void d(a x8, a b9) {
        if (O2.a.b(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            kotlin.jvm.internal.k.f(b9, "b");
            int[] iArr = x8.f2023a;
            int i9 = iArr[0];
            int i10 = iArr[1];
            int i11 = iArr[2];
            float[] fArr = x8.f2025c;
            float[] fArr2 = b9.f2025c;
            for (int i12 = 0; i12 < i9; i12++) {
                for (int i13 = 0; i13 < i10; i13++) {
                    for (int i14 = 0; i14 < i11; i14++) {
                        int i15 = (i13 * i11) + (i12 * i10 * i11) + i14;
                        fArr[i15] = fArr[i15] + fArr2[i14];
                    }
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, e.class);
        }
    }

    public static long[] e(long[]... jArr) {
        long j9 = 0;
        for (long[] jArr2 : jArr) {
            j9 += jArr2.length;
        }
        int i9 = (int) j9;
        i.i(j9 == ((long) i9), "the total number of elements (%s) in the arrays must fit in an int", j9);
        long[] jArr3 = new long[i9];
        int i10 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, i10, jArr4.length);
            i10 += jArr4.length;
        }
        return jArr3;
    }

    public static final a f(a[] aVarArr) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            int i9 = aVarArr[0].f2023a[0];
            int i10 = 0;
            for (a aVar : aVarArr) {
                i10 += aVar.f2023a[1];
            }
            a aVar2 = new a(new int[]{i9, i10});
            float[] fArr = aVar2.f2025c;
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = i11 * i10;
                for (a aVar3 : aVarArr) {
                    float[] fArr2 = aVar3.f2025c;
                    int i13 = aVar3.f2023a[1];
                    System.arraycopy(fArr2, i11 * i13, fArr, i12, i13);
                    i12 += i13;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static final a g(a x8, a w9) {
        a aVar;
        a aVar2 = null;
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            kotlin.jvm.internal.k.f(w9, "w");
            int[] iArr = x8.f2023a;
            int i9 = 0;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int[] iArr2 = w9.f2023a;
            int i13 = iArr2[0];
            int i14 = (i11 - i13) + 1;
            int i15 = iArr2[2];
            a aVar3 = new a(new int[]{i10, i14, i15});
            float[] fArr = x8.f2025c;
            float[] fArr2 = aVar3.f2025c;
            float[] fArr3 = w9.f2025c;
            int i16 = 0;
            while (i16 < i10) {
                int i17 = i9;
                while (i17 < i15) {
                    int i18 = i9;
                    while (i18 < i14) {
                        float f9 = 0.0f;
                        aVar = aVar2;
                        int i19 = i9;
                        while (i19 < i13) {
                            while (i9 < i12) {
                                try {
                                    f9 = (fArr[((i19 + i18) * i12) + (i11 * i12 * i16) + i9] * fArr3[(((i19 * i12) + i9) * i15) + i17]) + f9;
                                    i9++;
                                } catch (Throwable th) {
                                    th = th;
                                    O2.a.a(th, e.class);
                                    return aVar;
                                }
                            }
                            i19++;
                            i9 = 0;
                        }
                        fArr2[(i18 * i15) + (i14 * i15 * i16) + i17] = f9;
                        i18++;
                        aVar2 = aVar;
                        i9 = 0;
                    }
                    i17++;
                    i9 = 0;
                }
                i16++;
                i9 = 0;
            }
            return aVar3;
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
    }

    public static C0938V h() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder b9 = x.b("androidxBiometric", 3);
            x.d(b9);
            x.e(b9);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            x.c(keyGenerator, x.a(b9));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new C0938V(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e9) {
            Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e9);
            return null;
        }
    }

    public static C1156a i(JSONObject jSONObject) {
        if (jSONObject.getInt("version") > 1) {
            throw new m("Unknown AccessToken serialization format.");
        }
        String token = jSONObject.getString("token");
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray permissionsArray = jSONObject.getJSONArray("permissions");
        JSONArray declinedPermissionsArray = jSONObject.getJSONArray("declined_permissions");
        JSONArray optJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string = jSONObject.getString(ClimateForcast.SOURCE);
        kotlin.jvm.internal.k.e(string, "jsonObject.getString(SOURCE_KEY)");
        EnumC1160e valueOf = EnumC1160e.valueOf(string);
        String applicationId = jSONObject.getString("application_id");
        String userId = jSONObject.getString("user_id");
        Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
        String optString = jSONObject.optString("graph_domain", null);
        kotlin.jvm.internal.k.e(token, "token");
        kotlin.jvm.internal.k.e(applicationId, "applicationId");
        kotlin.jvm.internal.k.e(userId, "userId");
        kotlin.jvm.internal.k.e(permissionsArray, "permissionsArray");
        ArrayList E8 = N.E(permissionsArray);
        kotlin.jvm.internal.k.e(declinedPermissionsArray, "declinedPermissionsArray");
        return new C1156a(token, applicationId, userId, E8, N.E(declinedPermissionsArray), optJSONArray == null ? new ArrayList() : N.E(optJSONArray), valueOf, date, date2, date3, optString);
    }

    public static final void j(String str) {
        File p9 = p();
        if (p9 == null || str == null) {
            return;
        }
        new File(p9, str).delete();
    }

    public static final a k(a x8, a w9, a b9) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            kotlin.jvm.internal.k.f(w9, "w");
            kotlin.jvm.internal.k.f(b9, "b");
            int i9 = x8.f2023a[0];
            int i10 = b9.f2023a[0];
            a x9 = x(x8, w9);
            float[] fArr = b9.f2025c;
            float[] fArr2 = x9.f2025c;
            for (int i11 = 0; i11 < i9; i11++) {
                for (int i12 = 0; i12 < i10; i12++) {
                    int i13 = (i11 * i10) + i12;
                    fArr2[i13] = fArr2[i13] + fArr[i12];
                }
            }
            return x9;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static final a l(String[] strArr, a w9) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(w9, "w");
            int length = strArr.length;
            int i9 = w9.f2023a[1];
            a aVar = new a(new int[]{length, 128, i9});
            float[] fArr = aVar.f2025c;
            float[] fArr2 = w9.f2025c;
            for (int i10 = 0; i10 < length; i10++) {
                int[] d4 = f.f2051a.d(strArr[i10]);
                for (int i11 = 0; i11 < 128; i11++) {
                    System.arraycopy(fArr2, d4[i11] * i9, fArr, (i9 * i11) + (i9 * 128 * i10), i9);
                }
            }
            return aVar;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static final void m(a x8) {
        if (O2.a.b(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            int[] iArr = x8.f2023a;
            if (1 >= iArr.length) {
                return;
            }
            int length = iArr.length;
            int i9 = 1;
            for (int i10 = 1; i10 < length; i10++) {
                i9 *= x8.f2023a[i10];
            }
            int[] iArr2 = {x8.f2023a[0], i9};
            x8.f2023a = iArr2;
            int a2 = f.a(iArr2);
            float[] fArr = new float[a2];
            System.arraycopy(x8.f2025c, 0, fArr, 0, Math.min(x8.f2024b, a2));
            x8.f2025c = fArr;
            x8.f2024b = a2;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
        }
    }

    public static InterfaceC1575i n(InterfaceC1575i interfaceC1575i, InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        if (kotlin.jvm.internal.k.a(interfaceC1575i.getKey(), key)) {
            return interfaceC1575i;
        }
        return null;
    }

    public static C1156a o() {
        return C1159d.f15497f.n().f15501c;
    }

    public static final File p() {
        File file = new File(s.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static int q(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    public static boolean r() {
        C1156a c1156a = C1159d.f15497f.n().f15501c;
        return (c1156a == null || c1156a.a()) ? false : true;
    }

    public static boolean s(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static final boolean t(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        kotlin.jvm.internal.k.e(className, "element.className");
        if (p.D(className, "com.facebook")) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        kotlin.jvm.internal.k.e(className2, "element.className");
        return p.D(className2, "com.meta");
    }

    public static final boolean u(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement element : stackTrace) {
                kotlin.jvm.internal.k.e(element, "element");
                if (t(element)) {
                    String className = element.getClassName();
                    kotlin.jvm.internal.k.e(className, "element.className");
                    if (!p.D(className, "com.facebook.appevents.codeless")) {
                        String className2 = element.getClassName();
                        kotlin.jvm.internal.k.e(className2, "element.className");
                        if (!p.D(className2, "com.facebook.appevents.suggestedevents")) {
                            return true;
                        }
                    }
                    String methodName = element.getMethodName();
                    kotlin.jvm.internal.k.e(methodName, "element.methodName");
                    if (p.D(methodName, "onClick")) {
                        continue;
                    } else {
                        String methodName2 = element.getMethodName();
                        kotlin.jvm.internal.k.e(methodName2, "element.methodName");
                        if (p.D(methodName2, "onItemClick")) {
                            continue;
                        } else {
                            String methodName3 = element.getMethodName();
                            kotlin.jvm.internal.k.e(methodName3, "element.methodName");
                            if (!p.D(methodName3, "onTouch")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final a v(a x8, int i9) {
        a aVar;
        a aVar2 = null;
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            int[] iArr = x8.f2023a;
            int i10 = 0;
            int i11 = iArr[0];
            int i12 = iArr[1];
            int i13 = iArr[2];
            int i14 = (i12 - i9) + 1;
            a aVar3 = new a(new int[]{i11, i14, i13});
            float[] fArr = x8.f2025c;
            float[] fArr2 = aVar3.f2025c;
            int i15 = 0;
            while (i15 < i11) {
                int i16 = i10;
                while (i16 < i13) {
                    int i17 = i10;
                    while (i17 < i14) {
                        int i18 = i17 * i13;
                        int i19 = (i15 * i14 * i13) + i18 + i16;
                        int i20 = (i15 * i12 * i13) + i18 + i16;
                        fArr2[i19] = Float.MIN_VALUE;
                        int i21 = i10;
                        while (i21 < i9) {
                            aVar = aVar2;
                            try {
                                fArr2[i19] = Math.max(fArr2[i19], fArr[(i21 * i13) + i20]);
                                i21++;
                                aVar2 = aVar;
                            } catch (Throwable th) {
                                th = th;
                                O2.a.a(th, e.class);
                                return aVar;
                            }
                        }
                        i17++;
                        i10 = 0;
                    }
                    i16++;
                    i10 = 0;
                }
                i15++;
                i10 = 0;
            }
            return aVar3;
        } catch (Throwable th2) {
            th = th2;
            aVar = aVar2;
        }
    }

    public static k w(InterfaceC1575i interfaceC1575i, InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        return kotlin.jvm.internal.k.a(interfaceC1575i.getKey(), key) ? l.f18074a : interfaceC1575i;
    }

    public static final a x(a x8, a w9) {
        if (O2.a.b(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(x8, "x");
            kotlin.jvm.internal.k.f(w9, "w");
            int i9 = x8.f2023a[0];
            int[] iArr = w9.f2023a;
            int i10 = iArr[0];
            int i11 = iArr[1];
            a aVar = new a(new int[]{i9, i11});
            float[] fArr = x8.f2025c;
            float[] fArr2 = w9.f2025c;
            float[] fArr3 = aVar.f2025c;
            for (int i12 = 0; i12 < i9; i12++) {
                for (int i13 = 0; i13 < i11; i13++) {
                    int i14 = (i12 * i11) + i13;
                    fArr3[i14] = 0.0f;
                    for (int i15 = 0; i15 < i10; i15++) {
                        fArr3[i14] = (fArr[(i12 * i10) + i15] * fArr2[(i15 * i11) + i13]) + fArr3[i14];
                    }
                }
            }
            return aVar;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static C y(String str, FirebaseAuth firebaseAuth) {
        D.d(str);
        D.g(firebaseAuth);
        if (!"facebook.com".equals(str) || zzagd.zza(firebaseAuth.f10922a)) {
            return new C(str, firebaseAuth);
        }
        throw new IllegalArgumentException("Sign in with Facebook is not supported via this method; the Facebook TOS dictate that you must use the Facebook Android SDK for Facebook login.");
    }

    public abstract void A(Typeface typeface, boolean z8);

    public abstract void z(int i9);

    @Override // U.Q
    public void b() {
    }

    @Override // U.Q
    public void c() {
    }
}
