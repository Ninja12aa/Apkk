package W7;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9156b;

    public a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f9155a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f9156b = str2;
    }

    @Override // W7.d
    public final String a() {
        return this.f9155a;
    }

    @Override // W7.d
    public final String b() {
        return this.f9156b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9155a.equals(dVar.a()) && this.f9156b.equals(dVar.b());
    }

    public final int hashCode() {
        return ((this.f9155a.hashCode() ^ 1000003) * 1000003) ^ this.f9156b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f9155a);
        sb2.append(", version=");
        return p246p8.a.h(this.f9156b, "}", sb2);
    }
}
