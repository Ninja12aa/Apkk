package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public class t3 extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f12818a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12820c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12821d;

    public t3(e2 e2Var, Object obj, int i6) {
        this.f12820c = i6;
        this.f12818a = e2Var;
        this.f12819b = 0;
        this.f12821d = obj;
    }

    public t3(t3 t3Var, e2 e2Var, int i6, byte b7) {
        super(t3Var);
        this.f12818a = e2Var;
        this.f12819b = i6;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        t3 t3Var = this;
        while (t3Var.f12818a.o() != 0) {
            t3Var.setPendingCount(t3Var.f12818a.o() - 1);
            int i6 = 0;
            int i7 = 0;
            while (i6 < t3Var.f12818a.o() - 1) {
                t3 a7 = t3Var.a(i6, t3Var.f12819b + i7);
                i7 = (int) (a7.f12818a.count() + i7);
                a7.fork();
                i6++;
            }
            t3Var = t3Var.a(i6, t3Var.f12819b + i7);
        }
        switch (t3Var.f12820c) {
            case 0:
                ((d2) t3Var.f12818a).f(t3Var.f12819b, t3Var.f12821d);
                break;
            default:
                t3Var.f12818a.k((Object[]) t3Var.f12821d, t3Var.f12819b);
                break;
        }
        t3Var.propagateCompletion();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t3(t3 t3Var, e2 e2Var, int i6) {
        this(t3Var, e2Var, i6, (byte) 0);
        this.f12820c = 1;
        this.f12821d = (Object[]) t3Var.f12821d;
    }

    public final t3 a(int i6, int i7) {
        switch (this.f12820c) {
            case 0:
                return new t3(this, ((d2) this.f12818a).a(i6), i7);
            default:
                return new t3(this, this.f12818a.a(i6), i7);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t3(t3 t3Var, d2 d2Var, int i6) {
        this(t3Var, d2Var, i6, (byte) 0);
        this.f12820c = 0;
        this.f12821d = t3Var.f12821d;
    }
}
