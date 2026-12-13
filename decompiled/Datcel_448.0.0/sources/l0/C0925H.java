package l0;

import android.os.Build;
import android.util.Log;
import com.linn.datcel.R;
import h.C0776a;
import java.util.concurrent.Executor;
import n7.C1011b;
import o0.C1021b;
import o0.C1022c;

/* renamed from: l0.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0925H implements h.b {

    /* renamed from: a, reason: collision with root package name */
    public final C0930M f13749a;

    public C0925H(AbstractActivityC0918A abstractActivityC0918A, Executor executor, C1011b c1011b) {
        if (abstractActivityC0918A == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        C0930M p9 = abstractActivityC0918A.p();
        androidx.lifecycle.Z j9 = abstractActivityC0918A.j();
        androidx.lifecycle.X factory = abstractActivityC0918A.n();
        C1021b g2 = abstractActivityC0918A.g();
        kotlin.jvm.internal.k.f(factory, "factory");
        C1022c c1022c = new C1022c(j9, factory, (com.google.crypto.tink.internal.g) g2);
        kotlin.jvm.internal.e a2 = kotlin.jvm.internal.s.a(t.v.class);
        String b9 = a2.b();
        if (b9 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        t.v vVar = (t.v) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
        this.f13749a = p9;
        vVar.f16101b = executor;
        vVar.f16102c = c1011b;
    }

    public void a(L0.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        C0930M c0930m = this.f13749a;
        if (c0930m == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (c0930m.O()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        C0930M c0930m2 = this.f13749a;
        t.o oVar = (t.o) c0930m2.C("androidx.biometric.BiometricFragment");
        if (oVar == null) {
            oVar = new t.o();
            C0942a c0942a = new C0942a(c0930m2);
            c0942a.f(0, oVar, "androidx.biometric.BiometricFragment", 1);
            c0942a.e(true, true);
            c0930m2.z(true);
            c0930m2.D();
        }
        AbstractActivityC0918A o8 = oVar.o();
        if (o8 == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        t.v vVar = oVar.f16095l0;
        vVar.f16103d = dVar;
        int i9 = dVar.f4148b;
        if (i9 == 0) {
            i9 = 255;
        }
        if (Build.VERSION.SDK_INT >= 30 || i9 != 15) {
            vVar.f16104e = null;
        } else {
            vVar.f16104e = E2.e.h();
        }
        if (oVar.c0()) {
            oVar.f16095l0.f16108i = oVar.u(R.string.confirm_device_credential_password);
        } else {
            oVar.f16095l0.f16108i = null;
        }
        if (oVar.c0() && new C1022c(new u3.k(o8)).a(255) != 0) {
            oVar.f16095l0.l = true;
            oVar.e0();
        } else if (oVar.f16095l0.f16111n) {
            oVar.f16094k0.postDelayed(new t.n(oVar), 600L);
        } else {
            oVar.j0();
        }
    }

    @Override // h.b
    public void b(Object obj) {
        C0776a c0776a = (C0776a) obj;
        C0930M c0930m = this.f13749a;
        C0926I c0926i = (C0926I) c0930m.f13760F.pollFirst();
        if (c0926i == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        C0938V c0938v = c0930m.f13772c;
        String str = c0926i.f13750a;
        AbstractComponentCallbacksC0965x i9 = c0938v.i(str);
        if (i9 != null) {
            i9.B(c0926i.f13751b, c0776a.f12307a, c0776a.f12308b);
        } else {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    public C0925H(C0930M c0930m) {
        this.f13749a = c0930m;
    }
}
