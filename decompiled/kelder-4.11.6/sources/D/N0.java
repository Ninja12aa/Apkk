package D;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class N0 implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f948a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final O0 f949b;

    public N0(O0 o02) {
        this.f949b = o02;
    }

    @Override // D.O0
    public final void a(Q0 q0) {
        if (this.f948a.get()) {
            return;
        }
        this.f949b.a(q0);
    }

    public final void b() {
        this.f948a.set(true);
    }
}
