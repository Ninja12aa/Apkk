package e5;

import e3.c0;
import e3.e0;
import e3.h0;
import x2.h1;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final h1 f27338a;

    /* renamed from: b, reason: collision with root package name */
    private final z2.b f27339b;

    /* renamed from: c, reason: collision with root package name */
    private e0 f27340c;

    public l(h1 h1Var, z2.b bVar) {
        this.f27338a = h1Var;
        this.f27339b = bVar;
    }

    public static e0 b(h0 h0Var, short s10) {
        if (h0Var instanceof e0) {
            return (e0) h0Var;
        }
        if (h0Var instanceof c0) {
            return ((c0) h0Var).d0(s10);
        }
        return null;
    }

    public h1 a() {
        return this.f27338a;
    }

    public short c() {
        return this.f27339b.f36700c;
    }

    public h0 d() {
        return this.f27339b.f36699b;
    }

    public e0 e() {
        if (this.f27340c == null) {
            z2.b bVar = this.f27339b;
            this.f27340c = b(bVar.f36699b, bVar.f36700c);
        }
        return this.f27340c;
    }

    public z2.b f() {
        return this.f27339b;
    }
}
