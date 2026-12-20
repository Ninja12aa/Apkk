package x2;

import android.app.Activity;
import android.content.Intent;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import x2.b;

/* loaded from: classes.dex */
public class f0 extends x2.b {

    /* renamed from: h, reason: collision with root package name */
    private final boolean f35920h;

    /* renamed from: i, reason: collision with root package name */
    private final ArrayList f35921i;

    /* renamed from: j, reason: collision with root package name */
    private int f35922j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f35923k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f35924l;

    /* renamed from: m, reason: collision with root package name */
    private x2.b f35925m;

    /* renamed from: n, reason: collision with root package name */
    private a f35926n;

    /* renamed from: o, reason: collision with root package name */
    ReentrantLock f35927o;

    /* renamed from: p, reason: collision with root package name */
    private b f35928p;

    public interface a {
        void a(f0 f0Var, boolean z10);
    }

    public interface b {
        boolean a();
    }

    public f0(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        super(h1Var, aVar, gVar);
        this.f35922j = 0;
        this.f35924l = false;
        this.f35925m = null;
        this.f35927o = new ReentrantLock();
        this.f35920h = z10;
        this.f35921i = new ArrayList();
    }

    @Override // x2.b
    public boolean A() {
        x2.b bVar = this.f35925m;
        if (bVar != null) {
            return bVar.A();
        }
        return false;
    }

    public void L(x2.b bVar) {
        this.f35921i.add(bVar);
        bVar.G(this);
    }

    public Iterable M() {
        return this.f35921i;
    }

    public x2.b N() {
        return this.f35925m;
    }

    public a O() {
        return this.f35926n;
    }

    public boolean P() {
        return this.f35920h;
    }

    x2.b Q() {
        try {
            if (this.f35922j < this.f35921i.size()) {
                return (x2.b) this.f35921i.get(this.f35922j);
            }
            return null;
        } catch (IndexOutOfBoundsException e10) {
            StringBuilder sb2 = new StringBuilder("mCurrentAction: " + this.f35922j + ", mActions.size: " + this.f35921i.size());
            if (this.f35921i != null) {
                sb2.append(", mActions: ");
                sb2.append(this.f35921i.toString());
            }
            if (this.f35925m != null) {
                sb2.append(", mCurrentActionExecuted: ");
                sb2.append(this.f35925m.getClass().toString());
            }
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(sb2.toString());
            indexOutOfBoundsException.setStackTrace(e10.getStackTrace());
            u3.g0.f34465j.w(indexOutOfBoundsException);
            return null;
        }
    }

