package p317u;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.b f36406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f36407b;

    public o(e eVar, q.b bVar) {
        this.f36407b = eVar;
        this.f36406a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f36407b.f36387b;
        if (sVar.f36434c == null) {
            sVar.f36434c = new r(sVar);
        }
        sVar.f36434c.onAuthenticationSucceeded(this.f36406a);
    }
}
