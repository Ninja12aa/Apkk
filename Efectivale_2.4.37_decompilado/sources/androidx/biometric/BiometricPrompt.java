package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.e;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BiometricPrompt {

    /* renamed from: a, reason: collision with root package name */
    private FragmentManager f1692a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class ResetCallbackObserver implements LifecycleObserver {

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f1693b;

        @OnLifecycleEvent(e.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f1693b.get() != null) {
                ((e) this.f1693b.get()).I();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final c f1694a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1695b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(c cVar, int i6) {
            this.f1694a = cVar;
            this.f1695b = i6;
        }

        public int a() {
            return this.f1695b;
        }

        public c b() {
            return this.f1694a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final CharSequence f1700a;

        /* renamed from: b, reason: collision with root package name */
        private final CharSequence f1701b;

        /* renamed from: c, reason: collision with root package name */
        private final CharSequence f1702c;

        /* renamed from: d, reason: collision with root package name */
        private final CharSequence f1703d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f1704e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f1705f;

        /* renamed from: g, reason: collision with root package name */
        private final int f1706g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private CharSequence f1707a = null;

            /* renamed from: b, reason: collision with root package name */
            private CharSequence f1708b = null;

            /* renamed from: c, reason: collision with root package name */
            private CharSequence f1709c = null;

            /* renamed from: d, reason: collision with root package name */
            private CharSequence f1710d = null;

            /* renamed from: e, reason: collision with root package name */
            private boolean f1711e = true;

            /* renamed from: f, reason: collision with root package name */
            private boolean f1712f = false;

            /* renamed from: g, reason: collision with root package name */
            private int f1713g = 0;

            public d a() {
                boolean z6;
                if (!TextUtils.isEmpty(this.f1707a)) {
                    if (androidx.biometric.b.e(this.f1713g)) {
                        int i6 = this.f1713g;
                        if (i6 != 0) {
                            z6 = androidx.biometric.b.c(i6);
                        } else {
                            z6 = this.f1712f;
                        }
                        if (TextUtils.isEmpty(this.f1710d) && !z6) {
                            throw new IllegalArgumentException("Negative text must be set and non-empty.");
                        }
                        if (!TextUtils.isEmpty(this.f1710d) && z6) {
                            throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                        }
                        return new d(this.f1707a, this.f1708b, this.f1709c, this.f1710d, this.f1711e, this.f1712f, this.f1713g);
                    }
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.f1713g));
                }
                throw new IllegalArgumentException("Title must be set and non-empty.");
            }

            public a b(int i6) {
                this.f1713g = i6;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f1710d = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f1708b = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f1707a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z6, boolean z7, int i6) {
            this.f1700a = charSequence;
            this.f1701b = charSequence2;
            this.f1702c = charSequence3;
            this.f1703d = charSequence4;
            this.f1704e = z6;
            this.f1705f = z7;
            this.f1706g = i6;
        }

        public int a() {
            return this.f1706g;
        }

        public CharSequence b() {
            return this.f1702c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f1703d;
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }

        public CharSequence d() {
            return this.f1701b;
        }

        public CharSequence e() {
            return this.f1700a;
        }

        public boolean f() {
            return this.f1704e;
        }

        public boolean g() {
            return this.f1705f;
        }
    }

    public BiometricPrompt(androidx.fragment.app.q qVar, Executor executor, a aVar) {
        if (qVar != null) {
            if (executor != null) {
                if (aVar != null) {
                    f(qVar.getSupportFragmentManager(), e(qVar), executor, aVar);
                    return;
                }
                throw new IllegalArgumentException("AuthenticationCallback must not be null.");
            }
            throw new IllegalArgumentException("Executor must not be null.");
        }
        throw new IllegalArgumentException("FragmentActivity must not be null.");
    }

    private void b(d dVar, c cVar) {
        FragmentManager fragmentManager = this.f1692a;
        if (fragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (fragmentManager.R0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f1692a).m(dVar, cVar);
        }
    }

    private static androidx.biometric.d c(FragmentManager fragmentManager) {
        return (androidx.biometric.d) fragmentManager.k0("androidx.biometric.BiometricFragment");
    }

    private static androidx.biometric.d d(FragmentManager fragmentManager) {
        androidx.biometric.d c7 = c(fragmentManager);
        if (c7 == null) {
            androidx.biometric.d C = androidx.biometric.d.C();
            fragmentManager.p().e(C, "androidx.biometric.BiometricFragment").i();
            fragmentManager.g0();
            return C;
        }
        return c7;
    }

    private static e e(androidx.fragment.app.q qVar) {
        if (qVar != null) {
            return (e) new ViewModelProvider(qVar).a(e.class);
        }
        return null;
    }

    private void f(FragmentManager fragmentManager, e eVar, Executor executor, a aVar) {
        this.f1692a = fragmentManager;
        if (eVar != null) {
            if (executor != null) {
                eVar.Q(executor);
            }
            eVar.P(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar != null) {
            b(dVar, null);
            return;
        }
        throw new IllegalArgumentException("PromptInfo cannot be null.");
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final Signature f1696a;

        /* renamed from: b, reason: collision with root package name */
        private final Cipher f1697b;

        /* renamed from: c, reason: collision with root package name */
        private final Mac f1698c;

        /* renamed from: d, reason: collision with root package name */
        private final IdentityCredential f1699d;

        public c(Signature signature) {
            this.f1696a = signature;
            this.f1697b = null;
            this.f1698c = null;
            this.f1699d = null;
        }

        public Cipher a() {
            return this.f1697b;
        }

        public IdentityCredential b() {
            return this.f1699d;
        }

        public Mac c() {
            return this.f1698c;
        }

        public Signature d() {
            return this.f1696a;
        }

        public c(Cipher cipher) {
            this.f1696a = null;
            this.f1697b = cipher;
            this.f1698c = null;
            this.f1699d = null;
        }

        public c(Mac mac) {
            this.f1696a = null;
            this.f1697b = null;
            this.f1698c = mac;
            this.f1699d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f1696a = null;
            this.f1697b = null;
            this.f1698c = null;
            this.f1699d = identityCredential;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {
        public void b() {
        }

        public void c(b bVar) {
        }

        public void a(int i6, CharSequence charSequence) {
        }
    }
}
