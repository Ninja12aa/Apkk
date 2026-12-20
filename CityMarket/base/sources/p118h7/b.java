package p118h7;

import V6.p;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p055d7.C2679a;
import p102g7.a;
import p102g7.c;

/* JADX INFO: compiled from: PrfAesCmacConscrypt.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f28694c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f28695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Provider f28696b;

    private b(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (!f28694c.isCompatible()) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
        }
        this.f28695a = new SecretKeySpec(bArr, "AES");
        this.f28696b = provider;
    }

    public static b b(a aVar) throws GeneralSecurityException {
        Provider providerA = C2679a.a();
        if (providerA == null) {
            throw new GeneralSecurityException("Conscrypt not available");
        }
        Mac.getInstance("AESCMAC", providerA);
        return new b(aVar.f27530b.c(p.f8546a), providerA);
    }

    @Override // p102g7.c
    public final byte[] a(int i10, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Mac mac = Mac.getInstance("AESCMAC", this.f28696b);
        mac.init(this.f28695a);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i10 == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i10);
    }
}