    public boolean R(String str, String str2) {
        Iterator it = this.f35921i.iterator();
        while (it.hasNext()) {
            x2.b bVar = (x2.b) it.next();
            if (bVar != null && (bVar instanceof h0) && ((h0) bVar).M(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean S() {
        Iterator it = this.f35921i.iterator();
        while (it.hasNext()) {
            x2.b bVar = (x2.b) it.next();
            if (bVar != null && (bVar instanceof m) && ((m) bVar).U()) {
                return true;
            }
        }
        return false;
    }

    public boolean T() {
        if (p() == null) {
            return false;
        }
        return g0.L(p());
    }

    public boolean U() {
        return this.f35924l;
    }

    public boolean V() {
        x2.b N = N();
        if (N instanceof m) {
            return ((m) N).R();
        }
        return false;
    }

    public boolean W() {
        if (this.f35924l) {
            return true;
        }
        if (this.f35922j >= this.f35921i.size()) {
            b bVar = this.f35928p;
            if (bVar == null || !bVar.a()) {
                return true;
            }
            this.f35922j = 0;
        }
        return false;
    }

    public boolean X() {
        if (this.f35921i.isEmpty()) {
            return true;
        }
        return this.f35921i.size() == 1 && (this.f35921i.get(0) instanceof k0);
    }

    public boolean Y() {
        return this.f35923k;
    }

    public boolean Z() {
        if (p() == null) {
            return false;
        }
        return a0() || s0.O(p()) || q0.N(p()) || g0.L(p());
    }

    public boolean a0() {
        return p() != null && x3.v.d(p().Q0()) && p().Q0().equalsIgnoreCase("Subroutine");
    }

    public void b0(int i10) {
        this.f35922j += i10;
    }

    public void c0() {
        this.f35922j = this.f35921i.size();
    }

    @Override // x2.b
    public boolean d() {
        this.f35927o.lock();
        try {
            int i10 = this.f35922j;
            if (i10 < this.f35921i.size()) {
                x2.b bVar = (x2.b) this.f35921i.get(i10);
                Activity activity = this.f35877d;
                if (activity != null) {
                    bVar.f35877d = activity;
                }
                if (this.f35922j >= this.f35921i.size()) {
                    u3.g0.f34465j.c("CompositeAction Do , Array index out of range: index: " + this.f35922j + " old index: " + i10);
                    u3.q qVar = u3.g0.f34465j;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("CompositeAction Do , Array index out of range: TotalIndex: ");
                    sb2.append(this.f35921i.size());
                    qVar.b(sb2.toString());
                    u3.g0.f34465j.b("CompositeAction Do , Array index out of range: action: " + bVar.p().getName() + bVar.toString());
                }
                if (this.f35922j != i10) {
                    u3.g0.f34465j.c("CompositeAction Do , Index changed: index: " + this.f35922j + " old index: " + i10);
                    u3.g0.f34465j.b("CompositeAction Do , Index changed: action: " + bVar.p().getName() + bVar.toString());
                }
                this.f35925m = bVar;
                if (bVar.d()) {
                    if (!this.f35920h && bVar.I()) {
                        f0(0, "");
                    }
                } else {
                    if (this.f35920h) {
                        this.f35924l = true;
                        if (!g0.L(p()) && !a0()) {
                            d.i();
                        }
                        this.f35927o.unlock();
                        return false;
                    }
                    f0(bVar.q(), bVar.r());
                }
                this.f35922j++;
            } else if (W() && N() != null) {
                d.Q(this, !U());
            }
            this.f35927o.unlock();
            return true;
        } catch (Throwable th) {
            this.f35927o.unlock();
            throw th;
        }
    }

    public void d0() {
        this.f35923k = true;
    }

    public void e0(boolean z10) {
        this.f35924l = z10;
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        x2.b bVar = this.f35925m;
        if (bVar == null) {
            return i.SUCCESS_CONTINUE;
        }
        i f10 = bVar.f(i10, i11, intent);
        if (!this.f35920h && f10 != i.SUCCESS_WAIT && this.f35925m.I()) {
            f0(this.f35925m.q(), this.f35925m.r());
        }
        return f10;
    }

    public void f0(int i10, String str) {
        F("&Err", q.b.E(i10));
        F("&ErrMsg", q.b.G(str));
    }

    @Override // x2.b
    public i g(int i10, String[] strArr, int[] iArr) {
        x2.b bVar = this.f35925m;
        return bVar != null ? bVar.g(i10, strArr, iArr) : i.SUCCESS_CONTINUE;
    }

    public void g0(a aVar) {
        this.f35926n = aVar;
    }

    @Override // x2.b
    public h1 getContext() {
        x2.b bVar = this.f35925m;
        return bVar != null ? bVar.getContext() : super.getContext();
    }

    @Override // x2.b
    public boolean h() {
        x2.b bVar = this.f35925m;
        if (bVar != null) {
            return bVar.h();
        }
        return false;
    }

    public void h0(b bVar) {
        this.f35928p = bVar;
    }

    @Override // x2.b
    public String r() {
        return N() != null ? N().r() : "";
    }

    @Override // x2.b
    public String toString() {
        Iterator it = this.f35921i.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + " " + ((x2.b) it.next()).toString();
        }
        return str;
    }

    @Override // x2.b
    public b.c z() {
        x2.b Q = Q();
        return Q != null ? Q.z() : super.z();
    }
}
