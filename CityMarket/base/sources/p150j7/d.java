package p150j7;

import V6.p;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p055d7.J;
import p102g7.b;
import p102g7.c;
import p183l7.i;

/* JADX INFO: compiled from: AesSiv.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements V6.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f30588d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f30589e = new byte[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f30590f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f30591g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30594c;

    /* JADX INFO: compiled from: AesSiv.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return i.f30617b.f30620a.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public d(byte[] bArr) {
        this(bArr, p166k7.a.b(new byte[0]));
    }

    private d(byte[] bArr, p166k7.a aVar) throws GeneralSecurityException {
        if (!f30588d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (bArr.length != 32 && bArr.length != 64) {
            throw new InvalidKeyException(i.h("invalid key size: ", bArr.length, " bytes; key must have 32 or 64 bytes"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f30593b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f30592a = m.b(p102g7.a.d(b.b(bArrCopyOfRange.length), p166k7.b.a(bArrCopyOfRange, p.f8546a)));
        this.f30594c = aVar.c();
    }

    public static d c(p007a7.a aVar) {
        return new d(aVar.f10578b.c(p.f8546a), aVar.f10579c);
    }

    public static void e(int i10) throws GeneralSecurityException {
        if (i10 > 126) {
            throw new GeneralSecurityException(i.h("Too many associated datas: ", i10, " > 126"));
        }
    }

    @Override // V6.d
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[][] bArr3 = {bArr2};
        e(1);
        int length = bArr.length;
        byte[] bArr4 = this.f30594c;
        if (length > 2147483631 - bArr4.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = f30591g.get();
        byte[][] bArr5 = (byte[][]) Arrays.copyOf(bArr3, 2);
        bArr5[1] = bArr;
        byte[] bArrD = d(bArr5);
        byte[] bArr6 = (byte[]) bArrD.clone();
        bArr6[8] = (byte) (bArr6[8] & 127);
        bArr6[12] = (byte) (bArr6[12] & 127);
        cipher.init(1, new SecretKeySpec(this.f30593b, "AES"), new IvParameterSpec(bArr6));
        byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + bArrD.length + bArr.length);
        System.arraycopy(bArrD, 0, bArrCopyOf, bArr4.length, bArrD.length);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr4.length + bArrD.length) == bArr.length) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // V6.d
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[][] bArr3 = {bArr2};
        e(1);
        int length = bArr.length;
        byte[] bArr4 = this.f30594c;
        if (length < bArr4.length + 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        if (!J.a(bArr4, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = f30591g.get();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr4.length, bArr4.length + 16);
        byte[] bArr5 = (byte[]) bArrCopyOfRange.clone();
        bArr5[8] = (byte) (bArr5[8] & 127);
        bArr5[12] = (byte) (bArr5[12] & 127);
        cipher.init(2, new SecretKeySpec(this.f30593b, "AES"), new IvParameterSpec(bArr5));
        int length2 = bArr4.length + 16;
        int length3 = bArr.length - length2;
        byte[] bArrDoFinal = cipher.doFinal(bArr, length2, length3);
        if (length3 == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
            bArrDoFinal = new byte[0];
        }
        byte[][] bArr6 = (byte[][]) Arrays.copyOf(bArr3, 2);
        bArr6[1] = bArrDoFinal;
        if (MessageDigest.isEqual(bArrCopyOfRange, d(bArr6))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    public final byte[] d(byte[]... bArr) {
        byte[] bArrD;
        int length = bArr.length;
        c cVar = this.f30592a;
        if (length == 0) {
            return cVar.a(16, f30590f);
        }
        byte[] bArrA = cVar.a(16, f30589e);
        for (int i10 = 0; i10 < bArr.length - 1; i10++) {
            byte[] bArr2 = bArr[i10];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrA = f.d(p087f7.b.a(bArrA), cVar.a(16, bArr2));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < bArrA.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - bArrA.length;
            bArrD = Arrays.copyOf(bArr3, bArr3.length);
            for (int i11 = 0; i11 < bArrA.length; i11++) {
                int i12 = length2 + i11;
                bArrD[i12] = (byte) (bArrD[i12] ^ bArrA[i11]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr3, 16);
            bArrCopyOf[bArr3.length] = -128;
            bArrD = f.d(bArrCopyOf, p087f7.b.a(bArrA));
        }
        return cVar.a(16, bArrD);
    }
}
