package t;

import a7.C0363a;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.linn.datcel.R;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import l0.C0938V;
import l0.C0942a;
import o0.C1021b;
import o0.C1022c;
import o4.C1035e;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class o extends AbstractComponentCallbacksC0965x {

    /* renamed from: k0, reason: collision with root package name */
    public final Handler f16094k0 = new Handler(Looper.getMainLooper());

    /* renamed from: l0, reason: collision with root package name */
    public v f16095l0;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void B(int i9, int i10, Intent intent) {
        super.B(i9, i10, intent);
        if (i9 == 1) {
            this.f16095l0.m = false;
            if (i10 == -1) {
                h0(new r(null, 1));
            } else {
                f0(10, u(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        if (o() == null) {
            return;
        }
        AbstractActivityC0918A owner = o();
        kotlin.jvm.internal.k.f(owner, "owner");
        Z j9 = owner.j();
        X factory = owner.n();
        C1021b g2 = owner.g();
        kotlin.jvm.internal.k.f(factory, "factory");
        C1022c c1022c = new C1022c(j9, factory, (com.google.crypto.tink.internal.g) g2);
        kotlin.jvm.internal.e a2 = kotlin.jvm.internal.s.a(v.class);
        String b9 = a2.b();
        if (b9 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        v vVar = (v) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
        this.f16095l0 = vVar;
        if (vVar.f16113p == null) {
            vVar.f16113p = new androidx.lifecycle.B();
        }
        vVar.f16113p.d(this, new g(this, 0));
        v vVar2 = this.f16095l0;
        if (vVar2.f16114q == null) {
            vVar2.f16114q = new androidx.lifecycle.B();
        }
        vVar2.f16114q.d(this, new h(this, 0));
        v vVar3 = this.f16095l0;
        if (vVar3.f16115r == null) {
            vVar3.f16115r = new androidx.lifecycle.B();
        }
        vVar3.f16115r.d(this, new i(this, 0));
        v vVar4 = this.f16095l0;
        if (vVar4.f16116s == null) {
            vVar4.f16116s = new androidx.lifecycle.B();
        }
        vVar4.f16116s.d(this, new g(this, 1));
        v vVar5 = this.f16095l0;
        if (vVar5.f16117t == null) {
            vVar5.f16117t = new androidx.lifecycle.B();
        }
        vVar5.f16117t.d(this, new h(this, 1));
        v vVar6 = this.f16095l0;
        if (vVar6.f16119v == null) {
            vVar6.f16119v = new androidx.lifecycle.B();
        }
        vVar6.f16119v.d(this, new i(this, 1));
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void N() {
        this.f13982S = true;
        if (Build.VERSION.SDK_INT == 29 && D2.e.p(this.f16095l0.c())) {
            v vVar = this.f16095l0;
            vVar.f16112o = true;
            this.f16094k0.postDelayed(new n(vVar, 2), 250L);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void O() {
        this.f13982S = true;
        if (Build.VERSION.SDK_INT >= 29 || this.f16095l0.m) {
            return;
        }
        AbstractActivityC0918A o8 = o();
        if (o8 == null || !o8.isChangingConfigurations()) {
            Z(0);
        }
    }

    public final void Z(int i9) {
        if (i9 == 3 || !this.f16095l0.f16112o) {
            if (d0()) {
                this.f16095l0.f16109j = i9;
                if (i9 == 1) {
                    g0(10, P7.i.i(q(), 10));
                }
            }
            v vVar = this.f16095l0;
            if (vVar.f16106g == null) {
                vVar.f16106g = new l5.g(13);
            }
            l5.g gVar = vVar.f16106g;
            CancellationSignal cancellationSignal = (CancellationSignal) gVar.f14178b;
            if (cancellationSignal != null) {
                try {
                    w.a(cancellationSignal);
                } catch (NullPointerException e9) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e9);
                }
                gVar.f14178b = null;
            }
            D2.p pVar = (D2.p) gVar.f14179c;
            if (pVar != null) {
                try {
                    pVar.d();
                } catch (NullPointerException e10) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e10);
                }
                gVar.f14179c = null;
            }
        }
    }

    public final void a0() {
        this.f16095l0.f16110k = false;
        b0();
        if (!this.f16095l0.m && x()) {
            C0942a c0942a = new C0942a(s());
            c0942a.h(this);
            c0942a.e(true, true);
        }
        Context q4 = q();
        if (q4 != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : q4.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        v vVar = this.f16095l0;
                        vVar.f16111n = true;
                        this.f16094k0.postDelayed(new n(vVar, 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void b0() {
        this.f16095l0.f16110k = false;
        if (x()) {
            C0930M s5 = s();
            C c3 = (C) s5.C("androidx.biometric.FingerprintDialogFragment");
            if (c3 != null) {
                if (c3.x()) {
                    c3.Z(true, false);
                    return;
                }
                C0942a c0942a = new C0942a(s5);
                c0942a.h(c3);
                c0942a.e(true, true);
            }
        }
    }

    public final boolean c0() {
        return Build.VERSION.SDK_INT <= 28 && D2.e.p(this.f16095l0.c());
    }

    public final boolean d0() {
        Context q4;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 28) {
            return true;
        }
        AbstractActivityC0918A o8 = o();
        if (o8 != null && this.f16095l0.f16104e != null) {
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            if (i9 == 28) {
                if (str != null) {
                    for (String str3 : o8.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                        if (str.equalsIgnoreCase(str3)) {
                            return true;
                        }
                    }
                }
                String str4 = Build.MODEL;
                if (str4 != null) {
                    for (String str5 : o8.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                        if (str4.startsWith(str5)) {
                            return true;
                        }
                    }
                }
            }
        }
        return Build.VERSION.SDK_INT == 28 && ((q4 = q()) == null || q4.getPackageManager() == null || !E.a(q4.getPackageManager()));
    }

    public final void e0() {
        AbstractActivityC0918A o8 = o();
        if (o8 == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a2 = D.a(o8);
        if (a2 == null) {
            f0(12, u(R.string.generic_error_no_keyguard));
            return;
        }
        L0.d dVar = this.f16095l0.f16103d;
        CharSequence charSequence = dVar != null ? (CharSequence) dVar.f4149c : null;
        CharSequence charSequence2 = dVar != null ? (CharSequence) dVar.f4150d : null;
        CharSequence charSequence3 = dVar != null ? (CharSequence) dVar.f4151e : null;
        if (charSequence2 == null) {
            charSequence2 = charSequence3;
        }
        Intent a4 = j.a(a2, charSequence, charSequence2);
        if (a4 == null) {
            f0(14, u(R.string.generic_error_no_device_credential));
            return;
        }
        this.f16095l0.m = true;
        if (d0()) {
            b0();
        }
        a4.setFlags(134742016);
        startActivityForResult(a4, 1);
    }

    public final void f0(int i9, CharSequence charSequence) {
        g0(i9, charSequence);
        a0();
    }

    public final void g0(int i9, CharSequence charSequence) {
        v vVar = this.f16095l0;
        if (vVar.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!vVar.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        vVar.l = false;
        Executor executor = vVar.f16101b;
        if (executor == null) {
            executor = new Q.b(4);
        }
        executor.execute(new R.a(this, i9, charSequence));
    }

    public final void h0(r rVar) {
        v vVar = this.f16095l0;
        if (vVar.l) {
            vVar.l = false;
            Executor executor = vVar.f16101b;
            if (executor == null) {
                executor = new Q.b(4);
            }
            executor.execute(new f(this, rVar));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        a0();
    }

    public final void i0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = u(R.string.default_error_msg);
        }
        this.f16095l0.f(2);
        this.f16095l0.e(charSequence);
    }

    public final void j0() {
        int i9;
        if (this.f16095l0.f16110k) {
            return;
        }
        if (q() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        v vVar = this.f16095l0;
        vVar.f16110k = true;
        vVar.l = true;
        String str = null;
        r4 = null;
        r4 = null;
        r4 = null;
        p2.b bVar = null;
        if (d0()) {
            Context applicationContext = U().getApplicationContext();
            u3.k kVar = new u3.k(applicationContext, (byte) 0);
            FingerprintManager d4 = u3.k.d(applicationContext);
            if (d4 == null || !d4.isHardwareDetected()) {
                i9 = 12;
            } else {
                FingerprintManager d7 = u3.k.d(applicationContext);
                i9 = (d7 == null || !d7.hasEnrolledFingerprints()) ? 11 : 0;
            }
            if (i9 != 0) {
                f0(i9, P7.i.i(applicationContext, i9));
                return;
            }
            if (x()) {
                this.f16095l0.f16118u = true;
                String str2 = Build.MODEL;
                if (Build.VERSION.SDK_INT == 28 && str2 != null) {
                    for (String str3 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                        if (str2.startsWith(str3)) {
                            break;
                        }
                    }
                }
                this.f16094k0.postDelayed(new f(this, 1), 500L);
                new C().c0(s(), "androidx.biometric.FingerprintDialogFragment");
                v vVar2 = this.f16095l0;
                vVar2.f16109j = 0;
                C0938V c0938v = vVar2.f16104e;
                if (c0938v != null) {
                    Cipher cipher = (Cipher) c0938v.f13833b;
                    if (cipher != null) {
                        bVar = new p2.b(cipher);
                    } else {
                        Signature signature = (Signature) c0938v.f13832a;
                        if (signature != null) {
                            bVar = new p2.b(signature);
                        } else {
                            Mac mac = (Mac) c0938v.f13834c;
                            if (mac != null) {
                                bVar = new p2.b(mac);
                            } else if (Build.VERSION.SDK_INT >= 30 && ((IdentityCredential) c0938v.f13835d) != null) {
                                Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                            }
                        }
                    }
                }
                v vVar3 = this.f16095l0;
                if (vVar3.f16106g == null) {
                    vVar3.f16106g = new l5.g(13);
                }
                l5.g gVar = vVar3.f16106g;
                if (((D2.p) gVar.f14179c) == null) {
                    gVar.f14179c = new D2.p(2);
                }
                D2.p pVar = (D2.p) gVar.f14179c;
                v vVar4 = this.f16095l0;
                if (vVar4.f16105f == null) {
                    vVar4.f16105f = new C1035e(new t(vVar4));
                }
                C1035e c1035e = vVar4.f16105f;
                if (((C0363a) c1035e.f14638b) == null) {
                    c1035e.f14638b = new C0363a(c1035e, 25);
                }
                try {
                    kVar.b(bVar, pVar, (C0363a) c1035e.f14638b);
                    return;
                } catch (NullPointerException e9) {
                    Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e9);
                    f0(1, P7.i.i(applicationContext, 1));
                    return;
                }
            }
            return;
        }
        BiometricPrompt.Builder d9 = k.d(U().getApplicationContext());
        L0.d dVar = this.f16095l0.f16103d;
        CharSequence charSequence = dVar != null ? (CharSequence) dVar.f4149c : null;
        CharSequence charSequence2 = dVar != null ? (CharSequence) dVar.f4150d : null;
        CharSequence charSequence3 = dVar != null ? (CharSequence) dVar.f4151e : null;
        if (charSequence != null) {
            k.h(d9, charSequence);
        }
        if (charSequence2 != null) {
            k.g(d9, charSequence2);
        }
        if (charSequence3 != null) {
            k.e(d9, charSequence3);
        }
        v vVar5 = this.f16095l0;
        String str4 = vVar5.f16108i;
        String str5 = StringUtils.EMPTY;
        if (str4 != null) {
            str = str4;
        } else {
            L0.d dVar2 = vVar5.f16103d;
            if (dVar2 != null && (str = (String) dVar2.f4152f) == null) {
                str = StringUtils.EMPTY;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            Executor executor = this.f16095l0.f16101b;
            if (executor == null) {
                executor = new Q.b(4);
            }
            v vVar6 = this.f16095l0;
            if (vVar6.f16107h == null) {
                vVar6.f16107h = new u(vVar6);
            }
            k.f(d9, str, executor, vVar6.f16107h);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            L0.d dVar3 = this.f16095l0.f16103d;
            l.a(d9, dVar3 == null || dVar3.f4147a);
        }
        int c3 = this.f16095l0.c();
        if (i10 >= 30) {
            m.a(d9, c3);
        } else if (i10 >= 29) {
            l.b(d9, D2.e.p(c3));
        }
        BiometricPrompt c9 = k.c(d9);
        Context q4 = q();
        BiometricPrompt.CryptoObject O5 = E2.e.O(this.f16095l0.f16104e);
        v vVar7 = this.f16095l0;
        if (vVar7.f16106g == null) {
            vVar7.f16106g = new l5.g(13);
        }
        l5.g gVar2 = vVar7.f16106g;
        if (((CancellationSignal) gVar2.f14178b) == null) {
            gVar2.f14178b = w.b();
        }
        CancellationSignal cancellationSignal = (CancellationSignal) gVar2.f14178b;
        Q.b bVar2 = new Q.b(3);
        v vVar8 = this.f16095l0;
        if (vVar8.f16105f == null) {
            vVar8.f16105f = new C1035e(new t(vVar8));
        }
        C1035e c1035e2 = vVar8.f16105f;
        if (((BiometricPrompt$AuthenticationCallback) c1035e2.f14637a) == null) {
            c1035e2.f14637a = AbstractC1251b.a((t) c1035e2.f14639c);
        }
        BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = (BiometricPrompt$AuthenticationCallback) c1035e2.f14637a;
        try {
            if (O5 == null) {
                k.b(c9, cancellationSignal, bVar2, biometricPrompt$AuthenticationCallback);
            } else {
                k.a(c9, O5, cancellationSignal, bVar2, biometricPrompt$AuthenticationCallback);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            if (q4 != null) {
                str5 = q4.getString(R.string.default_error_msg);
            }
            f0(1, str5);
        }
    }
}
