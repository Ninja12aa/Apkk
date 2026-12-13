package o4;

import P7.p;
import a1.C0355g;
import a7.C0363a;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import java.security.Key;
import java.security.KeyStore;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.tika.utils.StringUtils;
import p7.AbstractC1072J;
import p7.C1076N;
import p7.C1081e;
import p7.C1083g;
import p7.EnumC1074L;
import p7.InterfaceC1082f;
import q.C1137t;
import q.Q;
import t.t;
import w0.AbstractC1404c;

/* renamed from: o4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1035e implements p4.c, InterfaceC1082f {

    /* renamed from: a, reason: collision with root package name */
    public Object f14637a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14638b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14639c;

    public /* synthetic */ C1035e(Object obj, Object obj2, Object obj3) {
        this.f14637a = obj;
        this.f14638b = obj2;
        this.f14639c = obj3;
    }

    public static C1035e z(Context context, AttributeSet attributeSet, int[] iArr, int i9) {
        return new C1035e(context, context.obtainStyledAttributes(attributeSet, iArr, i9, 0));
    }

    public void A() {
        ((TypedArray) this.f14638b).recycle();
    }

    @Override // p7.InterfaceC1082f
    public void a(String str, List list, C1083g c1083g) {
        p(c1083g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((C0355g) this.f14639c).c(list))).apply();
    }

    @Override // p7.InterfaceC1082f
    public List b(List list, C1083g c1083g) {
        Map<String, ?> all = p(c1083g).getAll();
        kotlin.jvm.internal.k.e(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            kotlin.jvm.internal.k.e(key, "<get-key>(...)");
            if (AbstractC1072J.b(key, entry.getValue(), list != null ? y7.g.g0(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return y7.g.c0(linkedHashMap.keySet());
    }

    @Override // p7.InterfaceC1082f
    public Map c(List list, C1083g c1083g) {
        Object value;
        Map<String, ?> all = p(c1083g).getAll();
        kotlin.jvm.internal.k.e(all, "getAll(...)");
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (AbstractC1072J.b(entry.getKey(), entry.getValue(), list != null ? y7.g.g0(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object c3 = AbstractC1072J.c(value, (C0355g) this.f14639c);
                kotlin.jvm.internal.k.d(c3, "null cannot be cast to non-null type kotlin.Any");
                hashMap.put(key, c3);
            }
        }
        return hashMap;
    }

    @Override // p7.InterfaceC1082f
    public void d(String str, String str2, C1083g c1083g) {
        p(c1083g).edit().putString(str, str2).apply();
    }

    @Override // p7.InterfaceC1082f
    public void e(String str, boolean z8, C1083g c1083g) {
        p(c1083g).edit().putBoolean(str, z8).apply();
    }

    @Override // p7.InterfaceC1082f
    public Boolean f(String str, C1083g c1083g) {
        SharedPreferences p9 = p(c1083g);
        if (p9.contains(str)) {
            return Boolean.valueOf(p9.getBoolean(str, true));
        }
        return null;
    }

    @Override // p7.InterfaceC1082f
    public String g(String str, C1083g c1083g) {
        SharedPreferences p9 = p(c1083g);
        if (p9.contains(str)) {
            return p9.getString(str, StringUtils.EMPTY);
        }
        return null;
    }

    @Override // p7.InterfaceC1082f
    public ArrayList h(String str, C1083g c1083g) {
        List list;
        SharedPreferences p9 = p(c1083g);
        if (!p9.contains(str)) {
            return null;
        }
        String string = p9.getString(str, StringUtils.EMPTY);
        kotlin.jvm.internal.k.c(string);
        if (!p.D(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || p.D(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") || (list = (List) AbstractC1072J.c(p9.getString(str, StringUtils.EMPTY), (C0355g) this.f14639c)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p7.InterfaceC1082f
    public void i(String str, long j9, C1083g c1083g) {
        p(c1083g).edit().putLong(str, j9).apply();
    }

    @Override // p7.InterfaceC1082f
    public void j(String str, String str2, C1083g c1083g) {
        p(c1083g).edit().putString(str, str2).apply();
    }

    @Override // p7.InterfaceC1082f
    public Double k(String str, C1083g c1083g) {
        SharedPreferences p9 = p(c1083g);
        if (!p9.contains(str)) {
            return null;
        }
        Object c3 = AbstractC1072J.c(p9.getString(str, StringUtils.EMPTY), (C0355g) this.f14639c);
        kotlin.jvm.internal.k.d(c3, "null cannot be cast to non-null type kotlin.Double");
        return (Double) c3;
    }

    @Override // p7.InterfaceC1082f
    public C1076N l(String str, C1083g c1083g) {
        SharedPreferences p9 = p(c1083g);
        if (!p9.contains(str)) {
            return null;
        }
        String string = p9.getString(str, StringUtils.EMPTY);
        kotlin.jvm.internal.k.c(string);
        return p.D(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") ? new C1076N(string, EnumC1074L.f15013d) : p.D(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C1076N(null, EnumC1074L.f15012c) : new C1076N(null, EnumC1074L.f15014e);
    }

    @Override // p7.InterfaceC1082f
    public void m(String str, double d4, C1083g c1083g) {
        p(c1083g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d4).apply();
    }

    @Override // p7.InterfaceC1082f
    public Long n(String str, C1083g c1083g) {
        long j9;
        SharedPreferences p9 = p(c1083g);
        if (!p9.contains(str)) {
            return null;
        }
        try {
            j9 = p9.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j9 = p9.getInt(str, 0);
        }
        return Long.valueOf(j9);
    }

    @Override // p7.InterfaceC1082f
    public void o(List list, C1083g c1083g) {
        SharedPreferences p9 = p(c1083g);
        SharedPreferences.Editor edit = p9.edit();
        kotlin.jvm.internal.k.e(edit, "edit(...)");
        Map<String, ?> all = p9.getAll();
        kotlin.jvm.internal.k.e(all, "getAll(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (AbstractC1072J.b(str, all.get(str), list != null ? y7.g.g0(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.k.e(next, "next(...)");
            edit.remove((String) next);
        }
        edit.apply();
    }

    public SharedPreferences p(C1083g c1083g) {
        String str = c1083g.f15031a;
        Context context = (Context) this.f14638b;
        if (str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            kotlin.jvm.internal.k.c(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        kotlin.jvm.internal.k.c(sharedPreferences2);
        return sharedPreferences2;
    }

    public byte[] q(byte[] bArr) {
        int x8 = x();
        byte[] bArr2 = new byte[x8];
        ((SecureRandom) this.f14638b).nextBytes(bArr2);
        AlgorithmParameterSpec y8 = y(bArr2);
        Key key = (Key) this.f14639c;
        Cipher cipher = (Cipher) this.f14637a;
        cipher.init(1, key, y8);
        byte[] doFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[doFinal.length + x8];
        System.arraycopy(bArr2, 0, bArr3, 0, x8);
        System.arraycopy(doFinal, 0, bArr3, x8, doFinal.length);
        return bArr3;
    }

    public String r() {
        return "VGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    }

    public Cipher s() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public ColorStateList t(int i9) {
        int resourceId;
        ColorStateList c3;
        TypedArray typedArray = (TypedArray) this.f14638b;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (c3 = J.d.c((Context) this.f14637a, resourceId)) == null) ? typedArray.getColorStateList(i9) : c3;
    }

    public Drawable u(int i9) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f14638b;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0) ? typedArray.getDrawable(i9) : AbstractC1404c.l((Context) this.f14637a, resourceId);
    }

    public Drawable v(int i9) {
        int resourceId;
        Drawable d4;
        if (!((TypedArray) this.f14638b).hasValue(i9) || (resourceId = ((TypedArray) this.f14638b).getResourceId(i9, 0)) == 0) {
            return null;
        }
        C1137t a2 = C1137t.a();
        Context context = (Context) this.f14637a;
        synchronized (a2) {
            d4 = a2.f15377a.d(context, resourceId, true);
        }
        return d4;
    }

    public Typeface w(int i9, int i10, Q q4) {
        int resourceId = ((TypedArray) this.f14638b).getResourceId(i9, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f14639c) == null) {
            this.f14639c = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f14639c;
        ThreadLocal threadLocal = K.k.f4012a;
        Context context = (Context) this.f14637a;
        if (context.isRestricted()) {
            return null;
        }
        return K.k.b(context, resourceId, typedValue, i10, q4, true, false);
    }

    public int x() {
        return 16;
    }

    public AlgorithmParameterSpec y(byte[] bArr) {
        return new IvParameterSpec(bArr);
    }

    @Override // p4.c
    public Object zza() {
        return new C1034d((C1041k) ((p4.c) this.f14637a).zza(), (C1033c) ((p4.c) this.f14638b).zza(), ((u3.k) ((C0363a) this.f14639c).f8461b).f16552a);
    }

    public C1035e(Context context, l5.g gVar) {
        this.f14638b = new SecureRandom();
        String r9 = r();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSecureKeyStorage", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String string = sharedPreferences.getString(r9, null);
        this.f14637a = s();
        if (string != null) {
            try {
                this.f14639c = gVar.y(Base64.decode(string, 0));
                return;
            } catch (Exception e9) {
                Log.e("StorageCipher18Impl", "unwrap key failed", e9);
            }
        }
        byte[] bArr = new byte[16];
        ((SecureRandom) this.f14638b).nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f14639c = secretKeySpec;
        gVar.getClass();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) gVar.f14178b;
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate == null) {
            throw new Exception(U4.e.h("No certificate found under alias: ", str));
        }
        PublicKey publicKey = certificate.getPublicKey();
        if (publicKey == null) {
            throw new Exception(U4.e.h("No key found under alias: ", str));
        }
        Cipher m = gVar.m();
        m.init(3, publicKey, gVar.g());
        edit.putString(r9, Base64.encodeToString(m.wrap(secretKeySpec), 0));
        edit.apply();
    }

    public C1035e(Context context, TypedArray typedArray) {
        this.f14637a = context;
        this.f14638b = typedArray;
    }

    public C1035e(t tVar) {
        this.f14639c = tVar;
    }

    public C1035e(Z6.f messenger, Context context, C0355g c0355g) {
        kotlin.jvm.internal.k.f(messenger, "messenger");
        kotlin.jvm.internal.k.f(context, "context");
        this.f14637a = messenger;
        this.f14638b = context;
        this.f14639c = c0355g;
        try {
            InterfaceC1082f.f15030q.getClass();
            C1081e.b(messenger, this, "shared_preferences");
        } catch (Exception e9) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e9);
        }
    }
}
