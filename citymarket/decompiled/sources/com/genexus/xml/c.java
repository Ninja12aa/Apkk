package com.genexus.xml;

import com.genexus.GxSilentTrnSdt;
import com.google.maps.android.BuildConfig;
import h2.b0;
import h2.k0;
import h2.p;
import h2.s0;
import h2.u0;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import l6.v;
import v6.n;

/* loaded from: classes.dex */
public abstract class c implements Cloneable, Serializable, s6.h, s6.i {
    private static final String GET_METHOD_NAME = "getgxTv_";
    private static final String SET_METHOD_NAME = "setgxTv_";
    protected String arrayItemName;
    private transient ConcurrentHashMap<String, Method> classMethods;
    protected transient u0 context;
    protected boolean isArrayObject;
    private m9.c jsonArr;
    private m9.e jsonObj;
    protected transient int remoteHandle;
    protected String soapHeaderRaw;
    protected String type;
    public static s0 localUtil = new s0('.', "MDY", "24", 40, "eng");
    private static transient ConcurrentHashMap<String, ConcurrentHashMap<String, Method>> classesCacheMethods = new ConcurrentHashMap<>();
    private static transient ConcurrentHashMap<String, String> toLowerCacheMethods = new ConcurrentHashMap<>();

    public c(int i10, u0 u0Var, String str) {
        this.jsonObj = new m9.e();
        this.jsonArr = new m9.c();
        this.isArrayObject = false;
        this.remoteHandle = i10;
        this.context = u0Var;
        this.type = str;
        initialize();
    }

