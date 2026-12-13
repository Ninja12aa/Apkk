package V0;

import C0.v0;
import java.util.Objects;
import v0.W;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f7019a;

    /* renamed from: b, reason: collision with root package name */
    public final v0[] f7020b;

    /* renamed from: c, reason: collision with root package name */
    public final r[] f7021c;

    /* renamed from: d, reason: collision with root package name */
    public final W f7022d;

    /* renamed from: e, reason: collision with root package name */
    public final D2.n f7023e;

    public u(v0[] v0VarArr, r[] rVarArr, W w9, D2.n nVar) {
        AbstractC1506a.c(v0VarArr.length == rVarArr.length);
        this.f7020b = v0VarArr;
        this.f7021c = (r[]) rVarArr.clone();
        this.f7022d = w9;
        this.f7023e = nVar;
        this.f7019a = v0VarArr.length;
    }

    public final boolean a(u uVar, int i9) {
        return uVar != null && Objects.equals(this.f7020b[i9], uVar.f7020b[i9]) && Objects.equals(this.f7021c[i9], uVar.f7021c[i9]);
    }

    public final boolean b(int i9) {
        return this.f7020b[i9] != null;
    }
}
