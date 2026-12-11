package X4;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: V, reason: collision with root package name */
    public static final c f4049V = new c(1, 0, 1);

    @Override // X4.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        if (this.f4042S == cVar.f4042S) {
            return this.f4043T == cVar.f4043T;
        }
        return false;
    }

    @Override // X4.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4042S * 31) + this.f4043T;
    }

    @Override // X4.a
    public final boolean isEmpty() {
        return this.f4042S > this.f4043T;
    }

    @Override // X4.a
    public final String toString() {
        return this.f4042S + ".." + this.f4043T;
    }
}