    private void g(m9.c cVar, b0 b0Var) {
        try {
            b0Var.clear();
            for (int i10 = 0; i10 < cVar.i(); i10++) {
                Object a10 = cVar.a(i10);
                if (!(a10 instanceof m9.e) && b0Var.z()) {
                    if (b0Var.I() == BigDecimal.class) {
                        a10 = h2.k.f(cVar.g(i10));
                    }
                    b0Var.m(a10);
                }
                Class I = b0Var.I();
                s6.h hVar = (s6.h) (GxSilentTrnSdt.class.isAssignableFrom(I) ? I.getConstructor(Integer.TYPE).newInstance(new Integer(-1)) : I.getConstructor(v.f30554b.c()).newInstance(this.context));
                hVar.FromJSONObject((m9.b) a10);
                b0Var.m(hVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private Object h(Object obj, Class cls) {
        if (!cls.getName().equals("java.util.Date")) {
            return h2.g.R(obj, cls);
        }
        if (obj.toString().equals(BuildConfig.TRAVIS)) {
            return null;
        }
        return localUtil.ctot(obj.toString(), 0);
    }

    private Iterator i(Iterator it) {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        while (it.hasNext()) {
            String str = (String) it.next();
            String jsonMap = getJsonMap(str);
            String A = h2.g.A(getClass());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(GET_METHOD_NAME);
            sb2.append(A);
            sb2.append("_");
            if (jsonMap == null) {
                jsonMap = str;
            }
            sb2.append(jsonMap);
            Method j10 = j(sb2.toString());
            if (str.endsWith("_N") || (j10 != null && j10.getName().startsWith(GET_METHOD_NAME) && j10.isAnnotationPresent(k0.class))) {
                vector2.add(str);
            } else {
                vector.add(str);
            }
        }
        if (vector2.size() > 0) {
            vector.addAll(vector2);
        }
        return vector.iterator();
    }

    private Method j(String str) {
        String str2 = toLowerCacheMethods.get(str);
        if (str2 == null) {
            str2 = str.toLowerCase();
            toLowerCacheMethods.put(str, str2);
        }
        if (this.classMethods == null) {
            this.classMethods = classesCacheMethods.get(getClass().getName());
        }
        if (this.classMethods == null) {
            this.classMethods = new ConcurrentHashMap<>();
            Class<?> cls = getClass();
            Method[] methods = cls.getMethods();
            for (int i10 = 0; i10 < methods.length; i10++) {
                this.classMethods.put(methods[i10].getName().toLowerCase(), methods[i10]);
            }
            classesCacheMethods.put(cls.getName(), this.classMethods);
        }
        return this.classMethods.get(str2);
    }

    public void AddObjectProperty(String str, double d10) {
        AddObjectProperty(str, (Object) new Double(d10), true);
    }

    @Override // s6.h
    public void FromJSONObject(m9.b bVar) {
        String A = h2.g.A(getClass());
        int i10 = 1;
        if (this.isArrayObject) {
            String jsonMap = getJsonMap(this.arrayItemName);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(SET_METHOD_NAME);
            sb2.append(A);
            sb2.append("_");
            sb2.append(jsonMap != null ? jsonMap : this.arrayItemName);
            Method j10 = j(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(GET_METHOD_NAME);
            sb3.append(A);
            sb3.append("_");
            if (jsonMap == null) {
                jsonMap = this.arrayItemName;
            }
            sb3.append(jsonMap);
            Method j11 = j(sb3.toString());
            if (j10 == null || j11 == null) {
                return;
            }
            try {
                if (b0.class.isAssignableFrom(j10.getParameterTypes()[0])) {
                    b0 b0Var = (b0) j11.invoke(this, new Object[0]);
                    b0Var.B();
                    g((m9.c) bVar, b0Var);
                    j10.invoke(this, b0Var);
                    return;
                }
                return;
            } catch (ClassCastException unused) {
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        Iterator i11 = i(((m9.e) bVar).g());
        while (i11.hasNext()) {
            String str = (String) i11.next();
            String jsonMap2 = getJsonMap(str);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(SET_METHOD_NAME);
            sb4.append(A);
            sb4.append("_");
            sb4.append(jsonMap2 != null ? jsonMap2 : str);
            Method j12 = j(sb4.toString());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(GET_METHOD_NAME);
            sb5.append(A);
            sb5.append("_");
            if (jsonMap2 == null) {
                jsonMap2 = str;
            }
            sb5.append(jsonMap2);
            Method j13 = j(sb5.toString());
            if (j12 != null && j13 != null) {
                Class<?> cls = j12.getParameterTypes()[0];
                try {
                    Object b10 = ((m9.e) bVar).b(str);
                    if (b0.class.isAssignableFrom(cls)) {
                        b0 b0Var2 = (b0) j13.invoke(this, new Object[0]);
                        b0Var2.B();
                        if (b10 instanceof m9.c) {
                            g((m9.c) b10, b0Var2);
                            Object[] objArr = new Object[i10];
                            objArr[0] = b0Var2;
                            j12.invoke(this, objArr);
                        }
                    } else if (s6.h.class.isAssignableFrom(cls)) {
                        Class<?>[] clsArr = new Class[i10];
                        clsArr[0] = v.f30554b.c();
                        Constructor<?> constructor = cls.getConstructor(clsArr);
                        Object[] objArr2 = new Object[i10];
                        objArr2[0] = this.context;
                        s6.h hVar = (s6.h) constructor.newInstance(objArr2);
                        hVar.FromJSONObject((m9.e) b10);
                        Object[] objArr3 = new Object[i10];
                        objArr3[0] = hVar;
                        j12.invoke(this, objArr3);
                    } else {
                        if (j13.getName().startsWith(GET_METHOD_NAME)) {
                            try {
                                try {
                                    if (j13.isAnnotationPresent(k0.class)) {
                                        if (!((m9.e) bVar).f(str + "_GXI") && b10 != null) {
                                            if (b10.getClass().equals(String.class) && ((String) b10).startsWith("gxformdataref:")) {
                                                String replace = ((String) b10).replace("gxformdataref:", "");
                                                Method j14 = j(SET_METHOD_NAME + A + "_" + str + "_setblob");
                                                b10 = this.context.e(replace);
                                                if (j14 != null) {
                                                    j14.invoke(this, b10, this.context.f(replace), this.context.g(replace));
                                                }
                                            } else if (!b10.equals("")) {
                                                Method j15 = j(SET_METHOD_NAME + A + "_" + str + "_gxi");
                                                if (j15 != null) {
                                                    j15.invoke(this, "");
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    i10 = 1;
                                    e.printStackTrace();
                                }
                            } catch (ClassCastException unused2) {
                            }
                        }
                        if (cls != null) {
                            try {
                                Object h10 = h(b10, cls);
                                if (h10 != null) {
                                    i10 = 1;
                                    j12.invoke(this, h10);
                                }
                            } catch (ClassCastException unused3) {
                                i10 = 1;
                            }
                        }
                        i10 = 1;
                    }
                } catch (ClassCastException unused4) {
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }
    }

    @Override // s6.h, s6.i
    public Object GetJSONObject() {
        return GetJSONObject(true);
    }

    public boolean IsDirty(String str) {
        return false;
    }

    public String ToJavascriptSource() {
        return ToJavascriptSource(true);
    }

    protected void addExternalSoapHandler(String str, Object obj) {
        l6.d dVar = v.f30553a;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public boolean fromJSonFile(k6.d dVar) {
        return fromJSonString(dVar.a(""));
    }

    @Override // s6.i
    public boolean fromJSonString(String str) {
        return fromJSonString(str, null);
    }

    public boolean fromxml(String str) {
        return fromxml(str, "");
    }

    public boolean fromxmlfile(k6.d dVar) {
        return fromxml(dVar.a(""));
    }

    public abstract String getJsonMap(String str);

    public n getStateAttributes() {
        return null;
    }

    public abstract void initialize();

    public boolean isVisitorStrategy(boolean z10) {
        return false;
    }

    public short readxml(j jVar) {
        return readxml(jVar, "");
    }

    public void setSoapheadersraw(String str) {
        this.soapHeaderRaw = str;
    }

    public String toJSonString() {
        return toJSonString(true);
    }

    public void tojson() {
    }

    public String toxml(String str, String str2) {
        return toxml(false, str, str2);
    }

    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (h2.g.t2(h2.g.e1(str2, 10), "[*:nosend]") == 0) {
            str2 = h2.g.W1(str2, h2.g.f1(str2) - 10);
        }
        kVar.v(toxml(false, z10, str, str2));
    }

    public c(u0 u0Var, String str) {
        this(-1, u0Var, str);
    }

    public void AddObjectProperty(String str, double d10, boolean z10) {
        AddObjectProperty(str, new Double(d10), z10);
    }

    @Override // s6.h
    public Object GetJSONObject(boolean z10) {
        return GetJSONObject(z10, true);
    }

    public String ToJavascriptSource(boolean z10) {
        return GetJSONObject(z10).toString();
    }

    public boolean fromJSonFile(k6.d dVar, p pVar) {
        return fromJSonString(dVar.a(""), pVar);
    }

    public boolean fromJSonString(String str, p pVar) {
        try {
            m9.e eVar = new m9.e(str);
            this.jsonObj = eVar;
            FromJSONObject(eVar);
            return true;
        } catch (m9.d | Exception e10) {
            h2.g.g("fromxml error", e10.getMessage(), pVar);
            return false;
        }
    }

    public boolean fromxml(String str, p pVar, String str2) {
        try {
            j jVar = new j();
            jVar.r0(str);
            jVar.t0();
            short readxml = readxml(jVar, str2);
            jVar.n();
            if (readxml > 0) {
                return true;
            }
            h2.g.g(String.valueOf((int) jVar.e0()), jVar.f0(), pVar);
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            h2.g.g("fromxml error", e10.getMessage(), pVar);
            return false;
        }
    }

    public boolean fromxmlfile(k6.d dVar, p pVar, String str) {
        return fromxml(dVar.a(""), pVar, str);
    }

    public short readxml(j jVar, String str) {
        try {
            fromxml(jVar.v0(), str);
            return (short) 1;
        } catch (Exception e10) {
            System.err.println("readxml error: " + e10.toString());
            return (short) -1;
        }
    }

    public String toJSonString(boolean z10) {
        return ToJavascriptSource(z10);
    }

    public void tojson(boolean z10, boolean z11) {
        tojson();
    }

    public String toxml(boolean z10, String str, String str2) {
        return toxml(z10, true, str, str2);
    }

    public void AddObjectProperty(String str, int i10) {
        AddObjectProperty(str, (Object) new Integer(i10), true);
    }

    public Object GetJSONObject(boolean z10, boolean z11) {
        this.jsonObj = new m9.e();
        tojson(z10, z11);
        return this.isArrayObject ? this.jsonArr : this.jsonObj;
    }

    public boolean fromxml(String str, String str2) {
        return fromxml(str, null, "");
    }

    public String toJSonString(boolean z10, boolean z11) {
        return GetJSONObject(z10, z11).toString();
    }

    public String toxml(boolean z10, boolean z11, String str, String str2) {
        k kVar = new k();
        kVar.k();
        if (z10) {
            kVar.w("UTF-8");
        }
        writexml(kVar, str, str2, z11);
        kVar.f();
        return kVar.j();
    }

    public void AddObjectProperty(String str, int i10, boolean z10) {
        AddObjectProperty(str, new Integer(i10), z10);
    }

    public void AddObjectProperty(String str, Object obj) {
        AddObjectProperty(str, obj, true, true);
    }

    public void AddObjectProperty(String str, Object obj, boolean z10) {
        AddObjectProperty(str, obj, z10, true);
    }

    public void AddObjectProperty(String str, Object obj, boolean z10, boolean z11) {
        try {
            if (obj instanceof s6.h) {
                if (obj instanceof GxSilentTrnSdt) {
                    this.jsonObj.k(str, ((GxSilentTrnSdt) obj).GetJSONObject(z10, z11));
                } else if (this.isArrayObject) {
                    this.jsonArr = (m9.c) ((s6.h) obj).GetJSONObject(z10);
                } else {
                    this.jsonObj.k(str, ((s6.h) obj).GetJSONObject(z10));
                }
            } else if (!(this instanceof GxSilentTrnSdt) || z11 || (!z11 && IsDirty(str))) {
                this.jsonObj.k(str, obj);
            }
        } catch (m9.d unused) {
        }
    }

    public void AddObjectProperty(String str, short s10) {
        AddObjectProperty(str, (Object) new Short(s10), true);
    }

    public void AddObjectProperty(String str, short s10, boolean z10) {
        AddObjectProperty(str, new Short(s10), z10);
    }

    public void AddObjectProperty(String str, boolean z10) {
        AddObjectProperty(str, (Object) new Boolean(z10), true);
    }

    public void AddObjectProperty(String str, boolean z10, boolean z11) {
        AddObjectProperty(str, new Boolean(z10), z11);
    }
}
