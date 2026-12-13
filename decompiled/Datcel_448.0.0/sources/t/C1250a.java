package t;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import l0.C0938V;

/* renamed from: t.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1250a extends BiometricPrompt$AuthenticationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1253d f16081a;

    public C1250a(AbstractC1253d abstractC1253d) {
        this.f16081a = abstractC1253d;
    }

    public void onAuthenticationError(int i9, CharSequence charSequence) {
        this.f16081a.a(i9, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((t) this.f16081a).f16098a;
        if (weakReference.get() == null || !((v) weakReference.get()).l) {
            return;
        }
        v vVar = (v) weakReference.get();
        if (vVar.f16116s == null) {
            vVar.f16116s = new androidx.lifecycle.B();
        }
        v.h(vVar.f16116s, Boolean.TRUE);
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b9;
        C0938V c0938v = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d4 = y.d(cryptoObject);
            if (d4 != null) {
                c0938v = new C0938V(d4);
            } else {
                Signature f9 = y.f(cryptoObject);
                if (f9 != null) {
                    c0938v = new C0938V(f9);
                } else {
                    Mac e9 = y.e(cryptoObject);
                    if (e9 != null) {
                        c0938v = new C0938V(e9);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b9 = z.b(cryptoObject)) != null) {
                        c0938v = new C0938V(b9);
                    }
                }
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        int i10 = -1;
        if (i9 >= 30) {
            if (authenticationResult != null) {
                i10 = AbstractC1252c.a(authenticationResult);
            }
        } else if (i9 != 29) {
            i10 = 2;
        }
        this.f16081a.b(new r(c0938v, i10));
    }

    public void onAuthenticationHelp(int i9, CharSequence charSequence) {
    }
}
