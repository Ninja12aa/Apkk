package r3;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import p3.InterfaceC1545a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p implements e3.o {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1545a f12576a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12577b;

    public p(InterfaceC1545a interfaceC1545a, int i6) {
        this.f12576a = interfaceC1545a;
        this.f12577b = i6;
        if (i6 >= 10) {
            interfaceC1545a.a(new byte[0], i6);
            return;
        }
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }

    @Override // e3.o
    public final void a(byte[] bArr, byte[] bArr2) {
        if (MessageDigest.isEqual(b(bArr2), bArr)) {
        } else {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // e3.o
    public final byte[] b(byte[] bArr) {
        return this.f12576a.a(bArr, this.f12577b);
    }
}
