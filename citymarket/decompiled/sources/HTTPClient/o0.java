package HTTPClient;

import java.io.IOException;

/* loaded from: classes.dex */
class o0 extends IOException {

    /* renamed from: a, reason: collision with root package name */
    k0 f200a;

    /* renamed from: b, reason: collision with root package name */
    m0 f201b;

    /* renamed from: c, reason: collision with root package name */
    o0 f202c;

    /* renamed from: d, reason: collision with root package name */
    o0 f203d;

    /* renamed from: e, reason: collision with root package name */
    IOException f204e;

    /* renamed from: f, reason: collision with root package name */
    boolean f205f;

    /* renamed from: g, reason: collision with root package name */
    boolean f206g;

    public o0() {
        this.f200a = null;
        this.f201b = null;
        this.f202c = null;
        this.f203d = null;
        this.f204e = null;
        this.f205f = true;
        this.f206g = false;
    }

    void a(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        o0 o0Var2 = o0Var.f203d;
        if (o0Var2 != null) {
            this.f203d = o0Var2;
        }
        o0Var.f203d = this;
    }

    public o0(String str) {
        super(str);
        this.f200a = null;
        this.f201b = null;
        this.f202c = null;
        this.f203d = null;
        this.f204e = null;
        this.f205f = true;
        this.f206g = false;
    }
}
