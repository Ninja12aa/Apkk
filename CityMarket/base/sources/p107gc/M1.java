package p107gc;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f27870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecretKeySpec f27871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27872c;

    public M1(SecretKey secretKey) throws C2753i4 {
        SecretKeySpec secretKeySpec;
        byte[] encoded = secretKey.getEncoded();
        int i10 = 32;
        if (encoded.length == 32) {
            i10 = 16;
            this.f27870a = new SecretKeySpec(encoded, 0, 16, "HMACSHA256");
            secretKeySpec = new SecretKeySpec(encoded, 16, 16, "AES");
        } else if (encoded.length == 48) {
            i10 = 24;
            this.f27870a = new SecretKeySpec(encoded, 0, 24, "HMACSHA384");
            secretKeySpec = new SecretKeySpec(encoded, 24, 24, "AES");
        } else {
            if (encoded.length != 64) {
                throw new C2753i4("Unsupported AES/CBC/PKCS5Padding/HMAC-SHA2 key length, must be 256, 384 or 512 bits");
            }
            this.f27870a = new SecretKeySpec(encoded, 0, 32, "HMACSHA512");
            secretKeySpec = new SecretKeySpec(encoded, 32, 32, "AES");
        }
        this.f27871b = secretKeySpec;
        this.f27872c = i10;
    }
}
