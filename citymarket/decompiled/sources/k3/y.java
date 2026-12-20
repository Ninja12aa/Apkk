package k3;

import java.io.Serializable;

/* loaded from: classes.dex */
class y implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final r f30114a;

    /* renamed from: b, reason: collision with root package name */
    private final x3.l f30115b = new x3.l();

    /* renamed from: c, reason: collision with root package name */
    private final x3.l f30116c = new x3.l();

    private class b implements s {
        private b() {
        }

        @Override // k3.s
        public void a(w wVar) {
        }

        @Override // k3.s
        public void b(w wVar) {
        }

        @Override // k3.s
        public void c(w wVar) {
            String name = wVar.getName();
            if (x3.v.d(name)) {
                y.this.f30115b.put(name, wVar);
            }
            if (wVar.getType().equalsIgnoreCase("Data")) {
                String c10 = e3.i.c(wVar.Y0());
                if (x3.v.d(c10)) {
                    y.this.f30116c.put(c10, wVar);
                }
            }
        }
    }

    public y(r rVar) {
        this.f30114a = rVar;
        rVar.L(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w c(String str) {
        return (w) this.f30115b.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w d(String str) {
        return (w) this.f30116c.get(e3.i.c(str));
    }
}
