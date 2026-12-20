package I8;

/* JADX INFO: renamed from: I8.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0651t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3085b = 0;

    public C0651t(int i10) {
        this.f3084a = null;
        this.f3084a = new byte[i10];
    }

    public final void a(int i10, byte[] bArr) {
        if (i10 <= 0) {
            return;
        }
        byte[] bArr2 = this.f3084a;
        int length = bArr2.length;
        int i11 = this.f3085b;
        if (length - i11 >= i10) {
            System.arraycopy(bArr, 0, bArr2, i11, i10);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i10) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i11);
            System.arraycopy(bArr, 0, bArr3, this.f3085b, i10);
            this.f3084a = bArr3;
        }
        this.f3085b += i10;
    }

    public final byte[] b() {
        int i10 = this.f3085b;
        if (i10 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f3084a, 0, bArr, 0, i10);
        return bArr;
    }
}
