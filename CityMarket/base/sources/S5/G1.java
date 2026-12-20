package S5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class G1 extends C1080f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6880b;

    public G1(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7124a.f7570B++;
    }

    public final void h() {
        if (!this.f6880b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void i() {
        if (this.f6880b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.f7124a.f7572D.incrementAndGet();
        this.f6880b = true;
    }

    public abstract boolean j();
}
