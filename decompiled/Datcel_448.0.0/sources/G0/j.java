package G0;

import org.apache.tika.utils.StringUtils;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f2344a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2345b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2346c;

    /* renamed from: d, reason: collision with root package name */
    public int f2347d;

    public j(long j9, long j10, String str) {
        this.f2346c = str == null ? StringUtils.EMPTY : str;
        this.f2344a = j9;
        this.f2345b = j10;
    }

    public final j a(j jVar, String str) {
        j jVar2;
        long j9;
        String x8 = AbstractC1506a.x(str, this.f2346c);
        if (jVar == null || !x8.equals(AbstractC1506a.x(str, jVar.f2346c))) {
            return null;
        }
        long j10 = this.f2345b;
        long j11 = jVar.f2345b;
        if (j10 != -1) {
            j9 = j10;
            long j12 = this.f2344a;
            jVar2 = null;
            if (j12 + j9 == jVar.f2344a) {
                return new j(j12, j11 == -1 ? -1L : j9 + j11, x8);
            }
        } else {
            jVar2 = null;
            j9 = j10;
        }
        if (j11 == -1) {
            return jVar2;
        }
        long j13 = jVar.f2344a;
        if (j13 + j11 == this.f2344a) {
            return new j(j13, j9 == -1 ? -1L : j11 + j9, x8);
        }
        return jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f2344a == jVar.f2344a && this.f2345b == jVar.f2345b && this.f2346c.equals(jVar.f2346c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f2347d == 0) {
            this.f2347d = this.f2346c.hashCode() + ((((527 + ((int) this.f2344a)) * 31) + ((int) this.f2345b)) * 31);
        }
        return this.f2347d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.f2346c);
        sb.append(", start=");
        sb.append(this.f2344a);
        sb.append(", length=");
        return U4.e.j(sb, this.f2345b, ")");
    }
}
