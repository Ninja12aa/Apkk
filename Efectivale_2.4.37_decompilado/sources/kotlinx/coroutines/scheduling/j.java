package kotlinx.coroutines.scheduling;

import x5.v;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f13492f;

    public j(Runnable runnable, long j6, TaskContext taskContext) {
        super(j6, taskContext);
        this.f13492f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f13492f.run();
        } finally {
            this.f13490e.a();
        }
    }

    public String toString() {
        return "Task[" + v.a(this.f13492f) + '@' + v.b(this.f13492f) + ", " + this.f13489b + ", " + this.f13490e + ']';
    }
}
