package h3;

import B.AbstractC0025m0;
import G2.j;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e3.InterfaceC0922a;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import r3.q;
import r3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1036a implements InterfaceC0922a {

    /* renamed from: b, reason: collision with root package name */
    public static final j f7674b = new j(4);

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f7675c;

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f7676a;

    static {
        boolean z3;
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f7675c = z3;
    }

    public C1036a(byte[] bArr) {
        r.a(bArr.length);
        this.f7676a = new SecretKeySpec(bArr, "AES");
    }

    public static AlgorithmParameterSpec c(byte[] bArr, int i6) {
        if (f7675c) {
            return new GCMParameterSpec(RecognitionOptions.ITF, bArr, 0, i6);
        }
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            return new IvParameterSpec(bArr, 0, i6);
        }
        throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= 2147483619) {
            byte[] bArr3 = new byte[bArr.length + 28];
            byte[] a6 = q.a(12);
            System.arraycopy(a6, 0, bArr3, 0, 12);
            AlgorithmParameterSpec c6 = c(a6, a6.length);
            j jVar = f7674b;
            ((Cipher) jVar.get()).init(1, this.f7676a, c6);
            if (bArr2 != null && bArr2.length != 0) {
                ((Cipher) jVar.get()).updateAAD(bArr2);
            }
            int doFinal = ((Cipher) jVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
            if (doFinal == bArr.length + 16) {
                return bArr3;
            }
            throw new GeneralSecurityException(AbstractC0025m0.k("encryption failed; GCM tag must be 16 bytes, but got only ", doFinal - bArr.length, " bytes"));
        }
        throw new GeneralSecurityException("plaintext too long");
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= 28) {
            AlgorithmParameterSpec c6 = c(bArr, 12);
            j jVar = f7674b;
            ((Cipher) jVar.get()).init(2, this.f7676a, c6);
            if (bArr2 != null && bArr2.length != 0) {
                ((Cipher) jVar.get()).updateAAD(bArr2);
            }
            return ((Cipher) jVar.get()).doFinal(bArr, 12, bArr.length - 12);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }
}
