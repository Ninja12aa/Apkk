package S5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Z5 extends S5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7180c;

    public Z5(p6 p6Var) {
        super(p6Var);
        this.f7088b.f7523s++;
    }

    public final void i() {
        if (!this.f7180c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f7180c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        k();
        this.f7088b.f7524t++;
        this.f7180c = true;
    }

    public abstract void k();
}
