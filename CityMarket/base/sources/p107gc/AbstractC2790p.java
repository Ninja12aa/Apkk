package p107gc;

/* JADX INFO: renamed from: gc.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2790p implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f28367a;

    public AbstractC2790p(H h10) {
        this.f28367a = h10;
    }

    public abstract byte b(byte b10);

    public final void d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            throw new Q0("input buffer too small");
        }
        if (i11 + i12 > bArr2.length) {
            throw new O3("output buffer too short");
        }
        while (i10 < i13) {
            bArr2[i12] = b(bArr[i10]);
            i12++;
            i10++;
        }
    }
}
