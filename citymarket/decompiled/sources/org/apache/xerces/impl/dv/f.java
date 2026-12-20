package org.apache.xerces.impl.dv;

/* loaded from: classes3.dex */
public abstract class f {
    public static final f a() {
        b("org.apache.xerces.impl.dv.xs.SchemaDVFactoryImpl");
        return null;
    }

    public static final f b(String str) {
        try {
            android.support.v4.media.session.b.a(ObjectFactory.newInstance(str, ObjectFactory.findClassLoader(), true));
            return null;
        } catch (ClassCastException unused) {
            throw new b("Schema factory class " + str + " does not extend from SchemaDVFactory.");
        }
    }
}
