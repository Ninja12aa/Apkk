package P6;

import W5.C1246k;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1246k f5954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f5956d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f fVar, C1246k c1246k, C1246k c1246k2, v vVar) {
        super(c1246k);
        this.f5956d = fVar;
        this.f5954b = c1246k2;
        this.f5955c = vVar;
    }

    @Override // P6.v
    public final void b() {
        synchronized (this.f5956d.f5931f) {
            try {
                final f fVar = this.f5956d;
                final C1246k c1246k = this.f5954b;
                fVar.f5930e.add(c1246k);
                c1246k.f8920a.addOnCompleteListener(new OnCompleteListener() { // from class: P6.x
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        f fVar2 = fVar;
                        C1246k c1246k2 = c1246k;
                        synchronized (fVar2.f5931f) {
                            fVar2.f5930e.remove(c1246k2);
                        }
                    }
                });
                if (this.f5956d.f5937l.getAndIncrement() > 0) {
                    this.f5956d.f5927b.a("Already connected to the service.", new Object[0]);
                }
                f.b(this.f5956d, this.f5955c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
