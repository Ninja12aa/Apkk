package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public final class S2 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2846y2 f27963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27965c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2846y2 f27966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f27967b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f27968c = null;

        public b(C2846y2 c2846y2) {
            this.f27966a = c2846y2;
        }
    }

    private S2(b bVar) {
        super(false);
        C2846y2 c2846y2 = bVar.f27966a;
        this.f27963a = c2846y2;
        if (c2846y2 == null) {
            throw new NullPointerException("params == null");
        }
        int iA = c2846y2.f28518a.a();
        byte[] bArr = bVar.f27967b;
        if (bArr == null) {
            this.f27964b = new byte[iA];
        } else {
            if (bArr.length != iA) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f27964b = bArr;
        }
        byte[] bArr2 = bVar.f27968c;
        if (bArr2 == null) {
            this.f27965c = new byte[iA];
        } else {
            if (bArr2.length != iA) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f27965c = bArr2;
        }
    }

    public final byte[] a() {
        int iA = this.f27963a.f28518a.a();
        byte[] bArr = new byte[iA + iA];
        C2852z2.l(bArr, 0, this.f27964b);
        C2852z2.l(bArr, iA, this.f27965c);
        return bArr;
    }
}
