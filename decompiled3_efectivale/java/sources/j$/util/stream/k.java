package j$.util.stream;

/* loaded from: classes2.dex */
public final class k extends g5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12686b = 2;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12687c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12688d;

    public /* synthetic */ k(k5 k5Var) {
        super(k5Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i8 i8Var, k5 k5Var) {
        super(k5Var);
        this.f12688d = i8Var;
        this.f12687c = true;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        switch (this.f12686b) {
            case 0:
                this.f12687c = false;
                this.f12688d = null;
                this.f12630a.c(-1L);
                return;
            case 1:
                this.f12630a.c(-1L);
                return;
            default:
                this.f12630a.c(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        switch (this.f12686b) {
            case 0:
                k5 k5Var = this.f12630a;
                if (obj == null) {
                    if (this.f12687c) {
                        return;
                    }
                    this.f12687c = true;
                    this.f12688d = null;
                    k5Var.n((k5) null);
                    return;
                }
                Object obj2 = this.f12688d;
                if (obj2 == null || !obj.equals(obj2)) {
                    this.f12688d = obj;
                    k5Var.n((k5) obj);
                    return;
                }
                return;
            case 1:
                x6 x6Var = (x6) ((j$.util.r) ((p) this.f12688d).f12753t).apply((j$.util.r) obj);
                if (x6Var != null) {
                    try {
                        boolean z6 = this.f12687c;
                        k5 k5Var2 = this.f12630a;
                        if (!z6) {
                            ((x6) x6Var.sequential()).forEach(k5Var2);
                        } else {
                            j$.util.i1 spliterator = ((x6) x6Var.sequential()).spliterator();
                            while (!k5Var2.e() && spliterator.tryAdvance(k5Var2)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            x6Var.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (x6Var != null) {
                    x6Var.close();
                    return;
                }
                return;
            default:
                if (this.f12687c) {
                    boolean test = ((i8) this.f12688d).f12667t.test(obj);
                    this.f12687c = test;
                    if (test) {
                        this.f12630a.n((k5) obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public boolean e() {
        switch (this.f12686b) {
            case 1:
                this.f12687c = true;
                return this.f12630a.e();
            case 2:
                return !this.f12687c || this.f12630a.e();
            default:
                return super.e();
        }
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public void end() {
        switch (this.f12686b) {
            case 0:
                this.f12687c = false;
                this.f12688d = null;
                this.f12630a.end();
                return;
            default:
                super.end();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, k5 k5Var) {
        super(k5Var);
        this.f12688d = pVar;
    }
}
