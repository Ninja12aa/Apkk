package p317u;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.ComponentCallbacksC1470g;
import androidx.fragment.app.t;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC1493p;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.U;
import com.citymarket.nuevaapp.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: BiometricPrompt.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f36412a;

    /* JADX INFO: compiled from: BiometricPrompt.java */
    public static abstract class a {
        public void onAuthenticationError(int i10, @NonNull CharSequence charSequence) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(@NonNull b bVar) {
        }
    }

    /* JADX INFO: compiled from: BiometricPrompt.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f36413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36414b;

        public b(c cVar, int i10) {
            this.f36413a = cVar;
            this.f36414b = i10;
        }
    }

    /* JADX INFO: compiled from: BiometricPrompt.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Signature f36415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Cipher f36416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Mac f36417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final IdentityCredential f36418d;

        public c(@NonNull IdentityCredential identityCredential) {
            this.f36415a = null;
            this.f36416b = null;
            this.f36417c = null;
            this.f36418d = identityCredential;
        }

        public c(@NonNull Signature signature) {
            this.f36415a = signature;
            this.f36416b = null;
            this.f36417c = null;
            this.f36418d = null;
        }

        public c(@NonNull Cipher cipher) {
            this.f36415a = null;
            this.f36416b = cipher;
            this.f36417c = null;
            this.f36418d = null;
        }

        public c(@NonNull Mac mac) {
            this.f36415a = null;
            this.f36416b = null;
            this.f36417c = mac;
            this.f36418d = null;
        }
    }

    /* JADX INFO: compiled from: BiometricPrompt.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final CharSequence f36419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f36420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f36421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CharSequence f36422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f36423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f36424f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36425g;

        /* JADX INFO: compiled from: BiometricPrompt.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f36426a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f36427b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public String f36428c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public String f36429d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f36430e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f36431f = 0;
        }

        public d(@NonNull CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f36419a = charSequence;
            this.f36420b = charSequence2;
            this.f36421c = charSequence3;
            this.f36422d = charSequence4;
            this.f36423e = z10;
            this.f36424f = z11;
            this.f36425g = i10;
        }
    }

    /* JADX INFO: compiled from: BiometricPrompt.java */
    public static class e implements InterfaceC1493p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<s> f36432a;

        public e(@NonNull s sVar) {
            this.f36432a = new WeakReference<>(sVar);
        }

        @B(Lifecycle.Event.ON_DESTROY)
        public void resetCallback() {
            WeakReference<s> weakReference = this.f36432a;
            if (weakReference.get() != null) {
                weakReference.get().f36434c = null;
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public q(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull Executor executor, @NonNull a aVar) {
        if (componentCallbacksC1470g == null) {
            throw new IllegalArgumentException("Fragment must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        ActivityC1473j activity = componentCallbacksC1470g.getActivity();
        t childFragmentManager = componentCallbacksC1470g.getChildFragmentManager();
        s sVarB = b(activity);
        if (sVarB != null) {
            componentCallbacksC1470g.getLifecycle().a(new e(sVarB));
        }
        this.f36412a = childFragmentManager;
        if (sVarB != null) {
            sVarB.f36433b = executor;
            sVarB.f36434c = aVar;
        }
    }

    public q(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull a aVar) {
        if (componentCallbacksC1470g == null) {
            throw new IllegalArgumentException("Fragment must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        ActivityC1473j activity = componentCallbacksC1470g.getActivity();
        t childFragmentManager = componentCallbacksC1470g.getChildFragmentManager();
        s sVarB = b(activity);
        if (sVarB != null) {
            componentCallbacksC1470g.getLifecycle().a(new e(sVarB));
        }
        this.f36412a = childFragmentManager;
        if (sVarB != null) {
            sVarB.f36434c = aVar;
        }
    }

    @SuppressLint({"LambdaLast"})
    public q(@NonNull ActivityC1473j activityC1473j, @NonNull Executor executor, @NonNull a aVar) {
        if (activityC1473j == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        t supportFragmentManager = activityC1473j.getSupportFragmentManager();
        s sVarB = b(activityC1473j);
        this.f36412a = supportFragmentManager;
        if (sVarB != null) {
            sVarB.f36433b = executor;
            sVarB.f36434c = aVar;
        }
    }

    public q(@NonNull ActivityC1473j activityC1473j, @NonNull a aVar) {
        if (activityC1473j == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        t supportFragmentManager = activityC1473j.getSupportFragmentManager();
        s sVarB = b(activityC1473j);
        this.f36412a = supportFragmentManager;
        if (sVarB != null) {
            sVarB.f36434c = aVar;
        }
    }

    public static s b(ActivityC1473j activityC1473j) {
        if (activityC1473j != null) {
            return (s) new U(activityC1473j).a(s.class);
        }
        return null;
    }

    public final void a(@NonNull d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        t tVar = this.f36412a;
        if (tVar == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (tVar.O()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        t tVar2 = this.f36412a;
        p317u.e eVar = (p317u.e) tVar2.E("androidx.biometric.BiometricFragment");
        if (eVar == null) {
            eVar = new p317u.e();
            C1464a c1464a = new C1464a(tVar2);
            c1464a.c(0, eVar, "androidx.biometric.BiometricFragment", 1);
            c1464a.f(true, true);
            tVar2.A(true);
            tVar2.F();
        }
        ActivityC1473j activity = eVar.getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        s sVar = eVar.f36387b;
        sVar.f36435d = dVar;
        int i10 = dVar.f36425g;
        if (i10 == 0) {
            i10 = dVar.f36424f ? 255 | RecognitionOptions.TEZ_CODE : 255;
        }
        if (Build.VERSION.SDK_INT >= 30 || i10 != 15) {
            sVar.f36436e = null;
        } else {
            sVar.f36436e = u.a();
        }
        if (eVar.h()) {
            eVar.f36387b.f36440i = eVar.getString(R.string.confirm_device_credential_password);
        } else {
            eVar.f36387b.f36440i = null;
        }
        if (eVar.h() && new p(new p.c(activity)).a(C2606t1.f25309c) != 0) {
            eVar.f36387b.f36443l = true;
            eVar.j();
        } else if (eVar.f36387b.f36445n) {
            eVar.f36386a.postDelayed(new u.e.g(eVar), 600L);
        } else {
            eVar.o();
        }
    }
}
