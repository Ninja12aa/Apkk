package wb;

import com.google.maps.android.BuildConfig;
import hc.r;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class j implements kc.a, u {

    /* renamed from: t, reason: collision with root package name */
    private static final String[] f35612t = {"http://apache.org/xml/features/validation/schema-full-checking", "http://apache.org/xml/features/validation/schema/augment-psvi", "http://apache.org/xml/features/continue-after-fatal-error", "http://apache.org/xml/features/allow-java-encodings", "http://apache.org/xml/features/standard-uri-conformant", "http://apache.org/xml/features/disallow-doctype-decl", "http://apache.org/xml/features/generate-synthetic-annotations", "http://apache.org/xml/features/validate-annotations", "http://apache.org/xml/features/honour-all-schemaLocations", "http://apache.org/xml/features/namespace-growth", "http://apache.org/xml/features/internal/tolerate-duplicates"};

    /* renamed from: u, reason: collision with root package name */
    private static final String[] f35613u = {"http://apache.org/xml/properties/internal/entity-manager", "http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/error-handler", "http://apache.org/xml/properties/internal/entity-resolver", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/schema/external-schemaLocation", "http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation", "http://java.sun.com/xml/jaxp/properties/schemaSource", "http://apache.org/xml/properties/security-manager", "http://apache.org/xml/properties/locale", "http://apache.org/xml/properties/internal/validation/schema/dv-factory"};

    /* renamed from: a, reason: collision with root package name */
    private final hc.l f35614a;

    /* renamed from: b, reason: collision with root package name */
    private ob.n f35615b;

    /* renamed from: c, reason: collision with root package name */
    private ob.l f35616c;

    /* renamed from: d, reason: collision with root package name */
    private kc.i f35617d;

    /* renamed from: e, reason: collision with root package name */
    private jc.d f35618e;

    /* renamed from: f, reason: collision with root package name */
    private String f35619f;

    /* renamed from: g, reason: collision with root package name */
    private String f35620g;

    /* renamed from: h, reason: collision with root package name */
    private Object f35621h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f35622i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f35623j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f35624k;

    /* renamed from: l, reason: collision with root package name */
    private ac.o f35625l;

    /* renamed from: m, reason: collision with root package name */
    private v f35626m;

    /* renamed from: n, reason: collision with root package name */
    private h f35627n;

    /* renamed from: o, reason: collision with root package name */
    private yb.a f35628o;

    /* renamed from: p, reason: collision with root package name */
    private r f35629p;

    /* renamed from: q, reason: collision with root package name */
    private WeakHashMap f35630q;

    /* renamed from: r, reason: collision with root package name */
    private Locale f35631r;

    /* renamed from: s, reason: collision with root package name */
    private hc.b f35632s;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f35633a;

        /* renamed from: b, reason: collision with root package name */
        String[] f35634b = new String[2];

        a() {
        }

        public void a(String str) {
            int i10 = this.f35633a;
            if (i10 >= this.f35634b.length) {
                d(i10, Math.max(1, i10 * 2));
            }
            String[] strArr = this.f35634b;
            int i11 = this.f35633a;
            this.f35633a = i11 + 1;
            strArr[i11] = str;
        }

        public String b() {
            if (this.f35633a > 0) {
                return this.f35634b[0];
            }
            return null;
        }

        public String[] c() {
            int i10 = this.f35633a;
            String[] strArr = this.f35634b;
            if (i10 < strArr.length) {
                d(strArr.length, i10);
            }
            return this.f35634b;
        }

        public void d(int i10, int i11) {
            String[] strArr = new String[i11];
            System.arraycopy(this.f35634b, 0, strArr, 0, Math.min(i10, i11));
            this.f35634b = strArr;
            this.f35633a = Math.min(i10, i11);
        }
    }

    public j() {
        this(new hc.q(), null, new ob.l(), null, null, null);
    }

    private void a() {
        jc.d dVar = this.f35618e;
        if (dVar != null) {
            jc.a[] b10 = dVar.b("http://www.w3.org/2001/XMLSchema");
            int length = b10 != null ? b10.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (!this.f35626m.d((e) b10[i10], true)) {
                    this.f35615b.j("http://www.w3.org/TR/xml-schema-1", "GrammarConflict", null, (short) 0);
                }
            }
        }
    }

    private boolean d(kc.b bVar) {
        if (bVar == this.f35614a) {
            return true;
        }
        try {
            return bVar.e("http://apache.org/xml/features/internal/parser-settings");
        } catch (kc.c unused) {
            return true;
        }
    }

    public static void e(String str, String str2, Hashtable hashtable, ob.n nVar) {
        if (str != null) {
            try {
                e.O.w(g.f35552b).getClass();
                throw null;
            } catch (org.apache.xerces.impl.dv.e e10) {
                nVar.j("http://www.w3.org/TR/xml-schema-1", e10.b(), e10.a(), (short) 0);
            }
        }
        if (str2 == null) {
            return;
        }
        try {
            e.O.w(g.f35554c).getClass();
            throw null;
        } catch (org.apache.xerces.impl.dv.e e11) {
            nVar.j("http://www.w3.org/TR/xml-schema-1", e11.b(), e11.a(), (short) 0);
        }
    }

    private void g(Hashtable hashtable) {
        e eVar;
        e eVar2;
        this.f35623j = true;
        Object obj = this.f35621h;
        if (obj == null) {
            return;
        }
        Class<?> componentType = obj.getClass().getComponentType();
        if (componentType == null) {
            Object obj2 = this.f35621h;
            if (((obj2 instanceof InputStream) || (obj2 instanceof je.h)) && (eVar2 = (e) this.f35630q.get(obj2)) != null) {
                this.f35626m.c(eVar2);
                return;
            }
            this.f35629p.s();
            kc.k o10 = o(this.f35621h);
            String f10 = o10.f();
            r rVar = this.f35629p;
            rVar.f35769f = (short) 3;
            if (f10 != null) {
                rVar.g(o10.a());
                this.f35629p.k(f10);
                this.f35629p.h(f10);
                this.f35629p.f35770g = new String[]{f10};
            }
            e c10 = c(this.f35629p, o10, hashtable);
            if (c10 != null) {
                Object obj3 = this.f35621h;
                if ((obj3 instanceof InputStream) || (obj3 instanceof je.h)) {
                    this.f35630q.put(obj3, c10);
                    if (this.f35622i) {
                        q.r(this.f35626m, this.f35627n, this.f35628o, this.f35615b);
                    }
                }
                this.f35626m.c(c10);
                return;
            }
            return;
        }
        if (componentType != Object.class && componentType != String.class && componentType != File.class && componentType != InputStream.class && componentType != je.h.class && !File.class.isAssignableFrom(componentType) && !InputStream.class.isAssignableFrom(componentType) && !je.h.class.isAssignableFrom(componentType) && !componentType.isInterface()) {
            throw new kc.c((short) 1, this.f35615b.e("http://www.w3.org/TR/xml-schema-1").a(this.f35615b.d(), "jaxp12-schema-source-type.2", new Object[]{componentType.getName()}));
        }
        Object[] objArr = (Object[]) this.f35621h;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj4 = objArr[i10];
            if ((!(obj4 instanceof InputStream) && !(obj4 instanceof je.h)) || (eVar = (e) this.f35630q.get(obj4)) == null) {
                this.f35629p.s();
                kc.k o11 = o(objArr[i10]);
                String f11 = o11.f();
                r rVar2 = this.f35629p;
                rVar2.f35769f = (short) 3;
                if (f11 != null) {
                    rVar2.g(o11.a());
                    this.f35629p.k(f11);
                    this.f35629p.h(f11);
                    this.f35629p.f35770g = new String[]{f11};
                }
                eVar = this.f35625l.R(o11, this.f35629p, hashtable);
                if (this.f35622i) {
                    q.r(this.f35626m, this.f35627n, this.f35628o, this.f35615b);
                }
                if (eVar != null) {
                    String P = eVar.P();
                    if (arrayList.contains(P)) {
                        throw new IllegalArgumentException(this.f35615b.e("http://www.w3.org/TR/xml-schema-1").a(this.f35615b.d(), "jaxp12-schema-source-ns", null));
                    }
                    arrayList.add(P);
                    Object obj5 = objArr[i10];
                    if ((obj5 instanceof InputStream) || (obj5 instanceof je.h)) {
                        this.f35630q.put(obj5, eVar);
                    }
                } else {
                    continue;
                }
            }
            this.f35626m.c(eVar);
        }
    }

    public static kc.k h(r rVar, Hashtable hashtable, kc.i iVar) {
        String b10;
        String[] q10;
        if (rVar.p() == 2 || rVar.o()) {
            String f10 = rVar.f();
            if (f10 == null) {
                f10 = hc.y.f28836a;
            }
            a aVar = (a) hashtable.get(f10);
            if (aVar != null) {
                b10 = aVar.b();
                if (b10 == null && (q10 = rVar.q()) != null && q10.length > 0) {
                    b10 = q10[0];
                }
                String u10 = ob.l.u(b10, rVar.d(), false);
                rVar.k(b10);
                rVar.h(u10);
                return iVar.a(rVar);
            }
        }
        b10 = null;
        if (b10 == null) {
            b10 = q10[0];
        }
        String u102 = ob.l.u(b10, rVar.d(), false);
        rVar.k(b10);
        rVar.h(u102);
        return iVar.a(rVar);
    }

    private static kc.k i(je.h hVar) {
        String d10 = hVar.d();
        String e10 = hVar.e();
        Reader b10 = hVar.b();
        if (b10 != null) {
            return new kc.k(d10, e10, (String) null, b10, (String) null);
        }
        InputStream a10 = hVar.a();
        return a10 != null ? new kc.k(d10, e10, (String) null, a10, hVar.c()) : new kc.k(d10, e10, null);
    }

    public static boolean m(String str, Hashtable hashtable, String str2) {
        if (str == null) {
            return true;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, " \n\t\r");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (!stringTokenizer.hasMoreTokens()) {
                return false;
            }
            String nextToken2 = stringTokenizer.nextToken();
            a aVar = (a) hashtable.get(nextToken);
            if (aVar == null) {
                aVar = new a();
                hashtable.put(nextToken, aVar);
            }
            if (str2 != null) {
                try {
                    nextToken2 = ob.l.u(nextToken2, str2, false);
                } catch (r.a unused) {
                }
            }
            aVar.a(nextToken2);
        }
        return true;
    }

    private kc.k o(Object obj) {
        BufferedInputStream bufferedInputStream;
        kc.k kVar;
        if (obj instanceof String) {
            String str = (String) obj;
            this.f35629p.s();
            this.f35629p.m(null, str, null, null);
            try {
                kVar = this.f35616c.a(this.f35629p);
            } catch (IOException unused) {
                this.f35615b.j("http://www.w3.org/TR/xml-schema-1", "schema_reference.4", new Object[]{str}, (short) 1);
                kVar = null;
            }
            return kVar == null ? new kc.k(null, str, null) : kVar;
        }
        if (obj instanceof je.h) {
            return i((je.h) obj);
        }
        if (obj instanceof InputStream) {
            return new kc.k((String) null, (String) null, (String) null, (InputStream) obj, (String) null);
        }
        if (!(obj instanceof File)) {
            hc.j e10 = this.f35615b.e("http://www.w3.org/TR/xml-schema-1");
            Locale d10 = this.f35615b.d();
            Object[] objArr = new Object[1];
            objArr[0] = obj != null ? obj.getClass().getName() : BuildConfig.TRAVIS;
            throw new kc.c((short) 1, e10.a(d10, "jaxp12-schema-source-type.1", objArr));
        }
        File file = (File) obj;
        String a10 = c.a(file.getAbsolutePath());
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        } catch (FileNotFoundException unused2) {
            this.f35615b.j("http://www.w3.org/TR/xml-schema-1", "schema_reference.4", new Object[]{file.toString()}, (short) 1);
            bufferedInputStream = null;
        }
        return new kc.k((String) null, a10, (String) null, bufferedInputStream, (String) null);
    }

    @Override // kc.a
    public Object F(String str) {
        return null;
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) f35613u.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) f35612t.clone();
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        this.f35624k = true;
        this.f35614a.b(str, obj);
        if (str.equals("http://java.sun.com/xml/jaxp/properties/schemaSource")) {
            this.f35621h = obj;
            this.f35623j = false;
            return;
        }
        if (str.equals("http://apache.org/xml/properties/internal/grammar-pool")) {
            this.f35618e = (jc.d) obj;
            return;
        }
        if (str.equals("http://apache.org/xml/properties/schema/external-schemaLocation")) {
            this.f35619f = (String) obj;
            return;
        }
        if (str.equals("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation")) {
            this.f35620g = (String) obj;
            return;
        }
        if (str.equals("http://apache.org/xml/properties/locale")) {
            l((Locale) obj);
            return;
        }
        if (str.equals("http://apache.org/xml/properties/internal/entity-resolver")) {
            this.f35616c.b("http://apache.org/xml/properties/internal/entity-resolver", obj);
            return;
        }
        if (str.equals("http://apache.org/xml/properties/internal/error-reporter")) {
            ob.n nVar = (ob.n) obj;
            this.f35615b = nVar;
            if (nVar.e("http://www.w3.org/TR/xml-schema-1") == null) {
                this.f35615b.g("http://www.w3.org/TR/xml-schema-1", new x());
            }
        }
    }

    e c(r rVar, kc.k kVar, Hashtable hashtable) {
        if (!this.f35623j) {
            g(hashtable);
        }
        return this.f35625l.R(kVar, rVar, hashtable);
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
        this.f35624k = true;
        if (str.equals("http://apache.org/xml/features/continue-after-fatal-error")) {
            this.f35615b.f("http://apache.org/xml/features/continue-after-fatal-error", z10);
        } else if (str.equals("http://apache.org/xml/features/generate-synthetic-annotations")) {
            this.f35625l.i0(z10);
        }
        this.f35614a.f(str, z10);
    }

    public void j(kc.i iVar) {
        this.f35617d = iVar;
        this.f35614a.b("http://apache.org/xml/properties/internal/entity-resolver", iVar);
        this.f35616c.b("http://apache.org/xml/properties/internal/entity-resolver", iVar);
    }

    public void k(kc.j jVar) {
        this.f35615b.b("http://apache.org/xml/properties/internal/error-handler", jVar);
    }

    public void l(Locale locale) {
        this.f35631r = locale;
        this.f35615b.m(locale);
    }

    @Override // kc.a
    public Boolean n(String str) {
        if (str.equals("http://apache.org/xml/features/validation/schema/augment-psvi")) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        this.f35626m.f();
        this.f35627n.f();
        if (!this.f35624k || !d(bVar)) {
            this.f35623j = false;
            a();
            return;
        }
        this.f35616c = (ob.l) bVar.a("http://apache.org/xml/properties/internal/entity-manager");
        this.f35615b = (ob.n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        try {
            android.support.v4.media.session.b.a(bVar.a("http://apache.org/xml/properties/internal/validation/schema/dv-factory"));
        } catch (kc.c unused) {
        }
        org.apache.xerces.impl.dv.f.a();
        this.f35625l.g0(null);
        try {
            this.f35619f = (String) bVar.a("http://apache.org/xml/properties/schema/external-schemaLocation");
            this.f35620g = (String) bVar.a("http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation");
        } catch (kc.c unused2) {
            this.f35619f = null;
            this.f35620g = null;
        }
        try {
            this.f35621h = bVar.a("http://java.sun.com/xml/jaxp/properties/schemaSource");
            this.f35623j = false;
        } catch (kc.c unused3) {
            this.f35621h = null;
            this.f35623j = false;
        }
        try {
            this.f35618e = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        } catch (kc.c unused4) {
            this.f35618e = null;
        }
        a();
        try {
            bVar.e("http://apache.org/xml/features/validation/schema/augment-psvi");
        } catch (kc.c unused5) {
        }
        this.f35628o.j(null);
        this.f35625l.h0(null);
        try {
            this.f35615b.f("http://apache.org/xml/features/continue-after-fatal-error", bVar.e("http://apache.org/xml/features/continue-after-fatal-error"));
        } catch (kc.c unused6) {
        }
        try {
            this.f35622i = bVar.e("http://apache.org/xml/features/validation/schema-full-checking");
        } catch (kc.c unused7) {
            this.f35622i = false;
        }
        try {
            this.f35625l.i0(bVar.e("http://apache.org/xml/features/generate-synthetic-annotations"));
        } catch (kc.c unused8) {
            this.f35625l.i0(false);
        }
        this.f35625l.a0(bVar);
    }

    @Override // wb.u
    public t s(ic.c cVar) {
        e a10 = this.f35626m.a(cVar.f29471d);
        if (a10 != null) {
            return a10.A(cVar.f29469b);
        }
        return null;
    }

    j(hc.q qVar, ob.n nVar, ob.l lVar, v vVar, h hVar, yb.a aVar) {
        hc.l lVar2 = new hc.l();
        this.f35614a = lVar2;
        this.f35615b = new ob.n();
        this.f35616c = null;
        this.f35617d = null;
        this.f35618e = null;
        this.f35619f = null;
        this.f35620g = null;
        this.f35621h = null;
        this.f35622i = false;
        this.f35623j = false;
        this.f35624k = true;
        this.f35629p = new r();
        this.f35631r = Locale.getDefault();
        this.f35632s = null;
        lVar2.k(f35612t);
        lVar2.g(f35613u);
        if (qVar != null) {
            lVar2.b("http://apache.org/xml/properties/internal/symbol-table", qVar);
        }
        if (nVar == null) {
            nVar = new ob.n();
            nVar.m(this.f35631r);
            nVar.b("http://apache.org/xml/properties/internal/error-handler", new hc.d());
        }
        this.f35615b = nVar;
        if (nVar.e("http://www.w3.org/TR/xml-schema-1") == null) {
            this.f35615b.g("http://www.w3.org/TR/xml-schema-1", new x());
        }
        lVar2.b("http://apache.org/xml/properties/internal/error-reporter", this.f35615b);
        this.f35616c = lVar;
        if (lVar != null) {
            lVar2.b("http://apache.org/xml/properties/internal/entity-manager", lVar);
        }
        lVar2.f("http://apache.org/xml/features/validation/schema/augment-psvi", true);
        this.f35626m = vVar == null ? new v() : vVar;
        this.f35627n = hVar == null ? new h(this) : hVar;
        this.f35628o = aVar == null ? new yb.a(new yb.b()) : aVar;
        this.f35625l = new ac.o(this.f35626m);
        this.f35630q = new WeakHashMap();
        this.f35624k = true;
    }

    j(ob.n nVar, v vVar, h hVar, yb.a aVar) {
        this(null, nVar, null, vVar, hVar, aVar);
    }
}
