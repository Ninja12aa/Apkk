package O;

/* JADX INFO: renamed from: O.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0958i extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5370a;

    public C0958i(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f5370a = obj;
    }

    @Override // O.Q
    public final Object a() {
        return this.f5370a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Q) {
            return this.f5370a.equals(((Q) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5370a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.f5370a + "}";
    }
}
