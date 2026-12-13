package i5;

import l5.i;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f12565a;

    /* renamed from: b, reason: collision with root package name */
    public final i f12566b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12567c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12568d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12569e;

    public d(long j9, i iVar, long j10, boolean z8, boolean z9) {
        this.f12565a = j9;
        if (iVar.f14190b.h() && !iVar.c()) {
            throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
        }
        this.f12566b = iVar;
        this.f12567c = j10;
        this.f12568d = z8;
        this.f12569e = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == d.class) {
            d dVar = (d) obj;
            if (this.f12565a == dVar.f12565a && this.f12566b.equals(dVar.f12566b) && this.f12567c == dVar.f12567c && this.f12568d == dVar.f12568d && this.f12569e == dVar.f12569e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f12569e).hashCode() + ((Boolean.valueOf(this.f12568d).hashCode() + ((Long.valueOf(this.f12567c).hashCode() + ((this.f12566b.hashCode() + (Long.valueOf(this.f12565a).hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrackedQuery{id=" + this.f12565a + ", querySpec=" + this.f12566b + ", lastUse=" + this.f12567c + ", complete=" + this.f12568d + ", active=" + this.f12569e + "}";
    }
}
