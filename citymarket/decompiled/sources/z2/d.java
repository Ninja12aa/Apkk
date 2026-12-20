package z2;

import k3.d0;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f36707a;

    /* renamed from: b, reason: collision with root package name */
    public s4.a f36708b;

    /* renamed from: c, reason: collision with root package name */
    public d0 f36709c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f36710d;

    public d(boolean z10, s4.a aVar, d0 d0Var) {
        this.f36707a = z10;
        this.f36708b = aVar;
        this.f36709c = d0Var;
    }

    public static d a(s4.a aVar, d0 d0Var) {
        return new d(false, aVar, d0Var);
    }

    public static d b() {
        return new d(true, null, null);
    }
}
