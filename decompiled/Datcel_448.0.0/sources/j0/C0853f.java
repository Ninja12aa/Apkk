package j0;

/* renamed from: j0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0853f {

    /* renamed from: a, reason: collision with root package name */
    public final long f13317a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13318b;

    public C0853f(long j9, long j10) {
        if (j10 == 0) {
            this.f13317a = 0L;
            this.f13318b = 1L;
        } else {
            this.f13317a = j9;
            this.f13318b = j10;
        }
    }

    public final String toString() {
        return this.f13317a + "/" + this.f13318b;
    }
}
