package q;

import a1.C0355g;
import a3.InterfaceC0361b;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.HashSet;
import java.util.concurrent.Executor;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class f1 implements W6.b, InterfaceC0361b {

    /* renamed from: a, reason: collision with root package name */
    public Object f15288a = null;

    /* renamed from: b, reason: collision with root package name */
    public Object f15289b = null;

    /* renamed from: c, reason: collision with root package name */
    public Object f15290c = null;

    /* renamed from: d, reason: collision with root package name */
    public Object f15291d = null;

    /* renamed from: e, reason: collision with root package name */
    public Object f15292e = null;

    /* renamed from: f, reason: collision with root package name */
    public Object f15293f = null;

    /* renamed from: t, reason: collision with root package name */
    public Object f15294t;

    public static byte[] e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
            if (string == null) {
                return null;
            }
            return AbstractC1404c.e(string);
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(B2.v.k("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    public static C4.f f(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            N4.g0 D8 = N4.g0.D(byteArrayInputStream, C0600p.a());
            byteArrayInputStream.close();
            return new C4.f((N4.d0) ((N4.g0) s3.k.A(D8).f16021b).v(), 3);
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public void a(Z6.t tVar) {
        ((HashSet) this.f15291d).add(tVar);
    }

    public void b(Z6.v vVar) {
        ((HashSet) this.f15290c).add(vVar);
    }

    public synchronized I4.a c() {
        I4.a aVar;
        try {
            if (((String) this.f15289b) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            synchronized (I4.a.f3249b) {
                try {
                    byte[] e9 = e((Context) this.f15288a, (String) this.f15289b, (String) this.f15290c);
                    if (e9 == null) {
                        if (((String) this.f15291d) != null) {
                            this.f15292e = h();
                        }
                        this.f15294t = d();
                    } else if (((String) this.f15291d) != null) {
                        this.f15294t = g(e9);
                    } else {
                        this.f15294t = f(e9);
                    }
                    aVar = new I4.a(this);
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    public C4.f d() {
        if (((C4.g) this.f15293f) == null) {
            throw new GeneralSecurityException("cannot read or generate keyset");
        }
        C4.f fVar = new C4.f(N4.g0.C(), 3);
        C4.g gVar = (C4.g) this.f15293f;
        synchronized (fVar) {
            fVar.a(gVar.f1093a);
        }
        int A8 = C4.p.a((N4.g0) fVar.c().f16021b).y().A();
        synchronized (fVar) {
            for (int i9 = 0; i9 < ((N4.g0) ((N4.d0) fVar.f1092b).f10919b).z(); i9++) {
                try {
                    N4.f0 y8 = ((N4.g0) ((N4.d0) fVar.f1092b).f10919b).y(i9);
                    if (y8.B() == A8) {
                        if (!y8.D().equals(N4.Z.ENABLED)) {
                            throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + A8);
                        }
                        N4.d0 d0Var = (N4.d0) fVar.f1092b;
                        d0Var.e();
                        N4.g0.w((N4.g0) d0Var.f10919b, A8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new GeneralSecurityException("key not found: " + A8);
        }
        Context context = (Context) this.f15288a;
        String str = (String) this.f15289b;
        String str2 = (String) this.f15290c;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        SharedPreferences.Editor edit = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext).edit() : applicationContext.getSharedPreferences(str2, 0).edit();
        if (((I4.b) this.f15292e) != null) {
            s3.k c3 = fVar.c();
            I4.b bVar = (I4.b) this.f15292e;
            byte[] bArr = new byte[0];
            N4.g0 g0Var = (N4.g0) c3.f16021b;
            byte[] a2 = bVar.a(g0Var.e(), bArr);
            try {
                if (!N4.g0.E(bVar.b(a2, bArr), C0600p.a()).equals(g0Var)) {
                    throw new GeneralSecurityException("cannot encrypt keyset");
                }
                N4.M z8 = N4.N.z();
                C0592h w9 = AbstractC0593i.w(a2, 0, a2.length);
                z8.e();
                N4.N.w((N4.N) z8.f10919b, w9);
                N4.k0 a4 = C4.p.a(g0Var);
                z8.e();
                N4.N.x((N4.N) z8.f10919b, a4);
                if (!edit.putString(str, AbstractC1404c.i(((N4.N) z8.b()).e())).commit()) {
                    throw new IOException("Failed to write to SharedPreferences");
                }
            } catch (com.google.crypto.tink.shaded.protobuf.D unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } else if (!edit.putString(str, AbstractC1404c.i(((N4.g0) fVar.c().f16021b).e())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
        return fVar;
    }

    public C4.f g(byte[] bArr) {
        try {
            this.f15292e = new I4.c().c((String) this.f15291d);
            try {
                return new C4.f((N4.d0) ((N4.g0) s3.k.Q(new C4.f(new ByteArrayInputStream(bArr), 1), (I4.b) this.f15292e).f16021b).v(), 3);
            } catch (IOException | GeneralSecurityException e9) {
                try {
                    return f(bArr);
                } catch (IOException unused) {
                    throw e9;
                }
            }
        } catch (GeneralSecurityException | ProviderException e10) {
            try {
                C4.f f9 = f(bArr);
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e10);
                return f9;
            } catch (IOException unused2) {
                throw e10;
            }
        }
    }

    @Override // w7.a
    public Object get() {
        return new e3.i((Context) ((H0.c) this.f15288a).f2484a, (Z2.f) ((w7.a) this.f15289b).get(), (f3.d) ((w7.a) this.f15290c).get(), (e3.c) ((p2.b) this.f15291d).get(), (Executor) ((w7.a) this.f15292e).get(), (g3.c) ((w7.a) this.f15293f).get(), new Y7.b(18), new C0355g(17), (f3.c) ((w7.a) this.f15294t).get());
    }

    public I4.b h() {
        I4.c cVar = new I4.c();
        try {
            boolean a2 = I4.c.a((String) this.f15291d);
            try {
                return cVar.c((String) this.f15291d);
            } catch (GeneralSecurityException | ProviderException e9) {
                if (!a2) {
                    throw new KeyStoreException(B2.v.k("the master key ", (String) this.f15291d, " exists but is unusable"), e9);
                }
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e9);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e10) {
            Log.w("a", "cannot use Android Keystore, it'll be disabled", e10);
            return null;
        }
    }

    public void i(Z6.t tVar) {
        ((HashSet) this.f15291d).remove(tVar);
    }
}
