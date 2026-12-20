package p150j7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import p102g7.c;

/* JADX INFO: compiled from: PrfHmacJce.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f30627e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f30628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Key f30630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30631d;

    /* JADX INFO: compiled from: PrfHmacJce.java */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        public final Mac initialValue() {
            n nVar = n.this;
            try {
                i<j.e, Mac> iVar = i.f30618c;
                Mac macA = iVar.f30620a.a(nVar.f30629b);
                macA.init(nVar.f30630c);
                return macA;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public n(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f30628a = aVar;
        if (!f30627e.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f30629b = str;
        this.f30630c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f30631d = 20;
                break;
            case "HMACSHA224":
                this.f30631d = 28;
                break;
            case "HMACSHA256":
                this.f30631d = 32;
                break;
            case "HMACSHA384":
                this.f30631d = 48;
                break;
            case "HMACSHA512":
                this.f30631d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        aVar.get();
    }

    @Override // p102g7.c
    public final byte[] a(int i10, byte[] bArr) throws InvalidAlgorithmParameterException {
        if (i10 > this.f30631d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        a aVar = this.f30628a;
        aVar.get().update(bArr);
        return Arrays.copyOf(aVar.get().doFinal(), i10);
    }
}
