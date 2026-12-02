package r3;

import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p3.InterfaceC1545a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements InterfaceC1545a {

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1053c f12571e = EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: a, reason: collision with root package name */
    public final n f12572a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12573b;

    /* renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f12574c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12575d;

    public o(String str, SecretKeySpec secretKeySpec) {
        n nVar = new n(this);
        this.f12572a = nVar;
        if (f12571e.a()) {
            this.f12573b = str;
            this.f12574c = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                char c6 = 65535;
                switch (str.hashCode()) {
                    case -1823053428:
                        if (str.equals("HMACSHA1")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case 392315023:
                        if (str.equals("HMACSHA224")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case 392315118:
                        if (str.equals("HMACSHA256")) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case 392316170:
                        if (str.equals("HMACSHA384")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 392317873:
                        if (str.equals("HMACSHA512")) {
                            c6 = 4;
                            break;
                        }
                        break;
                }
                switch (c6) {
                    case 0:
                        this.f12575d = 20;
                        break;
                    case 1:
                        this.f12575d = 28;
                        break;
                    case 2:
                        this.f12575d = 32;
                        break;
                    case 3:
                        this.f12575d = 48;
                        break;
                    case 4:
                        this.f12575d = 64;
                        break;
                    default:
                        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                }
                nVar.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }

    @Override // p3.InterfaceC1545a
    public final byte[] a(byte[] bArr, int i6) {
        if (i6 <= this.f12575d) {
            n nVar = this.f12572a;
            ((Mac) nVar.get()).update(bArr);
            return Arrays.copyOf(((Mac) nVar.get()).doFinal(), i6);
        }
        throw new InvalidAlgorithmParameterException("tag size too big");
    }
}
