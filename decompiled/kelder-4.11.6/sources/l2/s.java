package l2;

/* loaded from: classes.dex */
public final class s extends AbstractC1519E {

    /* renamed from: a, reason: collision with root package name */
    public final r f10676a;

    public s(r rVar) {
        this.f10676a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1519E) {
            return this.f10676a.equals(((s) ((AbstractC1519E) obj)).f10676a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10676a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f10676a + "}";
    }
}
