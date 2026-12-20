package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.i;
import androidx.lifecycle.j0;
import androidx.lifecycle.v;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public class BiometricPrompt {

    /* renamed from: a, reason: collision with root package name */
    private androidx.fragment.app.n f2045a;

    private static class ResetCallbackObserver implements androidx.lifecycle.n {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2046a;

        @v(i.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f2046a.get() != null) {
                ((f) this.f2046a.get()).E();
            }
        }
    }

    public static abstract class a {
        public void a(int i10, CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(b bVar) {
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final c f2047a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2048b;

        b(c cVar, int i10) {
            this.f2047a = cVar;
            this.f2048b = i10;
        }

        public int a() {
            return this.f2048b;
        }

        public c b() {
            return this.f2047a;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final Signature f2049a;

        /* renamed from: b, reason: collision with root package name */
        private final Cipher f2050b;

        /* renamed from: c, reason: collision with root package name */
        private final Mac f2051c;

        /* renamed from: d, reason: collision with root package name */
        private final IdentityCredential f2052d;

        public c(IdentityCredential identityCredential) {
            this.f2049a = null;
            this.f2050b = null;
            this.f2051c = null;
            this.f2052d = identityCredential;
        }

        public Cipher a() {
            return this.f2050b;
        }

        public IdentityCredential b() {
            return this.f2052d;
        }

        public Mac c() {
            return this.f2051c;
        }

        public Signature d() {
            return this.f2049a;
        }

        public c(Signature signature) {
            this.f2049a = signature;
            this.f2050b = null;
            this.f2051c = null;
            this.f2052d = null;
        }

        public c(Cipher cipher) {
            this.f2049a = null;
            this.f2050b = cipher;
            this.f2051c = null;
            this.f2052d = null;
        }

        public c(Mac mac) {
            this.f2049a = null;
            this.f2050b = null;
            this.f2051c = mac;
            this.f2052d = null;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final CharSequence f2053a;

        /* renamed from: b, reason: collision with root package name */
        private final CharSequence f2054b;

        /* renamed from: c, reason: collision with root package name */
        private final CharSequence f2055c;

        /* renamed from: d, reason: collision with root package name */
        private final CharSequence f2056d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f2057e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f2058f;

        /* renamed from: g, reason: collision with root package name */
        private final int f2059g;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private CharSequence f2060a = null;

            /* renamed from: b, reason: collision with root package name */
            private CharSequence f2061b = null;

            /* renamed from: c, reason: collision with root package name */
            private CharSequence f2062c = null;

            /* renamed from: d, reason: collision with root package name */
            private CharSequence f2063d = null;

            /* renamed from: e, reason: collision with root package name */
            private boolean f2064e = true;

            /* renamed from: f, reason: collision with root package name */
            private boolean f2065f = false;

            /* renamed from: g, reason: collision with root package name */
            private int f2066g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f2060a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.b.e(this.f2066g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.f2066g));
                }
                int i10 = this.f2066g;
                boolean c10 = i10 != 0 ? androidx.biometric.b.c(i10) : this.f2065f;
                if (TextUtils.isEmpty(this.f2063d) && !c10) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f2063d) || !c10) {
                    return new d(this.f2060a, this.f2061b, this.f2062c, this.f2063d, this.f2064e, this.f2065f, this.f2066g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(int i10) {
                this.f2066g = i10;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f2062c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f2063d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f2060a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f2053a = charSequence;
            this.f2054b = charSequence2;
            this.f2055c = charSequence3;
            this.f2056d = charSequence4;
            this.f2057e = z10;
            this.f2058f = z11;
            this.f2059g = i10;
        }

        public int a() {
            return this.f2059g;
        }

        public CharSequence b() {
            return this.f2055c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f2056d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f2054b;
        }

        public CharSequence e() {
            return this.f2053a;
        }

        public boolean f() {
            return this.f2057e;
        }

        public boolean g() {
            return this.f2058f;
        }
    }

    public BiometricPrompt(androidx.fragment.app.e eVar, Executor executor, a aVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        f(eVar.getSupportFragmentManager(), e(eVar), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        androidx.fragment.app.n nVar = this.f2045a;
        if (nVar == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (nVar.K0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f2045a).l(dVar, cVar);
        }
    }

    private static androidx.biometric.d c(androidx.fragment.app.n nVar) {
        return (androidx.biometric.d) nVar.i0("androidx.biometric.BiometricFragment");
    }

    private static androidx.biometric.d d(androidx.fragment.app.n nVar) {
        androidx.biometric.d c10 = c(nVar);
        if (c10 != null) {
            return c10;
        }
        androidx.biometric.d G = androidx.biometric.d.G();
        nVar.m().e(G, "androidx.biometric.BiometricFragment").i();
        nVar.e0();
        return G;
    }

    private static f e(androidx.fragment.app.e eVar) {
        if (eVar != null) {
            return (f) new j0(eVar).a(f.class);
        }
        return null;
    }

    private void f(androidx.fragment.app.n nVar, f fVar, Executor executor, a aVar) {
        this.f2045a = nVar;
        if (fVar != null) {
            if (executor != null) {
                fVar.M(executor);
            }
            fVar.L(aVar);
        }
    }

    public void a(d dVar, c cVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
        int b10 = androidx.biometric.b.b(dVar, cVar);
        if (androidx.biometric.b.f(b10)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && androidx.biometric.b.c(b10)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        b(dVar, cVar);
    }
}
