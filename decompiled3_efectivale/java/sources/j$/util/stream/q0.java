package j$.util.stream;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public final class q0 extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public final u3 f12760a;

    /* renamed from: b, reason: collision with root package name */
    public j$.util.i1 f12761b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12762c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f12763d;

    /* renamed from: e, reason: collision with root package name */
    public final p0 f12764e;

    /* renamed from: f, reason: collision with root package name */
    public final q0 f12765f;

    /* renamed from: g, reason: collision with root package name */
    public e2 f12766g;

    public q0(u3 u3Var, j$.util.i1 i1Var, p0 p0Var) {
        super(null);
        this.f12760a = u3Var;
        this.f12761b = i1Var;
        this.f12762c = d.e(i1Var.estimateSize());
        this.f12763d = new ConcurrentHashMap(Math.max(16, d.f12586g << 1), 0.75f, 1);
        this.f12764e = p0Var;
        this.f12765f = null;
    }

    public q0(q0 q0Var, j$.util.i1 i1Var, q0 q0Var2) {
        super(q0Var);
        this.f12760a = q0Var.f12760a;
        this.f12761b = i1Var;
        this.f12762c = q0Var.f12762c;
        this.f12763d = q0Var.f12763d;
        this.f12764e = q0Var.f12764e;
        this.f12765f = q0Var2;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.i1 trySplit;
        j$.util.i1 i1Var = this.f12761b;
        long j6 = this.f12762c;
        boolean z6 = false;
        q0 q0Var = this;
        while (i1Var.estimateSize() > j6 && (trySplit = i1Var.trySplit()) != null) {
            q0 q0Var2 = new q0(q0Var, trySplit, q0Var.f12765f);
            q0 q0Var3 = new q0(q0Var, i1Var, q0Var2);
            q0Var.addToPendingCount(1);
            q0Var3.addToPendingCount(1);
            q0Var.f12763d.put(q0Var2, q0Var3);
            if (q0Var.f12765f != null) {
                q0Var2.addToPendingCount(1);
                if (q0Var.f12763d.replace(q0Var.f12765f, q0Var, q0Var2)) {
                    q0Var.addToPendingCount(-1);
                } else {
                    q0Var2.addToPendingCount(-1);
                }
            }
            if (z6) {
                i1Var = trySplit;
                q0Var = q0Var2;
                q0Var2 = q0Var3;
            } else {
                q0Var = q0Var3;
            }
            z6 = !z6;
            q0Var2.fork();
        }
        if (q0Var.getPendingCount() > 0) {
            e0 e0Var = new e0(6);
            u3 u3Var = q0Var.f12760a;
            w1 A0 = u3Var.A0(u3Var.l0(i1Var), e0Var);
            q0Var.f12760a.E0(i1Var, A0);
            q0Var.f12766g = A0.build();
            q0Var.f12761b = null;
        }
        q0Var.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        e2 e2Var = this.f12766g;
        if (e2Var != null) {
            e2Var.forEach(this.f12764e);
            this.f12766g = null;
        } else {
            j$.util.i1 i1Var = this.f12761b;
            if (i1Var != null) {
                this.f12760a.E0(i1Var, this.f12764e);
                this.f12761b = null;
            }
        }
        q0 q0Var = (q0) this.f12763d.remove(this);
        if (q0Var != null) {
            q0Var.tryComplete();
        }
    }
}
