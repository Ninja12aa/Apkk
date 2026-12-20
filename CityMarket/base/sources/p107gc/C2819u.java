package p107gc;

/* JADX INFO: renamed from: gc.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2819u implements InterfaceC2815t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2815t1 f28431b;

    public C2819u(InterfaceC2815t1 interfaceC2815t1, byte[] bArr) {
        this(interfaceC2815t1, bArr, 0, bArr.length);
    }

    public C2819u(InterfaceC2815t1 interfaceC2815t1, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f28430a = bArr2;
        this.f28431b = interfaceC2815t1;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
