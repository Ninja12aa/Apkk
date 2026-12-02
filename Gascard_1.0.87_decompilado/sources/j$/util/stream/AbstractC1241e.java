package j$.util.stream;

/* renamed from: j$.util.stream.e, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1241e {

    /* renamed from: a, reason: collision with root package name */
    public final int f11144a;

    /* renamed from: b, reason: collision with root package name */
    public int f11145b;

    /* renamed from: c, reason: collision with root package name */
    public int f11146c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f11147d;

    public abstract void clear();

    public AbstractC1241e() {
        this.f11144a = 4;
    }

    public AbstractC1241e(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i6);
        }
        this.f11144a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i6 - 1));
    }

    public final long count() {
        int i6 = this.f11146c;
        if (i6 == 0) {
            return this.f11145b;
        }
        return this.f11147d[i6] + this.f11145b;
    }
}
