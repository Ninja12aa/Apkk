package xb;

import hc.q;
import lc.i;
import lc.u;
import vb.a;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected final b f36178a;

    /* renamed from: b, reason: collision with root package name */
    protected final c f36179b;

    /* renamed from: xb.a$a, reason: collision with other inner class name */
    protected class C0321a extends h {

        /* renamed from: h, reason: collision with root package name */
        protected final g f36180h;

        /* renamed from: i, reason: collision with root package name */
        protected boolean f36181i;

        public C0321a(b bVar, g gVar) {
            super(bVar);
            this.f36181i = true;
            this.f36180h = gVar;
        }

        private lc.d h(lc.d dVar) {
            if (dVar == null) {
                return dVar;
            }
            int length = dVar.getLength();
            int i10 = 0;
            while (i10 < length) {
                short d10 = dVar.d(i10);
                if (d10 != i(d10)) {
                    break;
                }
                i10++;
            }
            if (i10 == length) {
                return dVar;
            }
            short[] sArr = new short[length];
            for (int i11 = 0; i11 < i10; i11++) {
                sArr[i11] = dVar.d(i11);
            }
            while (i10 < length) {
                sArr[i10] = i(dVar.d(i10));
                i10++;
            }
            return new bc.a(sArr, length);
        }

        private short i(short s10) {
            if (s10 <= 20) {
                return s10;
            }
            if (s10 <= 29) {
                return (short) 2;
            }
            if (s10 <= 42) {
                return (short) 4;
            }
            return s10;
        }

        @Override // xb.h
        protected void b(u uVar, boolean z10, Object obj, short s10, lc.d dVar) {
            if (uVar == null || (uVar.g() == 15 && ((i) uVar).getContentType() != 1)) {
                this.f36180h.a("cvc-id.3", new Object[]{a.this.f36179b.getName(), a.this.f36179b.m()});
            }
            this.f36202c = obj;
            d(obj, s10, dVar, z10);
        }

        @Override // xb.h
        protected void d(Object obj, short s10, lc.d dVar, boolean z10) {
            super.d(obj, s10, dVar, z10);
            if (z10 && a.this.f36179b.l() == 1) {
                this.f36180h.a("KeyMatchesNillable", new Object[]{a.this.f36179b.m(), a.this.f36179b.p()});
            }
            this.f36180h.b(a.this, this.f36181i, obj, i(s10), h(dVar));
            this.f36181i = false;
        }
    }

    public static class b extends vb.a {
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        
            r5 = r5 + 1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b(String str, q qVar, ic.b bVar) {
            super(f(str), qVar, bVar);
            int i10 = 0;
            while (i10 < this.f35204c.length) {
                int i11 = 0;
                while (true) {
                    a.f[] fVarArr = this.f35204c[i10].f35207a;
                    if (i11 < fVarArr.length) {
                        if (fVarArr[i11].f35233a.f35206a == 2 && i11 < fVarArr.length - 1) {
                            throw new vb.b("c-fields-xpaths");
                        }
                        i11++;
                    }
                }
            }
        }

        private static String f(String str) {
            int length = str.length();
            boolean z10 = true;
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (z10) {
                    if (hc.u.l(charAt)) {
                        continue;
                    } else if (charAt == '.' || charAt == '/') {
                        z10 = false;
                    } else if (charAt != '|') {
                        return g(str, i10, length);
                    }
                } else if (charAt == '|') {
                    z10 = true;
                }
            }
            return str;
        }

        private static String g(String str, int i10, int i11) {
            StringBuffer stringBuffer = new StringBuffer(i11 + 2);
            for (int i12 = 0; i12 < i10; i12++) {
                stringBuffer.append(str.charAt(i12));
            }
            stringBuffer.append("./");
            boolean z10 = false;
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (z10) {
                    if (!hc.u.l(charAt)) {
                        if (charAt != '.' && charAt != '/') {
                            if (charAt != '|') {
                                stringBuffer.append("./");
                            }
                        }
                        z10 = false;
                    }
                } else if (charAt == '|') {
                    z10 = true;
                }
                stringBuffer.append(charAt);
                i10++;
            }
            return stringBuffer.toString();
        }
    }

    public a(b bVar, c cVar) {
        this.f36178a = bVar;
        this.f36179b = cVar;
    }

    public h a(g gVar) {
        return new C0321a(this.f36178a, gVar);
    }

    public c b() {
        return this.f36179b;
    }

    public String toString() {
        return this.f36178a.toString();
    }
}
