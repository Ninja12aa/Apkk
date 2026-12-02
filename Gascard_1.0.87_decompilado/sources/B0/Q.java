package B0;

import B.AbstractC0025m0;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: b, reason: collision with root package name */
    public static final Y.k f431b = new Y.k(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f432a;

    public Q(Y y2) {
        this.f432a = y2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        Y.k kVar = f431b;
        Y.k kVar2 = (Y.k) kVar.get(classLoader);
        if (kVar2 == null) {
            kVar2 = new Y.k(0);
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            kVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e5) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e5);
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": make sure class name exists"), e6);
        }
    }

    public final C a(String str) {
        try {
            return (C) c(this.f432a.f475v.f400Q.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e6);
        } catch (NoSuchMethodException e7) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException(AbstractC0025m0.D("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e8);
        }
    }
}
