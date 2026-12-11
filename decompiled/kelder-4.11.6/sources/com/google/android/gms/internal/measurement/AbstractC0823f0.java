package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import B.C0009c0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0823f0 implements X6 {

    /* renamed from: S, reason: collision with root package name */
    public static final C0009c0 f7315S = new C0009c0("Phenotype.API", new H2.d(4), new W2.u(2));

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static C0783b0 c() {
        ClassLoader classLoader = AbstractC0823f0.class.getClassLoader();
        if (C0783b0.class.equals(C0783b0.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0]) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e6) {
                    throw new IllegalStateException(e6);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new AbstractC0823f0[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e7) {
                    Logger.getLogger(AbstractC0773a0.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(C0783b0.class.getSimpleName()), (Throwable) e7);
                }
            }
            if (arrayList.size() == 1) {
                return (C0783b0) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (C0783b0) C0783b0.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e8) {
                throw new IllegalStateException(e8);
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final InputStream d(W6 w6) {
        C0840g7 a3 = w6.f7176a.a(w6.f7179d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a3);
        ArrayList arrayList2 = w6.f7178c;
        if (!arrayList2.isEmpty()) {
            int i5 = U6.f7143T;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
            U6 u6 = !arrayList3.isEmpty() ? new U6(a3, arrayList3) : null;
            if (u6 != null) {
                arrayList.add(u6);
            }
        }
        Iterator it2 = w6.f7177b.iterator();
        if (!it2.hasNext()) {
            Collections.reverse(arrayList);
            return (InputStream) arrayList.get(0);
        }
        if (it2.next() != null) {
            throw new ClassCastException();
        }
        throw null;
    }

    public static boolean e(byte b2) {
        return b2 > -65;
    }
}
