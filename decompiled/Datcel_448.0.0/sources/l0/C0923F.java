package l0;

import java.lang.reflect.InvocationTargetException;
import x.C1432j;

/* renamed from: l0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0923F {

    /* renamed from: b, reason: collision with root package name */
    public static final C1432j f13746b = new C1432j(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0930M f13747a;

    public C0923F(C0930M c0930m) {
        this.f13747a = c0930m;
    }

    public static Class b(String str, ClassLoader classLoader) {
        C1432j c1432j = f13746b;
        C1432j c1432j2 = (C1432j) c1432j.get(classLoader);
        if (c1432j2 == null) {
            c1432j2 = new C1432j(0);
            c1432j.put(classLoader, c1432j2);
        }
        Class cls = (Class) c1432j2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1432j2.put(str, cls2);
        return cls2;
    }

    public static Class c(String str, ClassLoader classLoader) {
        try {
            return b(str, classLoader);
        } catch (ClassCastException e9) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e9);
        } catch (ClassNotFoundException e10) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": make sure class name exists"), e10);
        }
    }

    public final AbstractComponentCallbacksC0965x a(String str) {
        try {
            return (AbstractComponentCallbacksC0965x) c(str, this.f13747a.f13790w.f14014c.getClassLoader()).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IllegalAccessException e9) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e9);
        } catch (InstantiationException e10) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (NoSuchMethodException e11) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e11);
        } catch (InvocationTargetException e12) {
            throw new B6.b(B2.v.k("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e12);
        }
    }
}
