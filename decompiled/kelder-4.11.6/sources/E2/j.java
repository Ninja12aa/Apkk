package E2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public Object f1350a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1351b;

    /* renamed from: c, reason: collision with root package name */
    public int f1352c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1353d;

    public static j b() {
        j jVar = new j();
        jVar.f1351b = true;
        jVar.f1352c = 0;
        return jVar;
    }

    public j a() {
        F2.C.b(((i) this.f1353d) != null, "execute parameter required");
        C2.d[] dVarArr = (C2.d[]) this.f1350a;
        boolean z2 = this.f1351b;
        int i5 = this.f1352c;
        j jVar = new j();
        Objects.requireNonNull(this);
        jVar.f1353d = this;
        jVar.f1350a = dVarArr;
        boolean z6 = false;
        if (dVarArr != null && z2) {
            z6 = true;
        }
        jVar.f1351b = z6;
        jVar.f1352c = i5;
        return jVar;
    }
}
