package g5;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final long f12147a;

    /* renamed from: b, reason: collision with root package name */
    public final C0764g f12148b;

    /* renamed from: c, reason: collision with root package name */
    public final o5.s f12149c;

    /* renamed from: d, reason: collision with root package name */
    public final C0759b f12150d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12151e;

    public H(long j9, C0764g c0764g, o5.s sVar, boolean z8) {
        this.f12147a = j9;
        this.f12148b = c0764g;
        this.f12149c = sVar;
        this.f12150d = null;
        this.f12151e = z8;
    }

    public final C0759b a() {
        C0759b c0759b = this.f12150d;
        if (c0759b != null) {
            return c0759b;
        }
        throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
    }

    public final o5.s b() {
        o5.s sVar = this.f12149c;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
    }

    public final boolean c() {
        return this.f12149c != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H.class != obj.getClass()) {
            return false;
        }
        H h9 = (H) obj;
        if (this.f12147a != h9.f12147a || !this.f12148b.equals(h9.f12148b) || this.f12151e != h9.f12151e) {
            return false;
        }
        o5.s sVar = h9.f12149c;
        o5.s sVar2 = this.f12149c;
        if (sVar2 == null ? sVar != null : !sVar2.equals(sVar)) {
            return false;
        }
        C0759b c0759b = h9.f12150d;
        C0759b c0759b2 = this.f12150d;
        return c0759b2 == null ? c0759b == null : c0759b2.equals(c0759b);
    }

    public final int hashCode() {
        int hashCode = (this.f12148b.hashCode() + ((Boolean.valueOf(this.f12151e).hashCode() + (Long.valueOf(this.f12147a).hashCode() * 31)) * 31)) * 31;
        o5.s sVar = this.f12149c;
        int hashCode2 = (hashCode + (sVar != null ? sVar.hashCode() : 0)) * 31;
        C0759b c0759b = this.f12150d;
        return hashCode2 + (c0759b != null ? c0759b.hashCode() : 0);
    }

    public final String toString() {
        return "UserWriteRecord{id=" + this.f12147a + " path=" + this.f12148b + " visible=" + this.f12151e + " overwrite=" + this.f12149c + " merge=" + this.f12150d + "}";
    }

    public H(long j9, C0759b c0759b, C0764g c0764g) {
        this.f12147a = j9;
        this.f12148b = c0764g;
        this.f12149c = null;
        this.f12150d = c0759b;
        this.f12151e = true;
    }
}
