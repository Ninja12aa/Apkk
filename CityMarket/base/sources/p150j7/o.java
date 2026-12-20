package p150j7;

import V6.l;
import V6.p;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import p071e7.a;
import p071e7.f;
import p071e7.h;
import p102g7.b;
import p102g7.c;

/* JADX INFO: compiled from: PrfMac.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f30633e = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f30637d;

    private o(a aVar) {
        this.f30634a = m.b(p102g7.a.d(b.b(aVar.f26753a.f26764a), aVar.f26754b));
        p071e7.c cVar = aVar.f26753a;
        this.f30635b = cVar.f26765b;
        this.f30636c = aVar.f26755c.c();
        if (cVar.f26766c.equals(e7.c.b.f26772d)) {
            this.f30637d = Arrays.copyOf(f30633e, 1);
        } else {
            this.f30637d = new byte[0];
        }
    }

    private o(f fVar) {
        this.f30634a = new n("HMAC".concat(String.valueOf(fVar.f26776a.f26792d)), new SecretKeySpec(fVar.f26777b.c(p.f8546a), "HMAC"));
        h hVar = fVar.f26776a;
        this.f30635b = hVar.f26790b;
        this.f30636c = fVar.f26778c.c();
        if (hVar.f26791c.equals(h.c.f26805d)) {
            this.f30637d = Arrays.copyOf(f30633e, 1);
        } else {
            this.f30637d = new byte[0];
        }
    }

    public o(c cVar, int i10) throws InvalidAlgorithmParameterException {
        this.f30634a = cVar;
        this.f30635b = i10;
        this.f30636c = new byte[0];
        this.f30637d = new byte[0];
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        cVar.a(i10, new byte[0]);
    }

    public static o c(a aVar) {
        return new o(aVar);
    }

    public static o d(f fVar) {
        return new o(fVar);
    }

    @Override // V6.l
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // V6.l
    public final byte[] b(byte[] bArr) {
        byte[] bArr2 = this.f30637d;
        int length = bArr2.length;
        int i10 = this.f30635b;
        c cVar = this.f30634a;
        byte[] bArr3 = this.f30636c;
        return length > 0 ? f.a(bArr3, cVar.a(i10, f.a(bArr, bArr2))) : f.a(bArr3, cVar.a(i10, bArr));
    }
}
