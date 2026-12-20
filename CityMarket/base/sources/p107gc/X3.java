package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public final class X3 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2817t3 f28091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28093c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2817t3 f28094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f28095b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f28096c = null;

        public b(C2817t3 c2817t3) {
            this.f28094a = c2817t3;
        }
    }

    private X3(b bVar) {
        super(false);
        C2817t3 c2817t3 = bVar.f28094a;
        this.f28091a = c2817t3;
        if (c2817t3 == null) {
            throw new NullPointerException("params == null");
        }
        int iA = c2817t3.a();
        byte[] bArr = bVar.f28095b;
        if (bArr == null) {
            this.f28092b = new byte[iA];
        } else {
            if (bArr.length != iA) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f28092b = bArr;
        }
        byte[] bArr2 = bVar.f28096c;
        if (bArr2 == null) {
            this.f28093c = new byte[iA];
        } else {
            if (bArr2.length != iA) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f28093c = bArr2;
        }
    }

    public final byte[] a() {
        int iA = this.f28091a.a();
        byte[] bArr = new byte[iA + iA];
        C2852z2.l(bArr, 0, this.f28092b);
        C2852z2.l(bArr, iA, this.f28093c);
        return bArr;
    }
}
