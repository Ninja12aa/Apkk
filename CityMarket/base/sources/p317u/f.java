package p317u;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36395a;

    public f(e eVar) {
        this.f36395a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f36395a.f36387b;
        if (sVar.f36434c == null) {
            sVar.f36434c = new r(sVar);
        }
        sVar.f36434c.onAuthenticationFailed();
    }
}
