package kotlinx.coroutines.scheduling;

import x5.v;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f13489f;

    public j(Runnable runnable, long j6, TaskContext taskContext) {
        super(j6, taskContext);
        this.f13489f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f13489f.run();
        } finally {
            this.f13487e.a();
        }
    }

    public String toString() {
        return "Task[" + v.a(this.f13489f) + '@' + v.b(this.f13489f) + ", " + this.f13486b + ", " + this.f13487e + ']';
    }
}
