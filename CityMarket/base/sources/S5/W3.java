package S5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class W3 extends V3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7139b;

    public W3(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7124a.f7570B++;
    }

    public abstract boolean h();

    public final void i() {
        if (!this.f7139b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f7139b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (h()) {
            return;
        }
        this.f7124a.f7572D.incrementAndGet();
        this.f7139b = true;
    }
}
