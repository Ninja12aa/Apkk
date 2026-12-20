package org.apache.xerces.impl.dv;

/* loaded from: classes3.dex */
public abstract class a {
    private static final String DEFAULT_FACTORY_CLASS = "org.apache.xerces.impl.dv.dtd.DTDDVFactoryImpl";

    protected a() {
    }

    public static final a getInstance() {
        return getInstance(DEFAULT_FACTORY_CLASS);
    }

    public abstract d getBuiltInDV(String str);

    public static final a getInstance(String str) {
        try {
            return (a) ObjectFactory.newInstance(str, ObjectFactory.findClassLoader(), true);
        } catch (ClassCastException unused) {
            throw new b("DTD factory class " + str + " does not extend from DTDDVFactory.");
        }
    }
}
