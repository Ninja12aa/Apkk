package hc;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private int f28767a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f28768b;

    private void b(int i10) {
        int[] iArr = this.f28768b;
        if (iArr == null) {
            this.f28768b = new int[32];
        } else if (iArr.length <= i10) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f28768b = iArr2;
        }
    }

    public void a() {
        this.f28767a = 0;
    }

    public int c() {
        int[] iArr = this.f28768b;
        int i10 = this.f28767a - 1;
        this.f28767a = i10;
        return iArr[i10];
    }

    public void d(int i10) {
        b(this.f28767a + 1);
        int[] iArr = this.f28768b;
        int i11 = this.f28767a;
        this.f28767a = i11 + 1;
        iArr[i11] = i10;
    }

    public int e() {
        return this.f28767a;
    }
}
