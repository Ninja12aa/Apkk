package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class d extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    Handler f1725b = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    androidx.biometric.e f1726e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1727b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ CharSequence f1728e;

        a(int i6, CharSequence charSequence) {
            this.f1727b = i6;
            this.f1728e = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1726e.k().a(this.f1727b, this.f1728e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1726e.k().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Observer {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(BiometricPrompt.b bVar) {
            if (bVar != null) {
                d.this.G(bVar);
                d.this.f1726e.M(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.biometric.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0014d implements Observer {
        C0014d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.biometric.c cVar) {
            if (cVar != null) {
                d.this.D(cVar.b(), cVar.c());
                d.this.f1726e.J(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements Observer {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.F(charSequence);
                d.this.f1726e.J(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements Observer {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.E();
                d.this.f1726e.K(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g implements Observer {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.z()) {
                    d.this.I();
                } else {
                    d.this.H();
                }
                d.this.f1726e.e0(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h implements Observer {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.p(1);
                d.this.s();
                d.this.f1726e.X(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1726e.Y(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1738b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ CharSequence f1739e;

        j(int i6, CharSequence charSequence) {
            this.f1738b = i6;
            this.f1739e = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.J(this.f1738b, this.f1739e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f1741b;

        k(BiometricPrompt.b bVar) {
            this.f1741b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1726e.k().c(this.f1741b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l {
        @Nullable
        static Intent a(@NonNull KeyguardManager keyguardManager, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class m {
        static void a(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull BiometricPrompt.CryptoObject cryptoObject, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        static void b(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        @NonNull
        static android.hardware.biometrics.BiometricPrompt c(@NonNull BiometricPrompt.Builder builder) {
            return builder.build();
        }

        @NonNull
        static BiometricPrompt.Builder d(@NonNull Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence, @NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class n {
        static void a(@NonNull BiometricPrompt.Builder builder, boolean z6) {
            builder.setConfirmationRequired(z6);
        }

        static void b(@NonNull BiometricPrompt.Builder builder, boolean z6) {
            builder.setDeviceCredentialAllowed(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class o {
        static void a(@NonNull BiometricPrompt.Builder builder, int i6) {
            builder.setAllowedAuthenticators(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class p implements Executor {

        /* renamed from: b, reason: collision with root package name */
        private final Handler f1743b = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1743b.post(runnable);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class q implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f1744b;

        q(d dVar) {
            this.f1744b = new WeakReference(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1744b.get() != null) {
                ((d) this.f1744b.get()).R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class r implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f1745b;

        r(androidx.biometric.e eVar) {
            this.f1745b = new WeakReference(eVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1745b.get() != null) {
                ((androidx.biometric.e) this.f1745b.get()).V(false);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class s implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f1746b;

        s(androidx.biometric.e eVar) {
            this.f1746b = new WeakReference(eVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1746b.get() != null) {
                ((androidx.biometric.e) this.f1746b.get()).d0(false);
            }
        }
    }

    private boolean A() {
        if (Build.VERSION.SDK_INT >= 28 && !x() && !y()) {
            return false;
        }
        return true;
    }

    private void B() {
        androidx.fragment.app.q activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a7 = androidx.biometric.j.a(activity);
        if (a7 == null) {
            J(12, getString(androidx.biometric.r.f1809k));
            return;
        }
        CharSequence w6 = this.f1726e.w();
        CharSequence v6 = this.f1726e.v();
        CharSequence o6 = this.f1726e.o();
        if (v6 == null) {
            v6 = o6;
        }
        Intent a8 = l.a(a7, w6, v6);
        if (a8 == null) {
            J(14, getString(androidx.biometric.r.f1808j));
            return;
        }
        this.f1726e.R(true);
        if (A()) {
            t();
        }
        a8.setFlags(134742016);
        startActivityForResult(a8, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d C() {
        return new d();
    }

    private void K(int i6, CharSequence charSequence) {
        if (this.f1726e.A()) {
            return;
        }
        if (!this.f1726e.y()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f1726e.N(false);
            this.f1726e.l().execute(new a(i6, charSequence));
        }
    }

    private void L() {
        if (!this.f1726e.y()) {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        } else {
            this.f1726e.l().execute(new b());
        }
    }

    private void M(BiometricPrompt.b bVar) {
        N(bVar);
        s();
    }

    private void N(BiometricPrompt.b bVar) {
        if (!this.f1726e.y()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            this.f1726e.N(false);
            this.f1726e.l().execute(new k(bVar));
        }
    }

    private void O() {
        BiometricPrompt.Builder d6 = m.d(requireContext().getApplicationContext());
        CharSequence w6 = this.f1726e.w();
        CharSequence v6 = this.f1726e.v();
        CharSequence o6 = this.f1726e.o();
        if (w6 != null) {
            m.h(d6, w6);
        }
        if (v6 != null) {
            m.g(d6, v6);
        }
        if (o6 != null) {
            m.e(d6, o6);
        }
        CharSequence u6 = this.f1726e.u();
        if (!TextUtils.isEmpty(u6)) {
            m.f(d6, u6, this.f1726e.l(), this.f1726e.t());
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            n.a(d6, this.f1726e.z());
        }
        int d7 = this.f1726e.d();
        if (i6 >= 30) {
            o.a(d6, d7);
        } else if (i6 >= 29) {
            n.b(d6, androidx.biometric.b.c(d7));
        }
        n(m.c(d6), getContext());
    }

    private void P() {
        Context applicationContext = requireContext().getApplicationContext();
        androidx.core.hardware.fingerprint.a b7 = androidx.core.hardware.fingerprint.a.b(applicationContext);
        int q6 = q(b7);
        if (q6 != 0) {
            J(q6, androidx.biometric.h.a(applicationContext, q6));
            return;
        }
        if (isAdded()) {
            this.f1726e.Y(true);
            if (!androidx.biometric.g.f(applicationContext, Build.MODEL)) {
                this.f1725b.postDelayed(new i(), 500L);
                androidx.biometric.i.G().C(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f1726e.O(0);
            o(b7, applicationContext);
        }
    }

    private void Q(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(androidx.biometric.r.f1800b);
        }
        this.f1726e.c0(2);
        this.f1726e.Z(charSequence);
    }

    private static int q(androidx.core.hardware.fingerprint.a aVar) {
        if (!aVar.e()) {
            return 12;
        }
        if (!aVar.d()) {
            return 11;
        }
        return 0;
    }

    private void r() {
        if (getActivity() == null) {
            return;
        }
        androidx.biometric.e eVar = (androidx.biometric.e) new ViewModelProvider(getActivity()).a(androidx.biometric.e.class);
        this.f1726e = eVar;
        eVar.h().e(this, new c());
        this.f1726e.f().e(this, new C0014d());
        this.f1726e.g().e(this, new e());
        this.f1726e.x().e(this, new f());
        this.f1726e.G().e(this, new g());
        this.f1726e.D().e(this, new h());
    }

    private void t() {
        this.f1726e.i0(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            androidx.biometric.i iVar = (androidx.biometric.i) parentFragmentManager.k0("androidx.biometric.FingerprintDialogFragment");
            if (iVar != null) {
                if (iVar.isAdded()) {
                    iVar.q();
                } else {
                    parentFragmentManager.p().n(iVar).i();
                }
            }
        }
    }

    private int u() {
        Context context = getContext();
        if (context != null && androidx.biometric.g.f(context, Build.MODEL)) {
            return 0;
        }
        return 2000;
    }

    private void v(int i6) {
        if (i6 == -1) {
            M(new BiometricPrompt.b(null, 1));
        } else {
            J(10, getString(androidx.biometric.r.f1810l));
        }
    }

    private boolean w() {
        androidx.fragment.app.q activity = getActivity();
        if (activity != null && activity.isChangingConfigurations()) {
            return true;
        }
        return false;
    }

    private boolean x() {
        androidx.fragment.app.q activity = getActivity();
        if (activity != null && this.f1726e.n() != null && androidx.biometric.g.g(activity, Build.MANUFACTURER, Build.MODEL)) {
            return true;
        }
        return false;
    }

    private boolean y() {
        if (Build.VERSION.SDK_INT == 28 && !androidx.biometric.k.a(getContext())) {
            return true;
        }
        return false;
    }

    void D(int i6, CharSequence charSequence) {
        if (!androidx.biometric.h.b(i6)) {
            i6 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && androidx.biometric.h.c(i6) && context != null && androidx.biometric.j.b(context) && androidx.biometric.b.c(this.f1726e.d())) {
            B();
            return;
        }
        if (A()) {
            if (charSequence == null) {
                charSequence = androidx.biometric.h.a(getContext(), i6);
            }
            if (i6 == 5) {
                int i7 = this.f1726e.i();
                if (i7 == 0 || i7 == 3) {
                    K(i6, charSequence);
                }
                s();
                return;
            }
            if (this.f1726e.E()) {
                J(i6, charSequence);
            } else {
                Q(charSequence);
                this.f1725b.postDelayed(new j(i6, charSequence), u());
            }
            this.f1726e.Y(true);
            return;
        }
        if (charSequence == null) {
            charSequence = getString(androidx.biometric.r.f1800b) + " " + i6;
        }
        J(i6, charSequence);
    }

    void E() {
        if (A()) {
            Q(getString(androidx.biometric.r.f1807i));
        }
        L();
    }

    void F(CharSequence charSequence) {
        if (A()) {
            Q(charSequence);
        }
    }

    void G(BiometricPrompt.b bVar) {
        M(bVar);
    }

    void H() {
        CharSequence u6 = this.f1726e.u();
        if (u6 == null) {
            u6 = getString(androidx.biometric.r.f1800b);
        }
        J(13, u6);
        p(2);
    }

    void I() {
        B();
    }

    void J(int i6, CharSequence charSequence) {
        K(i6, charSequence);
        s();
    }

    void R() {
        if (!this.f1726e.H()) {
            if (getContext() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            this.f1726e.i0(true);
            this.f1726e.N(true);
            if (A()) {
                P();
            } else {
                O();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        androidx.fragment.app.q activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f1726e.h0(dVar);
        int b7 = androidx.biometric.b.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && b7 == 15 && cVar == null) {
            this.f1726e.U(androidx.biometric.f.a());
        } else {
            this.f1726e.U(cVar);
        }
        if (z()) {
            this.f1726e.g0(getString(androidx.biometric.r.f1799a));
        } else {
            this.f1726e.g0(null);
        }
        if (z() && BiometricManager.g(activity).a(255) != 0) {
            this.f1726e.N(true);
            B();
        } else if (this.f1726e.C()) {
            this.f1725b.postDelayed(new q(this), 600L);
        } else {
            R();
        }
    }

    void n(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        String str;
        BiometricPrompt.CryptoObject d6 = androidx.biometric.f.d(this.f1726e.n());
        CancellationSignal b7 = this.f1726e.j().b();
        p pVar = new p();
        BiometricPrompt$AuthenticationCallback a7 = this.f1726e.e().a();
        try {
            if (d6 == null) {
                m.b(biometricPrompt, b7, pVar, a7);
            } else {
                m.a(biometricPrompt, d6, b7, pVar, a7);
            }
        } catch (NullPointerException e6) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e6);
            if (context != null) {
                str = context.getString(androidx.biometric.r.f1800b);
            } else {
                str = "";
            }
            J(1, str);
        }
    }

    void o(androidx.core.hardware.fingerprint.a aVar, Context context) {
        try {
            aVar.a(androidx.biometric.f.e(this.f1726e.n()), 0, this.f1726e.j().c(), this.f1726e.e().b(), null);
        } catch (NullPointerException e6) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e6);
            J(1, androidx.biometric.h.a(context, 1));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            this.f1726e.R(false);
            v(i7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.b.c(this.f1726e.d())) {
            this.f1726e.d0(true);
            this.f1725b.postDelayed(new s(this.f1726e), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 && !this.f1726e.A() && !w()) {
            p(0);
        }
    }

    void p(int i6) {
        if (i6 != 3 && this.f1726e.F()) {
            return;
        }
        if (A()) {
            this.f1726e.O(i6);
            if (i6 == 1) {
                K(10, androidx.biometric.h.a(getContext(), 10));
            }
        }
        this.f1726e.j().a();
    }

    void s() {
        this.f1726e.i0(false);
        t();
        if (!this.f1726e.A() && isAdded()) {
            getParentFragmentManager().p().n(this).i();
        }
        Context context = getContext();
        if (context != null && androidx.biometric.g.e(context, Build.MODEL)) {
            this.f1726e.V(true);
            this.f1725b.postDelayed(new r(this.f1726e), 600L);
        }
    }

    boolean z() {
        if (Build.VERSION.SDK_INT <= 28 && androidx.biometric.b.c(this.f1726e.d())) {
            return true;
        }
        return false;
    }
}
