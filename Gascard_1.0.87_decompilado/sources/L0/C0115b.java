package L0;

import io.sentry.time.MonotonicTicker;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0115b implements b3.e {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1786H;

    /* renamed from: L, reason: collision with root package name */
    public long f1787L;

    /* renamed from: M, reason: collision with root package name */
    public Object f1788M;

    public /* synthetic */ C0115b(int i6, long j, Object obj) {
        this.f1786H = i6;
        this.f1788M = obj;
        this.f1787L = j;
    }

    public static C0115b a(MonotonicTicker monotonicTicker) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        return new C0115b(2, timeUnit.toNanos(2L) + monotonicTicker.a(), monotonicTicker);
    }

    @Override // b3.e
    public void P(Exception exc) {
        io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f1788M;
        ((AtomicLong) bVar.f9934M).set(this.f1787L);
    }

    public int b(int i6) {
        C0115b c0115b = (C0115b) this.f1788M;
        if (c0115b == null) {
            if (i6 >= 64) {
                return Long.bitCount(this.f1787L);
            }
            return Long.bitCount(this.f1787L & ((1 << i6) - 1));
        }
        if (i6 < 64) {
            return Long.bitCount(this.f1787L & ((1 << i6) - 1));
        }
        return Long.bitCount(this.f1787L) + c0115b.b(i6 - 64);
    }

    public boolean c(int i6) {
        if (i6 >= 64) {
            if (((C0115b) this.f1788M) == null) {
                this.f1788M = new C0115b();
            }
            return ((C0115b) this.f1788M).c(i6 - 64);
        }
        if ((this.f1787L & (1 << i6)) != 0) {
            return true;
        }
        return false;
    }

    public void d() {
        this.f1787L = 0L;
        C0115b c0115b = (C0115b) this.f1788M;
        if (c0115b != null) {
            c0115b.d();
        }
    }

    public String toString() {
        switch (this.f1786H) {
            case 0:
                if (((C0115b) this.f1788M) == null) {
                    return Long.toBinaryString(this.f1787L);
                }
                return ((C0115b) this.f1788M).toString() + "xx" + Long.toBinaryString(this.f1787L);
            default:
                return super.toString();
        }
    }

    public C0115b() {
        this.f1786H = 0;
        this.f1787L = 0L;
    }
}
