package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.j0;
import androidx.lifecycle.u;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.medallia.digital.mobilesdk.j3;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class d extends Fragment {

    /* renamed from: a, reason: collision with root package name */
    Handler f2074a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    androidx.biometric.f f2075b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2076a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f2077b;

        a(int i10, CharSequence charSequence) {
            this.f2076a = i10;
            this.f2077b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2075b.i().a(this.f2076a, this.f2077b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2075b.i().b();
        }
    }

    class c implements u {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(BiometricPrompt.b bVar) {
            if (bVar != null) {
                d.this.K(bVar);
                d.this.f2075b.I(null);
            }
        }
    }

    /* renamed from: androidx.biometric.d$d, reason: collision with other inner class name */
    class C0019d implements u {
        C0019d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(androidx.biometric.c cVar) {
            if (cVar != null) {
                d.this.H(cVar.b(), cVar.c());
                d.this.f2075b.F(null);
            }
        }
    }

    class e implements u {
        e() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.J(charSequence);
                d.this.f2075b.F(null);
            }
        }
    }

    class f implements u {
        f() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.I();
                d.this.f2075b.G(false);
            }
        }
    }

    class g implements u {
        g() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.C()) {
                    d.this.P();
                } else {
                    d.this.M();
                }
                d.this.f2075b.W(false);
            }
        }
    }

    class h implements u {
        h() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.t(1);
                d.this.dismiss();
                d.this.f2075b.Q(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2075b.R(false);
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2087a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f2088b;

        j(int i10, CharSequence charSequence) {
            this.f2087a = i10;
            this.f2088b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.Q(this.f2087a, this.f2088b);
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f2090a;

        k(BiometricPrompt.b bVar) {
            this.f2090a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2075b.i().c(this.f2090a);
        }
    }

    private static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    private static class m {
        static void a(android.hardware.biometrics.BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        static android.hardware.biometrics.BiometricPrompt c(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static BiometricPrompt.Builder d(Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class n {
        static void a(BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        static void b(BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    private static class o {
        static void a(BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    private static class p implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f2092a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f2092a.post(runnable);
        }
    }

    private static class q implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2093a;

        q(d dVar) {
            this.f2093a = new WeakReference(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2093a.get() != null) {
                ((d) this.f2093a.get()).Y();
            }
        }
    }

    private static class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2094a;

        r(androidx.biometric.f fVar) {
            this.f2094a = new WeakReference(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2094a.get() != null) {
                ((androidx.biometric.f) this.f2094a.get()).P(false);
            }
        }
    }

    private static class s implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2095a;

        s(androidx.biometric.f fVar) {
            this.f2095a = new WeakReference(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2095a.get() != null) {
                ((androidx.biometric.f) this.f2095a.get()).V(false);
            }
        }
    }

    private boolean A() {
        androidx.fragment.app.e activity = getActivity();
        return (activity == null || this.f2075b.k() == null || !androidx.biometric.i.g(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean B() {
        return Build.VERSION.SDK_INT == 28 && !androidx.biometric.m.a(getContext());
    }

    private boolean E() {
        return Build.VERSION.SDK_INT < 28 || A() || B();
    }

    private void F() {
        androidx.fragment.app.e activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = androidx.biometric.l.a(activity);
        if (a10 == null) {
            Q(12, getString(t.f2167k));
            return;
        }
        CharSequence t10 = this.f2075b.t();
        CharSequence s10 = this.f2075b.s();
        CharSequence l10 = this.f2075b.l();
        if (s10 == null) {
            s10 = l10;
        }
        Intent a11 = l.a(a10, t10, s10);
        if (a11 == null) {
            Q(14, getString(t.f2166j));
            return;
        }
        this.f2075b.N(true);
        if (E()) {
            w();
        }
        a11.setFlags(134742016);
        startActivityForResult(a11, 1);
    }

    static d G() {
        return new d();
    }

    private void R(int i10, CharSequence charSequence) {
        if (this.f2075b.x()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f2075b.v()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f2075b.J(false);
            this.f2075b.j().execute(new a(i10, charSequence));
        }
    }

    private void S() {
        if (this.f2075b.v()) {
            this.f2075b.j().execute(new b());
        } else {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        }
    }

    private void T(BiometricPrompt.b bVar) {
        U(bVar);
        dismiss();
    }

    private void U(BiometricPrompt.b bVar) {
        if (!this.f2075b.v()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            this.f2075b.J(false);
            this.f2075b.j().execute(new k(bVar));
        }
    }

    private void V() {
        BiometricPrompt.Builder d10 = m.d(requireContext().getApplicationContext());
        CharSequence t10 = this.f2075b.t();
        CharSequence s10 = this.f2075b.s();
        CharSequence l10 = this.f2075b.l();
        if (t10 != null) {
            m.h(d10, t10);
        }
        if (s10 != null) {
            m.g(d10, s10);
        }
        if (l10 != null) {
            m.e(d10, l10);
        }
        CharSequence r10 = this.f2075b.r();
        if (!TextUtils.isEmpty(r10)) {
            m.f(d10, r10, this.f2075b.j(), this.f2075b.q());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(d10, this.f2075b.w());
        }
        int b10 = this.f2075b.b();
        if (i10 >= 30) {
            o.a(d10, b10);
        } else if (i10 >= 29) {
            n.b(d10, androidx.biometric.b.c(b10));
        }
        r(m.c(d10), getContext());
    }

    private void W() {
        Context applicationContext = requireContext().getApplicationContext();
        androidx.core.hardware.fingerprint.a b10 = androidx.core.hardware.fingerprint.a.b(applicationContext);
        int u10 = u(b10);
        if (u10 != 0) {
            Q(u10, androidx.biometric.j.a(applicationContext, u10));
            return;
        }
        if (isAdded()) {
            this.f2075b.R(true);
            if (!androidx.biometric.i.f(applicationContext, Build.MODEL)) {
                this.f2074a.postDelayed(new i(), 500L);
                androidx.biometric.k.v().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f2075b.K(0);
            s(b10, applicationContext);
        }
    }

    private void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(t.f2158b);
        }
        this.f2075b.U(2);
        this.f2075b.S(charSequence);
    }

    private static int u(androidx.core.hardware.fingerprint.a aVar) {
        if (aVar.e()) {
            return !aVar.d() ? 11 : 0;
        }
        return 12;
    }

    private void v() {
        if (getActivity() == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new j0(getActivity()).a(androidx.biometric.f.class);
        this.f2075b = fVar;
        fVar.f().h(this, new c());
        this.f2075b.d().h(this, new C0019d());
        this.f2075b.e().h(this, new e());
        this.f2075b.u().h(this, new f());
        this.f2075b.C().h(this, new g());
        this.f2075b.z().h(this, new h());
    }

    private void w() {
        this.f2075b.Z(false);
        if (isAdded()) {
            androidx.fragment.app.n parentFragmentManager = getParentFragmentManager();
            androidx.biometric.k kVar = (androidx.biometric.k) parentFragmentManager.i0("androidx.biometric.FingerprintDialogFragment");
            if (kVar != null) {
                if (kVar.isAdded()) {
                    kVar.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.m().o(kVar).i();
                }
            }
        }
    }

    private int x() {
        Context context = getContext();
        if (context == null || !androidx.biometric.i.f(context, Build.MODEL)) {
            return CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
        }
        return 0;
    }

    private void y(int i10) {
        if (i10 == -1) {
            T(new BiometricPrompt.b(null, 1));
        } else {
            Q(10, getString(t.f2168l));
        }
    }

    private boolean z() {
        androidx.fragment.app.e activity = getActivity();
        return activity != null && activity.isChangingConfigurations();
    }

    boolean C() {
        return Build.VERSION.SDK_INT <= 28 && androidx.biometric.b.c(this.f2075b.b());
    }

    void H(int i10, CharSequence charSequence) {
        if (!androidx.biometric.j.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && androidx.biometric.j.c(i10) && context != null && androidx.biometric.l.b(context) && androidx.biometric.b.c(this.f2075b.b())) {
            F();
            return;
        }
        if (!E()) {
            if (charSequence == null) {
                charSequence = getString(t.f2158b) + " " + i10;
            }
            Q(i10, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = androidx.biometric.j.a(getContext(), i10);
        }
        if (i10 == 5) {
            int g10 = this.f2075b.g();
            if (g10 == 0 || g10 == 3) {
                R(i10, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f2075b.A()) {
            Q(i10, charSequence);
        } else {
            X(charSequence);
            this.f2074a.postDelayed(new j(i10, charSequence), x());
        }
        this.f2075b.R(true);
    }

    void I() {
        if (E()) {
            X(getString(t.f2165i));
        }
        S();
    }

    void J(CharSequence charSequence) {
        if (E()) {
            X(charSequence);
        }
    }

    void K(BiometricPrompt.b bVar) {
        T(bVar);
    }

    void M() {
        CharSequence r10 = this.f2075b.r();
        if (r10 == null) {
            r10 = getString(t.f2158b);
        }
        Q(13, r10);
        t(2);
    }

    void P() {
        F();
    }

    void Q(int i10, CharSequence charSequence) {
        R(i10, charSequence);
        dismiss();
    }

    void Y() {
        if (this.f2075b.D()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f2075b.Z(true);
        this.f2075b.J(true);
        if (E()) {
            W();
        } else {
            V();
        }
    }

    void dismiss() {
        this.f2075b.Z(false);
        w();
        if (!this.f2075b.x() && isAdded()) {
            getParentFragmentManager().m().o(this).i();
        }
        Context context = getContext();
        if (context == null || !androidx.biometric.i.e(context, Build.MODEL)) {
            return;
        }
        this.f2075b.P(true);
        this.f2074a.postDelayed(new r(this.f2075b), 600L);
    }

    void l(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        androidx.biometric.f fVar;
        androidx.biometric.f fVar2;
        String str;
        androidx.fragment.app.e activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f2075b.Y(dVar);
        int b10 = androidx.biometric.b.b(dVar, cVar);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23 || i10 >= 30 || b10 != 15 || cVar != null) {
            fVar = this.f2075b;
        } else {
            fVar = this.f2075b;
            cVar = androidx.biometric.h.a();
        }
        fVar.O(cVar);
        if (C()) {
            fVar2 = this.f2075b;
            str = getString(t.f2157a);
        } else {
            fVar2 = this.f2075b;
            str = null;
        }
        fVar2.X(str);
        if (C() && androidx.biometric.e.g(activity).a(j3.f23711c) != 0) {
            this.f2075b.J(true);
            F();
        } else if (this.f2075b.y()) {
            this.f2074a.postDelayed(new q(this), 600L);
        } else {
            Y();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f2075b.N(false);
            y(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.b.c(this.f2075b.b())) {
            this.f2075b.V(true);
            this.f2074a.postDelayed(new s(this.f2075b), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.f2075b.x() || z()) {
            return;
        }
        t(0);
    }

    void r(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject d10 = androidx.biometric.h.d(this.f2075b.k());
        CancellationSignal b10 = this.f2075b.h().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback a10 = this.f2075b.c().a();
        try {
            if (d10 == null) {
                m.b(biometricPrompt, b10, pVar, a10);
            } else {
                m.a(biometricPrompt, d10, b10, pVar, a10);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            Q(1, context != null ? context.getString(t.f2158b) : "");
        }
    }

    void s(androidx.core.hardware.fingerprint.a aVar, Context context) {
        try {
            aVar.a(androidx.biometric.h.e(this.f2075b.k()), 0, this.f2075b.h().c(), this.f2075b.c().b(), null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            Q(1, androidx.biometric.j.a(context, 1));
        }
    }

    void t(int i10) {
        if (i10 == 3 || !this.f2075b.B()) {
            if (E()) {
                this.f2075b.K(i10);
                if (i10 == 1) {
                    R(10, androidx.biometric.j.a(getContext(), 10));
                }
            }
            this.f2075b.h().a();
        }
    }
}
