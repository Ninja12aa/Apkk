package T0;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class b implements l {

    /* renamed from: a, reason: collision with root package name */
    public final long f6357a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6358b;

    /* renamed from: c, reason: collision with root package name */
    public long f6359c;

    public b(long j9, long j10) {
        this.f6357a = j9;
        this.f6358b = j10;
        this.f6359c = j9 - 1;
    }

    public final void a() {
        long j9 = this.f6359c;
        if (j9 < this.f6357a || j9 > this.f6358b) {
            throw new NoSuchElementException();
        }
    }

    @Override // T0.l
    public final boolean next() {
        long j9 = this.f6359c + 1;
        this.f6359c = j9;
        return !(j9 > this.f6358b);
    }
}
