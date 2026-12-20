package p317u;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f36404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f36405c;

    public n(e eVar, int i10, CharSequence charSequence) {
        this.f36405c = eVar;
        this.f36403a = i10;
        this.f36404b = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36405c.k(this.f36403a, this.f36404b);
    }
}
