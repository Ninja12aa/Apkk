package v4;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final l f34611a = new l();

    /* renamed from: b, reason: collision with root package name */
    private final e f34612b = new e();

    private s3.b b() {
        return this.f34612b;
    }

    private s3.b c() {
        return this.f34611a;
    }

    public s3.b a(f3.b bVar) {
        if (bVar == f3.b.Online) {
            return c();
        }
        if (bVar == f3.b.Offline) {
            return b();
        }
        throw new IllegalStateException("Invalid 'Connectivity' value. Should be online or offline at this point");
    }
}
