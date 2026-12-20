package e3;

/* loaded from: classes.dex */
public class u0 extends h {
    public u0(String str, boolean z10, t0 t0Var) {
        super(null);
        setName(str);
        h1(z10);
        b("Type", "gx_sdt");
        b("TypeName", t0Var.getName());
        g1(f3.c.a(z0()));
    }

    @Override // e3.h
    public boolean e1() {
        return true;
    }

    public u0(t3.b bVar) {
        super(null);
        setName(bVar.getString("@Name"));
        j.b(this, bVar);
    }
}
