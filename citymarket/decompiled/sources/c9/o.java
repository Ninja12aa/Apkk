package c9;

/* loaded from: classes3.dex */
public final class o implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final o f5832b = new o(0);

    /* renamed from: a, reason: collision with root package name */
    private final long f5833a;

    private o(long j10) {
        this.f5833a = j10;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        long j10 = this.f5833a;
        long j11 = oVar.f5833a;
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public void b(char[] cArr, int i10) {
        g.d(this.f5833a, cArr, i10);
    }

    public byte[] c() {
        byte[] bArr = new byte[8];
        g.e(this.f5833a, bArr, 0);
        return bArr;
    }

    public String d() {
        char[] cArr = new char[16];
        b(cArr, 0);
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof o) && this.f5833a == ((o) obj).f5833a;
    }

    public int hashCode() {
        long j10 = this.f5833a;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public String toString() {
        return "SpanId{spanId=" + d() + "}";
    }
}
