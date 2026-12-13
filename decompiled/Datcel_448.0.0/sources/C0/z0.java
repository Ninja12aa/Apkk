package C0;

import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: c, reason: collision with root package name */
    public static final z0 f1043c;

    /* renamed from: a, reason: collision with root package name */
    public final long f1044a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1045b;

    static {
        z0 z0Var = new z0(0L, 0L);
        new z0(Long.MAX_VALUE, Long.MAX_VALUE);
        new z0(Long.MAX_VALUE, 0L);
        new z0(0L, Long.MAX_VALUE);
        f1043c = z0Var;
    }

    public z0(long j9, long j10) {
        AbstractC1506a.c(j9 >= 0);
        AbstractC1506a.c(j10 >= 0);
        this.f1044a = j9;
        this.f1045b = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j9, long j10, long j11) {
        long j12 = this.f1044a;
        long j13 = this.f1045b;
        if (j12 == 0 && j13 == 0) {
            return j9;
        }
        String str = AbstractC1527v.f17731a;
        long j14 = j9 - j12;
        if (((j12 ^ j9) & (j9 ^ j14)) < 0) {
            j14 = Long.MIN_VALUE;
        }
        long j15 = j9 + j13;
        if (((j13 ^ j15) & (j9 ^ j15)) < 0) {
            j15 = Long.MAX_VALUE;
        }
        boolean z8 = false;
        boolean z9 = j14 <= j10 && j10 <= j15;
        if (j14 <= j11 && j11 <= j15) {
            z8 = true;
        }
        if (!z9 || !z8) {
            if (!z9) {
                return z8 ? j11 : j14;
            }
            return j10;
        }
        if (Math.abs(j10 - j9) <= Math.abs(j11 - j9)) {
            return j10;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z0.class == obj.getClass()) {
            z0 z0Var = (z0) obj;
            if (this.f1044a == z0Var.f1044a && this.f1045b == z0Var.f1045b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f1044a) * 31) + ((int) this.f1045b);
    }
}
