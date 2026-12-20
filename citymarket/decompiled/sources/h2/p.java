package h2;

import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes.dex */
public class p extends b0 {
    public p() {
    }

    @Override // h2.b0, s6.h
    public void FromJSONObject(m9.b bVar) {
        com.genexus.xml.c cVar;
        clear();
        m9.c cVar2 = (m9.c) bVar;
        for (int i10 = 0; i10 < cVar2.i(); i10++) {
            try {
                Object a10 = cVar2.a(i10);
                Class<?>[] clsArr = new Class[0];
                Object[] objArr = new Object[0];
                Class cls = this.f28426c;
                if (cls == null) {
                    cVar = (com.genexus.xml.c) a10;
                } else {
                    if (cls.getSuperclass().getName().equals("com.genexus.GxSilentTrnSdt")) {
                        Class<?>[] clsArr2 = {Integer.TYPE};
                        objArr = new Object[]{Integer.valueOf(this.f28430g)};
                        clsArr = clsArr2;
                    }
                    if (s6.h.class.isAssignableFrom(this.f28426c)) {
                        Object newInstance = this.f28426c.getConstructor(clsArr).newInstance(objArr);
                        ((s6.h) newInstance).FromJSONObject((m9.b) a10);
                        a10 = newInstance;
                    }
                    cVar = (com.genexus.xml.c) a10;
                }
                add(cVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // h2.b0
    public void g0(com.genexus.xml.k kVar, String str, String str2, String str3, String str4, boolean z10) {
        try {
            if (!str.trim().equals("")) {
                kVar.y(str);
                if (!str2.startsWith("[*:nosend]")) {
                    kVar.p("xmlns", str2);
                }
            }
            String str5 = this.f28428e;
            if (str3.trim().equals("")) {
                str3 = str5;
            }
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                ((com.genexus.xml.c) it.next()).writexml(kVar, str3, str4, z10);
            }
            if (str.trim().equals("")) {
                return;
            }
            kVar.t();
        } catch (Exception e10) {
            System.err.println("GXBaseCollection<" + this.f28426c.getName() + "> (writexml): " + e10.toString());
        }
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public boolean add(com.genexus.xml.c cVar) {
        return super.add(cVar);
    }

    public Vector i0() {
        Vector vector = new Vector();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            com.genexus.xml.c cVar = (com.genexus.xml.c) it.next();
            try {
                vector.add(cVar.getClass().getMethod("getStruct", new Class[0]).invoke(cVar, null));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return vector;
    }

    @Override // h2.b0
    public short t(com.genexus.xml.j jVar) {
        try {
            com.genexus.xml.c cVar = (com.genexus.xml.c) this.f28426c.getConstructor(new Class[0]).newInstance(new Object[0]);
            add(cVar);
            return cVar.readxml(jVar);
        } catch (Exception e10) {
            PrintStream printStream = System.err;
            printStream.println("GXBaseCollection<" + this.f28426c.getName() + "> (AddObjectInstance): " + e10.toString());
            if (!(e10 instanceof InvocationTargetException)) {
                return (short) -1;
            }
            printStream.println("Contained exception: " + ((InvocationTargetException) e10).toString());
            return (short) -1;
        }
    }

    @Override // h2.b0
    public boolean z() {
        return false;
    }

    public p(Class cls, String str, String str2, int i10) {
        this(cls, str, str2, null, i10);
    }

    public p(Class cls, String str, String str2, Vector vector, int i10) {
        this.f28426c = cls;
        this.f28427d = str;
        this.f28428e = str;
        this.f28429f = str2;
        this.f28430g = i10;
    }
}
