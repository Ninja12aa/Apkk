package yd;

/* loaded from: classes3.dex */
public class b extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f36680a;

    b(String str, Throwable th) {
        super(str);
        this.f36680a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f36680a;
    }
}
