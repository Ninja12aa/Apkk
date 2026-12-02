package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f12571a;

    /* renamed from: b, reason: collision with root package name */
    public int f12572b;

    /* renamed from: c, reason: collision with root package name */
    public int f12573c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f12574d;

    public abstract void clear();

    public c() {
        this.f12571a = 4;
    }

    public c(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i6);
        }
        this.f12571a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i6 - 1));
    }

    public final long count() {
        int i6 = this.f12573c;
        if (i6 == 0) {
            return this.f12572b;
        }
        return this.f12574d[i6] + this.f12572b;
    }
}
