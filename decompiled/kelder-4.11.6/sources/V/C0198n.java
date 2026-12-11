package V;

/* renamed from: V.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0198n {

    /* renamed from: a, reason: collision with root package name */
    public final C0188d f3387a;

    /* renamed from: b, reason: collision with root package name */
    public final C0188d f3388b;

    public C0198n(C0188d c0188d) {
        this.f3387a = c0188d;
        this.f3388b = c0188d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0198n)) {
            return false;
        }
        return this.f3388b.equals(((C0198n) obj).f3388b);
    }

    public final int hashCode() {
        return this.f3388b.hashCode();
    }

    public final String toString() {
        return this.f3388b.toString().replaceFirst("FileOutputOptionsInternal", "FileOutputOptions");
    }
}
