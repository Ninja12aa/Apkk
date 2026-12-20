package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class h5 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f28251a;

    public h5(String str) {
        super(str);
    }

    public h5(String str, Throwable th) {
        super(str);
        this.f28251a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f28251a;
    }
}
