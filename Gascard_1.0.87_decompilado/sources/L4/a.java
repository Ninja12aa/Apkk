package L4;

import B.A;
import B.AbstractC0025m0;
import B.C;
import B.C0031t;
import B.C0032u;
import B.C0036y;
import B.D;
import B.InterfaceC0030s;
import B.L0;
import B.n0;
import G5.i;
import H.AbstractC0064a0;
import H.AbstractC0112z;
import H.C0067c;
import H.C0077h;
import H.C0110y;
import H.E;
import H.H;
import H.M;
import H.Z0;
import L.g;
import N0.h;
import O2.AbstractC0379w5;
import O2.F6;
import O2.M0;
import O3.y;
import U2.f;
import V.e;
import a2.C0667h;
import a2.C0668i;
import a2.C0669j;
import a2.k;
import a2.p;
import a2.t;
import a2.u;
import a2.w;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.Trace;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC0722u;
import b2.l;
import b2.n;
import c2.C0770a;
import c2.C0774e;
import c2.EnumC0772c;
import c2.InterfaceC0775f;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e2.C0919a;
import e3.InterfaceC0922a;
import e3.m;
import f3.AbstractC0949a;
import i2.C1047b;
import i2.InterfaceC1048c;
import i2.InterfaceC1049d;
import io.flutter.plugins.googlemaps.C1081j;
import io.sentry.SentryEvent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import k2.InterfaceC1369a;
import k3.C1370a;
import m0.AbstractC1394c;
import n.H0;
import q2.C1567k;
import t5.AbstractC1730i;
import u.C1753m;
import v2.o;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Context f1917a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1918b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1919c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1920d;

    /* renamed from: f, reason: collision with root package name */
    public Object f1922f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1923g;

    /* renamed from: h, reason: collision with root package name */
    public Object f1924h;

    /* renamed from: e, reason: collision with root package name */
    public Object f1921e = new Q3.c(6, this);

    /* renamed from: i, reason: collision with root package name */
    public Object f1925i = new ArrayList();

    public a(f fVar, Context context, GoogleMapOptions googleMapOptions) {
        this.f1922f = fVar;
        this.f1917a = context;
        this.f1924h = googleMapOptions;
    }

    public static final C0110y a(a aVar, C0032u c0032u) {
        Iterator it = c0032u.f317a.iterator();
        i.e("iterator(...)", it);
        while (it.hasNext()) {
            Object next = it.next();
            i.e("next(...)", next);
            C0077h c0077h = InterfaceC0030s.f303a;
            if (!i.a(c0077h, c0077h)) {
                synchronized (AbstractC0064a0.f1272a) {
                }
                i.c(aVar.f1917a);
            }
        }
        return AbstractC0112z.f1382a;
    }

    public static final void b(a aVar, int i6) {
        int i7;
        boolean z3;
        A a6 = (A) aVar.f1923g;
        if (a6 != null) {
            C1753m c1753m = a6.f68g;
            if (c1753m != null) {
                C1931a c1931a = c1753m.f13316b;
                synchronized (c1931a.f14141a) {
                    try {
                        int i8 = c1931a.f14147g;
                        if (i6 == i8) {
                            return;
                        }
                        c1931a.f14147g = i6;
                        ArrayList arrayList = new ArrayList(c1931a.f14143c);
                        if (i8 == 2 && i6 != 2) {
                            c1931a.f14146f.clear();
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            M m6 = (M) it.next();
                            synchronized (m6.f1196b) {
                                boolean z4 = true;
                                if (i6 == 2) {
                                    i7 = 2;
                                } else {
                                    i7 = 1;
                                }
                                m6.f1197c = i7;
                                if (i8 != 2 && i6 == 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (i8 != 2 || i6 == 2) {
                                    z4 = false;
                                }
                                if (z3 || z4) {
                                    m6.b();
                                }
                            }
                        }
                        return;
                    } finally {
                    }
                }
            }
            throw new IllegalStateException("CameraX not initialized yet.");
        }
    }

    public static V.b c(a aVar, InterfaceC0722u interfaceC0722u, C0032u c0032u, n0 n0Var) {
        V.b bVar;
        Collection unmodifiableCollection;
        boolean contains;
        D d6 = D.f99Q;
        Trace.beginSection(AbstractC0379w5.d("CX:bindToLifecycle-internal"));
        try {
            M0.a();
            A a6 = (A) aVar.f1923g;
            i.c(a6);
            E c6 = c0032u.c(a6.f62a.c());
            i.e("select(...)", c6);
            c6.l(true);
            C0067c i6 = aVar.i(c0032u);
            C0077h c0077h = ((C0110y) i6.f1277c).f1380H;
            i.e("getCompatibilityId(...)", c0077h);
            String d7 = i6.f1278a.d();
            i.e("getCameraId(...)", d7);
            C0031t c0031t = new C0031t(AbstractC1730i.e(d7), c0077h);
            e eVar = (e) aVar.f1922f;
            synchronized (eVar.f4548a) {
                bVar = (V.b) eVar.f4549b.get(new V.a(System.identityHashCode(interfaceC0722u), c0031t));
            }
            e eVar2 = (e) aVar.f1922f;
            synchronized (eVar2.f4548a) {
                unmodifiableCollection = Collections.unmodifiableCollection(eVar2.f4549b.values());
            }
            for (L0 l02 : (List) n0Var.f275d) {
                for (Object obj : unmodifiableCollection) {
                    i.e("next(...)", obj);
                    V.b bVar2 = (V.b) obj;
                    synchronized (bVar2.f4538H) {
                        contains = ((ArrayList) bVar2.f4540M.x()).contains(l02);
                    }
                    if (contains && !i.a(bVar2.i(), interfaceC0722u)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{l02}, 1)));
                    }
                }
            }
            if (bVar == null) {
                e eVar3 = (e) aVar.f1922f;
                A a7 = (A) aVar.f1923g;
                i.c(a7);
                y yVar = a7.f71k;
                if (yVar != null) {
                    bVar = eVar3.b(interfaceC0722u, new g(c6, null, i6, null, d6, d6, (C1931a) yVar.f3285L, (io.sentry.internal.debugmeta.b) yVar.f3287Q, (Z0) yVar.f3286M));
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            if (!((List) n0Var.f275d).isEmpty()) {
                e eVar4 = (e) aVar.f1922f;
                A a8 = (A) aVar.f1923g;
                i.c(a8);
                C1753m c1753m = a8.f68g;
                if (c1753m != null) {
                    eVar4.a(bVar, n0Var, c1753m.f13316b);
                    ((HashSet) aVar.f1925i).add(new V.a(System.identityHashCode(interfaceC0722u), c0031t));
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            return bVar;
        } finally {
            Trace.endSection();
        }
    }

    public static void o(f fVar) {
        s2.e eVar = s2.e.f12777d;
        Context context = fVar.getContext();
        int c6 = eVar.c(context, s2.f.f12778a);
        String c7 = o.c(context, c6);
        String b6 = o.b(context, c6);
        LinearLayout linearLayout = new LinearLayout(fVar.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        fVar.addView(linearLayout);
        TextView textView = new TextView(fVar.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c7);
        linearLayout.addView(textView);
        Intent b7 = eVar.b(c6, context, null);
        if (b7 != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(b6);
            linearLayout.addView(button);
            button.setOnClickListener(new F2.d(context, b7));
        }
    }

    public void d(SharedPreferences sharedPreferences, N0.f fVar) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains((String) this.f1919c)) {
                    String f2 = f((String) value);
                    N0.b bVar = (N0.b) fVar.edit();
                    bVar.putString(key, f2);
                    bVar.apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            ((com.it_nomads.fluttersecurestorage.ciphers.e) this.f1924h).getClass();
            edit.remove("FlutterSecureSAlgorithmKey");
            edit.remove("FlutterSecureSAlgorithmStorage");
            edit.apply();
        } catch (Exception e5) {
            Log.e("SecureStorageAndroid", "Data migration failed", e5);
        }
    }

    public void e(C c6) {
        boolean z3;
        Trace.beginSection(AbstractC0379w5.d("CX:configureInstanceInternal"));
        try {
            synchronized (this.f1918b) {
                if (((V.c) this.f1919c) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC1394c.f("CameraX has already been configured. To use a different configuration, shutdown() must be called.", z3);
                this.f1919c = new V.c(c6);
            }
        } finally {
            Trace.endSection();
        }
    }

    public String f(String str) {
        if (str == null) {
            return null;
        }
        byte[] decode = Base64.decode(str, 0);
        C1567k c1567k = (C1567k) this.f1923g;
        int q6 = c1567k.q();
        byte[] bArr = new byte[q6];
        System.arraycopy(decode, 0, bArr, 0, q6);
        AlgorithmParameterSpec s6 = c1567k.s(bArr);
        int length = decode.length - c1567k.q();
        byte[] bArr2 = new byte[length];
        System.arraycopy(decode, q6, bArr2, 0, length);
        Cipher cipher = (Cipher) c1567k.f12438L;
        cipher.init(2, (Key) c1567k.f12440Q, s6);
        return new String(cipher.doFinal(bArr2), (Charset) this.f1918b);
    }

    public void g() {
        h();
        Context context = this.f1917a;
        SharedPreferences sharedPreferences = context.getSharedPreferences((String) this.f1920d, 0);
        if (((C1567k) this.f1923g) == null) {
            try {
                k(sharedPreferences);
            } catch (Exception e5) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e5);
            }
        }
        if (j()) {
            try {
                N0.f l4 = l(context);
                this.f1922f = l4;
                d(sharedPreferences, l4);
                return;
            } catch (Exception e6) {
                Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e6);
                this.f1922f = sharedPreferences;
                this.f1925i = Boolean.TRUE;
                return;
            }
        }
        this.f1922f = sharedPreferences;
    }

    public void h() {
        if (((Map) this.f1921e).containsKey("sharedPreferencesName") && !((String) ((Map) this.f1921e).get("sharedPreferencesName")).isEmpty()) {
            this.f1920d = (String) ((Map) this.f1921e).get("sharedPreferencesName");
        }
        if (((Map) this.f1921e).containsKey("preferencesKeyPrefix") && !((String) ((Map) this.f1921e).get("preferencesKeyPrefix")).isEmpty()) {
            this.f1919c = (String) ((Map) this.f1921e).get("preferencesKeyPrefix");
        }
    }

    public C0067c i(C0032u c0032u) {
        Object obj;
        Trace.beginSection(AbstractC0379w5.d("CX:getCameraInfo"));
        try {
            A a6 = (A) this.f1923g;
            i.c(a6);
            H.C m6 = c0032u.c(a6.f62a.c()).m();
            i.e("getCameraInfoInternal(...)", m6);
            C0110y a7 = a(this, c0032u);
            String d6 = m6.d();
            i.e("getCameraId(...)", d6);
            C0031t c0031t = new C0031t(AbstractC1730i.e(d6), a7.f1380H);
            synchronized (this.f1918b) {
                obj = ((HashMap) this.f1924h).get(c0031t);
                if (obj == null) {
                    obj = new C0067c(m6, a7);
                    ((HashMap) this.f1924h).put(c0031t, obj);
                }
            }
            return (C0067c) obj;
        } finally {
            Trace.endSection();
        }
    }

    public boolean j() {
        if (((Boolean) this.f1925i).booleanValue() || !((Map) this.f1921e).containsKey("encryptedSharedPreferences") || !((Map) this.f1921e).get("encryptedSharedPreferences").equals("true")) {
            return false;
        }
        return true;
    }

    public void k(SharedPreferences sharedPreferences) {
        Context context = this.f1917a;
        this.f1924h = new com.it_nomads.fluttersecurestorage.ciphers.e(sharedPreferences, (Map) this.f1921e);
        if (j()) {
            this.f1923g = ((com.it_nomads.fluttersecurestorage.ciphers.e) this.f1924h).b(context);
            return;
        }
        com.it_nomads.fluttersecurestorage.ciphers.e eVar = (com.it_nomads.fluttersecurestorage.ciphers.e) this.f1924h;
        com.it_nomads.fluttersecurestorage.ciphers.a aVar = eVar.f7105a;
        com.it_nomads.fluttersecurestorage.ciphers.d dVar = eVar.f7108d;
        com.it_nomads.fluttersecurestorage.ciphers.a aVar2 = eVar.f7107c;
        if (aVar == aVar2 && eVar.f7106b == dVar) {
            this.f1923g = eVar.a(context);
            return;
        }
        try {
            this.f1923g = eVar.b(context);
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains((String) this.f1919c)) {
                    hashMap.put(key, f((String) value));
                }
            }
            this.f1923g = eVar.a(context);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            for (Map.Entry entry2 : hashMap.entrySet()) {
                edit.putString((String) entry2.getKey(), Base64.encodeToString(((C1567k) this.f1923g).k(((String) entry2.getValue()).getBytes((Charset) this.f1918b)), 0));
            }
            edit.putString("FlutterSecureSAlgorithmKey", aVar2.name());
            edit.putString("FlutterSecureSAlgorithmStorage", dVar.name());
            edit.apply();
        } catch (Exception e5) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e5);
            this.f1923g = eVar.b(context);
        }
    }

    public N0.f l(Context context) {
        m c6;
        m c7;
        context.getApplicationContext();
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(RecognitionOptions.QR_CODE).build();
        if ("_androidx_security_master_key_".equals(N0.g.a(build))) {
            if (build != null) {
                if (h.AES256_GCM == null) {
                    build = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(RecognitionOptions.QR_CODE).build();
                }
                if (build != null) {
                    Object obj = N0.i.f2202a;
                    if (build.getKeySize() == 256) {
                        if (Arrays.equals(build.getBlockModes(), new String[]{"GCM"})) {
                            if (build.getPurposes() == 3) {
                                if (Arrays.equals(build.getEncryptionPaddings(), new String[]{"NoPadding"})) {
                                    if (build.isUserAuthenticationRequired() && build.getUserAuthenticationValidityDurationSeconds() < 1) {
                                        throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
                                    }
                                    synchronized (N0.i.f2202a) {
                                        String keystoreAlias = build.getKeystoreAlias();
                                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                                        keyStore.load(null);
                                        if (!keyStore.containsAlias(keystoreAlias)) {
                                            try {
                                                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                                                keyGenerator.init(build);
                                                keyGenerator.generateKey();
                                            } catch (ProviderException e5) {
                                                throw new GeneralSecurityException(e5.getMessage(), e5);
                                            }
                                        }
                                    }
                                    String keystoreAlias2 = build.getKeystoreAlias();
                                    String str = (String) this.f1920d;
                                    N0.d dVar = N0.d.AES256_SIV;
                                    N0.e eVar = N0.e.AES256_GCM;
                                    j3.e.a();
                                    AbstractC0949a.a();
                                    Context applicationContext = context.getApplicationContext();
                                    H0 h0 = new H0();
                                    h0.f11852Y = dVar.a();
                                    if (applicationContext != null) {
                                        h0.f11847H = applicationContext;
                                        h0.f11848L = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
                                        h0.f11849M = str;
                                        String C6 = AbstractC0025m0.C("android-keystore://", keystoreAlias2);
                                        if (C6.startsWith("android-keystore://")) {
                                            h0.f11850Q = C6;
                                            C1370a d6 = h0.d();
                                            synchronized (d6) {
                                                c6 = d6.f11420a.c();
                                            }
                                            H0 h02 = new H0();
                                            h02.f11852Y = eVar.a();
                                            h02.f11847H = applicationContext;
                                            h02.f11848L = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
                                            h02.f11849M = str;
                                            String C7 = AbstractC0025m0.C("android-keystore://", keystoreAlias2);
                                            if (C7.startsWith("android-keystore://")) {
                                                h02.f11850Q = C7;
                                                C1370a d7 = h02.d();
                                                synchronized (d7) {
                                                    c7 = d7.f11420a.c();
                                                }
                                                return new N0.f(str, applicationContext.getSharedPreferences(str, 0), (InterfaceC0922a) c7.L(InterfaceC0922a.class), (e3.d) c6.L(e3.d.class));
                                            }
                                            throw new IllegalArgumentException("key URI must start with android-keystore://");
                                        }
                                        throw new IllegalArgumentException("key URI must start with android-keystore://");
                                    }
                                    throw new IllegalArgumentException("need an Android context");
                                }
                                throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(build.getEncryptionPaddings()));
                            }
                            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + build.getPurposes());
                        }
                        throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(build.getBlockModes()));
                    }
                    throw new IllegalArgumentException("invalid key size, want 256 bits got " + build.getKeySize() + " bits");
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (_androidx_security_master_key_ vs " + N0.g.a(build));
    }

    /* JADX WARN: Type inference failed for: r14v14, types: [u.f0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, n.H0] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object, n.H0] */
    public void m(b2.i iVar, int i6) {
        byte[] bArr;
        long j;
        C0770a c0770a;
        String str;
        H j6;
        String str2;
        Integer num;
        String str3;
        H0 h0;
        long longValue;
        String str4;
        final a aVar = this;
        final b2.i iVar2 = iVar;
        byte[] bArr2 = iVar2.f6207b;
        j2.c cVar = (j2.c) aVar.f1922f;
        InterfaceC0775f a6 = ((C0774e) aVar.f1918b).a(iVar2.f6206a);
        if (EnumC0772c.OK != null) {
            long j7 = 0;
            while (true) {
                final int i7 = 0;
                j2.b bVar = new j2.b(aVar) { // from class: h2.f

                    /* renamed from: L, reason: collision with root package name */
                    public final /* synthetic */ L4.a f7667L;

                    {
                        this.f7667L = aVar;
                    }

                    @Override // j2.b
                    public final Object e() {
                        Boolean bool;
                        switch (i7) {
                            case 0:
                                b2.i iVar3 = iVar2;
                                i2.h hVar = (i2.h) ((InterfaceC1049d) this.f7667L.f1919c);
                                SQLiteDatabase a7 = hVar.a();
                                a7.beginTransaction();
                                try {
                                    Long b6 = i2.h.b(a7, iVar3);
                                    if (b6 == null) {
                                        bool = Boolean.FALSE;
                                    } else {
                                        Cursor rawQuery = hVar.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b6.toString()});
                                        try {
                                            Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                            rawQuery.close();
                                            bool = valueOf;
                                        } catch (Throwable th) {
                                            rawQuery.close();
                                            throw th;
                                        }
                                    }
                                    a7.setTransactionSuccessful();
                                    return bool;
                                } finally {
                                    a7.endTransaction();
                                }
                            default:
                                i2.h hVar2 = (i2.h) ((InterfaceC1049d) this.f7667L.f1919c);
                                hVar2.getClass();
                                return (Iterable) hVar2.c(new A.h(hVar2, 16, iVar2));
                        }
                    }
                };
                i2.h hVar = (i2.h) cVar;
                if (((Boolean) hVar.t(bVar)).booleanValue()) {
                    final int i8 = 1;
                    Iterable iterable = (Iterable) hVar.t(new j2.b(aVar) { // from class: h2.f

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ L4.a f7667L;

                        {
                            this.f7667L = aVar;
                        }

                        @Override // j2.b
                        public final Object e() {
                            Boolean bool;
                            switch (i8) {
                                case 0:
                                    b2.i iVar3 = iVar2;
                                    i2.h hVar2 = (i2.h) ((InterfaceC1049d) this.f7667L.f1919c);
                                    SQLiteDatabase a7 = hVar2.a();
                                    a7.beginTransaction();
                                    try {
                                        Long b6 = i2.h.b(a7, iVar3);
                                        if (b6 == null) {
                                            bool = Boolean.FALSE;
                                        } else {
                                            Cursor rawQuery = hVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b6.toString()});
                                            try {
                                                Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                                rawQuery.close();
                                                bool = valueOf;
                                            } catch (Throwable th) {
                                                rawQuery.close();
                                                throw th;
                                            }
                                        }
                                        a7.setTransactionSuccessful();
                                        return bool;
                                    } finally {
                                        a7.endTransaction();
                                    }
                                default:
                                    i2.h hVar22 = (i2.h) ((InterfaceC1049d) this.f7667L.f1919c);
                                    hVar22.getClass();
                                    return (Iterable) hVar22.c(new A.h(hVar22, 16, iVar2));
                            }
                        }
                    });
                    if (!iterable.iterator().hasNext()) {
                        return;
                    }
                    if (a6 == null) {
                        F6.a("Uploader", "Unknown backend for %s, deleting event batch for it...", iVar2);
                        c0770a = new C0770a(EnumC0772c.FATAL_ERROR, -1L);
                        bArr = bArr2;
                        j = j7;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C1047b) it.next()).f7722c);
                        }
                        String str5 = "proto";
                        if (bArr2 != null) {
                            InterfaceC1048c interfaceC1048c = (InterfaceC1048c) aVar.f1925i;
                            Objects.requireNonNull(interfaceC1048c);
                            C0919a c0919a = (C0919a) hVar.t(new C0036y(23, interfaceC1048c));
                            ?? obj = new Object();
                            obj.f13244Y = new HashMap();
                            obj.f13242Q = Long.valueOf(((InterfaceC1369a) aVar.f1923g).d());
                            obj.f13243X = Long.valueOf(((InterfaceC1369a) aVar.f1924h).d());
                            obj.f13239H = "GDT_CLIENT_METRICS";
                            Y1.c cVar2 = new Y1.c("proto");
                            c0919a.getClass();
                            C1567k c1567k = n.f6218a;
                            c1567k.getClass();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                c1567k.j(c0919a, byteArrayOutputStream);
                            } catch (IOException unused) {
                            }
                            obj.f13241M = new l(cVar2, byteArrayOutputStream.toByteArray());
                            arrayList.add(((Z1.b) a6).a(obj.d()));
                        }
                        Z1.b bVar2 = (Z1.b) a6;
                        HashMap hashMap = new HashMap();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            b2.h hVar2 = (b2.h) it2.next();
                            String str6 = hVar2.f6200a;
                            if (!hashMap.containsKey(str6)) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(hVar2);
                                hashMap.put(str6, arrayList2);
                            } else {
                                ((List) hashMap.get(str6)).add(hVar2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Map.Entry entry : hashMap.entrySet()) {
                            b2.h hVar3 = (b2.h) ((List) entry.getValue()).get(0);
                            w wVar = w.DEFAULT;
                            long d6 = bVar2.f5331f.d();
                            long d7 = bVar2.f5330e.d();
                            byte[] bArr3 = bArr2;
                            C0669j c0669j = new C0669j(p.ANDROID_FIREBASE, new C0667h(Integer.valueOf(hVar3.b("sdk-version")), hVar3.a("model"), hVar3.a("hardware"), hVar3.a("device"), hVar3.a("product"), hVar3.a("os-uild"), hVar3.a("manufacturer"), hVar3.a(SentryEvent.JsonKeys.FINGERPRINT), hVar3.a("locale"), hVar3.a("country"), hVar3.a("mcc_mnc"), hVar3.a("application_build")));
                            try {
                                num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                                str2 = null;
                            } catch (NumberFormatException unused2) {
                                str2 = (String) entry.getKey();
                                num = null;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            for (b2.h hVar4 : (List) entry.getValue()) {
                                l lVar = hVar4.f6202c;
                                long j8 = j7;
                                Y1.c cVar3 = lVar.f6215a;
                                byte[] bArr4 = lVar.f6216b;
                                if (cVar3.equals(new Y1.c(str5))) {
                                    ?? obj2 = new Object();
                                    obj2.f11850Q = bArr4;
                                    str3 = str5;
                                    h0 = obj2;
                                } else {
                                    str3 = str5;
                                    if (cVar3.equals(new Y1.c("json"))) {
                                        String str7 = new String(bArr4, Charset.forName("UTF-8"));
                                        ?? obj3 = new Object();
                                        obj3.f11851X = str7;
                                        h0 = obj3;
                                    } else {
                                        String c6 = F6.c("CctTransportBackend");
                                        if (Log.isLoggable(c6, 5)) {
                                            Log.w(c6, "Received event of unsupported encoding " + cVar3 + ". Skipping...");
                                        }
                                        j7 = j8;
                                        str5 = str3;
                                    }
                                }
                                h0.f11847H = Long.valueOf(hVar4.f6203d);
                                h0.f11849M = Long.valueOf(hVar4.f6204e);
                                String str8 = (String) hVar4.f6205f.get("tz-offset");
                                if (str8 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = Long.valueOf(str8).longValue();
                                }
                                h0.f11852Y = Long.valueOf(longValue);
                                h0.f11853Z = new a2.n(u.a(hVar4.b("net-type")), t.a(hVar4.b("mobile-subtype")));
                                Integer num2 = hVar4.f6201b;
                                if (num2 != null) {
                                    h0.f11848L = num2;
                                }
                                if (((Long) h0.f11847H) == null) {
                                    str4 = " eventTimeMs";
                                } else {
                                    str4 = "";
                                }
                                if (((Long) h0.f11849M) == null) {
                                    str4 = str4.concat(" eventUptimeMs");
                                }
                                if (((Long) h0.f11852Y) == null) {
                                    str4 = AbstractC0025m0.l(str4, " timezoneOffsetSeconds");
                                }
                                if (str4.isEmpty()) {
                                    arrayList4.add(new k(((Long) h0.f11847H).longValue(), (Integer) h0.f11848L, ((Long) h0.f11849M).longValue(), (byte[]) h0.f11850Q, (String) h0.f11851X, ((Long) h0.f11852Y).longValue(), (a2.n) h0.f11853Z));
                                    j7 = j8;
                                    str5 = str3;
                                } else {
                                    throw new IllegalStateException("Missing required properties:".concat(str4));
                                }
                            }
                            arrayList3.add(new a2.l(d6, d7, c0669j, num, str2, arrayList4, wVar));
                            bArr2 = bArr3;
                        }
                        bArr = bArr2;
                        j = j7;
                        C0668i c0668i = new C0668i(arrayList3);
                        URL url = bVar2.f5329d;
                        if (bArr != null) {
                            try {
                                Z1.a a7 = Z1.a.a(bArr);
                                str = a7.f5325b;
                                if (str == null) {
                                    str = null;
                                }
                                String str9 = a7.f5324a;
                                if (str9 != null) {
                                    url = Z1.b.b(str9);
                                }
                            } catch (IllegalArgumentException unused3) {
                                c0770a = new C0770a(EnumC0772c.FATAL_ERROR, -1L);
                            }
                        } else {
                            str = null;
                        }
                        try {
                            C1567k c1567k2 = new C1567k(url, c0668i, str, 23);
                            C0036y c0036y = new C0036y(21, bVar2);
                            int i9 = 5;
                            do {
                                j6 = c0036y.j(c1567k2);
                                URL url2 = (URL) j6.f1172c;
                                if (url2 != null) {
                                    F6.a("CctTransportBackend", "Following redirect to: %s", url2);
                                    c1567k2 = new C1567k(url2, (C0668i) c1567k2.f12439M, (String) c1567k2.f12440Q, 23);
                                } else {
                                    c1567k2 = null;
                                }
                                if (c1567k2 == null) {
                                    break;
                                } else {
                                    i9--;
                                }
                            } while (i9 >= 1);
                            int i10 = j6.f1170a;
                            if (i10 == 200) {
                                c0770a = new C0770a(EnumC0772c.OK, j6.f1171b);
                            } else {
                                if (i10 < 500 && i10 != 404) {
                                    if (i10 == 400) {
                                        c0770a = new C0770a(EnumC0772c.INVALID_PAYLOAD, -1L);
                                    } else {
                                        c0770a = new C0770a(EnumC0772c.FATAL_ERROR, -1L);
                                    }
                                }
                                c0770a = new C0770a(EnumC0772c.TRANSIENT_ERROR, -1L);
                            }
                        } catch (IOException e5) {
                            F6.b("CctTransportBackend", "Could not make request to the backend", e5);
                            c0770a = new C0770a(EnumC0772c.TRANSIENT_ERROR, -1L);
                        }
                    }
                    EnumC0772c enumC0772c = EnumC0772c.TRANSIENT_ERROR;
                    EnumC0772c enumC0772c2 = c0770a.f6420a;
                    if (enumC0772c2 == enumC0772c) {
                        hVar.t(new h2.g(this, iterable, iVar, j));
                        ((m) this.f1920d).S(iVar, i6 + 1, true);
                        return;
                    }
                    aVar = this;
                    iVar2 = iVar;
                    j7 = j;
                    hVar.t(new A.h(aVar, 14, iterable));
                    if (enumC0772c2 == EnumC0772c.OK) {
                        j7 = Math.max(j7, c0770a.f6421b);
                        if (bArr != null) {
                            hVar.t(new C0036y(25, aVar));
                        }
                    } else if (enumC0772c2 == EnumC0772c.INVALID_PAYLOAD) {
                        HashMap hashMap2 = new HashMap();
                        Iterator it3 = iterable.iterator();
                        while (it3.hasNext()) {
                            String str10 = ((C1047b) it3.next()).f7722c.f6200a;
                            if (!hashMap2.containsKey(str10)) {
                                hashMap2.put(str10, 1);
                            } else {
                                hashMap2.put(str10, Integer.valueOf(((Integer) hashMap2.get(str10)).intValue() + 1));
                            }
                        }
                        hVar.t(new A.h(aVar, 15, hashMap2));
                    }
                    bArr2 = bArr;
                } else {
                    hVar.t(new K.e(j7, aVar, iVar2));
                    return;
                }
            }
        } else {
            throw new NullPointerException("Null status");
        }
    }

    public HashMap n() {
        g();
        Map<String, ?> all = ((SharedPreferences) this.f1922f).getAll();
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains((String) this.f1919c)) {
                String replaceFirst = entry.getKey().replaceFirst(((String) this.f1919c) + '_', "");
                if (j()) {
                    hashMap.put(replaceFirst, (String) entry.getValue());
                } else {
                    hashMap.put(replaceFirst, f((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    public void p() {
        Trace.beginSection(AbstractC0379w5.d("CX:unbindAll"));
        try {
            M0.a();
            b(this, 0);
            ((e) this.f1922f).i((HashSet) this.f1925i);
        } finally {
            Trace.endSection();
        }
    }

    public void q(String str, String str2) {
        g();
        SharedPreferences.Editor edit = ((SharedPreferences) this.f1922f).edit();
        if (j()) {
            edit.putString(str, str2);
        } else {
            edit.putString(str, Base64.encodeToString(((C1567k) this.f1923g).k(str2.getBytes((Charset) this.f1918b)), 0));
        }
        edit.apply();
    }

    public void r(int i6) {
        while (!((LinkedList) this.f1920d).isEmpty() && ((F2.f) ((LinkedList) this.f1920d).getLast()).a() >= i6) {
            ((LinkedList) this.f1920d).removeLast();
        }
    }

    public void s(Bundle bundle, F2.f fVar) {
        if (((C1567k) this.f1918b) != null) {
            fVar.b();
            return;
        }
        if (((LinkedList) this.f1920d) == null) {
            this.f1920d = new LinkedList();
        }
        ((LinkedList) this.f1920d).add(fVar);
        if (bundle != null) {
            Bundle bundle2 = (Bundle) this.f1919c;
            if (bundle2 == null) {
                this.f1919c = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        this.f1923g = (Q3.c) this.f1921e;
        if (((C1567k) this.f1918b) == null) {
            try {
                Context context = this.f1917a;
                boolean z3 = U2.h.f4426a;
                synchronized (U2.h.class) {
                    U2.h.a(context, null, null);
                }
                V2.h t6 = V2.e.a(context, null).t(new F2.b(context), (GoogleMapOptions) this.f1924h);
                if (t6 != null) {
                    ((Q3.c) this.f1923g).A(new C1567k((f) this.f1922f, t6));
                    ArrayList arrayList = (ArrayList) this.f1925i;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((C1567k) this.f1918b).r((C1081j) it.next());
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            } catch (s2.g unused) {
            }
        }
    }
}
