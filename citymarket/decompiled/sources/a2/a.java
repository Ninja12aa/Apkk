package a2;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(Class cls) {
        try {
            if (cls == null) {
                System.err.println("Class not provided to getDefaultInstance().");
                return null;
            }
            Constructor constructor = cls.getConstructor(new Class[0]);
            if (constructor != null) {
                return constructor.newInstance(new Object[0]);
            }
            System.err.println(String.format("Class '%s' does not have a default constructor.", cls.getName()));
            return null;
        } catch (ExceptionInInitializerError e10) {
            e = e10;
            if (cls != null) {
                System.err.println(String.format("Exception creating instance of class '%s' by reflection.", cls.getName()));
            }
            System.err.println(e.getMessage());
            return null;
        } catch (IllegalAccessException e11) {
            e = e11;
            if (cls != null) {
            }
            System.err.println(e.getMessage());
            return null;
        } catch (IllegalArgumentException e12) {
            e = e12;
            if (cls != null) {
            }
            System.err.println(e.getMessage());
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            if (cls != null) {
            }
            System.err.println(e.getMessage());
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            if (cls != null) {
            }
            System.err.println(e.getMessage());
            return null;
        } catch (InvocationTargetException e15) {
            e = e15;
            if (cls != null) {
            }
            System.err.println(e.getMessage());
            return null;
        }
    }

    public static Object b(String str, String str2, String str3, Object[] objArr) {
        Class e10 = e(str2);
        if (e10 == null) {
            return null;
        }
        Object a10 = a(e10);
        Method f10 = f(e10, str3, objArr);
        if (a10 == null || f10 == null) {
            return null;
        }
        return d(a10, f10, objArr);
    }

    public static Object c(String str, String str2, String str3, Object[] objArr) {
        Method f10;
        Class e10 = e(str2);
        if (e10 == null || (f10 = f(e10, str3, objArr)) == null) {
            return null;
        }
        return d(null, f10, objArr);
    }

    public static Object d(Object obj, Method method, Object[] objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(String.format("An illegal access when trying to access method '%s", method.getName()), e10.getCause());
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(String.format("Exception was thrown by method '%s'", method.getName()), e11.getCause());
        }
    }

    public static Class e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            System.err.println(String.format("Class '%s' could not be loaded via reflection.", str));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Method f(Class cls, String str, Object[] objArr) {
        Class<?>[] clsArr;
        try {
            if (cls == null) {
                System.err.println("Class not provided to getMethod().");
                return null;
            }
            if (objArr == null || objArr.length <= 0) {
                clsArr = null;
            } else {
                clsArr = new Class[objArr.length];
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    clsArr[i10] = objArr[i10].getClass();
                }
            }
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            e = e10;
            if (cls != null) {
                for (Method method : cls.getMethods()) {
                    if (str.equals(method.getName())) {
                        for (int i11 = 0; i11 < objArr.length; i11++) {
                            if (!method.getParameterTypes()[i11].isAssignableFrom(objArr[i11].getClass())) {
                                break;
                            }
                        }
                        return method;
                    }
                }
            }
            if (str != null) {
                System.err.println(String.format("Exception creating instance of method '%s' by reflection.", str));
            }
            System.err.println(e.getMessage());
            return null;
        } catch (SecurityException e11) {
            e = e11;
            if (cls != null) {
            }
            if (str != null) {
            }
            System.err.println(e.getMessage());
            return null;
        }
    }
}
