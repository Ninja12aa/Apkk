package S5;

import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.C1644f9;
import com.google.android.gms.internal.measurement.E7;
import com.google.android.gms.internal.measurement.G7;
import com.google.android.gms.internal.measurement.J7;
import java.math.BigDecimal;
import java.util.Objects;

/* JADX INFO: renamed from: S5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1062d extends AbstractC1054c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G7 f7250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1070e f7251h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062d(C1070e c1070e, String str, int i10, G7 g10) {
        super(str, i10);
        Objects.requireNonNull(c1070e);
        this.f7251h = c1070e;
        this.f7250g = g10;
    }

    @Override // S5.AbstractC1054c
    public final int a() {
        return this.f7250g.z();
    }

    @Override // S5.AbstractC1054c
    public final boolean b() {
        return true;
    }

    @Override // S5.AbstractC1054c
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean h(Long l9, Long l10, C1644f9 c1644f9, boolean z10) {
        com.google.android.gms.internal.measurement.B3.a();
        C1178s3 c1178s3 = this.f7251h.f7124a;
        boolean zQ = c1178s3.f7578d.q(this.f7234a, C1198v2.f7663A0);
        G7 g10 = this.f7250g;
        boolean zC = g10.C();
        boolean zD = g10.D();
        boolean zF = g10.F();
        Object[] objArr = zC || zD || zF;
        Boolean boolD = null;
        boolG = null;
        Boolean boolG = null;
        boolD = null;
        boolD = null;
        boolD = null;
        Boolean boolG2 = null;
        boolD = null;
        N2 n10 = c1178s3.f7580f;
        if (z10 && objArr != true) {
            C1178s3.m(n10);
            n10.f7003n.c(Integer.valueOf(this.f7235b), g10.y() ? Integer.valueOf(g10.z()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        B7 b7B = g10.B();
        boolean zD2 = b7B.D();
        boolean zD3 = c1644f9.D();
        F2 f10 = c1178s3.f7584j;
        if (zD3) {
            if (b7B.A()) {
                boolD = AbstractC1054c.d(AbstractC1054c.f(c1644f9.E(), b7B.B()), zD2);
            } else {
                C1178s3.m(n10);
                n10.f6998i.b(f10.c(c1644f9.A()), "No number filter for long property. property");
            }
        } else if (c1644f9.F()) {
            if (b7B.A()) {
                double dG = c1644f9.G();
                try {
                    boolG = AbstractC1054c.g(new BigDecimal(dG), b7B.B(), Math.ulp(dG));
                } catch (NumberFormatException unused) {
                }
                boolD = AbstractC1054c.d(boolG, zD2);
            } else {
                C1178s3.m(n10);
                n10.f6998i.b(f10.c(c1644f9.A()), "No number filter for double property. property");
            }
        } else if (!c1644f9.B()) {
            C1178s3.m(n10);
            n10.f6998i.b(f10.c(c1644f9.A()), "User property has no value, property");
        } else if (b7B.y()) {
            String strC = c1644f9.C();
            J7 j7Z = b7B.z();
            C1178s3.m(n10);
            boolD = AbstractC1054c.d(AbstractC1054c.e(strC, j7Z, n10), zD2);
        } else if (!b7B.A()) {
            C1178s3.m(n10);
            n10.f6998i.b(f10.c(c1644f9.A()), "No string or number filter defined. property");
        } else if (t6.M(c1644f9.C())) {
            String strC2 = c1644f9.C();
            E7 e7B = b7B.B();
            if (t6.M(strC2)) {
                try {
                    boolG2 = AbstractC1054c.g(new BigDecimal(strC2), e7B, 0.0d);
                } catch (NumberFormatException unused2) {
                }
            }
            boolD = AbstractC1054c.d(boolG2, zD2);
        } else {
            C1178s3.m(n10);
            n10.f6998i.c(f10.c(c1644f9.A()), c1644f9.C(), "Invalid user property value for Numeric number filter. property, value");
        }
        C1178s3.m(n10);
        n10.f7003n.b(boolD == null ? "null" : boolD, "Property filter result");
        if (boolD == null) {
            return false;
        }
        this.f7236c = Boolean.TRUE;
        if (zF && !boolD.booleanValue()) {
            return true;
        }
        if (!z10 || g10.C()) {
            this.f7237d = boolD;
        }
        if (boolD.booleanValue() && objArr != false && c1644f9.y()) {
            long jZ = c1644f9.z();
            if (l9 != null) {
                jZ = l9.longValue();
            }
            if (zQ && g10.C() && !g10.D() && l10 != null) {
                jZ = l10.longValue();
            }
            if (g10.D()) {
                this.f7239f = Long.valueOf(jZ);
            } else {
                this.f7238e = Long.valueOf(jZ);
            }
        }
        return true;
    }
}
