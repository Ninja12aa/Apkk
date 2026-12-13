package V0;

import v0.C1353P;
import v0.C1372o;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f6984a;

    /* renamed from: b, reason: collision with root package name */
    public final C1353P f6985b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6986c;

    /* renamed from: d, reason: collision with root package name */
    public final C1372o f6987d;

    public n(int i9, C1353P c1353p, int i10) {
        this.f6984a = i9;
        this.f6985b = c1353p;
        this.f6986c = i10;
        this.f6987d = c1353p.f16807d[i10];
    }

    public abstract int a();

    public abstract boolean b(n nVar);
}
