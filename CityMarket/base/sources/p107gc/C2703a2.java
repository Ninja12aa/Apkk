package p107gc;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.ThreadSafe;
import p139ic.b;

/* JADX INFO: renamed from: gc.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class C2703a2 extends b implements C2 {
    public C2703a2(SecretKey secretKey) {
        super(secretKey);
    }

    public C2703a2(byte[] bArr) {
        this(new SecretKeySpec(bArr, "AES"));
    }

    @Override // p107gc.C2
    public final C2787o2 a(J2 j10, byte[] bArr) throws C2827v1 {
        int i10;
        C2757j2 c2757j2 = (C2757j2) j10.f27771a;
        if (!c2757j2.equals(C2757j2.f28284i)) {
            throw new C2827v1(C2852z2.e(c2757j2, b.f28876e));
        }
        C2841x3 c2841x3 = j10.f27780o;
        int i11 = c2841x3.f28512c;
        SecretKey secretKey = this.f28877d;
        byte[] encoded = secretKey.getEncoded();
        if (encoded == null) {
            i10 = 0;
        } else {
            long length = ((long) encoded.length) * 8;
            int i12 = (int) length;
            if (i12 != length) {
                throw new R0();
            }
            i10 = i12;
        }
        if (i11 == i10) {
            return H2.a(j10, bArr, secretKey, null, this.f28875c);
        }
        throw new C2753i4(c2841x3.f28512c, c2841x3);
    }
}
