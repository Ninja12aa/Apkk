package u;

/* renamed from: u.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1762c0 implements androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ e0 f11939S;

    public void a() {
        e0 e0Var = this.f11939S;
        synchronized (e0Var.f11946a) {
            try {
                if (e0Var.f11954i == 5) {
                    e0Var.k(e0Var.f11951f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        String str;
        e0 e0Var = this.f11939S;
        synchronized (e0Var.f11946a) {
            v0.e.g(e0Var.f11955k == null, "Release completer expected to be null");
            e0Var.f11955k = kVar;
            str = "Release[session=" + e0Var + "]";
        }
        return str;
    }
}
