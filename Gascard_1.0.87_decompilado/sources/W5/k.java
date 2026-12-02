package W5;

import P5.AbstractC0603x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends j {

    /* renamed from: M, reason: collision with root package name */
    public final Runnable f5014M;

    public k(Runnable runnable, long j, boolean z3) {
        super(j, z3);
        this.f5014M = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5014M.run();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f5014M;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0603x.d(runnable));
        sb.append(", ");
        sb.append(this.f5012H);
        sb.append(", ");
        if (this.f5013L) {
            str = "Blocking";
        } else {
            str = "Non-blocking";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
