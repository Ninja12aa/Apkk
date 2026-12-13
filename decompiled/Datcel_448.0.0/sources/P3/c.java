package P3;

import B2.v;
import android.animation.TimeInterpolator;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public long f5311a;

    /* renamed from: b, reason: collision with root package name */
    public long f5312b;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterpolator f5313c;

    /* renamed from: d, reason: collision with root package name */
    public int f5314d;

    /* renamed from: e, reason: collision with root package name */
    public int f5315e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f5313c;
        return timeInterpolator != null ? timeInterpolator : a.f5306b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f5311a == cVar.f5311a && this.f5312b == cVar.f5312b && this.f5314d == cVar.f5314d && this.f5315e == cVar.f5315e) {
            return a().getClass().equals(cVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f5311a;
        long j10 = this.f5312b;
        return ((((a().getClass().hashCode() + (((((int) (j9 ^ (j9 >>> 32))) * 31) + ((int) ((j10 >>> 32) ^ j10))) * 31)) * 31) + this.f5314d) * 31) + this.f5315e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(c.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f5311a);
        sb.append(" duration: ");
        sb.append(this.f5312b);
        sb.append(" interpolator: ");
        sb.append(a().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f5314d);
        sb.append(" repeatMode: ");
        return v.m(sb, this.f5315e, "}\n");
    }
}
