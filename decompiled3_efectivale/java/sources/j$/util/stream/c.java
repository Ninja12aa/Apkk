package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f12568a;

    /* renamed from: b, reason: collision with root package name */
    public int f12569b;

    /* renamed from: c, reason: collision with root package name */
    public int f12570c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f12571d;

    public abstract void clear();

    public c() {
        this.f12568a = 4;
    }

    public c(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i6);
        }
        this.f12568a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i6 - 1));
    }

    public final long count() {
        int i6 = this.f12570c;
        if (i6 == 0) {
            return this.f12569b;
        }
        return this.f12571d[i6] + this.f12569b;
    }
}
