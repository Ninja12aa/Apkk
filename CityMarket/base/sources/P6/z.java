package P6;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f5957b;

    public z(f fVar) {
        this.f5957b = fVar;
    }

    @Override // P6.v
    public final void b() {
        synchronized (this.f5957b.f5931f) {
            try {
                if (this.f5957b.f5937l.get() > 0 && this.f5957b.f5937l.decrementAndGet() > 0) {
                    this.f5957b.f5927b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.f5957b;
                if (fVar.f5939n != null) {
                    fVar.f5927b.a("Unbind from service.", new Object[0]);
                    f fVar2 = this.f5957b;
                    fVar2.f5926a.unbindService(fVar2.f5938m);
                    f fVar3 = this.f5957b;
                    fVar3.f5932g = false;
                    fVar3.f5939n = null;
                    fVar3.f5938m = null;
                }
                this.f5957b.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
