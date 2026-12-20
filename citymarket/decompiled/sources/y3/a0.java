package y3;

import android.content.ContextWrapper;

/* loaded from: classes.dex */
public class a0 extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final x2.h1 f36240a;

    /* renamed from: b, reason: collision with root package name */
    private x2.b f36241b;

    private a0(x2.h1 h1Var) {
        super(h1Var);
        this.f36240a = h1Var;
    }

    public static a0 a(x2.h1 h1Var) {
        return new a0(h1Var);
    }

    public static a0 d(x2.b bVar) {
        a0 a0Var = new a0(bVar.getContext());
        a0Var.f36241b = bVar;
        return a0Var;
    }

    public r3.b b() {
        x2.b bVar = this.f36241b;
        if (bVar != null) {
            return bVar.t();
        }
        return null;
    }

    public x2.h1 c() {
        return this.f36240a;
    }
}
