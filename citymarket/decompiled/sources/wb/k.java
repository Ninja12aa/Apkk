package wb;

import com.fasterxml.jackson.core.JsonFactory;
import com.genexus.android.websockets.WebSocketClient;
import hc.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.Vector;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import wb.e;
import wb.j;
import xb.e;

/* loaded from: classes3.dex */
public class k implements kc.a, ic.g, kc.h, xb.b, u {
    private static final String[] E0 = {"http://xml.org/sax/features/validation", "http://apache.org/xml/features/validation/schema", "http://apache.org/xml/features/validation/dynamic", "http://apache.org/xml/features/validation/schema-full-checking", "http://apache.org/xml/features/allow-java-encodings", "http://apache.org/xml/features/continue-after-fatal-error", "http://apache.org/xml/features/standard-uri-conformant", "http://apache.org/xml/features/generate-synthetic-annotations", "http://apache.org/xml/features/validate-annotations", "http://apache.org/xml/features/honour-all-schemaLocations", "http://apache.org/xml/features/internal/validation/schema/use-grammar-pool-only", "http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl", "http://apache.org/xml/features/validation/id-idref-checking", "http://apache.org/xml/features/validation/identity-constraint-checking", "http://apache.org/xml/features/validation/unparsed-entity-checking", "http://apache.org/xml/features/namespace-growth", "http://apache.org/xml/features/internal/tolerate-duplicates"};
    private static final Boolean[] F0 = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    private static final String[] G0 = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-resolver", "http://apache.org/xml/properties/internal/validation-manager", "http://apache.org/xml/properties/schema/external-schemaLocation", "http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation", "http://java.sun.com/xml/jaxp/properties/schemaSource", "http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://apache.org/xml/properties/validation/schema/root-type-definition", "http://apache.org/xml/properties/validation/schema/root-element-declaration", "http://apache.org/xml/properties/internal/validation/schema/dv-factory"};
    private static final Object[] H0 = {null, null, null, null, null, null, null, null, null, null, null};
    static final m I0;
    static final m J0;
    static final m K0;
    static final m L0;
    private static final Hashtable M0;
    protected final r A;
    private ub.d A0;
    protected final Hashtable B;
    private ub.d B0;
    protected final Hashtable C;
    protected h C0;
    protected final ArrayList D;
    protected g D0;
    protected ic.g E;
    protected kc.h F;
    private final ic.j G;
    private final ic.j H;
    private boolean I;
    private boolean J;
    private short K;
    private boolean L;
    private final v M;
    private final wb.h N;
    private final yb.b O;
    private final yb.a P;
    private final j Q;
    private String R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private boolean[] X;
    private t Y;
    private t[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f35636a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean[] f35638b0;

    /* renamed from: c, reason: collision with root package name */
    protected ic.j f35639c;

    /* renamed from: c0, reason: collision with root package name */
    private a0 f35640c0;

    /* renamed from: d0, reason: collision with root package name */
    private a0[] f35642d0;

    /* renamed from: e0, reason: collision with root package name */
    private lc.u f35644e0;

    /* renamed from: f0, reason: collision with root package name */
    private lc.u[] f35646f0;

    /* renamed from: g0, reason: collision with root package name */
    private yb.h f35648g0;

    /* renamed from: h0, reason: collision with root package name */
    private yb.h[] f35650h0;

    /* renamed from: i0, reason: collision with root package name */
    private int[] f35652i0;

    /* renamed from: j0, reason: collision with root package name */
    private int[][] f35654j0;

    /* renamed from: k0, reason: collision with root package name */
    private boolean f35656k0;

    /* renamed from: l0, reason: collision with root package name */
    private boolean[] f35658l0;

    /* renamed from: m0, reason: collision with root package name */
    private final StringBuffer f35660m0;

    /* renamed from: n0, reason: collision with root package name */
    private boolean f35662n0;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f35664o0;

    /* renamed from: p0, reason: collision with root package name */
    private boolean[] f35666p0;

    /* renamed from: q, reason: collision with root package name */
    protected hc.q f35667q;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f35668q0;

    /* renamed from: r, reason: collision with root package name */
    private ic.h f35669r;

    /* renamed from: r0, reason: collision with root package name */
    private boolean[] f35670r0;

    /* renamed from: s, reason: collision with root package name */
    protected final i f35671s;

    /* renamed from: s0, reason: collision with root package name */
    private final ic.c f35672s0;

    /* renamed from: t, reason: collision with root package name */
    protected kc.i f35673t;

    /* renamed from: t0, reason: collision with root package name */
    private i9.a f35674t0;

    /* renamed from: u, reason: collision with root package name */
    protected ub.c f35675u;

    /* renamed from: u0, reason: collision with root package name */
    private lc.u f35676u0;

    /* renamed from: v, reason: collision with root package name */
    protected ub.a f35677v;

    /* renamed from: v0, reason: collision with root package name */
    private i9.a f35678v0;

    /* renamed from: w, reason: collision with root package name */
    protected jc.d f35679w;

    /* renamed from: w0, reason: collision with root package name */
    private t f35680w0;

    /* renamed from: x, reason: collision with root package name */
    protected String f35681x;

    /* renamed from: x0, reason: collision with root package name */
    private int f35682x0;

    /* renamed from: y, reason: collision with root package name */
    protected String f35683y;

    /* renamed from: y0, reason: collision with root package name */
    private boolean f35684y0;

    /* renamed from: z, reason: collision with root package name */
    protected Object f35685z;

    /* renamed from: z0, reason: collision with root package name */
    private org.apache.xerces.impl.dv.h f35686z0;

    /* renamed from: a, reason: collision with root package name */
    protected wb.b f35635a = new wb.b();

    /* renamed from: b, reason: collision with root package name */
    protected final hc.a f35637b = new hc.a();

    /* renamed from: d, reason: collision with root package name */
    protected boolean f35641d = false;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f35643e = false;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f35645f = false;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f35647g = false;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f35649h = true;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f35651i = true;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f35653j = true;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f35655k = false;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f35657l = false;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f35659m = false;

    /* renamed from: n, reason: collision with root package name */
    private String f35661n = null;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f35663o = false;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f35665p = false;

    protected class a extends f {

        /* renamed from: t, reason: collision with root package name */
        protected f f35687t;

        public a(xb.d dVar, b bVar) {
            super(dVar);
            this.f35687t = bVar;
        }

        @Override // wb.k.f
        public void j() {
            super.j();
        }

        @Override // wb.k.f
        public void k() {
            super.k();
            f fVar = (f) k.this.D0.f35718e.get(((xb.d) this.f35695a).t());
            this.f35687t = fVar;
            if (fVar == null) {
                k.this.j0("KeyRefOutOfScope", new Object[]{this.f35695a.getName()});
                return;
            }
            int h10 = fVar.h(this);
            if (h10 != -1) {
                String q10 = q(this.f35703i, h10, this.f35696b);
                String m10 = this.f35695a.m();
                k.this.j0("KeyNotFound", new Object[]{this.f35695a.getName(), q10, m10});
            }
        }
    }

    protected class b extends f {
        public b(xb.f fVar) {
            super(fVar);
        }

        @Override // wb.k.f
        protected void f() {
            if (i()) {
                k.this.j0("DuplicateKey", new Object[]{r(this.f35698d), this.f35695a.m(), this.f35695a.p()});
            }
        }
    }

    protected static final class c {

        /* renamed from: a, reason: collision with root package name */
        public xb.c f35690a;

        /* renamed from: b, reason: collision with root package name */
        public int f35691b;

        public c() {
        }

        public c(xb.c cVar, int i10) {
            this.f35690a = cVar;
            this.f35691b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f35690a == this.f35690a && cVar.f35691b == this.f35691b;
        }

        public int hashCode() {
            return this.f35690a.hashCode() + this.f35691b;
        }
    }

    protected static final class d {

        /* renamed from: a, reason: collision with root package name */
        private int f35692a;

        /* renamed from: b, reason: collision with root package name */
        private short[] f35693b;

        public d(int i10) {
            this.f35693b = new short[i10];
        }

        private void d(int i10) {
            short[] sArr = this.f35693b;
            if (sArr == null) {
                this.f35693b = new short[8];
            } else if (sArr.length <= i10) {
                short[] sArr2 = new short[sArr.length * 2];
                System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
                this.f35693b = sArr2;
            }
        }

        public void a(short s10) {
            d(this.f35692a + 1);
            short[] sArr = this.f35693b;
            int i10 = this.f35692a;
            this.f35692a = i10 + 1;
            sArr[i10] = s10;
        }

        public void b() {
            this.f35692a = 0;
        }

        public boolean c(short s10) {
            for (int i10 = 0; i10 < this.f35692a; i10++) {
                if (this.f35693b[i10] == s10) {
                    return true;
                }
            }
            return false;
        }

        public short e(int i10) {
            return this.f35693b[i10];
        }
    }

    protected class e extends f {
        public e(xb.f fVar) {
            super(fVar);
        }

        @Override // wb.k.f
        protected void f() {
            if (i()) {
                k.this.j0("DuplicateUnique", new Object[]{r(this.f35698d), this.f35695a.m(), this.f35695a.p()});
            }
        }
    }

    protected abstract class f implements xb.g {

        /* renamed from: a, reason: collision with root package name */
        protected xb.c f35695a;

        /* renamed from: b, reason: collision with root package name */
        protected int f35696b;

        /* renamed from: c, reason: collision with root package name */
        protected xb.a[] f35697c;

        /* renamed from: d, reason: collision with root package name */
        protected Object[] f35698d;

        /* renamed from: e, reason: collision with root package name */
        protected short[] f35699e;

        /* renamed from: f, reason: collision with root package name */
        protected lc.d[] f35700f;

        /* renamed from: g, reason: collision with root package name */
        protected int f35701g;

        /* renamed from: h, reason: collision with root package name */
        protected boolean f35702h = false;

        /* renamed from: i, reason: collision with root package name */
        public final Vector f35703i = new Vector();

        /* renamed from: j, reason: collision with root package name */
        public d f35704j = null;

        /* renamed from: k, reason: collision with root package name */
        public Vector f35705k = null;

        /* renamed from: l, reason: collision with root package name */
        private boolean f35706l = false;

        /* renamed from: m, reason: collision with root package name */
        private int f35707m = 0;

        /* renamed from: n, reason: collision with root package name */
        private short f35708n = 0;

        /* renamed from: o, reason: collision with root package name */
        private boolean f35709o = false;

        /* renamed from: p, reason: collision with root package name */
        private int f35710p = 0;

        /* renamed from: q, reason: collision with root package name */
        private lc.d f35711q = null;

        /* renamed from: r, reason: collision with root package name */
        final StringBuffer f35712r = new StringBuffer();

        protected f(xb.c cVar) {
            this.f35696b = 0;
            this.f35697c = null;
            this.f35698d = null;
            this.f35699e = null;
            this.f35700f = null;
            this.f35695a = cVar;
            int o10 = cVar.o();
            this.f35696b = o10;
            this.f35697c = new xb.a[o10];
            this.f35698d = new Object[o10];
            this.f35699e = new short[o10];
            this.f35700f = new lc.d[o10];
            for (int i10 = 0; i10 < this.f35696b; i10++) {
                this.f35697c[i10] = this.f35695a.n(i10);
            }
        }

        private void c(lc.d dVar) {
            if (!this.f35709o) {
                int i10 = this.f35710p;
                this.f35710p = i10 + 1;
                if (i10 == 0) {
                    this.f35711q = dVar;
                    return;
                }
                lc.d dVar2 = this.f35711q;
                if (dVar2 == dVar) {
                    return;
                }
                if (dVar2 != null && dVar2.equals(dVar)) {
                    return;
                }
                this.f35709o = true;
                if (this.f35705k == null) {
                    this.f35705k = new Vector(this.f35710p * 2);
                }
                for (int i11 = 1; i11 < this.f35710p; i11++) {
                    this.f35705k.add(this.f35711q);
                }
            }
            this.f35705k.add(dVar);
        }

        private void d(short s10) {
            if (!this.f35706l) {
                int i10 = this.f35707m;
                int i11 = i10 + 1;
                this.f35707m = i11;
                if (i10 == 0) {
                    this.f35708n = s10;
                    return;
                }
                if (this.f35708n == s10) {
                    return;
                }
                this.f35706l = true;
                if (this.f35704j == null) {
                    this.f35704j = new d(i11 * 2);
                }
                for (int i12 = 1; i12 < this.f35707m; i12++) {
                    this.f35704j.a(this.f35708n);
                }
            }
            this.f35704j.a(s10);
        }

        private lc.d m(int i10) {
            return this.f35709o ? (lc.d) this.f35705k.elementAt(i10) : this.f35711q;
        }

        private short n(int i10) {
            return this.f35706l ? this.f35704j.e(i10) : this.f35708n;
        }

        private boolean o(lc.d dVar) {
            if (this.f35709o) {
                return this.f35705k.contains(dVar);
            }
            lc.d dVar2 = this.f35711q;
            return dVar2 == dVar || (dVar2 != null && dVar2.equals(dVar));
        }

        private boolean s(short s10) {
            return this.f35706l ? this.f35704j.c(s10) : this.f35708n == s10;
        }

        @Override // xb.g
        public void a(String str, Object[] objArr) {
            k.this.j0(str, objArr);
        }

        @Override // xb.g
        public void b(xb.a aVar, boolean z10, Object obj, short s10, lc.d dVar) {
            int i10 = this.f35696b - 1;
            while (i10 > -1 && this.f35697c[i10] != aVar) {
                i10--;
            }
            if (i10 == -1) {
                k.this.j0("UnknownField", new Object[]{aVar.toString(), this.f35695a.m(), this.f35695a.p()});
                return;
            }
            if (z10) {
                this.f35701g++;
                this.f35702h = true;
            } else {
                k.this.j0("FieldMultipleMatch", new Object[]{aVar.toString(), this.f35695a.p()});
            }
            this.f35698d[i10] = obj;
            this.f35699e[i10] = s10;
            this.f35700f[i10] = dVar;
            if (this.f35701g == this.f35696b) {
                f();
                for (int i11 = 0; i11 < this.f35696b; i11++) {
                    this.f35703i.addElement(this.f35698d[i11]);
                    d(this.f35699e[i11]);
                    c(this.f35700f[i11]);
                }
            }
        }

        public void e(f fVar) {
            for (int i10 = 0; i10 < fVar.f35703i.size(); i10++) {
                this.f35703i.addElement(fVar.f35703i.elementAt(i10));
            }
        }

        protected void f() {
        }

        public void g() {
            this.f35701g = 0;
            this.f35706l = false;
            this.f35707m = 0;
            this.f35708n = (short) 0;
            this.f35709o = false;
            this.f35710p = 0;
            this.f35711q = null;
            this.f35703i.setSize(0);
            d dVar = this.f35704j;
            if (dVar != null) {
                dVar.b();
            }
            Vector vector = this.f35705k;
            if (vector != null) {
                vector.setSize(0);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x0092, code lost:
        
            r5 = r5 + r11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int h(f fVar) {
            Vector vector = fVar.f35703i;
            int size = vector.size();
            if (this.f35696b <= 1) {
                for (int i10 = 0; i10 < size; i10++) {
                    short n10 = fVar.n(i10);
                    if (!s(n10) || !this.f35703i.contains(vector.elementAt(i10))) {
                        return i10;
                    }
                    if ((n10 == 44 || n10 == 43) && !o(fVar.m(i10))) {
                        return i10;
                    }
                }
                return -1;
            }
            int size2 = this.f35703i.size();
            int i11 = 0;
            while (i11 < size) {
                int i12 = 0;
                while (i12 < size2) {
                    int i13 = 0;
                    while (true) {
                        int i14 = this.f35696b;
                        if (i13 < i14) {
                            int i15 = i11 + i13;
                            Object elementAt = vector.elementAt(i15);
                            int i16 = i12 + i13;
                            Object elementAt2 = this.f35703i.elementAt(i16);
                            short n11 = fVar.n(i15);
                            short n12 = n(i16);
                            if (elementAt == elementAt2 || (n11 == n12 && elementAt != null && elementAt.equals(elementAt2))) {
                                if (n11 == 44 || n11 == 43) {
                                    lc.d m10 = fVar.m(i15);
                                    lc.d m11 = m(i16);
                                    if (m10 != null && m11 != null && m10.equals(m11)) {
                                    }
                                }
                                i13++;
                            }
                        }
                    }
                    i12 += this.f35696b;
                }
                return i11;
            }
            return -1;
        }

        public boolean i() {
            int size = this.f35703i.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = this.f35696b + i10;
                for (int i12 = 0; i12 < this.f35696b; i12++) {
                    Object obj = this.f35698d[i12];
                    Object elementAt = this.f35703i.elementAt(i10);
                    short s10 = this.f35699e[i12];
                    short n10 = n(i10);
                    if (obj != null && elementAt != null && s10 == n10 && obj.equals(elementAt)) {
                        if (s10 == 44 || s10 == 43) {
                            lc.d dVar = this.f35700f[i12];
                            lc.d m10 = m(i10);
                            if (dVar != null && m10 != null && dVar.equals(m10)) {
                            }
                        }
                        i10++;
                    }
                    i10 = i11;
                }
                return true;
            }
            return false;
        }

        public void j() {
        }

        public void k() {
        }

        public void l() {
            int i10 = this.f35701g;
            if (i10 == 0) {
                if (this.f35695a.l() == 1) {
                    k.this.j0("AbsentKeyValue", new Object[]{this.f35695a.m(), this.f35695a.p()});
                    return;
                }
                return;
            }
            if (i10 == this.f35696b || this.f35695a.l() != 1) {
                return;
            }
            xb.c cVar = this.f35695a;
            xb.f fVar = (xb.f) cVar;
            k.this.j0("KeyNotEnoughValues", new Object[]{cVar.m(), fVar.p()});
        }

        public void p() {
            this.f35701g = 0;
            for (int i10 = 0; i10 < this.f35696b; i10++) {
                this.f35698d[i10] = null;
                this.f35699e[i10] = 0;
                this.f35700f[i10] = null;
            }
        }

        protected String q(Vector vector, int i10, int i11) {
            if (i11 == 0) {
                return "";
            }
            if (i11 == 1) {
                return String.valueOf(vector.elementAt(i10));
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 > 0) {
                    stringBuffer.append(',');
                }
                stringBuffer.append(vector.elementAt(i10 + i12));
            }
            return stringBuffer.toString();
        }

        protected String r(Object[] objArr) {
            int length = objArr.length;
            if (length == 0) {
                return "";
            }
            this.f35712r.setLength(0);
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 > 0) {
                    this.f35712r.append(',');
                }
                this.f35712r.append(objArr[i10]);
            }
            return this.f35712r.toString();
        }

