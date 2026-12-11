package x1;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12450a;

    public L(boolean z2) {
        this.f12450a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L) && this.f12450a == ((L) obj).f12450a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12450a);
    }

    public final String toString() {
        return "ExifPreferences(saveGPSLocation=" + this.f12450a + ')';
    }
}
