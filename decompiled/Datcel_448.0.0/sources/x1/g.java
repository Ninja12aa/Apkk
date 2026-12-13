package x1;

/* loaded from: classes.dex */
public final class g implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f17449a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f17450b;

    public g(long j9, byte[] bArr) {
        this.f17449a = j9;
        this.f17450b = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f17449a, ((g) obj).f17449a);
    }
}