        public String toString() {
            String obj = super.toString();
            int lastIndexOf = obj.lastIndexOf(36);
            if (lastIndexOf != -1) {
                obj = obj.substring(lastIndexOf + 1);
            }
            int lastIndexOf2 = obj.lastIndexOf(46);
            if (lastIndexOf2 != -1) {
                obj = obj.substring(lastIndexOf2 + 1);
            }
            return obj + '[' + this.f35695a + ']';
        }
    }

    protected class g {

        /* renamed from: a, reason: collision with root package name */
        final c f35714a = new c();

        /* renamed from: b, reason: collision with root package name */
        protected final ArrayList f35715b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        protected final HashMap f35716c = new HashMap();

        /* renamed from: d, reason: collision with root package name */
        protected final Stack f35717d = new Stack();

        /* renamed from: e, reason: collision with root package name */
        protected final HashMap f35718e = new HashMap();

        public g() {
        }

        public void a() {
            int size = this.f35715b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((f) this.f35715b.get(i10)).j();
            }
        }

        public void b() {
            HashMap hashMap;
            if (this.f35717d.isEmpty() || (hashMap = (HashMap) this.f35717d.pop()) == null) {
                return;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                xb.c cVar = (xb.c) entry.getKey();
                f fVar = (f) entry.getValue();
                if (fVar != null) {
                    f fVar2 = (f) this.f35718e.get(cVar);
                    if (fVar2 == null) {
                        this.f35718e.put(cVar, fVar);
                    } else if (fVar2 != fVar) {
                        fVar2.e(fVar);
                    }
                }
            }
        }

        public f c(xb.c cVar, int i10) {
            c cVar2 = this.f35714a;
            cVar2.f35691b = i10;
            cVar2.f35690a = cVar;
            return (f) this.f35716c.get(cVar2);
        }

        public void d(t tVar, xb.b bVar) {
            k kVar;
            xb.c cVar;
            xb.c[] cVarArr = tVar.f35787n;
            int i10 = tVar.f35786m;
            for (int i11 = 0; i11 < i10; i11++) {
                short l10 = cVarArr[i11].l();
                if (l10 == 1) {
                    xb.f fVar = (xb.f) cVarArr[i11];
                    c cVar2 = new c(fVar, k.this.V);
                    b bVar2 = (b) this.f35716c.get(cVar2);
                    if (bVar2 == null) {
                        bVar2 = k.this.new b(fVar);
                        this.f35716c.put(cVar2, bVar2);
                    } else {
                        bVar2.g();
                    }
                    this.f35715b.add(bVar2);
                    kVar = k.this;
                    cVar = cVarArr[i11];
                } else if (l10 == 2) {
                    xb.d dVar = (xb.d) cVarArr[i11];
                    c cVar3 = new c(dVar, k.this.V);
                    a aVar = (a) this.f35716c.get(cVar3);
                    if (aVar == null) {
                        aVar = k.this.new a(dVar, null);
                        this.f35716c.put(cVar3, aVar);
                    } else {
                        aVar.g();
                    }
                    this.f35715b.add(aVar);
                    kVar = k.this;
                    cVar = cVarArr[i11];
                } else if (l10 == 3) {
                    xb.f fVar2 = (xb.f) cVarArr[i11];
                    c cVar4 = new c(fVar2, k.this.V);
                    e eVar = (e) this.f35716c.get(cVar4);
                    if (eVar == null) {
                        eVar = k.this.new e(fVar2);
                        this.f35716c.put(cVar4, eVar);
                    } else {
                        eVar.g();
                    }
                    this.f35715b.add(eVar);
                    kVar = k.this;
                    cVar = cVarArr[i11];
                }
                kVar.w(cVar);
            }
        }

        public void e() {
            this.f35715b.clear();
            this.f35716c.clear();
            this.f35718e.clear();
            this.f35717d.removeAllElements();
        }

        public void f() {
            Stack stack;
            Object obj;
            if (this.f35718e.size() > 0) {
                stack = this.f35717d;
                obj = this.f35718e.clone();
            } else {
                stack = this.f35717d;
                obj = null;
            }
            stack.push(obj);
            this.f35718e.clear();
        }

        public void g(xb.c cVar, int i10) {
            c cVar2 = this.f35714a;
            cVar2.f35691b = i10;
            cVar2.f35690a = cVar;
            f fVar = (f) this.f35716c.get(cVar2);
            if (cVar.l() == 2) {
                return;
            }
            f fVar2 = (f) this.f35718e.get(cVar);
            if (fVar2 == null) {
                this.f35718e.put(cVar, fVar);
            } else {
                fVar2.e(fVar);
                this.f35718e.put(cVar, fVar2);
            }
        }

        public String toString() {
            String obj = super.toString();
            int lastIndexOf = obj.lastIndexOf(36);
            return (lastIndexOf == -1 && (lastIndexOf = obj.lastIndexOf(46)) == -1) ? obj : obj.substring(lastIndexOf + 1);
        }
    }

    protected static class h {

        /* renamed from: b, reason: collision with root package name */
        protected int f35721b;

        /* renamed from: a, reason: collision with root package name */
        protected xb.h[] f35720a = new xb.h[4];

        /* renamed from: c, reason: collision with root package name */
        protected hc.i f35722c = new hc.i();

        private void c() {
            int i10 = this.f35721b;
            xb.h[] hVarArr = this.f35720a;
            if (i10 == hVarArr.length) {
                xb.h[] hVarArr2 = new xb.h[hVarArr.length * 2];
                System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
                this.f35720a = hVarArr2;
            }
        }

        public void a(xb.h hVar) {
            c();
            xb.h[] hVarArr = this.f35720a;
            int i10 = this.f35721b;
            this.f35721b = i10 + 1;
            hVarArr[i10] = hVar;
        }

        public void b() {
            for (int i10 = 0; i10 < this.f35721b; i10++) {
                this.f35720a[i10] = null;
            }
            this.f35721b = 0;
            this.f35722c.a();
        }

        public xb.h d(int i10) {
            return this.f35720a[i10];
        }

        public int e() {
            return this.f35721b;
        }

        public void f() {
            this.f35721b = this.f35722c.c();
        }

        public void g() {
            this.f35722c.d(this.f35721b);
        }

        public int h() {
            return this.f35722c.e();
        }
    }

    protected final class i {

        /* renamed from: a, reason: collision with root package name */
        ob.n f35723a;

        /* renamed from: b, reason: collision with root package name */
        Vector f35724b = new Vector();

        /* renamed from: c, reason: collision with root package name */
        int[] f35725c = new int[8];

        /* renamed from: d, reason: collision with root package name */
        int f35726d;

        protected i() {
        }

        public String[] a() {
            if (!k.this.f35653j) {
                return null;
            }
            int[] iArr = this.f35725c;
            int i10 = this.f35726d - 1;
            this.f35726d = i10;
            int i11 = iArr[i10];
            int size = this.f35724b.size() - i11;
            if (size == 0) {
                return null;
            }
            String[] strArr = new String[size];
            for (int i12 = 0; i12 < size; i12++) {
                strArr[i12] = (String) this.f35724b.elementAt(i11 + i12);
            }
            return strArr;
        }

        public String[] b() {
            if (!k.this.f35653j) {
                return null;
            }
            int[] iArr = this.f35725c;
            int i10 = this.f35726d - 1;
            this.f35726d = i10;
            int i11 = iArr[i10];
            int size = this.f35724b.size() - i11;
            if (size == 0) {
                return null;
            }
            String[] strArr = new String[size];
            for (int i12 = 0; i12 < size; i12++) {
                strArr[i12] = (String) this.f35724b.elementAt(i11 + i12);
            }
            this.f35724b.setSize(i11);
            return strArr;
        }

        public void c() {
            if (k.this.f35653j) {
                int i10 = this.f35726d;
                int[] iArr = this.f35725c;
                if (i10 == iArr.length) {
                    int[] iArr2 = new int[i10 + 8];
                    System.arraycopy(iArr, 0, iArr2, 0, i10);
                    this.f35725c = iArr2;
                }
                int[] iArr3 = this.f35725c;
                int i11 = this.f35726d;
                this.f35726d = i11 + 1;
                iArr3[i11] = this.f35724b.size();
            }
        }

        public void d(String str, String str2, Object[] objArr, short s10) {
            String j10 = this.f35723a.j(str, str2, objArr, s10);
            if (k.this.f35653j) {
                this.f35724b.addElement(str2);
                this.f35724b.addElement(j10);
            }
        }

        public void e(ob.n nVar) {
            this.f35723a = nVar;
            this.f35724b.removeAllElements();
            this.f35726d = 0;
        }
    }

    static {
        e.a aVar = wb.e.O;
        I0 = aVar.w(wb.g.f35556d);
        J0 = aVar.w(wb.g.f35558e);
        K0 = aVar.w(wb.g.f35552b);
        L0 = aVar.w(wb.g.f35554c);
        M0 = new Hashtable();
    }

    public k() {
        i iVar = new i();
        this.f35671s = iVar;
        this.f35675u = null;
        this.f35677v = new ub.a();
        this.f35681x = null;
        this.f35683y = null;
        this.f35685z = null;
        this.A = new r();
        this.B = new Hashtable();
        this.C = new Hashtable();
        this.D = new ArrayList();
        this.G = new ic.j(null, 0, -1);
        this.H = new ic.j();
        this.I = true;
        this.J = false;
        this.K = (short) -1;
        this.L = false;
        v vVar = new v();
        this.M = vVar;
        wb.h hVar = new wb.h(this);
        this.N = hVar;
        android.support.v4.media.session.b.a(wb.e.M.G("QName"));
        yb.b bVar = new yb.b();
        this.O = bVar;
        yb.a aVar = new yb.a(bVar);
        this.P = aVar;
        this.Q = new j(iVar.f35723a, vVar, hVar, aVar);
        this.X = new boolean[8];
        this.Z = new t[8];
        this.f35638b0 = new boolean[8];
        this.f35642d0 = new a0[8];
        this.f35646f0 = new lc.u[8];
        this.f35650h0 = new yb.h[8];
        this.f35654j0 = new int[8][];
        this.f35656k0 = true;
        this.f35658l0 = new boolean[8];
        this.f35660m0 = new StringBuffer();
        this.f35662n0 = true;
        this.f35664o0 = false;
        this.f35666p0 = new boolean[8];
        this.f35668q0 = false;
        this.f35670r0 = new boolean[8];
        this.f35672s0 = new ic.c();
        this.f35676u0 = null;
        this.f35680w0 = null;
        this.f35686z0 = new org.apache.xerces.impl.dv.h();
        this.A0 = new ub.d();
        this.B0 = new ub.d();
        this.C0 = new h();
        this.D0 = new g();
        this.A0.j(false);
        this.B0.k(false);
    }

    private String J(Vector vector) {
        StringBuffer stringBuffer = new StringBuffer("{");
        int size = vector.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(vector.elementAt(i10).toString());
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    private boolean c0(wb.e eVar, short s10, ic.c cVar) {
        String str;
        if (eVar == null || cVar == null || (str = cVar.f29469b) == null || str.length() <= 0) {
            return false;
        }
        return s10 != 5 ? s10 != 6 ? s10 == 7 && eVar.Q(str) != null : eVar.t(str) != null : eVar.v(str) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0063, code lost:
    
        if (r11.I == false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d0(ic.j jVar, boolean z10) {
        boolean z11;
        int i10;
        int i11 = jVar.f29473b;
        int i12 = jVar.f29474c;
        int i13 = i11 + i12;
        ic.j jVar2 = this.H;
        char[] cArr = jVar2.f29472a;
        if (cArr == null || cArr.length < i12 + 1) {
            jVar2.f29472a = new char[i12 + 1];
        }
        jVar2.f29473b = 1;
        jVar2.f29474c = 1;
        boolean z12 = z10;
        boolean z13 = false;
        boolean z14 = false;
        for (int i14 = jVar.f29473b; i14 < i13; i14++) {
            char c10 = jVar.f29472a[i14];
            if (hc.u.l(c10)) {
                if (!z12) {
                    ic.j jVar3 = this.H;
                    char[] cArr2 = jVar3.f29472a;
                    int i15 = jVar3.f29474c;
                    jVar3.f29474c = i15 + 1;
                    cArr2[i15] = PolyshapeWriter.KEY_SEPERATOR;
                    z12 = z10;
                }
                if (!z14) {
                    z13 = true;
                }
            } else {
                ic.j jVar4 = this.H;
                char[] cArr3 = jVar4.f29472a;
                int i16 = jVar4.f29474c;
                jVar4.f29474c = i16 + 1;
                cArr3[i16] = c10;
                z12 = false;
                z14 = true;
            }
        }
        if (z12) {
            ic.j jVar5 = this.H;
            int i17 = jVar5.f29474c;
            if (i17 > 1) {
                jVar5.f29474c = i17 - 1;
            } else if (z13) {
            }
            z11 = true;
            ic.j jVar6 = this.H;
            i10 = jVar6.f29474c;
            if (i10 > 1 && !this.I && this.K == 2) {
                if (!this.J) {
                    jVar6.f29473b = 0;
                    jVar6.f29472a[0] = PolyshapeWriter.KEY_SEPERATOR;
                } else if (z13) {
                    jVar6.f29473b = 0;
                    jVar6.f29472a[0] = PolyshapeWriter.KEY_SEPERATOR;
                }
            }
            jVar6.f29474c = i10 - jVar6.f29473b;
            this.J = z11;
            if (!z11 || z14) {
                this.I = false;
            }
            return;
        }
        z11 = false;
        ic.j jVar62 = this.H;
        i10 = jVar62.f29474c;
        if (i10 > 1) {
            if (!this.J) {
            }
        }
        jVar62.f29474c = i10 - jVar62.f29473b;
        this.J = z11;
        if (z11) {
        }
        this.I = false;
    }

    private void k0(r rVar, String[] strArr, lc.e eVar) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (!eVar.Y(strArr[i11])) {
                strArr2[i10] = strArr[i11];
                i10++;
            }
        }
        if (i10 > 0) {
            if (i10 == length) {
                this.A.f35770g = strArr2;
                return;
            }
            String[] strArr3 = new String[i10];
            this.A.f35770g = strArr3;
            System.arraycopy(strArr2, 0, strArr3, 0, i10);
        }
    }

    private void l0(r rVar, String[] strArr, wb.e eVar) {
        int length = strArr.length;
        if (eVar != null) {
            k0(rVar, strArr, eVar.u());
            return;
        }
        String[] strArr2 = new String[length];
        this.A.f35770g = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(xb.c cVar) {
        xb.e q10 = cVar.q();
        if (q10 == null) {
            return;
        }
        xb.h a10 = q10.a(this, this.V);
        this.C0.a(a10);
        a10.f();
    }

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
        this.f35663o = true;
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.A(str, iVar, str2, aVar);
        }
    }

    @Override // ic.g
    public void B(kc.h hVar) {
        this.F = hVar;
    }

    Object C(ic.c cVar, Object obj) {
        p pVar = (p) this.f35644e0;
        if (!this.f35636a0) {
            short s10 = pVar.f35761i;
            if (s10 == 0 && (this.W || this.f35664o0)) {
                j0("cvc-complex-type.2.1", new Object[]{cVar.f29470c});
            } else if (s10 == 1) {
                if (this.W) {
                    j0("cvc-complex-type.2.2", new Object[]{cVar.f29470c});
                }
                try {
                    if (this.f35649h && !this.L) {
                        throw null;
                    }
                    this.f35677v.n(true);
                    throw null;
                } catch (org.apache.xerces.impl.dv.e e10) {
                    j0(e10.b(), e10.a());
                    j0("cvc-complex-type.2.2", new Object[]{cVar.f29470c});
                }
            } else if (s10 == 2 && this.f35668q0) {
                j0("cvc-complex-type.2.3", new Object[]{cVar.f29470c});
            }
            short s11 = pVar.f35761i;
            if (s11 == 2 || s11 == 3) {
                int[] iArr = this.f35652i0;
                if (iArr[0] >= 0 && !this.f35648g0.c(iArr)) {
                    String J = J(this.f35648g0.b(this.f35652i0));
                    int[] a10 = this.f35648g0.a(this.f35652i0);
                    if (a10 != null) {
                        int i10 = a10[0];
                        int i11 = a10[2];
                        if (i11 < i10) {
                            int i12 = i10 - i11;
                            if (i12 > 1) {
                                j0("cvc-complex-type.2.4.j", new Object[]{cVar.f29470c, this.f35648g0.g(a10[3]), Integer.toString(i10), Integer.toString(i12)});
                            } else {
                                j0("cvc-complex-type.2.4.i", new Object[]{cVar.f29470c, this.f35648g0.g(a10[3]), Integer.toString(i10)});
                            }
                        } else {
                            j0("cvc-complex-type.2.4.b", new Object[]{cVar.f29470c, J});
                        }
                    } else {
                        j0("cvc-complex-type.2.4.b", new Object[]{cVar.f29470c, J});
                    }
                }
            }
        }
        return null;
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.D(str, str2, str3, aVar);
        }
    }

    Object E(ic.c cVar, Object obj) {
        lc.u uVar = this.f35644e0;
        if (uVar == null) {
            return null;
        }
        if (uVar.g() != 16) {
            return C(cVar, obj);
        }
        if (this.W) {
            j0("cvc-type.3.1.2", new Object[]{cVar.f29470c});
        }
        if (this.f35636a0) {
            return null;
        }
        android.support.v4.media.session.b.a(this.f35644e0);
        try {
            if (this.f35649h && !this.L) {
                throw null;
            }
            this.f35677v.n(true);
            throw null;
        } catch (org.apache.xerces.impl.dv.e e10) {
            j0(e10.b(), e10.a());
            j0("cvc-type.3.1.3", new Object[]{cVar.f29470c, obj});
            return null;
        }
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = G0;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return H0[i10];
            }
            i10++;
        }
    }

    final ic.a G(boolean z10, wb.e[] eVarArr, ic.a aVar) {
        if (this.f35653j) {
            aVar = R(aVar);
            wb.b bVar = this.f35635a;
            bVar.f35486a = this.Y;
            bVar.f35487b = this.f35644e0;
            bVar.f35491f = this.f35640c0;
            bVar.f35495j = this.R;
            bVar.f35488c = this.f35636a0;
            int i10 = this.V;
            int i11 = this.T;
            if (i10 > i11) {
                bVar.f35492g = (short) 2;
            } else if (i10 > this.U) {
                bVar.f35492g = (short) 0;
            } else {
                bVar.f35492g = (short) 1;
            }
            if (i11 == i10) {
                this.T = i10 - 1;
            }
            if (this.U == i10) {
                this.U = i10 - 1;
            }
            if (this.f35639c != null) {
                bVar.f35489d = true;
            }
            bVar.f35490e.g(this.f35686z0);
            if (this.f35656k0) {
                String[] a10 = this.f35671s.a();
                wb.b bVar2 = this.f35635a;
                bVar2.f35494i = a10;
                bVar2.f35493h = a10 != null ? (short) 1 : (short) 2;
            } else {
                this.f35635a.f35493h = (short) 0;
                this.f35671s.b();
            }
            if (z10) {
                wb.b bVar3 = this.f35635a;
                bVar3.f35496k = eVarArr;
                bVar3.f35497l = null;
            }
        }
        return aVar;
    }

    void H() {
        int i10 = this.V;
        if (i10 == this.Z.length) {
            int i11 = i10 + 8;
            boolean[] zArr = new boolean[i11];
            System.arraycopy(this.X, 0, zArr, 0, i10);
            this.X = zArr;
            t[] tVarArr = new t[i11];
            System.arraycopy(this.Z, 0, tVarArr, 0, this.V);
            this.Z = tVarArr;
            boolean[] zArr2 = new boolean[i11];
            System.arraycopy(this.f35638b0, 0, zArr2, 0, this.V);
            this.f35638b0 = zArr2;
            a0[] a0VarArr = new a0[i11];
            System.arraycopy(this.f35642d0, 0, a0VarArr, 0, this.V);
            this.f35642d0 = a0VarArr;
            lc.u[] uVarArr = new lc.u[i11];
            System.arraycopy(this.f35646f0, 0, uVarArr, 0, this.V);
            this.f35646f0 = uVarArr;
            yb.h[] hVarArr = new yb.h[i11];
            System.arraycopy(this.f35650h0, 0, hVarArr, 0, this.V);
            this.f35650h0 = hVarArr;
            boolean[] zArr3 = new boolean[i11];
            System.arraycopy(this.f35666p0, 0, zArr3, 0, this.V);
            this.f35666p0 = zArr3;
            boolean[] zArr4 = new boolean[i11];
            System.arraycopy(this.f35670r0, 0, zArr4, 0, this.V);
            this.f35670r0 = zArr4;
            boolean[] zArr5 = new boolean[i11];
            System.arraycopy(this.f35658l0, 0, zArr5, 0, this.V);
            this.f35658l0 = zArr5;
            int[][] iArr = new int[i11][];
            System.arraycopy(this.f35654j0, 0, iArr, 0, this.V);
            this.f35654j0 = iArr;
        }
    }

    @Override // ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        ic.a b02 = b0(cVar, dVar, aVar);
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.I(cVar, dVar, b02);
        }
    }

    wb.e K(short s10, String str, ic.c cVar, ic.c cVar2, ic.d dVar) {
        wb.e a10 = this.M.a(str);
        if (a10 == null) {
            this.A.l(str);
            jc.d dVar2 = this.f35679w;
            if (dVar2 != null && (a10 = (wb.e) dVar2.a(this.A)) != null && !this.M.e(a10, true, this.f35659m)) {
                this.f35671s.f35723a.j("http://www.w3.org/TR/xml-schema-1", "GrammarConflict", null, (short) 0);
                a10 = null;
            }
        }
        if (this.f35657l) {
            return a10;
        }
        if (a10 != null && (!this.f35659m || c0(a10, s10, cVar2))) {
            return a10;
        }
        this.A.s();
        r rVar = this.A;
        rVar.f35769f = s10;
        rVar.l(str);
        r rVar2 = this.A;
        rVar2.f35772i = cVar;
        rVar2.f35771h = cVar2;
        rVar2.f35773j = dVar;
        ic.h hVar = this.f35669r;
        if (hVar != null) {
            rVar2.g(hVar.e());
        }
        Hashtable hashtable = this.B;
        if (str == null) {
            str = hc.y.f28836a;
        }
        Object obj = hashtable.get(str);
        if (obj != null) {
            String[] c10 = ((j.a) obj).c();
            if (c10.length != 0) {
                l0(this.A, c10, a10);
            }
        }
        if (a10 != null && this.A.f35770g == null) {
            return a10;
        }
        if (a10 != null) {
            hashtable = M0;
        }
        try {
            kc.k h10 = j.h(this.A, hashtable, this.f35673t);
            if (a10 != null && this.f35659m) {
                try {
                    if (!(!a10.u().Y(ob.l.u(h10.f(), h10.a(), false)))) {
                        return a10;
                    }
                } catch (r.a unused) {
                }
            }
            return this.Q.c(this.A, h10, this.B);
        } catch (IOException e10) {
            String[] q10 = this.A.q();
            ob.n nVar = this.f35671s.f35723a;
            Object[] objArr = new Object[1];
            objArr[0] = q10 != null ? q10[0] : hc.y.f28836a;
            nVar.k("http://www.w3.org/TR/xml-schema-1", "schema_reference.4", objArr, (short) 0, e10);
            return a10;
        }
    }

    lc.u L(ic.c cVar, String str, ic.d dVar) {
        throw null;
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) G0.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) E0.clone();
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.O(str, str2, str3, aVar);
        }
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        ic.j T = T(jVar);
        ic.g gVar = this.E;
        if (gVar != null) {
            if (this.f35649h && this.L) {
                if (aVar == null) {
                    return;
                } else {
                    T = this.G;
                }
            }
            gVar.Q(T, aVar);
        }
    }

    ic.a R(ic.a aVar) {
        if (aVar == null) {
            aVar = this.f35637b;
            aVar.i();
        }
        aVar.j("ELEMENT_PSVI", this.f35635a);
        this.f35635a.a();
        return aVar;
    }

    boolean S(ic.c cVar, String str) {
        t tVar = this.Y;
        if (tVar == null || tVar.n()) {
            String v10 = hc.u.v(str);
            if (v10.equals("true") || v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                t tVar2 = this.Y;
                if (tVar2 != null && tVar2.l() == 2) {
                    j0("cvc-elt.3.2.2", new Object[]{cVar.f29470c, wb.g.f35550a + "," + wb.g.f35558e});
                }
                return true;
            }
        } else {
            j0("cvc-elt.3.1", new Object[]{cVar.f29470c, wb.g.f35550a + "," + wb.g.f35558e});
        }
        return false;
    }

    ic.j T(ic.j jVar) {
        short s10;
        if (this.S >= 0) {
            return jVar;
        }
        this.f35664o0 = this.f35664o0 || jVar.f29474c > 0;
        if (this.f35649h && (s10 = this.K) != -1 && s10 != 0) {
            d0(jVar, s10 == 2);
            jVar = this.H;
        }
        if (this.f35662n0) {
            this.f35660m0.append(jVar.f29472a, jVar.f29473b, jVar.f29474c);
        }
        lc.u uVar = this.f35644e0;
        if (uVar != null && uVar.g() == 15 && ((p) this.f35644e0).f35761i == 2) {
            int i10 = jVar.f29473b;
            while (true) {
                if (i10 >= jVar.f29473b + jVar.f29474c) {
                    break;
                }
                if (!hc.u.l(jVar.f29472a[i10])) {
                    this.f35668q0 = true;
                    break;
                }
                i10++;
            }
        }
        return jVar;
    }

    void U() {
        if (this.f35684y0) {
            this.D0.a();
        }
    }

    ic.a V(ic.c cVar, ic.a aVar) {
        e.a aVar2;
        xb.c h10;
        f c10;
        e.a aVar3;
        xb.c h11;
        boolean n10;
        Object obj;
        short s10;
        lc.d dVar;
        int i10 = this.S;
        if (i10 >= 0) {
            int i11 = this.V;
            if (i10 != i11 || i10 <= 0) {
                this.V = i11 - 1;
            } else {
                this.T = i10 - 1;
                this.S = -1;
                int i12 = i11 - 1;
                this.V = i12;
                this.W = this.X[i12];
                this.Y = this.Z[i12];
                this.f35636a0 = this.f35638b0[i12];
                this.f35640c0 = this.f35642d0[i12];
                this.f35644e0 = this.f35646f0[i12];
                this.f35648g0 = this.f35650h0[i12];
                this.f35656k0 = this.f35658l0[i12];
                this.f35652i0 = this.f35654j0[i12];
                this.f35664o0 = this.f35666p0[i12];
                this.f35668q0 = this.f35670r0[i12];
            }
            if (this.V == -1 && this.f35647g && !this.f35657l) {
                q.r(this.M, this.N, this.P, this.f35671s.f35723a);
            }
            return this.f35653j ? R(aVar) : aVar;
        }
        f0(cVar);
        if (this.f35684y0) {
            int e10 = this.C0.e() - 1;
            for (int i13 = e10; i13 >= 0; i13--) {
                xb.h d10 = this.C0.d(i13);
                t tVar = this.Y;
                lc.u uVar = this.f35644e0;
                if (tVar == null) {
                    n10 = false;
                    org.apache.xerces.impl.dv.h hVar = this.f35686z0;
                    obj = hVar.f32452b;
                    s10 = hVar.f32453c;
                    dVar = hVar.f32455e;
                } else {
                    n10 = tVar.n();
                    ic.j jVar = this.f35639c;
                    obj = (jVar == null ? this.f35686z0 : this.Y.f35784k).f32452b;
                    s10 = (jVar == null ? this.f35686z0 : this.Y.f35784k).f32453c;
                    dVar = (jVar == null ? this.f35686z0 : this.Y.f35784k).f32455e;
                }
                d10.a(cVar, uVar, n10, obj, s10, dVar);
            }
            if (this.C0.h() > 0) {
                this.C0.f();
            }
            int e11 = this.C0.e();
            for (int i14 = e10; i14 >= e11; i14--) {
                xb.h d11 = this.C0.d(i14);
                if ((d11 instanceof e.a) && (h11 = (aVar3 = (e.a) d11).h()) != null && h11.l() != 2) {
                    this.D0.g(h11, aVar3.i());
                }
            }
            while (e10 >= e11) {
                xb.h d12 = this.C0.d(e10);
                if ((d12 instanceof e.a) && (h10 = (aVar2 = (e.a) d12).h()) != null && h10.l() == 2 && (c10 = this.D0.c(h10, aVar2.i())) != null && c10.f35702h) {
                    c10.k();
                }
                e10--;
            }
            this.D0.b();
        }
        int i15 = this.V;
        int i16 = this.f35682x0;
        if (i15 < i16) {
            this.f35682x0 = i16 - 1;
        }
        if (i15 == 0) {
            Iterator a10 = this.f35677v.a();
            this.f35677v.h();
            if (a10 != null) {
                while (a10.hasNext()) {
                    j0("cvc-id.1", new Object[]{a10.next()});
                }
            }
            if (this.f35647g && !this.f35657l) {
                q.r(this.M, this.N, this.P, this.f35671s.f35723a);
            }
            wb.e[] b10 = this.M.b();
            if (this.f35679w != null) {
                for (wb.e eVar : b10) {
                    eVar.Z(true);
                }
                this.f35679w.c("http://www.w3.org/2001/XMLSchema", b10);
            }
            return G(true, b10, aVar);
        }
        ic.a G = G(false, null, aVar);
        int i17 = this.V - 1;
        this.V = i17;
        this.W = this.X[i17];
        this.Y = this.Z[i17];
        this.f35636a0 = this.f35638b0[i17];
        this.f35640c0 = this.f35642d0[i17];
        this.f35644e0 = this.f35646f0[i17];
        this.f35648g0 = this.f35650h0[i17];
        this.f35656k0 = this.f35658l0[i17];
        this.f35652i0 = this.f35654j0[i17];
        this.f35664o0 = this.f35666p0[i17];
        this.f35668q0 = this.f35670r0[i17];
        this.K = (short) -1;
        this.f35662n0 = false;
        this.L = false;
        return G;
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        this.f35677v.m(bVar);
        this.A0.m(bVar);
        this.B0.m(bVar);
        this.f35669r = hVar;
        Z(hVar, str);
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.W(hVar, str, bVar, aVar);
        }
    }

    void X(ic.j jVar) {
    }

    @Override // ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        ic.a b02 = b0(cVar, dVar, aVar);
        this.f35639c = null;
        if (this.V != -2) {
            b02 = V(cVar, b02);
        }
        ic.g gVar = this.E;
        if (gVar != null) {
            if (!this.f35651i || this.f35639c == null) {
                gVar.Y(cVar, dVar, b02);
                return;
            }
            gVar.I(cVar, dVar, b02);
            this.E.Q(this.f35639c, null);
            this.E.y(cVar, b02);
        }
    }

    void Z(ic.h hVar, String str) {
        if (this.f35684y0) {
            this.D0.e();
        }
        if (this.f35653j) {
            wb.b bVar = this.f35635a;
            bVar.f35496k = null;
            bVar.f35497l = null;
        }
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.a(str, jVar, aVar);
        }
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
        U();
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.a0(aVar);
        }
        this.f35669r = null;
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        if (str.equals("http://apache.org/xml/properties/validation/schema/root-type-definition")) {
            if (obj != null) {
                if (!(obj instanceof i9.a)) {
                    this.f35676u0 = (lc.u) obj;
                    return;
                }
            }
            this.f35676u0 = null;
            return;
        }
        if (str.equals("http://apache.org/xml/properties/validation/schema/root-element-declaration")) {
            if (obj != null) {
                if (!(obj instanceof i9.a)) {
                    this.f35680w0 = (t) obj;
                    return;
                }
            }
            this.f35680w0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03c0 A[LOOP:0: B:158:0x03be->B:159:0x03c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0239  */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v32, types: [int[], yb.h] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    ic.a b0(ic.c cVar, ic.d dVar, ic.a aVar) {
        Object obj;
        c0 c0Var;
        int i10;
        int i11;
        String i12;
        t tVar;
        t tVar2;
        ?? r02;
        yb.h hVar;
        String i13;
        n n10;
        int e10;
        wb.e K;
        if (this.V == -1 && this.f35675u.c() && this.f35661n == null) {
            this.f35643e = true;
        }
        if (!this.f35657l) {
            String str = wb.g.f35550a;
            m0(dVar.i(str, wb.g.f35552b), dVar.i(str, wb.g.f35554c));
        }
        if (this.S >= 0) {
            this.V++;
            return this.f35653j ? R(aVar) : aVar;
        }
        yb.h hVar2 = this.f35648g0;
        if (hVar2 != null) {
            obj = hVar2.h(cVar, this.f35652i0, this.N);
            int[] iArr = this.f35652i0;
            if (iArr[0] == -1) {
                if (((p) this.f35644e0).f35762j != null) {
                    Vector b10 = this.f35648g0.b(iArr);
                    if (b10.size() > 0) {
                        String J = J(b10);
                        int[] a10 = this.f35648g0.a(this.f35652i0);
                        String str2 = cVar.f29471d != null ? "{\"" + cVar.f29471d + JsonFactory.DEFAULT_QUOTE_CHAR + ":" + cVar.f29469b + "}" : cVar.f29469b;
                        if (a10 != null) {
                            int i14 = a10[0];
                            int i15 = a10[1];
                            int i16 = a10[2];
                            if (i16 < i14) {
                                int i17 = i14 - i16;
                                if (i17 > 1) {
                                    j0("cvc-complex-type.2.4.h", new Object[]{cVar.f29470c, this.f35648g0.g(a10[3]), Integer.toString(i14), Integer.toString(i17)});
                                } else {
                                    j0("cvc-complex-type.2.4.g", new Object[]{cVar.f29470c, this.f35648g0.g(a10[3]), Integer.toString(i14)});
                                }
                            } else if (i16 < i15 || i15 == -1) {
                                j0("cvc-complex-type.2.4.a", new Object[]{str2, J});
                            } else {
                                j0("cvc-complex-type.2.4.e", new Object[]{cVar.f29470c, J, Integer.toString(i15)});
                            }
                        } else {
                            j0("cvc-complex-type.2.4.a", new Object[]{str2, J});
                        }
                    }
                }
                int[] a11 = this.f35648g0.a(this.f35652i0);
                if (a11 != null) {
                    int i18 = a11[1];
                    if (a11[2] < i18 || i18 == -1) {
                        j0("cvc-complex-type.2.4.d", new Object[]{cVar.f29470c});
                    } else {
                        j0("cvc-complex-type.2.4.f", new Object[]{this.f35648g0.g(a11[3]), Integer.toString(i18)});
                    }
                } else {
                    j0("cvc-complex-type.2.4.d", new Object[]{cVar.f29470c});
                }
            }
        } else {
            obj = null;
        }
        if (this.V != -1) {
            H();
            boolean[] zArr = this.X;
            int i19 = this.V;
            zArr[i19] = true;
            this.W = false;
            this.Z[i19] = this.Y;
            this.f35638b0[i19] = this.f35636a0;
            this.f35642d0[i19] = this.f35640c0;
            this.f35646f0[i19] = this.f35644e0;
            this.f35658l0[i19] = this.f35656k0;
            this.f35650h0[i19] = this.f35648g0;
            this.f35654j0[i19] = this.f35652i0;
            this.f35666p0[i19] = this.f35664o0;
            this.f35670r0[i19] = this.f35668q0;
        }
        this.V++;
        this.Y = null;
        this.f35644e0 = null;
        this.f35656k0 = true;
        this.f35636a0 = false;
        this.f35640c0 = null;
        this.f35660m0.setLength(0);
        this.f35664o0 = false;
        this.f35668q0 = false;
        if (obj != null) {
            if (!(obj instanceof t)) {
                c0Var = (c0) obj;
                if (c0Var == null && c0Var.f35510b == 2) {
                    this.S = this.V;
                    return this.f35653j ? R(aVar) : aVar;
                }
                if (this.V == 0) {
                    t tVar3 = this.f35680w0;
                    if (tVar3 != null) {
                        this.Y = tVar3;
                        z(tVar3, cVar);
                    } else {
                        lc.u uVar = this.f35676u0;
                        if (uVar != null) {
                            this.f35644e0 = uVar;
                        }
                    }
                }
                if (this.f35644e0 == null) {
                    if (this.Y == null && (K = K((short) 5, cVar.f29471d, null, cVar, dVar)) != null) {
                        this.Y = K.A(cVar.f29469b);
                    }
                    t tVar4 = this.Y;
                    if (tVar4 != null) {
                        this.f35644e0 = tVar4.f35776c;
                    }
                }
                i10 = this.V;
                i11 = this.f35682x0;
                if (i10 == i11 && this.Y == null) {
                    this.f35682x0 = i11 + 1;
                }
                i12 = i10 < this.f35682x0 ? dVar.i(wb.g.f35550a, wb.g.f35556d) : null;
                if (this.f35644e0 == null || i12 != null) {
                    this.f35671s.c();
                    if (i12 != null) {
                        lc.u uVar2 = this.f35644e0;
                        lc.u L = L(cVar, i12, dVar);
                        this.f35644e0 = L;
                        if (L == null) {
                            if (uVar2 == null) {
                                this.f35644e0 = wb.e.L;
                            } else {
                                this.f35644e0 = uVar2;
                            }
                        }
                    }
                    this.U = this.V;
                    tVar = this.Y;
                    if ((tVar == null && tVar.l() == 2) || this.f35644e0.g() == 16) {
                        this.f35662n0 = true;
                    } else {
                        this.f35662n0 = ((p) this.f35644e0).f35761i != 1;
                    }
                } else {
                    int i20 = this.V;
                    if (i20 == 0) {
                        if (this.f35641d || this.f35643e) {
                            kc.h hVar3 = this.F;
                            if (hVar3 == null) {
                                this.S = i20;
                                return this.f35653j ? R(aVar) : aVar;
                            }
                            hVar3.i(this.E);
                            ic.g gVar = this.E;
                            if (gVar != null) {
                                gVar.B(this.F);
                            }
                            this.V = -2;
                            return aVar;
                        }
                        this.f35671s.f35723a.j("http://www.w3.org/TR/xml-schema-1", "cvc-elt.1.a", new Object[]{cVar.f29470c}, (short) 1);
                    } else if (c0Var != null && c0Var.f35510b == 1) {
                        j0("cvc-complex-type.2.4.c", new Object[]{cVar.f29470c});
                    }
                    this.f35644e0 = wb.e.L;
                    this.f35656k0 = false;
                    this.T = this.V;
                    this.f35662n0 = false;
                    this.f35671s.c();
                }
                tVar2 = this.Y;
                if (tVar2 != null && tVar2.k()) {
                    j0("cvc-elt.2", new Object[]{cVar.f29470c});
                }
                if (this.V == 0) {
                    this.R = cVar.f29470c;
                }
                if (this.f35649h) {
                    this.I = true;
                    this.J = false;
                    this.L = false;
                    this.K = (short) -1;
                }
                if (this.f35644e0.g() != 15) {
                    p pVar = (p) this.f35644e0;
                    if (pVar.l()) {
                        j0("cvc-type.2", new Object[]{cVar.f29470c});
                    }
                    if (this.f35649h && pVar.f35761i == 1) {
                        throw null;
                    }
                    r02 = 0;
                } else {
                    r02 = 0;
                    if (this.f35649h) {
                        android.support.v4.media.session.b.a(this.f35644e0);
                        throw null;
                    }
                }
                this.f35648g0 = r02;
                if (this.f35644e0.g() == 15) {
                    this.f35648g0 = ((p) this.f35644e0).o(this.P);
                }
                this.f35652i0 = r02;
                hVar = this.f35648g0;
                if (hVar != null) {
                    this.f35652i0 = hVar.f();
                }
                i13 = dVar.i(wb.g.f35550a, wb.g.f35558e);
                if (i13 != null && this.Y != null) {
                    this.f35636a0 = S(cVar, i13);
                }
                n10 = this.f35644e0.g() != 15 ? ((p) this.f35644e0).n() : null;
                if (this.f35684y0) {
                    this.D0.f();
                    this.C0.g();
                    t tVar5 = this.Y;
                    if (tVar5 != null && tVar5.f35786m > 0) {
                        this.f35655k = true;
                        this.D0.d(tVar5, this);
                    }
                }
                e0(cVar, dVar, n10);
                if (n10 != null) {
                    x(cVar, dVar, n10);
                }
                e10 = this.C0.e();
                for (int i21 = 0; i21 < e10; i21++) {
                    this.C0.d(i21).g(cVar, dVar);
                }
                if (this.f35653j) {
                    return aVar;
                }
                ic.a R = R(aVar);
                wb.b bVar = this.f35635a;
                bVar.f35495j = this.R;
                bVar.f35486a = this.Y;
                bVar.f35487b = this.f35644e0;
                bVar.f35491f = this.f35640c0;
                bVar.f35488c = this.f35636a0;
                return R;
            }
            this.Y = (t) obj;
        }
        c0Var = null;
        if (c0Var == null) {
        }
        if (this.V == 0) {
        }
        if (this.f35644e0 == null) {
        }
        i10 = this.V;
        i11 = this.f35682x0;
        if (i10 == i11) {
            this.f35682x0 = i11 + 1;
        }
        if (i10 < this.f35682x0) {
        }
        if (this.f35644e0 == null) {
        }
        this.f35671s.c();
        if (i12 != null) {
        }
        this.U = this.V;
        tVar = this.Y;
        if (tVar == null) {
        }
        this.f35662n0 = ((p) this.f35644e0).f35761i != 1;
        tVar2 = this.Y;
        if (tVar2 != null) {
            j0("cvc-elt.2", new Object[]{cVar.f29470c});
        }
        if (this.V == 0) {
        }
        if (this.f35649h) {
        }
        if (this.f35644e0.g() != 15) {
        }
        this.f35648g0 = r02;
        if (this.f35644e0.g() == 15) {
        }
        this.f35652i0 = r02;
        hVar = this.f35648g0;
        if (hVar != null) {
        }
        i13 = dVar.i(wb.g.f35550a, wb.g.f35558e);
        if (i13 != null) {
            this.f35636a0 = S(cVar, i13);
        }
        if (this.f35644e0.g() != 15) {
        }
        if (this.f35684y0) {
        }
        e0(cVar, dVar, n10);
        if (n10 != null) {
        }
        e10 = this.C0.e();
        while (i21 < e10) {
        }
        if (this.f35653j) {
        }
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        this.f35665p = false;
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.c(aVar);
        }
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        this.f35665p = true;
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.d(aVar);
        }
    }

    @Override // ic.g, ic.f
    public void e(String str, String str2, ic.a aVar) {
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.e(str, str2, aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e0(ic.c cVar, ic.d dVar, n nVar) {
        c0 c0Var;
        int i10;
        lc.q qVar;
        int i11;
        c0 c0Var2;
        int i12;
        lc.q qVar2;
        lc.q qVar3;
        o oVar;
        lc.q qVar4;
        int i13;
        m mVar;
        m mVar2;
        int length = dVar.getLength();
        lc.u uVar = this.f35644e0;
        char c10 = 1;
        char c11 = 0;
        boolean z10 = uVar == null || uVar.g() == 16;
        if (z10) {
            c0Var = null;
            i10 = 0;
            qVar = null;
        } else {
            lc.q m10 = nVar.m();
            qVar = m10;
            i10 = m10.getLength();
            c0Var = nVar.f35743e;
        }
        wb.a aVar = null;
        int i14 = 0;
        while (i14 < length) {
            dVar.s(i14, this.f35672s0);
            if (this.f35653j || this.f35655k) {
                ic.a j10 = dVar.j(i14);
                wb.a aVar2 = (wb.a) j10.h("ATTRIBUTE_PSVI");
                if (aVar2 != null) {
                    aVar2.a();
                } else {
                    aVar2 = new wb.a();
                    j10.j("ATTRIBUTE_PSVI", aVar2);
                }
                aVar = aVar2;
                aVar.f35479h = this.R;
            }
            wb.a aVar3 = aVar;
            ic.c cVar2 = this.f35672s0;
            if (cVar2.f29471d == wb.g.f35550a) {
                String str = cVar2.f29469b;
                if (str == wb.g.f35556d) {
                    mVar2 = I0;
                } else if (str == wb.g.f35558e) {
                    mVar2 = J0;
                } else if (str == wb.g.f35552b) {
                    mVar2 = K0;
                } else if (str == wb.g.f35554c) {
                    mVar2 = L0;
                } else {
                    mVar = null;
                    if (mVar != null) {
                        i11 = i14;
                        c0Var2 = c0Var;
                        i12 = i10;
                        qVar2 = qVar;
                        g0(cVar, dVar, i14, mVar, null, aVar3);
                        lc.q qVar5 = qVar2;
                        i13 = i12;
                        qVar4 = qVar5;
                        i14 = i11 + 1;
                        c0Var = c0Var2;
                        aVar = aVar3;
                        qVar = qVar4;
                        i10 = i13;
                        c10 = 1;
                        c11 = 0;
                    }
                }
                mVar = mVar2;
                if (mVar != null) {
                }
            }
            i11 = i14;
            c0Var2 = c0Var;
            i12 = i10;
            qVar2 = qVar;
            String str2 = cVar2.f29470c;
            if (str2 != hc.y.f28838c && !str2.startsWith("xmlns:")) {
                if (z10) {
                    Object[] objArr = new Object[2];
                    objArr[c11] = cVar.f29470c;
                    objArr[c10] = this.f35672s0.f29470c;
                    j0("cvc-type.3.1.1", objArr);
                } else {
                    int i15 = 0;
                    while (true) {
                        qVar3 = qVar2;
                        if (i15 >= i12) {
                            oVar = null;
                            break;
                        }
                        o oVar2 = (o) qVar3.d(i15);
                        m mVar3 = oVar2.f35748a;
                        String str3 = mVar3.f35730a;
                        ic.c cVar3 = this.f35672s0;
                        if (str3 == cVar3.f29469b && mVar3.f35731b == cVar3.f29471d) {
                            oVar = oVar2;
                            break;
                        } else {
                            i15++;
                            qVar2 = qVar3;
                        }
                    }
                    if (oVar == null && (c0Var2 == null || !c0Var2.j(this.f35672s0.f29471d))) {
                        j0("cvc-complex-type.3.2.2", new Object[]{cVar.f29470c, this.f35672s0.f29470c});
                        this.T = this.V;
                        qVar4 = qVar3;
                        i13 = i12;
                    } else if (oVar != null) {
                        qVar4 = qVar3;
                        i13 = i12;
                        g0(cVar, dVar, i11, oVar.f35748a, oVar, aVar3);
                    } else {
                        qVar4 = qVar3;
                        i13 = i12;
                        if (c0Var2.f35510b != 2) {
                            ic.c cVar4 = this.f35672s0;
                            wb.e K = K((short) 6, cVar4.f29471d, cVar, cVar4, dVar);
                            if ((K != null ? K.w(this.f35672s0.f29469b) : null) != null) {
                                throw null;
                            }
                            if (c0Var2.f35510b == 1) {
                                j0("cvc-complex-type.3.2.2", new Object[]{cVar.f29470c, this.f35672s0.f29470c});
                            }
                            i14 = i11 + 1;
                            c0Var = c0Var2;
                            aVar = aVar3;
                            qVar = qVar4;
                            i10 = i13;
                            c10 = 1;
                            c11 = 0;
                        }
                    }
                    i14 = i11 + 1;
                    c0Var = c0Var2;
                    aVar = aVar3;
                    qVar = qVar4;
                    i10 = i13;
                    c10 = 1;
                    c11 = 0;
                }
            }
            lc.q qVar52 = qVar2;
            i13 = i12;
            qVar4 = qVar52;
            i14 = i11 + 1;
            c0Var = c0Var2;
            aVar = aVar3;
            qVar = qVar4;
            i10 = i13;
            c10 = 1;
            c11 = 0;
        }
        if (z10) {
            return;
        }
        String str4 = nVar.f35744f;
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
    }

    void f0(ic.c cVar) {
        org.apache.xerces.impl.dv.h hVar;
        t tVar = this.Y;
        if (tVar != null && (hVar = tVar.f35784k) != null && !this.f35664o0 && !this.W && !this.f35636a0) {
            String k10 = hVar.k();
            int length = k10.length();
            ic.j jVar = this.H;
            char[] cArr = jVar.f29472a;
            if (cArr == null || cArr.length < length) {
                jVar.f29472a = new char[length];
            }
            k10.getChars(0, length, jVar.f29472a, 0);
            ic.j jVar2 = this.H;
            jVar2.f29473b = 0;
            jVar2.f29474c = length;
            this.f35639c = jVar2;
        }
        this.f35686z0.f32451a = null;
        if (this.f35636a0 && (this.W || this.f35664o0)) {
            j0("cvc-elt.3.2.1", new Object[]{cVar.f29470c, wb.g.f35550a + "," + wb.g.f35558e});
        }
        this.f35686z0.j();
        t tVar2 = this.Y;
        if (tVar2 == null || tVar2.l() == 0 || this.W || this.f35664o0 || this.f35636a0) {
            Object E = E(cVar, this.f35660m0);
            t tVar3 = this.Y;
            if (tVar3 != null && tVar3.l() == 2 && !this.f35636a0) {
                String stringBuffer = this.f35660m0.toString();
                if (this.W) {
                    j0("cvc-elt.5.2.2.1", new Object[]{cVar.f29470c});
                }
                if (this.f35644e0.g() == 15) {
                    short s10 = ((p) this.f35644e0).f35761i;
                    if (s10 == 3) {
                        if (!this.Y.f35784k.f32451a.equals(stringBuffer)) {
                            j0("cvc-elt.5.2.2.2.1", new Object[]{cVar.f29470c, stringBuffer, this.Y.f35784k.f32451a});
                        }
                    } else if (s10 == 1 && E != null && (!org.apache.xerces.impl.dv.h.i(this.f35686z0, this.Y.f35784k) || !E.equals(this.Y.f35784k.f32452b))) {
                        j0("cvc-elt.5.2.2.2.2", new Object[]{cVar.f29470c, stringBuffer, this.Y.f35784k.k()});
                    }
                } else if (this.f35644e0.g() == 16 && E != null && (!org.apache.xerces.impl.dv.h.i(this.f35686z0, this.Y.f35784k) || !E.equals(this.Y.f35784k.f32452b))) {
                    j0("cvc-elt.5.2.2.2.2", new Object[]{cVar.f29470c, stringBuffer, this.Y.f35784k.k()});
                }
            }
        } else {
            lc.u uVar = this.f35644e0;
            t tVar4 = this.Y;
            if (uVar != tVar4.f35776c && q.a(uVar, tVar4.f35784k.k(), this.A0, null) == null) {
                j0("cvc-elt.5.1.1", new Object[]{cVar.f29470c, this.f35644e0.getName(), this.Y.f35784k.k()});
            }
            E(cVar, this.Y.f35784k.k());
        }
        if (this.f35639c == null && this.f35649h && this.E != null && this.L) {
            String str = this.f35686z0.f32451a;
            if (str == null) {
                str = this.f35660m0.toString();
            }
            int length2 = str.length();
            ic.j jVar3 = this.H;
            char[] cArr2 = jVar3.f29472a;
            if (cArr2 == null || cArr2.length < length2) {
                jVar3.f29472a = new char[length2];
            }
            str.getChars(0, length2, jVar3.f29472a, 0);
            ic.j jVar4 = this.H;
            jVar4.f29473b = 0;
            jVar4.f29474c = length2;
            this.E.Q(jVar4, null);
        }
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.g(jVar, aVar);
        }
    }

    void g0(ic.c cVar, ic.d dVar, int i10, m mVar, o oVar, wb.a aVar) {
        dVar.e(i10);
        this.f35671s.c();
        mVar.getClass();
        throw null;
    }

    void h0(i9.a aVar, ic.c cVar) {
        String str;
        String a10 = this.f35667q.a(aVar.b());
        if (a10 != null && a10.equals("")) {
            a10 = null;
        }
        wb.e K = K((short) 5, a10, null, null, null);
        if (K != null) {
            this.Y = K.A(aVar.a());
        }
        t tVar = this.Y;
        if (tVar != null) {
            z(tVar, cVar);
            return;
        }
        if (aVar.c().equals("")) {
            str = aVar.a();
        } else {
            str = aVar.c() + ":" + aVar.a();
        }
        j0("cvc-elt.1.a", new Object[]{str});
    }

    @Override // kc.h
    public void i(ic.g gVar) {
        this.E = gVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 wb.e, still in use, count: 2, list:
          (r0v5 wb.e) from 0x0034: IF  (r0v5 wb.e) != (null wb.e)  -> B:9:0x0020 A[HIDDEN]
          (r0v5 wb.e) from 0x0020: PHI (r0v12 wb.e) = (r0v5 wb.e) binds: [B:21:0x0034] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    void i0(i9.a r9) {
        /*
            r8 = this;
            java.lang.String r0 = r9.b()
            hc.q r1 = r8.f35667q
            java.lang.String r0 = r1.a(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L15
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto L15
            r0 = 0
        L15:
            r4 = r0
            java.lang.String r0 = wb.g.f35560f
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L2b
            wb.e$a r0 = wb.e.M
        L20:
            java.lang.String r2 = r9.a()
            lc.u r0 = r0.G(r2)
            r8.f35644e0 = r0
            goto L37
        L2b:
            r3 = 5
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r8
            wb.e r0 = r2.K(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L37
            goto L20
        L37:
            lc.u r0 = r8.f35644e0
            if (r0 != 0) goto L71
            java.lang.String r0 = r9.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4a
            java.lang.String r9 = r9.a()
            goto L66
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r9.c()
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            java.lang.String r9 = r9.a()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
        L66:
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r9
            java.lang.String r9 = "cvc-type.1"
            r8.j0(r9, r0)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.k.i0(i9.a):void");
    }

    void j0(String str, Object[] objArr) {
        if (this.f35645f) {
            this.f35671s.d("http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 1);
        }
    }

    @Override // xb.b
    public void k(xb.c cVar, int i10) {
        this.D0.c(cVar, i10).l();
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        X(jVar);
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.l(jVar, aVar);
        }
    }

    void m0(String str, String str2) {
        if (str != null) {
            Hashtable hashtable = this.B;
            ic.h hVar = this.f35669r;
            if (!j.m(str, hashtable, hVar == null ? null : hVar.e())) {
                this.f35671s.d("http://www.w3.org/TR/xml-schema-1", "SchemaLocation", new Object[]{str}, (short) 0);
            }
        }
        if (str2 != null) {
            Hashtable hashtable2 = this.B;
            String str3 = hc.y.f28836a;
            j.a aVar = (j.a) hashtable2.get(str3);
            if (aVar == null) {
                aVar = new j.a();
                this.B.put(str3, aVar);
            }
            ic.h hVar2 = this.f35669r;
            if (hVar2 != null) {
                try {
                    str2 = ob.l.u(str2, hVar2.e(), false);
                } catch (r.a unused) {
                }
            }
            aVar.a(str2);
        }
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = E0;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return F0[i10];
            }
            i10++;
        }
    }

    @Override // xb.b
    public void o(xb.c cVar, int i10) {
        this.D0.c(cVar, i10).p();
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
        this.f35663o = false;
        ic.g gVar = this.E;
        if (gVar != null) {
            gVar.p(str, aVar);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:0|1|(3:2|3|(2:5|6))|8|(1:10)|(2:11|12)|(2:14|15)|16|(1:18)(2:102|103)|19|(2:21|22)|(2:25|26)|(2:27|28)|(2:30|31)|(2:33|34)|(2:35|36)|(2:38|39)|40|(2:41|42)|(3:(2:88|(1:90)(7:91|45|46|(2:83|(1:85)(3:86|49|50))|48|49|50))|49|50)|44|45|46|(0)|48|(7:(11:59|60|61|62|63|64|65|67|68|69|70)|(17:52|53|54|55|56|57|59|60|61|62|63|64|65|67|68|69|70)|(4:67|68|69|70)|(7:63|64|65|67|68|69|70)|(2:69|70)|(13:56|57|59|60|61|62|63|64|65|67|68|69|70)|(9:61|62|63|64|65|67|68|69|70))) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0148, code lost:
    
        if (r8.e("http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl") != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0140, code lost:
    
        r7.f35680w0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134 A[Catch: c -> 0x0140, TryCatch #1 {c -> 0x0140, blocks: (B:46:0x0129, B:48:0x0131, B:83:0x0134, B:85:0x0138, B:86:0x013b), top: B:45:0x0129 }] */
    @Override // kc.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r(kc.b bVar) {
        Object a10;
        Object a11;
        int i10 = 0;
        this.f35655k = false;
        this.B.clear();
        this.C.clear();
        this.f35677v.h();
        this.Q.r(bVar);
        this.Y = null;
        this.f35648g0 = null;
        this.f35652i0 = null;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = false;
        this.f35643e = false;
        this.f35663o = false;
        this.f35665p = false;
        this.C0.b();
        this.f35671s.e((ob.n) bVar.a("http://apache.org/xml/properties/internal/error-reporter"));
        try {
            if (!bVar.e("http://apache.org/xml/features/internal/parser-settings")) {
                this.f35675u.a(this.f35677v);
                this.O.f();
                j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
                return;
            }
        } catch (kc.c unused) {
        }
        this.O.g(bVar);
        hc.q qVar = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        if (qVar != this.f35667q) {
            this.f35667q = qVar;
        }
        try {
            this.f35659m = bVar.e("http://apache.org/xml/features/namespace-growth");
        } catch (kc.c unused2) {
            this.f35659m = false;
        }
        try {
            this.f35641d = bVar.e("http://apache.org/xml/features/validation/dynamic");
        } catch (kc.c unused3) {
            this.f35641d = false;
        }
        if (this.f35641d) {
            this.f35645f = true;
        } else {
            try {
                this.f35645f = bVar.e("http://xml.org/sax/features/validation");
            } catch (kc.c unused4) {
                this.f35645f = false;
            }
        }
        if (this.f35645f) {
            try {
                this.f35645f = bVar.e("http://apache.org/xml/features/validation/schema");
            } catch (kc.c unused5) {
            }
        }
        try {
            this.f35647g = bVar.e("http://apache.org/xml/features/validation/schema-full-checking");
        } catch (kc.c unused6) {
            this.f35647g = false;
        }
        try {
            this.f35649h = bVar.e("http://apache.org/xml/features/validation/schema/normalized-value");
        } catch (kc.c unused7) {
            this.f35649h = false;
        }
        try {
            this.f35651i = bVar.e("http://apache.org/xml/features/validation/schema/element-default");
        } catch (kc.c unused8) {
            this.f35651i = false;
        }
        try {
            this.f35653j = bVar.e("http://apache.org/xml/features/validation/schema/augment-psvi");
        } catch (kc.c unused9) {
            this.f35653j = true;
        }
        try {
            this.f35661n = (String) bVar.a("http://java.sun.com/xml/jaxp/properties/schemaLanguage");
        } catch (kc.c unused10) {
            this.f35661n = null;
        }
        try {
            this.f35657l = bVar.e("http://apache.org/xml/features/internal/validation/schema/use-grammar-pool-only");
        } catch (kc.c unused11) {
            this.f35657l = false;
        }
        this.f35673t = (kc.i) bVar.a("http://apache.org/xml/properties/internal/entity-manager");
        ub.c cVar = (ub.c) bVar.a("http://apache.org/xml/properties/internal/validation-manager");
        this.f35675u = cVar;
        cVar.a(this.f35677v);
        this.f35677v.o(this.f35667q);
        try {
            a11 = bVar.a("http://apache.org/xml/properties/validation/schema/root-type-definition");
        } catch (kc.c unused12) {
            this.f35676u0 = null;
        }
        try {
            if (a11 != null) {
                if (a11 instanceof i9.a) {
                } else {
                    this.f35676u0 = (lc.u) a11;
                    a10 = bVar.a("http://apache.org/xml/properties/validation/schema/root-element-declaration");
                    if (a10 != null) {
                        if (a10 instanceof i9.a) {
                        } else {
                            this.f35680w0 = (t) a10;
                        }
                    }
                    this.f35680w0 = null;
                }
            }
        } catch (kc.c unused13) {
        }
        this.f35676u0 = null;
        a10 = bVar.a("http://apache.org/xml/properties/validation/schema/root-element-declaration");
        if (a10 != null) {
        }
        this.f35680w0 = null;
        try {
            this.f35677v.r(bVar.e("http://apache.org/xml/features/validation/unparsed-entity-checking"));
        } catch (kc.c unused14) {
            this.f35677v.r(true);
        }
        try {
            this.f35681x = (String) bVar.a("http://apache.org/xml/properties/schema/external-schemaLocation");
            this.f35683y = (String) bVar.a("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation");
        } catch (kc.c unused15) {
            this.f35681x = null;
            this.f35683y = null;
        }
        j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
        try {
            this.f35685z = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
        } catch (kc.c unused16) {
            this.f35685z = null;
        }
        try {
            this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        } catch (kc.c unused17) {
            this.f35679w = null;
        }
        this.A0.o(qVar);
        this.B0.o(qVar);
        i10 = -1;
        this.f35682x0 = i10;
        try {
            this.f35684y0 = bVar.e("http://apache.org/xml/features/validation/identity-constraint-checking");
        } catch (kc.c unused18) {
            this.f35684y0 = true;
        }
        try {
            this.f35677v.q(bVar.e("http://apache.org/xml/features/validation/id-idref-checking"));
        } catch (kc.c unused19) {
            this.f35677v.q(true);
        }
        this.f35677v.r(bVar.e("http://apache.org/xml/features/validation/unparsed-entity-checking"));
        this.f35681x = (String) bVar.a("http://apache.org/xml/properties/schema/external-schemaLocation");
        this.f35683y = (String) bVar.a("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation");
        j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
        this.f35685z = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
        this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        this.A0.o(qVar);
        this.B0.o(qVar);
        this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        this.A0.o(qVar);
        this.B0.o(qVar);
        j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
        this.f35685z = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
        this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        this.A0.o(qVar);
        this.B0.o(qVar);
        this.A0.o(qVar);
        this.B0.o(qVar);
        this.f35677v.q(bVar.e("http://apache.org/xml/features/validation/id-idref-checking"));
        this.f35677v.r(bVar.e("http://apache.org/xml/features/validation/unparsed-entity-checking"));
        this.f35681x = (String) bVar.a("http://apache.org/xml/properties/schema/external-schemaLocation");
        this.f35683y = (String) bVar.a("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation");
        j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
        this.f35685z = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
        this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        this.A0.o(qVar);
        this.B0.o(qVar);
        this.f35681x = (String) bVar.a("http://apache.org/xml/properties/schema/external-schemaLocation");
        this.f35683y = (String) bVar.a("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation");
        j.e(this.f35681x, this.f35683y, this.B, this.f35671s.f35723a);
        this.f35685z = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
        this.f35679w = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        this.A0.o(qVar);
        this.B0.o(qVar);
    }

    @Override // wb.u
    public t s(ic.c cVar) {
        wb.e K = K((short) 5, cVar.f29471d, null, cVar, null);
        if (K != null) {
            return K.A(cVar.f29469b);
        }
        return null;
    }

    @Override // xb.b
    public xb.h t(xb.a aVar, int i10) {
        xb.h a10 = aVar.a(this.D0.c(aVar.b(), i10));
        this.C0.a(a10);
        a10.f();
        return a10;
    }

    void x(ic.c cVar, ic.d dVar, n nVar) {
        int o10;
        lc.q m10 = nVar.m();
        int length = m10.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            o oVar = (o) m10.d(i10);
            m mVar = oVar.f35748a;
            short s10 = oVar.f35750c;
            org.apache.xerces.impl.dv.h hVar = oVar.f35751d;
            if (s10 == 0) {
                s10 = mVar.k();
                hVar = mVar.f35737h;
            }
            boolean z10 = dVar.i(mVar.f35731b, mVar.f35730a) != null;
            if (oVar.f35749b == 1 && !z10) {
                String str = mVar.f35731b;
                if (str != null) {
                    j0("cvc-complex-type.4_ns", new Object[]{cVar.f29470c, mVar.f35730a, str});
                } else {
                    j0("cvc-complex-type.4", new Object[]{cVar.f29470c, mVar.f35730a});
                }
            }
            if (!z10 && s10 != 0) {
                String str2 = mVar.f35730a;
                ic.c cVar2 = new ic.c(null, str2, str2, mVar.f35731b);
                String k10 = hVar != null ? hVar.k() : "";
                if (dVar instanceof hc.t) {
                    hc.t tVar = (hc.t) dVar;
                    o10 = tVar.getLength();
                    tVar.t(cVar2, "CDATA", k10);
                } else {
                    o10 = dVar.o(cVar2, "CDATA", k10);
                }
                int i11 = o10;
                if (this.f35653j) {
                    ic.a j10 = dVar.j(i11);
                    wb.a aVar = new wb.a();
                    j10.j("ATTRIBUTE_PSVI", aVar);
                    aVar.f35472a = mVar;
                    aVar.f35473b = null;
                    aVar.f35475d.g(hVar);
                    aVar.f35479h = this.R;
                    aVar.f35477f = (short) 2;
                    aVar.f35476e = (short) 2;
                    aVar.f35474c = true;
                }
            }
        }
    }

    @Override // ic.g
    public void y(ic.c cVar, ic.a aVar) {
        ic.j jVar;
        this.f35639c = null;
        ic.a V = V(cVar, aVar);
        ic.g gVar = this.E;
        if (gVar != null) {
            if (!this.f35651i || (jVar = this.f35639c) == null) {
                gVar.y(cVar, V);
            } else {
                gVar.Q(jVar, null);
                this.E.y(cVar, V);
            }
        }
    }

    void z(t tVar, ic.c cVar) {
        String str = cVar.f29469b;
        String str2 = tVar.f35774a;
        if (str == str2 && cVar.f29471d == tVar.f35775b) {
            return;
        }
        j0("cvc-elt.1.b", new Object[]{cVar.f29470c, str2});
    }
}
