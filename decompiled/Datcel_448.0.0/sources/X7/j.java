package X7;

import J2.D;
import Q7.E;

/* loaded from: classes.dex */
public final class j extends i {

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f7628c;

    public j(Runnable runnable, long j9, D d4) {
        super(j9, d4);
        this.f7628c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7628c.run();
        } finally {
            this.f7627b.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f7628c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(E.j(runnable));
        sb.append(", ");
        sb.append(this.f7626a);
        sb.append(", ");
        sb.append(this.f7627b);
        sb.append(']');
        return sb.toString();
    }
}
