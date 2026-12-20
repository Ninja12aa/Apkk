package nc;

/* loaded from: classes3.dex */
public class r extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f32019a;

    public r(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f32019a;
    }

    public r(String str, Throwable th) {
        super(str);
        this.f32019a = th;
    }
}
