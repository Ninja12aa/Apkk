package androidx.lifecycle;

import O2.U7;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0725x {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f6063a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f6064b = new HashMap();

    public static void a(Constructor constructor, InterfaceC0721t interfaceC0721t) {
        try {
            G5.i.e("{\n            constructo…tance(`object`)\n        }", constructor.newInstance(interfaceC0721t));
            throw new ClassCastException();
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static int b(Class cls) {
        Constructor<?> constructor;
        boolean z3;
        boolean z4;
        boolean z6;
        String str;
        HashMap hashMap = f6063a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i6 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r32 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (r32 != null) {
                    str = r32.getName();
                } else {
                    str = "";
                }
                G5.i.e("fullPackage", str);
                if (str.length() != 0) {
                    G5.i.e("name", canonicalName);
                    canonicalName = canonicalName.substring(str.length() + 1);
                    G5.i.e("this as java.lang.String).substring(startIndex)", canonicalName);
                }
                G5.i.e("if (fullPackage.isEmpty(…g(fullPackage.length + 1)", canonicalName);
                String concat = O5.p.f(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (str.length() != 0) {
                    concat = str + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e5) {
                throw new RuntimeException(e5);
            }
            HashMap hashMap2 = f6064b;
            if (constructor != null) {
                hashMap2.put(cls, U7.a(constructor));
            } else {
                C0706d c0706d = C0706d.f6042c;
                HashMap hashMap3 = c0706d.f6044b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z3 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 < length) {
                                if (((F) declaredMethods[i7].getAnnotation(F.class)) != null) {
                                    c0706d.a(cls, declaredMethods);
                                    z3 = true;
                                    break;
                                }
                                i7++;
                            } else {
                                hashMap3.put(cls, Boolean.FALSE);
                                z3 = false;
                                break;
                            }
                        }
                    } catch (NoClassDefFoundError e6) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
                    }
                }
                if (!z3) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && InterfaceC0721t.class.isAssignableFrom(superclass)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        G5.i.e("superclass", superclass);
                        if (b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            G5.i.c(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class<?>[] interfaces = cls.getInterfaces();
                    G5.i.e("klass.interfaces", interfaces);
                    int length2 = interfaces.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 < length2) {
                            Class<?> cls2 = interfaces[i8];
                            if (cls2 != null && InterfaceC0721t.class.isAssignableFrom(cls2)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                G5.i.e("intrface", cls2);
                                if (b(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                G5.i.c(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                            i8++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i6 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i6));
        return i6;
    }
}
