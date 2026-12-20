package p107gc;

/* JADX INFO: renamed from: gc.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2801q4 implements InterfaceC2815t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28402a;

    public C2801q4(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public C2801q4(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f28402a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
