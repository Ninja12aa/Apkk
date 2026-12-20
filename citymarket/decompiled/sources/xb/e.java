package xb;

import com.medallia.digital.mobilesdk.o2;
import hc.q;
import lc.u;
import vb.a;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    protected final b f36193a;

    /* renamed from: b, reason: collision with root package name */
    protected final c f36194b;

    public class a extends h {

        /* renamed from: h, reason: collision with root package name */
        protected final xb.b f36195h;

        /* renamed from: i, reason: collision with root package name */
        protected final int f36196i;

        /* renamed from: j, reason: collision with root package name */
        protected int f36197j;

        /* renamed from: k, reason: collision with root package name */
        protected int f36198k;

        public a(b bVar, xb.b bVar2, int i10) {
            super(bVar);
            this.f36195h = bVar2;
            this.f36196i = i10;
        }

        @Override // xb.h
        public void a(ic.c cVar, u uVar, boolean z10, Object obj, short s10, lc.d dVar) {
            super.a(cVar, uVar, z10, obj, s10, dVar);
            int i10 = this.f36197j;
            this.f36197j = i10 - 1;
            if (i10 == this.f36198k) {
                this.f36198k = -1;
                this.f36195h.k(e.this.f36194b, this.f36196i);
            }
        }

        @Override // xb.h
        public void f() {
            super.f();
            this.f36197j = 0;
            this.f36198k = -1;
        }

        @Override // xb.h
        public void g(ic.c cVar, ic.d dVar) {
            super.g(cVar, dVar);
            this.f36197j++;
            if (c()) {
                this.f36198k = this.f36197j;
                this.f36195h.o(e.this.f36194b, this.f36196i);
                int o10 = e.this.f36194b.o();
                for (int i10 = 0; i10 < o10; i10++) {
                    this.f36195h.t(e.this.f36194b.n(i10), this.f36196i).g(cVar, dVar);
                }
            }
        }

        public c h() {
            return e.this.f36194b;
        }

        public int i() {
            return this.f36196i;
        }
    }

    public static class b extends vb.a {
        public b(String str, q qVar, ic.b bVar) {
            super(f(str), qVar, bVar);
            int i10 = 0;
            while (true) {
                a.c[] cVarArr = this.f35204c;
                if (i10 >= cVarArr.length) {
                    return;
                }
                if (cVarArr[i10].f35207a[r2.length - 1].f35233a.f35206a == 2) {
                    throw new vb.b("c-selector-xpath");
                }
                i10++;
            }
        }

        private static String f(String str) {
            StringBuffer stringBuffer = new StringBuffer(str.length() + 5);
            while (true) {
                if (!hc.u.v(str).startsWith(o2.f23978c) && !hc.u.v(str).startsWith(".")) {
                    stringBuffer.append("./");
                }
                int indexOf = str.indexOf(124);
                if (indexOf == -1) {
                    stringBuffer.append(str);
                    return stringBuffer.toString();
                }
                int i10 = indexOf + 1;
                stringBuffer.append(str.substring(0, i10));
                str = str.substring(i10, str.length());
            }
        }
    }

    public e(b bVar, c cVar) {
        this.f36193a = bVar;
        this.f36194b = cVar;
    }

    public h a(xb.b bVar, int i10) {
        return new a(this.f36193a, bVar, i10);
    }

    public String toString() {
        return this.f36193a.toString();
    }
}
