package kotlinx.coroutines.scheduling;

import ia.l0;

/* loaded from: classes3.dex */
public final class k extends h {

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f30421c;

    public k(Runnable runnable, long j10, i iVar) {
        super(j10, iVar);
        this.f30421c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f30421c.run();
        } finally {
            this.f30419b.a();
        }
    }

    public String toString() {
        return "Task[" + l0.a(this.f30421c) + '@' + l0.b(this.f30421c) + ", " + this.f30418a + ", " + this.f30419b + ']';
    }
}
