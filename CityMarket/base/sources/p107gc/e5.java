package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2821u1 f28227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28228b;

    public e5(InterfaceC2821u1 interfaceC2821u1, int i10) {
        if (interfaceC2821u1 == null) {
            throw new NullPointerException("digest == null");
        }
        this.f28227a = interfaceC2821u1;
        this.f28228b = i10;
    }

    public final byte[] a(byte[] bArr, int i10, byte[] bArr2) {
        long j10 = i10;
        int i11 = this.f28228b;
        byte[] bArrU = C2852z2.u(i11, j10);
        int length = bArrU.length;
        InterfaceC2821u1 interfaceC2821u1 = this.f28227a;
        interfaceC2821u1.b(0, length, bArrU);
        interfaceC2821u1.b(0, bArr.length, bArr);
        interfaceC2821u1.b(0, bArr2.length, bArr2);
        byte[] bArr3 = new byte[i11];
        if (interfaceC2821u1 instanceof InterfaceC2771l4) {
            ((InterfaceC2771l4) interfaceC2821u1).d(0, i11, bArr3);
        } else {
            interfaceC2821u1.a(0, bArr3);
        }
        return bArr3;
    }

    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f28228b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return a(bArr, 3, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }
}
