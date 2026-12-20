package h2;

import com.genexus.GxSilentTrnSdt;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.Vector;

/* loaded from: classes.dex */
public class b0 extends q {

    /* renamed from: j, reason: collision with root package name */
    protected static final Object[] f28423j = new Object[0];

    /* renamed from: k, reason: collision with root package name */
    protected static final Class[] f28424k = new Class[0];

    /* renamed from: b, reason: collision with root package name */
    b0 f28425b;

    /* renamed from: c, reason: collision with root package name */
    protected Class f28426c;

    /* renamed from: d, reason: collision with root package name */
    protected String f28427d;

    /* renamed from: e, reason: collision with root package name */
    protected String f28428e;

    /* renamed from: f, reason: collision with root package name */
    protected String f28429f;

    /* renamed from: g, reason: collision with root package name */
    protected int f28430g;

    /* renamed from: h, reason: collision with root package name */
    protected m9.c f28431h;

    /* renamed from: i, reason: collision with root package name */
    Object f28432i;

    class a implements v6.d {

        /* renamed from: a, reason: collision with root package name */
        private List f28433a;

        public a(List list) {
            this.f28433a = list;
        }

        private int a(b bVar, Object obj, Object obj2) {
            boolean z10;
            boolean z11;
            try {
                if (obj.getClass().equals(b0.this.f28426c) && obj2.getClass().equals(b0.this.f28426c)) {
                    if (bVar != null) {
                        Method[] methodArr = bVar.f28435a;
                        z10 = bVar.f28437c;
                        z11 = bVar.f28436b;
                        for (int i10 = 0; i10 < methodArr.length; i10++) {
                            Method method = methodArr[i10];
                            Object[] objArr = b0.f28423j;
                            obj = method.invoke(obj, objArr);
                            obj2 = methodArr[i10].invoke(obj2, objArr);
                        }
                    } else {
                        if (!obj.getClass().isPrimitive() && (!(obj instanceof Number) || (obj instanceof BigDecimal))) {
                            z10 = false;
                            z11 = true;
                        }
                        z10 = true;
                        z11 = true;
                    }
                    if (z10) {
                        return obj instanceof Boolean ? ((Comparable) obj).compareTo(obj2) : z11 ? (int) (((Number) obj).doubleValue() - ((Number) obj2).doubleValue()) : -((int) (((Number) obj).doubleValue() - ((Number) obj2).doubleValue()));
                    }
                    if (z11) {
                        if (!(obj instanceof Date)) {
                            return obj instanceof BigDecimal ? ((BigDecimal) obj).compareTo((BigDecimal) obj2) : obj.toString().compareTo(obj2.toString());
                        }
                        if (((Date) obj).equals(obj2)) {
                            return 0;
                        }
                        return ((Date) obj).after((Date) obj2) ? 1 : -1;
                    }
                    if (!(obj instanceof Date)) {
                        return obj instanceof BigDecimal ? -((BigDecimal) obj).compareTo((BigDecimal) obj2) : -obj.toString().compareTo(obj2.toString());
                    }
                    if (((Date) obj).equals(obj2)) {
                        return 0;
                    }
                    return ((Date) obj).after((Date) obj2) ? -1 : 1;
                }
                return 1;
            } catch (Throwable th) {
                System.err.println("GXObjectColection.sort: " + th.toString());
                return 0;
            }
        }

        @Override // v6.d
        public int compare(Object obj, Object obj2) {
            if (this.f28433a.size() == 0) {
                int a10 = a(null, obj, obj2);
                if (a10 != 0) {
                    return a10;
                }
                return 0;
            }
            for (int i10 = 0; i10 < this.f28433a.size(); i10++) {
                int a11 = a((b) this.f28433a.get(i10), obj, obj2);
                if (a11 != 0) {
                    return a11;
                }
            }
            return 0;
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        public Method[] f28435a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f28436b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f28437c;

        public b(Method[] methodArr, boolean z10) {
            this.f28435a = methodArr;
            this.f28436b = z10;
            this.f28437c = methodArr[methodArr.length - 1].getReturnType().isPrimitive();
        }
    }

    public b0() {
        this.f28429f = "";
        this.f28430g = -1;
        this.f28431h = new m9.c();
    }

