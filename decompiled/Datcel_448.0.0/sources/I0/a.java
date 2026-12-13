package I0;

import A0.B;
import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class a implements A0.h {

    /* renamed from: a, reason: collision with root package name */
    public final A0.h f3013a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3014b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3015c;

    /* renamed from: d, reason: collision with root package name */
    public CipherInputStream f3016d;

    public a(A0.h hVar, byte[] bArr, byte[] bArr2) {
        this.f3013a = hVar;
        this.f3014b = bArr;
        this.f3015c = bArr2;
    }

    @Override // A0.h
    public final void close() {
        if (this.f3016d != null) {
            this.f3016d = null;
            this.f3013a.close();
        }
    }

    @Override // A0.h
    public final void i(B b9) {
        b9.getClass();
        this.f3013a.i(b9);
    }

    @Override // A0.h
    public final Map l() {
        return this.f3013a.l();
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        this.f3016d.getClass();
        int read = this.f3016d.read(bArr, i9, i10);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f3013a.s();
    }

    @Override // A0.h
    public final long z(A0.k kVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f3014b, "AES"), new IvParameterSpec(this.f3015c));
                A0.j jVar = new A0.j(this.f3013a, kVar);
                this.f3016d = new CipherInputStream(jVar, cipher);
                if (jVar.f37d) {
                    return -1L;
                }
                jVar.f34a.z(jVar.f35b);
                jVar.f37d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e9) {
                throw new RuntimeException(e9);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new RuntimeException(e10);
        }
    }
}
