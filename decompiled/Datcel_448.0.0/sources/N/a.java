package N;

import a7.C0363a;
import android.hardware.fingerprint.FingerprintManager;
import androidx.lifecycle.B;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import l0.C0938V;
import o4.C1035e;
import p2.b;
import t.r;
import t.t;
import t.v;

/* loaded from: classes.dex */
public final class a extends FingerprintManager.AuthenticationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0363a f4419a;

    public a(C0363a c0363a) {
        this.f4419a = c0363a;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i9, CharSequence charSequence) {
        ((t) ((C1035e) this.f4419a.f8461b).f14639c).a(i9, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((t) ((C1035e) this.f4419a.f8461b).f14639c).f16098a;
        if (weakReference.get() == null || !((v) weakReference.get()).l) {
            return;
        }
        v vVar = (v) weakReference.get();
        if (vVar.f16116s == null) {
            vVar.f16116s = new B();
        }
        v.h(vVar.f16116s, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i9, CharSequence charSequence) {
        WeakReference weakReference = ((t) ((C1035e) this.f4419a.f8461b).f14639c).f16098a;
        if (weakReference.get() != null) {
            v vVar = (v) weakReference.get();
            if (vVar.f16115r == null) {
                vVar.f16115r = new B();
            }
            v.h(vVar.f16115r, charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        b bVar;
        FingerprintManager.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
        C0938V c0938v = null;
        if (cryptoObject != null) {
            if (cryptoObject.getCipher() != null) {
                bVar = new b(cryptoObject.getCipher());
            } else if (cryptoObject.getSignature() != null) {
                bVar = new b(cryptoObject.getSignature());
            } else if (cryptoObject.getMac() != null) {
                bVar = new b(cryptoObject.getMac());
            }
            C0363a c0363a = this.f4419a;
            c0363a.getClass();
            if (bVar != null) {
                Cipher cipher = (Cipher) bVar.f14913c;
                if (cipher != null) {
                    c0938v = new C0938V(cipher);
                } else {
                    Signature signature = (Signature) bVar.f14912b;
                    if (signature != null) {
                        c0938v = new C0938V(signature);
                    } else {
                        Mac mac = (Mac) bVar.f14914d;
                        if (mac != null) {
                            c0938v = new C0938V(mac);
                        }
                    }
                }
            }
            ((t) ((C1035e) c0363a.f8461b).f14639c).b(new r(c0938v, 2));
        }
        bVar = null;
        C0363a c0363a2 = this.f4419a;
        c0363a2.getClass();
        if (bVar != null) {
        }
        ((t) ((C1035e) c0363a2.f8461b).f14639c).b(new r(c0938v, 2));
    }
}
