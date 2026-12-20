package p317u;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.ComponentCallbacksC1470g;
import androidx.fragment.app.t;
import androidx.lifecycle.U;
import androidx.lifecycle.z;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends ComponentCallbacksC1470g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f36386a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f36387b;

    /* JADX INFO: compiled from: BiometricFragment.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f36388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f36389b;

        public a(int i10, CharSequence charSequence) {
            this.f36388a = i10;
            this.f36389b = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            s sVar = e.this.f36387b;
            if (sVar.f36434c == null) {
                sVar.f36434c = new r(sVar);
            }
            sVar.f36434c.onAuthenticationError(this.f36388a, this.f36389b);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class b {
        private b() {
        }

        public static Intent a(@NonNull KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class c {
        private c() {
        }

        public static void a(@NonNull BiometricPrompt biometricPrompt, @NonNull BiometricPrompt.CryptoObject cryptoObject, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        public static void b(@NonNull BiometricPrompt biometricPrompt, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        @NonNull
        public static BiometricPrompt c(@NonNull BiometricPrompt.Builder builder) {
            return builder.build();
        }

        @NonNull
        public static BiometricPrompt.Builder d(@NonNull Context context) {
            return new BiometricPrompt.Builder(context);
        }

        public static void e(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        public static void f(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence, @NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        public static void g(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        public static void h(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class d {
        private d() {
        }

        public static void a(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        public static void b(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    /* JADX INFO: renamed from: u.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class C0471e {
        private C0471e() {
        }

        public static void a(@NonNull BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class f implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f36391a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.f36391a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<e> f36392a;

        public g(e eVar) {
            this.f36392a = new WeakReference<>(eVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<e> weakReference = this.f36392a;
            if (weakReference.get() != null) {
                weakReference.get().o();
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<s> f36393a;

        public h(s sVar) {
            this.f36393a = new WeakReference<>(sVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<s> weakReference = this.f36393a;
            if (weakReference.get() != null) {
                weakReference.get().f36445n = false;
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    public static class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<s> f36394a;

        public i(s sVar) {
            this.f36394a = new WeakReference<>(sVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<s> weakReference = this.f36394a;
            if (weakReference.get() != null) {
                weakReference.get().f36446o = false;
            }
        }
    }

    public final void e(int i10) {
        if (i10 == 3 || !this.f36387b.f36446o) {
            if (i()) {
                this.f36387b.f36441j = i10;
                if (i10 == 1) {
                    l(10, v.a(getContext(), 10));
                }
            }
            s sVar = this.f36387b;
            if (sVar.f36438g == null) {
                sVar.f36438g = new t();
            }
            t tVar = sVar.f36438g;
            CancellationSignal cancellationSignal = tVar.f36461b;
            if (cancellationSignal != null) {
                try {
                    t.b.a(cancellationSignal);
                } catch (NullPointerException e10) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
                }
                tVar.f36461b = null;
            }
            A0.d dVar = tVar.f36462c;
            if (dVar != null) {
                try {
                    dVar.a();
                } catch (NullPointerException e11) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
                }
                tVar.f36462c = null;
            }
        }
    }

    public final void f() {
        this.f36387b.f36442k = false;
        g();
        if (!this.f36387b.f36444m && isAdded()) {
            t parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C1464a c1464a = new C1464a(parentFragmentManager);
            c1464a.h(this);
            c1464a.f(true, true);
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : context.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        s sVar = this.f36387b;
                        sVar.f36445n = true;
                        this.f36386a.postDelayed(new h(sVar), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void g() {
        this.f36387b.f36442k = false;
        if (isAdded()) {
            t parentFragmentManager = getParentFragmentManager();
            w wVar = (w) parentFragmentManager.E("androidx.biometric.FingerprintDialogFragment");
            if (wVar != null) {
                if (wVar.isAdded()) {
                    wVar.f(true, false);
                    return;
                }
                C1464a c1464a = new C1464a(parentFragmentManager);
                c1464a.h(wVar);
                c1464a.f(true, true);
            }
        }
    }

    public final boolean h() {
        return Build.VERSION.SDK_INT <= 28 && p317u.c.a(this.f36387b.d());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[LOOP:1: B:22:0x0048->B:26:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x003b, please report this as an issue */
    public final boolean i() {
        Context context;
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            ActivityC1473j activity = getActivity();
            if (activity == null || this.f36387b.f36436e == null) {
                if (Build.VERSION.SDK_INT == 28) {
                    return false;
                }
                context = getContext();
                if (context == null && context.getPackageManager() != null && B.a(context.getPackageManager())) {
                    return false;
                }
            } else {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i11 != 28) {
                    if (Build.VERSION.SDK_INT == 28) {
                        return false;
                    }
                    context = getContext();
                    if (context == null) {
                    }
                } else if (str != null) {
                    for (String str3 : activity.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                        if (!str.equalsIgnoreCase(str3)) {
                        }
                    }
                    if (str2 == null) {
                        for (String str4 : activity.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (str2.startsWith(str4)) {
                            }
                        }
                        if (Build.VERSION.SDK_INT == 28) {
                            return false;
                        }
                        context = getContext();
                        if (context == null) {
                        }
                    } else {
                        if (Build.VERSION.SDK_INT == 28) {
                            return false;
                        }
                        context = getContext();
                        if (context == null) {
                        }
                    }
                } else if (str2 == null) {
                    while (i10 < r2) {
                        if (str2.startsWith(str4)) {
                        }
                    }
                    if (Build.VERSION.SDK_INT == 28) {
                        return false;
                    }
                    context = getContext();
                    if (context == null) {
                    }
                } else {
                    if (Build.VERSION.SDK_INT == 28) {
                        return false;
                    }
                    context = getContext();
                    if (context == null) {
                    }
                }
            }
        }
        return true;
    }

    public final void j() {
        ActivityC1473j activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerA = A.a(activity);
        if (keyguardManagerA == null) {
            k(12, getString(R.string.generic_error_no_keyguard));
            return;
        }
        q.d dVar = this.f36387b.f36435d;
        CharSequence charSequence = dVar != null ? dVar.f36419a : null;
        CharSequence charSequence2 = dVar != null ? dVar.f36420b : null;
        CharSequence charSequence3 = dVar != null ? dVar.f36421c : null;
        if (charSequence2 == null) {
            charSequence2 = charSequence3;
        }
        Intent intentA = b.a(keyguardManagerA, charSequence, charSequence2);
        if (intentA == null) {
            k(14, getString(R.string.generic_error_no_device_credential));
            return;
        }
        this.f36387b.f36444m = true;
        if (i()) {
            g();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    public final void k(int i10, @NonNull CharSequence charSequence) {
        l(i10, charSequence);
        f();
    }

    public final void l(int i10, @NonNull CharSequence charSequence) {
        s sVar = this.f36387b;
        if (sVar.f36444m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!sVar.f36443l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        sVar.f36443l = false;
        Executor bVar = sVar.f36433b;
        if (bVar == null) {
            bVar = new s.b();
        }
        bVar.execute(new a(i10, charSequence));
    }

    public final void m(@NonNull q.b bVar) {
        s sVar = this.f36387b;
        if (sVar.f36443l) {
            sVar.f36443l = false;
            Executor bVar2 = sVar.f36433b;
            if (bVar2 == null) {
                bVar2 = new s.b();
            }
            bVar2.execute(new o(this, bVar));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        f();
    }

    public final void n(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R.string.default_error_msg);
        }
        this.f36387b.h(2);
        this.f36387b.g(charSequence);
    }

    public final void o() {
        int i10;
        if (this.f36387b.f36442k) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        s sVar = this.f36387b;
        sVar.f36442k = true;
        sVar.f36443l = true;
        dVar = null;
        dVar = null;
        dVar = null;
        w0.b.d dVar = null;
        if (!i()) {
            BiometricPrompt.Builder builderD = c.d(requireContext().getApplicationContext());
            q.d dVar2 = this.f36387b.f36435d;
            CharSequence charSequence = dVar2 != null ? dVar2.f36419a : null;
            CharSequence charSequence2 = dVar2 != null ? dVar2.f36420b : null;
            CharSequence charSequence3 = dVar2 != null ? dVar2.f36421c : null;
            if (charSequence != null) {
                c.h(builderD, charSequence);
            }
            if (charSequence2 != null) {
                c.g(builderD, charSequence2);
            }
            if (charSequence3 != null) {
                c.e(builderD, charSequence3);
            }
            CharSequence charSequenceE = this.f36387b.e();
            if (!TextUtils.isEmpty(charSequenceE)) {
                Executor bVar = this.f36387b.f36433b;
                if (bVar == null) {
                    bVar = new s.b();
                }
                s sVar2 = this.f36387b;
                if (sVar2.f36439h == null) {
                    sVar2.f36439h = new s.c(sVar2);
                }
                c.f(builderD, charSequenceE, bVar, sVar2.f36439h);
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                q.d dVar3 = this.f36387b.f36435d;
                d.a(builderD, dVar3 == null || dVar3.f36423e);
            }
            int iD = this.f36387b.d();
            if (i11 >= 30) {
                C0471e.a(builderD, iD);
            } else if (i11 >= 29) {
                d.b(builderD, p317u.c.a(iD));
            }
            BiometricPrompt biometricPromptC = c.c(builderD);
            Context context = getContext();
            BiometricPrompt.CryptoObject cryptoObjectB = u.b(this.f36387b.f36436e);
            s sVar3 = this.f36387b;
            if (sVar3.f36438g == null) {
                sVar3.f36438g = new t();
            }
            t tVar = sVar3.f36438g;
            if (tVar.f36461b == null) {
                ((t.a) tVar.f36460a).getClass();
                tVar.f36461b = t.b.b();
            }
            CancellationSignal cancellationSignal = tVar.f36461b;
            f fVar = new f();
            s sVar4 = this.f36387b;
            if (sVar4.f36437f == null) {
                sVar4.f36437f = new C3319b(new s.a(sVar4));
            }
            C3319b c3319b = sVar4.f36437f;
            if (c3319b.f36380a == null) {
                c3319b.f36380a = C3319b.a.a(c3319b.f36382c);
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = c3319b.f36380a;
            try {
                if (cryptoObjectB == null) {
                    c.b(biometricPromptC, cancellationSignal, fVar, biometricPrompt$AuthenticationCallback);
                } else {
                    c.a(biometricPromptC, cryptoObjectB, cancellationSignal, fVar, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e10) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
                k(1, context != null ? context.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = requireContext().getApplicationContext();
        p350w0.b bVarB = p350w0.b.b(applicationContext);
        Context context2 = bVarB.f36782a;
        FingerprintManager fingerprintManagerC = w0.b.a.c(context2);
        if (fingerprintManagerC == null || !w0.b.a.e(fingerprintManagerC)) {
            i10 = 12;
        } else {
            FingerprintManager fingerprintManagerC2 = w0.b.a.c(context2);
            i10 = (fingerprintManagerC2 == null || !w0.b.a.d(fingerprintManagerC2)) ? 11 : 0;
        }
        if (i10 != 0) {
            k(i10, v.a(applicationContext, i10));
            return;
        }
        if (isAdded()) {
            this.f36387b.f36452u = true;
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 28 || str == null) {
                this.f36386a.postDelayed(new m(this), 500L);
                w wVar = new w();
                t parentFragmentManager = getParentFragmentManager();
                wVar.f15057n = false;
                wVar.f15058o = true;
                parentFragmentManager.getClass();
                C1464a c1464a = new C1464a(parentFragmentManager);
                c1464a.f14914o = true;
                c1464a.c(0, wVar, "androidx.biometric.FingerprintDialogFragment", 1);
                c1464a.f(false, true);
                break;
            }
            String[] stringArray = applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
            int length = stringArray.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    this.f36386a.postDelayed(new m(this), 500L);
                    w wVar2 = new w();
                    t parentFragmentManager2 = getParentFragmentManager();
                    wVar2.f15057n = false;
                    wVar2.f15058o = true;
                    parentFragmentManager2.getClass();
                    C1464a c1464a2 = new C1464a(parentFragmentManager2);
                    c1464a2.f14914o = true;
                    c1464a2.c(0, wVar2, "androidx.biometric.FingerprintDialogFragment", 1);
                    c1464a2.f(false, true);
                    break;
                }
                if (str.startsWith(stringArray[i12])) {
                    break;
                } else {
                    i12++;
                }
            }
            s sVar5 = this.f36387b;
            sVar5.f36441j = 0;
            q.c cVar = sVar5.f36436e;
            if (cVar != null) {
                Cipher cipher = cVar.f36416b;
                if (cipher != null) {
                    dVar = new w0.b.d(cipher);
                } else {
                    Signature signature = cVar.f36415a;
                    if (signature != null) {
                        dVar = new w0.b.d(signature);
                    } else {
                        Mac mac = cVar.f36417c;
                        if (mac != null) {
                            dVar = new w0.b.d(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && cVar.f36418d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            s sVar6 = this.f36387b;
            if (sVar6.f36438g == null) {
                sVar6.f36438g = new t();
            }
            t tVar2 = sVar6.f36438g;
            if (tVar2.f36462c == null) {
                ((t.a) tVar2.f36460a).getClass();
                tVar2.f36462c = new A0.d();
            }
            A0.d dVar4 = tVar2.f36462c;
            s sVar7 = this.f36387b;
            if (sVar7.f36437f == null) {
                sVar7.f36437f = new C3319b(new s.a(sVar7));
            }
            C3319b c3319b2 = sVar7.f36437f;
            if (c3319b2.f36381b == null) {
                c3319b2.f36381b = new C3318a(c3319b2);
            }
            try {
                bVarB.a(dVar, dVar4, c3319b2.f36381b);
            } catch (NullPointerException e11) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e11);
                k(1, v.a(applicationContext, 1));
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f36387b.f36444m = false;
            if (i11 == -1) {
                m(new q.b(null, 1));
            } else {
                k(10, getString(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        s sVar = (s) new U(getActivity()).a(s.class);
        this.f36387b = sVar;
        if (sVar.f36447p == null) {
            sVar.f36447p = new z<>();
        }
        sVar.f36447p.e(this, new p317u.g(this));
        s sVar2 = this.f36387b;
        if (sVar2.f36448q == null) {
            sVar2.f36448q = new z<>();
        }
        sVar2.f36448q.e(this, new p317u.h(this));
        s sVar3 = this.f36387b;
        if (sVar3.f36449r == null) {
            sVar3.f36449r = new z<>();
        }
        sVar3.f36449r.e(this, new p317u.i(this));
        s sVar4 = this.f36387b;
        if (sVar4.f36450s == null) {
            sVar4.f36450s = new z<>();
        }
        sVar4.f36450s.e(this, new j(this));
        s sVar5 = this.f36387b;
        if (sVar5.f36451t == null) {
            sVar5.f36451t = new z<>();
        }
        sVar5.f36451t.e(this, new k(this));
        s sVar6 = this.f36387b;
        if (sVar6.f36453v == null) {
            sVar6.f36453v = new z<>();
        }
        sVar6.f36453v.e(this, new l(this));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && p317u.c.a(this.f36387b.d())) {
            s sVar = this.f36387b;
            sVar.f36446o = true;
            this.f36386a.postDelayed(new i(sVar), 250L);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.f36387b.f36444m) {
            return;
        }
        ActivityC1473j activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            e(0);
        }
    }
}
