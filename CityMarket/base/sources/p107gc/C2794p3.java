package p107gc;

/* JADX INFO: renamed from: gc.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2794p3 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f28375a;

    public C2794p3(String str, Throwable th) {
        super(str);
        this.f28375a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f28375a;
    }
}