    private b K(String str) {
        boolean z10;
        String trim = str.trim();
        if ((trim.startsWith("[") && trim.endsWith("]")) || (trim.startsWith("(") && trim.endsWith(")"))) {
            trim = trim.substring(1, trim.length() - 1).trim();
            z10 = false;
        } else {
            z10 = true;
        }
        String str2 = trim + ".";
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i10 = str2.indexOf(46, i10 + 1);
            if (i10 == -1) {
                break;
            }
            i11++;
        }
        Method[] methodArr = new Method[i11];
        Class<?> cls = Class.forName(this.f28426c.getName());
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int indexOf = str2.indexOf(46, i13);
            String substring = str2.substring(i13, indexOf);
            int i14 = indexOf + 1;
            try {
                String name = cls.getName();
                int lastIndexOf = name.lastIndexOf(46);
                if (lastIndexOf != -1) {
                    name = name.substring(lastIndexOf + 1);
                }
                Method method = cls.getMethod("getgxTv_" + name + "_" + Character.toUpperCase(substring.charAt(0)) + substring.toLowerCase().substring(1), f28424k);
                methodArr[i12] = method;
                cls = method.getReturnType();
                i12++;
                i13 = i14;
            } catch (NoSuchMethodException e10) {
                System.err.println("Member '" + substring + "' does not exist in member list '" + str2.substring(0, str2.length() - 1) + "'");
                throw e10;
            }
        }
        return new b(methodArr, z10);
    }

    public String A(boolean z10) {
        return GetJSONObject(z10).toString();
    }

    public void B() {
        q();
    }

    public byte D(Object obj) {
        if (!super.contains(obj)) {
            obj = null;
        }
        this.f28432i = obj;
        return (byte) (this.f28432i != null ? 1 : 0);
    }

    public Object E() {
        if (this.f28432i == null) {
            try {
                this.f28432i = this.f28426c.newInstance();
            } catch (Exception e10) {
                System.err.println("[currentItem]:" + e10.toString());
            }
        }
        return this.f28432i;
    }

    @Override // s6.h
    public void FromJSONObject(m9.b bVar) {
        Object obj;
        clear();
        m9.c cVar = (m9.c) bVar;
        for (int i10 = 0; i10 < cVar.i(); i10++) {
            try {
                Object a10 = cVar.a(i10);
                Class<?>[] clsArr = new Class[0];
                Object[] objArr = new Object[0];
                Class cls = this.f28426c;
                if (cls == null) {
                    o(a10);
                } else {
                    if (cls.getSuperclass().getName().equals("com.genexus.GxSilentTrnSdt")) {
                        Class<?>[] clsArr2 = {Integer.TYPE};
                        objArr = new Object[]{new Integer(this.f28430g)};
                        clsArr = clsArr2;
                    }
                    if (s6.h.class.isAssignableFrom(this.f28426c)) {
                        obj = this.f28426c.getConstructor(clsArr).newInstance(objArr);
                        ((s6.h) obj).FromJSONObject((m9.b) a10);
                    } else {
                        obj = a10;
                    }
                    if (s6.i.class.isAssignableFrom(this.f28426c)) {
                        obj = this.f28426c.getConstructor(clsArr).newInstance(objArr);
                        ((s6.i) obj).fromJSonString(a10.toString());
                    }
                    Class cls2 = this.f28426c;
                    if (cls2 == Integer.class) {
                        obj = new Integer(cVar.d(i10));
                    } else if (cls2 == Short.class) {
                        obj = new Short((short) cVar.d(i10));
                    } else if (cls2 == Boolean.class) {
                        obj = new Boolean(cVar.b(i10));
                    } else if (cls2 == Double.class) {
                        obj = new Double(cVar.c(i10));
                    } else if (cls2 == BigDecimal.class) {
                        obj = BigDecimal.valueOf(cVar.c(i10));
                    } else if (cls2 == Long.class) {
                        obj = new Long(cVar.f(i10));
                    } else if (cls2 == Date.class) {
                        obj = l6.v.f30563k.b(cVar.g(i10));
                    } else if (cls2 == UUID.class) {
                        obj = g.r2(cVar.g(i10));
                    } else if (cls2 == String.class && (obj instanceof Number)) {
                        new String();
                        obj = String.valueOf(obj);
                    }
                    o(obj);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // s6.h, s6.i
    public Object GetJSONObject() {
        return GetJSONObject(true);
    }

    public boolean H(String str, p pVar) {
        try {
            m9.c cVar = new m9.c(str);
            this.f28431h = cVar;
            FromJSONObject(cVar);
            return true;
        } catch (m9.d e10) {
            g.g("fromjson error", e10.getMessage(), pVar);
            return false;
        }
    }

    public Class I() {
        return this.f28426c;
    }

    public int L(Object obj) {
        return super.indexOf(obj) + 1;
    }

    public int Q(short s10) {
        return L(new Short(s10));
    }

    public short R(String str, com.genexus.xml.j jVar) {
        int o22 = g.o2(str, "[", 1) + 1;
        int f12 = g.f1(str) - o22;
        if (o22 == 1 || f12 == 0) {
            throw new RuntimeException("GxSimpleCollection error: Could not read encoded array size(0)");
        }
        int o12 = (int) g.o1(g.x2(str, o22, f12));
        short t02 = jVar.t0();
        for (short s10 = 0; s10 < o12 && t02 > 0; s10 = (short) (s10 + 1)) {
            t02 = t(jVar);
            jVar.t0();
        }
        return t02;
    }

    public short S(com.genexus.xml.j jVar, String str) {
        String str2 = "";
        for (short s10 = 0; s10 <= jVar.R(); s10 = (short) (s10 + 1)) {
            if (g.t2(jVar.U(s10), "arrayType") == 0) {
                str2 = jVar.N(s10);
            }
        }
        return g.t2(str2, "") != 0 ? R(str2, jVar) : T(jVar, str, "");
    }

    public short T(com.genexus.xml.j jVar, String str, String str2) {
        String y10 = y();
        if (g.t2("", str2) == 0) {
            str2 = y10;
        }
        short t02 = (g.t2(jVar.h0(), str2) != 0 || g.t2(str, str2) == 0) ? jVar.t0() : (short) 1;
        String i02 = jVar.i0();
        if (g.t2("", str) != 0) {
            B();
        }
        while (g.t2(jVar.i0(), i02) == 0 && jVar.k0() == 1 && t02 > 0) {
            if (z() || jVar.g0() == 0 || jVar.R() > 0 || com.genexus.xml.c.class.isAssignableFrom(this.f28426c)) {
                t02 = t(jVar);
            }
            jVar.t0();
        }
        return t02;
    }

    public void U(String str) {
        if (size() == 0) {
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",", false);
        ArrayList arrayList = new ArrayList();
        int countTokens = stringTokenizer.countTokens();
        for (int i10 = 0; i10 < countTokens; i10++) {
            try {
                arrayList.add(K((String) stringTokenizer.nextElement()));
            } catch (Exception e10) {
                System.err.println("Collection sort failed: " + e10.toString());
                return;
            }
        }
        v6.a0.c(this, new a(arrayList));
    }

    public String W() {
        return Z(true);
    }

    public String Z(boolean z10) {
        return A(z10);
    }

    public void c0(boolean z10) {
        this.f28431h = new m9.c();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            x(elementAt(i10), z10);
        }
    }

    @Override // java.util.Vector
    public Object clone() {
        return super.clone();
    }

    public void e0(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        g0(kVar, str, str2, this.f28428e, this.f28429f, z10);
    }

    public void f0(com.genexus.xml.k kVar, String str, String str2, String str3, String str4) {
        g0(kVar, str, str2, str3, str4, true);
    }

    @Override // s6.i
    public boolean fromJSonString(String str) {
        return H(str, null);
    }

    public void g0(com.genexus.xml.k kVar, String str, String str2, String str3, String str4, boolean z10) {
        try {
            if (!str.trim().equals("")) {
                kVar.y(str);
                if (str2.startsWith("[*:nosend]")) {
                    str2 = str2.substring(10);
                } else {
                    kVar.p("xmlns", str2);
                }
            }
            if (str3.trim().equals("") || str3.trim().equals("internal")) {
                str3 = "item";
            }
            if (str4.startsWith("[*:nosend]")) {
                str4 = str4.substring(10);
            }
            boolean z11 = true;
            if (!str.trim().equals("") && str2.equals(str4)) {
                z11 = false;
            }
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                kVar.s(str3, it.next().toString());
                if (z11) {
                    kVar.p("xmlns", str4);
                }
            }
            if (str.trim().equals("")) {
                return;
            }
            kVar.t();
        } catch (Exception e10) {
            System.err.println("GXSimpleCollection<" + this.f28426c.getName() + "> (writexml): " + e10.toString());
        }
    }

    public short t(com.genexus.xml.j jVar) {
        try {
            add(this.f28426c.getConstructor(String.class).newInstance(jVar.m0()));
            return (short) 1;
        } catch (Exception e10) {
            PrintStream printStream = System.err;
            printStream.println("GXSimpleCollection<" + this.f28426c.getName() + "> (AddObjectInstance): " + e10.toString());
            if (!(e10 instanceof InvocationTargetException)) {
                return (short) -1;
            }
            printStream.println("Contained exception: " + ((InvocationTargetException) e10).toString());
            return (short) -1;
        }
    }

    public void x(Object obj, boolean z10) {
        m9.c cVar;
        if (obj instanceof s6.h) {
            if (obj instanceof GxSilentTrnSdt) {
                this.f28431h.n(((GxSilentTrnSdt) obj).GetJSONObject(z10));
                return;
            } else {
                cVar = this.f28431h;
                obj = ((s6.h) obj).GetJSONObject();
            }
        } else if (obj instanceof s6.i) {
            cVar = this.f28431h;
            obj = ((s6.i) obj).GetJSONObject();
        } else if (obj instanceof Date) {
            cVar = this.f28431h;
            obj = l6.v.f30563k.d((Date) obj);
        } else {
            cVar = this.f28431h;
        }
        cVar.n(obj);
    }

    public String y() {
        return this.f28427d;
    }

    public boolean z() {
        return true;
    }

    public b0(Class cls, String str, String str2) {
        this(cls, str, str2, -1);
    }

    @Override // s6.h
    public Object GetJSONObject(boolean z10) {
        c0(z10);
        return this.f28431h;
    }

    public b0(Class cls, String str, String str2, int i10) {
        this(cls, str, str2, null, i10);
    }

    public b0(Class cls, String str, String str2, Vector vector) {
        this(cls, str, str2, vector, -1);
    }

    public b0(Class cls, String str, String str2, Vector vector, int i10) {
        this.f28429f = "";
        this.f28430g = -1;
        this.f28431h = new m9.c();
        this.f28426c = cls;
        this.f28427d = str;
        this.f28428e = str;
        this.f28429f = str2;
        this.f28430g = i10;
        if (vector != null) {
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                o(it.next());
            }
        }
        this.f28425b = this;
    }
}
