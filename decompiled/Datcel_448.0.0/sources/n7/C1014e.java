package n7;

import java.util.Objects;

/* renamed from: n7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1014e {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f14407a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f14408b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f14409c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f14410d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1014e.class == obj.getClass()) {
            C1014e c1014e = (C1014e) obj;
            if (this.f14407a.equals(c1014e.f14407a) && this.f14408b.equals(c1014e.f14408b) && this.f14409c.equals(c1014e.f14409c) && this.f14410d.equals(c1014e.f14410d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14407a, this.f14408b, this.f14409c, this.f14410d);
    }
}
