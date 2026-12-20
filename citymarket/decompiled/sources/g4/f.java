package g4;

import g4.d;
import k3.w;
import u3.d0;

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: a, reason: collision with root package name */
    private final w f28127a;

    /* renamed from: b, reason: collision with root package name */
    private String f28128b;

    public f(w wVar) {
        this.f28127a = wVar;
    }

    private void i(String str, d.a aVar) {
        this.f28128b = str;
        if (aVar != null) {
            aVar.a(d3.m.a(str));
        }
    }

    @Override // g4.d
    public Integer a() {
        w wVar = this.f28127a;
        if (wVar == null || wVar.b1() == null) {
            return null;
        }
        if (f3.c.c(this.f28127a.d1().c()) || f3.c.d(this.f28127a.d1().c())) {
            return Integer.valueOf(this.f28127a.b1().getLength());
        }
        return null;
    }

    @Override // g4.d
    public boolean b() {
        return true;
    }

    @Override // g4.d
    public String c() {
        return this.f28128b;
    }

    @Override // g4.d
    public String d() {
        return this.f28128b;
    }

    @Override // g4.d
    public d0 e() {
        return null;
    }

    @Override // g4.d
    public void g(String str, d.a aVar) {
        i(str, aVar);
    }

    @Override // g4.d
    public void h(String str, d.a aVar) {
        i(str, aVar);
    }
}
