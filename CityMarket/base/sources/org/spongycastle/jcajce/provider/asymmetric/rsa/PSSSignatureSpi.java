package org.spongycastle.jcajce.provider.asymmetric.rsa;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import p107gc.A1;
import p107gc.C2718d;
import p107gc.C2803r1;
import p107gc.C2843y;
import p107gc.E3;
import p107gc.InterfaceC2821u1;
import p107gc.InterfaceC2826v0;
import p107gc.N3;
import p107gc.T0;
import p107gc.U0;
import p107gc.U2;
import p107gc.W1;
import p107gc.f5;

/* JADX INFO: loaded from: classes3.dex */
public class PSSSignatureSpi extends SignatureSpi {
    private InterfaceC2821u1 contentDigest;
    private AlgorithmParameters engineParams;
    private final N3 helper;
    private boolean isRaw;
    private InterfaceC2821u1 mgfDigest;
    private PSSParameterSpec originalSpec;
    private PSSParameterSpec paramSpec;
    private C2718d pss;
    private int saltLength;
    private InterfaceC2826v0 signer;
    private byte trailer;

    public static class SHA256withRSA extends PSSSignatureSpi {
        public SHA256withRSA() {
            super(new C2803r1(), new PSSParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), 32, 1));
        }
    }

    public class a implements InterfaceC2821u1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC2821u1 f34123b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteArrayOutputStream f34122a = new ByteArrayOutputStream();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f34124c = true;

        public a(PSSSignatureSpi pSSSignatureSpi, InterfaceC2821u1 interfaceC2821u1) {
            this.f34123b = interfaceC2821u1;
        }

        @Override // p107gc.InterfaceC2821u1
        public final int a(int i10, byte[] bArr) {
            byte[] byteArray = this.f34122a.toByteArray();
            if (this.f34124c) {
                System.arraycopy(byteArray, 0, bArr, i10, byteArray.length);
            } else {
                int length = byteArray.length;
                InterfaceC2821u1 interfaceC2821u1 = this.f34123b;
                interfaceC2821u1.b(0, length, byteArray);
                interfaceC2821u1.a(i10, bArr);
            }
            b();
            this.f34124c = !this.f34124c;
            return byteArray.length;
        }

        @Override // p107gc.InterfaceC2821u1
        public final String a() {
            return "NULL";
        }

        @Override // p107gc.InterfaceC2821u1
        public final void b() {
            this.f34122a.reset();
            this.f34123b.b();
        }

        @Override // p107gc.InterfaceC2821u1
        public final void b(int i10, int i11, byte[] bArr) {
            this.f34122a.write(bArr, i10, i11);
        }

        @Override // p107gc.InterfaceC2821u1
        public final void c(byte b10) {
            this.f34122a.write(b10);
        }

        @Override // p107gc.InterfaceC2821u1
        public final int d() {
            return this.f34123b.d();
        }
    }

    public PSSSignatureSpi(InterfaceC2826v0 interfaceC2826v0, PSSParameterSpec pSSParameterSpec) {
        this(interfaceC2826v0, pSSParameterSpec, false);
    }

    public PSSSignatureSpi(InterfaceC2826v0 interfaceC2826v0, PSSParameterSpec pSSParameterSpec, boolean z10) {
        this.helper = new U0();
        this.signer = interfaceC2826v0;
        this.originalSpec = pSSParameterSpec;
        if (pSSParameterSpec == null) {
            this.paramSpec = PSSParameterSpec.DEFAULT;
        } else {
            this.paramSpec = pSSParameterSpec;
        }
        this.mgfDigest = A1.a(this.paramSpec.getDigestAlgorithm());
        this.saltLength = this.paramSpec.getSaltLength();
        this.trailer = getTrailer(this.paramSpec.getTrailerField());
        this.isRaw = z10;
        setupContentDigest();
    }

    private byte getTrailer(int i10) {
        if (i10 == 1) {
            return (byte) -68;
        }
        throw new IllegalArgumentException("unknown trailer field");
    }

    private void setupContentDigest() {
        this.contentDigest = this.isRaw ? new a(this, this.mgfDigest) : this.mgfDigest;
    }

    @Override // java.security.SignatureSpi
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.paramSpec != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("PSS", ((T0) this.helper).f27981a);
                this.engineParams = algorithmParameters;
                algorithmParameters.init(this.paramSpec);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.engineParams;
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof RSAPrivateKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        }
        C2718d c2718d = new C2718d(this.signer, this.contentDigest, this.mgfDigest, this.saltLength, this.trailer);
        this.pss = c2718d;
        c2718d.b(true, Ve.a.a((RSAPrivateKey) privateKey));
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        if (!(privateKey instanceof RSAPrivateKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        }
        C2718d c2718d = new C2718d(this.signer, this.contentDigest, this.mgfDigest, this.saltLength, this.trailer);
        this.pss = c2718d;
        c2718d.b(true, new C2843y(Ve.a.a((RSAPrivateKey) privateKey), secureRandom));
    }

    @Override // java.security.SignatureSpi
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof RSAPublicKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
        }
        C2718d c2718d = new C2718d(this.signer, this.contentDigest, this.mgfDigest, this.saltLength, this.trailer);
        this.pss = c2718d;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
        int i10 = Ve.a.f8612a;
        c2718d.b(false, new W1(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent()));
    }

    @Override // java.security.SignatureSpi
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
            throw new InvalidAlgorithmParameterException("Only PSSParameterSpec supported");
        }
        PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) algorithmParameterSpec;
        PSSParameterSpec pSSParameterSpec2 = this.originalSpec;
        if (pSSParameterSpec2 != null && !A1.b(pSSParameterSpec2.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
            throw new InvalidAlgorithmParameterException("parameter must be using " + this.originalSpec.getDigestAlgorithm());
        }
        if (!pSSParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") && !pSSParameterSpec.getMGFAlgorithm().equals(f5.f28238a.f27645a)) {
            throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
        }
        if (!(pSSParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec)) {
            throw new InvalidAlgorithmParameterException("unknown MGF parameters");
        }
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
        if (!A1.b(mGF1ParameterSpec.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
            throw new InvalidAlgorithmParameterException("digest algorithm for MGF should be the same as for PSS parameters.");
        }
        E3 e3A = A1.a(mGF1ParameterSpec.getDigestAlgorithm());
        if (e3A == null) {
            throw new InvalidAlgorithmParameterException("no match on MGF digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
        }
        this.engineParams = null;
        this.paramSpec = pSSParameterSpec;
        this.mgfDigest = e3A;
        this.saltLength = pSSParameterSpec.getSaltLength();
        this.trailer = getTrailer(this.paramSpec.getTrailerField());
        setupContentDigest();
    }

    @Override // java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        try {
            return this.pss.d();
        } catch (U2 e10) {
            throw new SignatureException(e10.getMessage());
        }
    }

    @Override // java.security.SignatureSpi
    public void engineUpdate(byte b10) {
        this.pss.f28169a.c(b10);
    }

    @Override // java.security.SignatureSpi
    public void engineUpdate(byte[] bArr, int i10, int i11) {
        this.pss.f28169a.b(i10, i11, bArr);
    }

    @Override // java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) {
        byte[] bArr2;
        C2718d c2718d = this.pss;
        byte[] bArr3 = c2718d.f28178j;
        int length = bArr3.length;
        int i10 = c2718d.f28173e;
        int i11 = c2718d.f28175g;
        InterfaceC2821u1 interfaceC2821u1 = c2718d.f28169a;
        interfaceC2821u1.a((length - i10) - i11, bArr3);
        try {
            byte[] bArrB = ((C2803r1) c2718d.f28171c).b(bArr.length, bArr);
            byte[] bArr4 = c2718d.f28179k;
            System.arraycopy(bArrB, 0, bArr4, bArr4.length - bArrB.length, bArrB.length);
            byte[] bArr5 = c2718d.f28179k;
            if (bArr5[bArr5.length - 1] != c2718d.f28180l) {
                C2718d.c(bArr5);
                return false;
            }
            byte[] bArrE = c2718d.e((bArr5.length - i10) - 1, bArr5, i10, (bArr5.length - i10) - 1);
            for (int i12 = 0; i12 != bArrE.length; i12++) {
                byte[] bArr6 = c2718d.f28179k;
                bArr6[i12] = (byte) (bArr6[i12] ^ bArrE[i12]);
            }
            byte[] bArr7 = c2718d.f28179k;
            bArr7[0] = (byte) (bArr7[0] & (C2606t1.f25309c >> ((bArr7.length * 8) - c2718d.f28176h)));
            int i13 = 0;
            while (true) {
                bArr2 = c2718d.f28179k;
                if (i13 == ((bArr2.length - i10) - i11) - 2) {
                    if (bArr2[((bArr2.length - i10) - i11) - 2] != 1) {
                        break;
                    }
                    System.arraycopy(bArr2, ((bArr2.length - i11) - i10) - 1, bArr3, bArr3.length - i11, i11);
                    interfaceC2821u1.b(0, bArr3.length, bArr3);
                    interfaceC2821u1.a(bArr3.length - i10, bArr3);
                    int length2 = (c2718d.f28179k.length - i10) - 1;
                    for (int length3 = bArr3.length - i10; length3 != bArr3.length; length3++) {
                        if ((c2718d.f28179k[length2] ^ bArr3[length3]) != 0) {
                            C2718d.c(bArr3);
                            C2718d.c(c2718d.f28179k);
                            return false;
                        }
                        length2++;
                    }
                    C2718d.c(bArr3);
                    C2718d.c(c2718d.f28179k);
                    return true;
                }
                if (bArr2[i13] != 0) {
                    break;
                }
                i13++;
            }
            C2718d.c(bArr2);
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
