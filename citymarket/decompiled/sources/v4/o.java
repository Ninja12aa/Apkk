package v4;

import e3.t0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;
import u3.g0;
import y3.o0;

/* loaded from: classes.dex */
class o {

    private static class b implements s3.c {

        /* renamed from: a, reason: collision with root package name */
        private final o0 f34634a;

        /* renamed from: b, reason: collision with root package name */
        private final t0 f34635b;

        /* renamed from: c, reason: collision with root package name */
        private List f34636c;

        private b(o0 o0Var, t0 t0Var) {
            this.f34634a = o0Var;
            this.f34635b = t0Var;
        }

        @Override // s3.c
        public String a() {
            return this.f34634a.a();
        }

        @Override // s3.c
        public int b() {
            return this.f34634a.b();
        }

        @Override // s3.c
        public boolean c() {
            return this.f34634a.c();
        }

        @Override // s3.c
        public boolean d() {
            return this.f34634a.d();
        }

        @Override // s3.c
        public Date e() {
            return this.f34634a.e();
        }

        @Override // s3.c
        public List getData() {
            if (this.f34636c == null) {
                ArrayList arrayList = new ArrayList();
                for (JSONObject jSONObject : this.f34634a.f()) {
                    r3.b f10 = r3.d.f(this.f34635b);
                    f10.g0(new p5.b(jSONObject));
                    arrayList.add(f10);
                }
                this.f34636c = arrayList;
            }
            return this.f34636c;
        }
    }

    o() {
    }

    public s3.c a(s3.a aVar, int i10, int i11, int i12, Date date) {
        String y10 = aVar.y(i10, i11, i12);
        boolean d10 = aVar.d().d();
        return new b(g0.f34461f.v(y10, date, d10), aVar.d().i());
    }
}
