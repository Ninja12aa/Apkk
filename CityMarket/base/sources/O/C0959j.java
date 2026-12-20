package O;

/* JADX INFO: renamed from: O.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0959j extends m0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f5372a;

    public C0959j(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f5372a = th;
    }

    @Override // O.m0.a
    public final Throwable a() {
        return this.f5372a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m0.a) {
            return this.f5372a.equals(((m0.a) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5372a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ErrorWrapper{error=" + this.f5372a + "}";
    }
}
