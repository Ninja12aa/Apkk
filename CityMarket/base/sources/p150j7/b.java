package p150j7;

import V6.p;
import W6.C1257j;
import W6.C1260m;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p055d7.G;
import p055d7.J;
import p102g7.c;

/* JADX INFO: compiled from: AesEaxJce.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements V6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f30579e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f30580f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f30581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f30583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30584d;

    /* JADX INFO: compiled from: AesEaxJce.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return i.f30617b.f30620a.a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public b(byte[] bArr, int i10) {
        this(bArr, i10, new byte[0]);
    }

    private b(byte[] bArr, int i10, byte[] bArr2) throws GeneralSecurityException {
        if (!f30579e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i10 != 12 && i10 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f30584d = i10;
        p.a(bArr.length);
        this.f30583c = new SecretKeySpec(bArr, "AES");
        this.f30582b = m.b(p102g7.a.d(p102g7.b.b(bArr.length), p166k7.b.a(bArr, p.f8546a)));
        this.f30581a = bArr2;
    }

    public static b c(C1257j c1257j) throws GeneralSecurityException {
        if (!f30579e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        C1260m c1260m = c1257j.f9065a;
        if (c1260m.f9078c != 16) {
            throw new GeneralSecurityException(Dc.a.k(c1260m.f9078c, "AesEaxJce only supports 16 byte tag size, not "));
        }
        return new b(c1257j.f9066b.c(p.f8546a), c1260m.f9077b, c1257j.f9067c.c());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f30581a;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i10 = this.f30584d;
        if (length > (length2 - i10) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i10 + bArr.length + 16);
        byte[] bArrA = G.a(i10);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr3.length, i10);
        byte[] bArrD = d(0, bArrA, 0, bArrA.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD2 = d(1, bArr2, 0, bArr2.length);
        Cipher cipher = f30580f.get();
        cipher.init(1, this.f30583c, new IvParameterSpec(bArrD));
        cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + i10);
        byte[] bArrD3 = d(2, bArrCopyOf, bArr3.length + i10, bArr.length);
        int length3 = bArr3.length + bArr.length + i10;
        for (int i11 = 0; i11 < 16; i11++) {
            bArrCopyOf[length3 + i11] = (byte) ((bArrD2[i11] ^ bArrD[i11]) ^ bArrD3[i11]);
        }
        return bArrCopyOf;
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f30581a;
        int length2 = length - bArr3.length;
        int i10 = this.f30584d;
        int i11 = (length2 - i10) - 16;
        if (i11 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrD = d(0, bArr, bArr3.length, i10);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD2 = d(1, bArr2, 0, bArr2.length);
        byte[] bArrD3 = d(2, bArr, bArr3.length + i10, i11);
        int length3 = bArr.length - 16;
        byte b10 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            b10 = (byte) (b10 | (((bArr[length3 + i12] ^ bArrD2[i12]) ^ bArrD[i12]) ^ bArrD3[i12]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = f30580f.get();
        cipher.init(1, this.f30583c, new IvParameterSpec(bArrD));
        return cipher.doFinal(bArr, bArr3.length + i10, i11);
    }

    public final byte[] d(int i10, byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12 + 16];
        bArr2[15] = (byte) i10;
        System.arraycopy(bArr, i11, bArr2, 16, i12);
        return this.f30582b.a(16, bArr2);
    }
}
