package j5;

import c5.AbstractC0767v;

/* loaded from: classes.dex */
public final class j extends i {

    /* renamed from: U, reason: collision with root package name */
    public final Runnable f10388U;

    public j(Runnable runnable, long j, boolean z2) {
        super(j, z2);
        this.f10388U = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10388U.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f10388U;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0767v.g(runnable));
        sb.append(", ");
        sb.append(this.f10386S);
        sb.append(", ");
        sb.append(this.f10387T ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
