package x1;

/* renamed from: x1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1862i {

    /* renamed from: a, reason: collision with root package name */
    public final long f12532a;

    public C1862i(long j) {
        this.f12532a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1862i) && this.f12532a == ((C1862i) obj).f12532a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12532a);
    }

    public final String toString() {
        return "AndroidFocusSettings(autoCancelDurationInMillis=" + this.f12532a + ')';
    }
}
