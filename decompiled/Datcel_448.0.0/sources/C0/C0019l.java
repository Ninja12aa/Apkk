package C0;

import android.content.Context;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.C1344G;
import y0.C1523r;

/* renamed from: C0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0019l implements Z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f936a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f937b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f938c;

    /* renamed from: d, reason: collision with root package name */
    public Object f939d;

    /* renamed from: e, reason: collision with root package name */
    public Object f940e;

    /* renamed from: f, reason: collision with root package name */
    public Object f941f;

    public C0019l(V v9, C1523r c1523r) {
        this.f939d = v9;
        this.f938c = new A0(c1523r);
        this.f936a = true;
    }

    @Override // C0.Z
    public void D(C1344G c1344g) {
        Z z8 = (Z) this.f941f;
        if (z8 != null) {
            z8.D(c1344g);
            c1344g = ((Z) this.f941f).z();
        }
        ((A0) this.f938c).D(c1344g);
    }

    @Override // C0.Z
    public long F() {
        if (this.f936a) {
            return ((A0) this.f938c).F();
        }
        Z z8 = (Z) this.f941f;
        z8.getClass();
        return z8.F();
    }

    public void a(t0 t0Var) {
        Z z8;
        Z C8 = t0Var.C();
        if (C8 == null || C8 == (z8 = (Z) this.f941f)) {
            return;
        }
        if (z8 != null) {
            throw new C0023p(2, new IllegalStateException("Multiple renderer media clocks enabled."), PipesIterator.DEFAULT_QUEUE_SIZE);
        }
        this.f941f = C8;
        this.f940e = t0Var;
        ((E0.C) C8).D(((A0) this.f938c).f616e);
    }

    @Override // C0.Z
    public boolean m() {
        if (this.f936a) {
            ((A0) this.f938c).getClass();
            return false;
        }
        Z z8 = (Z) this.f941f;
        z8.getClass();
        return z8.m();
    }

    @Override // C0.Z
    public C1344G z() {
        Z z8 = (Z) this.f941f;
        return z8 != null ? z8.z() : ((A0) this.f938c).f616e;
    }

    public C0019l(Context context, Y0.u uVar) {
        this.f938c = context.getApplicationContext();
        this.f939d = uVar;
        this.f941f = C1523r.f17723a;
    }

    public C0019l(Context context) {
        this.f936a = true;
        this.f937b = false;
        this.f938c = context;
    }
}
