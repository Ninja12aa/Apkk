package p118h7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p087f7.b;
import p102g7.c;
import p150j7.f;
import p150j7.i;
import p150j7.p;

/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f28689d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0336a f28690e = new C0336a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f28691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28693c;

    /* JADX INFO: renamed from: h7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrfAesCmac.java */
    public class C0336a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return i.f30617b.f30620a.a("AES/ECB/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private a(byte[] bArr) throws GeneralSecurityException {
        p.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f28691a = secretKeySpec;
        if (!f28689d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = f28690e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrA = b.a(cipher.doFinal(new byte[16]));
        this.f28692b = bArrA;
        this.f28693c = b.a(bArrA);
    }

    public static a b(p102g7.a aVar) {
        return new a(aVar.f27530b.c(V6.p.f8546a));
    }

    @Override // p102g7.c
    public final byte[] a(int i10, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrD;
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!f28689d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = f28690e.get();
        cipher.init(1, this.f28691a);
        int length = bArr.length;
        int i11 = length == 0 ? 1 : ((length - 1) / 16) + 1;
        if (i11 * 16 == bArr.length) {
            bArrD = f.c((i11 - 1) * 16, 16, bArr, this.f28692b);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i11 - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrD = f.d(bArrCopyOf, this.f28693c);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i12 = 0; i12 < i11 - 1; i12++) {
            int i13 = i12 * 16;
            for (int i14 = 0; i14 < 16; i14++) {
                bArr3[i14] = (byte) (bArr2[i14] ^ bArr[i14 + i13]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        for (int i15 = 0; i15 < 16; i15++) {
            bArr3[i15] = (byte) (bArr2[i15] ^ bArrD[i15]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i10 ? bArr2 : Arrays.copyOf(bArr2, i10);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}
