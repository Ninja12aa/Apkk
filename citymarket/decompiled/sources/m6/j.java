package m6;

import h2.u0;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static Class[] f31132a;

    /* renamed from: b, reason: collision with root package name */
    private static Class[] f31133b;

    static {
        Class cls = Integer.TYPE;
        f31132a = new Class[]{cls};
        f31133b = new Class[]{cls, l6.v.f30554b.c()};
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(u0 u0Var, int i10, Class cls, String str, Object[] objArr) {
        boolean[] zArr;
        Class cls2;
        Class<?> cls3;
        Method method;
        Class<?> cls4;
        boolean[] zArr2;
        Class cls5;
        Method method2;
        Class<?>[] clsArr;
        int i11;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        boolean[] zArr3;
        Class<?>[] clsArr2;
        Object[] objArr2 = new Object[objArr.length];
        boolean[] zArr4 = new boolean[objArr.length];
        Class c10 = c(cls.getClassLoader(), str, Boolean.TRUE);
        Method[] methods = c10.getMethods();
        boolean z10 = false;
        int i12 = 0;
        while (true) {
            boolean z11 = true;
            if (i12 >= methods.length) {
                zArr = zArr4;
                cls2 = c10;
                cls3 = null;
                method = null;
                cls4 = null;
                break;
            }
            Method method3 = methods[i12];
            if (method3.getName().equalsIgnoreCase("execute")) {
                Class<?>[] parameterTypes = method3.getParameterTypes();
                if (parameterTypes.length == objArr.length) {
                    int i13 = 0;
                    cls3 = null;
                    cls4 = null;
                    while (i13 < parameterTypes.length) {
                        cls3 = objArr[i13].getClass();
                        zArr4[i13] = z10;
                        if (parameterTypes[i13].equals(cls3) || parameterTypes[i13].isAssignableFrom(cls3)) {
                            zArr2 = zArr4;
                            cls5 = c10;
                            method2 = method3;
                            clsArr = parameterTypes;
                            objArr2[i13] = objArr[i13];
                        } else {
                            boolean isArray = parameterTypes[i13].isArray();
                            Class<?> componentType = isArray ? parameterTypes[i13].getComponentType() : parameterTypes[i13];
                            boolean isArray2 = cls3.isArray();
                            if (isArray2) {
                                cls3 = cls3.getComponentType();
                                i11 = Array.getLength(objArr[i13]);
                            } else {
                                i11 = 1;
                            }
                            if (isArray) {
                                zArr4[i13] = z11;
                            }
                            if (!componentType.equals(cls3)) {
                                if (isArray) {
                                    int b10 = b(componentType);
                                    if (b10 != 40) {
                                        switch (b10) {
                                            case 1:
                                                objArr2[i13] = new byte[i11];
                                                break;
                                            case 2:
                                                objArr2[i13] = new char[i11];
                                                break;
                                            case 3:
                                                objArr2[i13] = new short[i11];
                                                break;
                                            case 4:
                                                objArr2[i13] = new int[i11];
                                                break;
                                            case 5:
                                                objArr2[i13] = new long[i11];
                                                break;
                                            case 6:
                                                objArr2[i13] = new float[i11];
                                                break;
                                            case 7:
                                                objArr2[i13] = new double[i11];
                                                break;
                                        }
                                    } else {
                                        objArr2[i13] = new BigDecimal[i11];
                                    }
                                }
                                int i14 = i11 - 1;
                                while (i14 >= 0) {
                                    boolean isAssignableFrom = componentType.isAssignableFrom(BigDecimal.class);
                                    if (componentType.isPrimitive() || isAssignableFrom) {
                                        double d10 = -1.0d;
                                        if (cls3.isPrimitive()) {
                                            if (isArray2) {
                                                d10 = Array.getDouble(objArr[i13], i14);
                                            }
                                        } else if (cls3.isAssignableFrom(BigDecimal.class)) {
                                            if (isArray2) {
                                                if (isAssignableFrom) {
                                                    bigDecimal2 = ((BigDecimal[]) objArr[i13])[i14];
                                                    zArr3 = zArr4;
                                                    double d11 = d10;
                                                    Class cls6 = c10;
                                                    Method method4 = method3;
                                                    if (isArray) {
                                                        int b11 = b(componentType);
                                                        clsArr2 = parameterTypes;
                                                        if (b11 != 40) {
                                                            switch (b11) {
                                                                case 1:
                                                                    ((byte[]) objArr2[i13])[i14] = (byte) d11;
                                                                    break;
                                                                case 2:
                                                                    ((char[]) objArr2[i13])[i14] = (char) d11;
                                                                    break;
                                                                case 3:
                                                                    ((short[]) objArr2[i13])[i14] = (short) d11;
                                                                    break;
                                                                case 4:
                                                                    ((int[]) objArr2[i13])[i14] = (int) d11;
                                                                    break;
                                                                case 5:
                                                                    ((long[]) objArr2[i13])[i14] = (long) d11;
                                                                    break;
                                                                case 6:
                                                                    ((float[]) objArr2[i13])[i14] = (float) d11;
                                                                    break;
                                                                case 7:
                                                                    ((double[]) objArr2[i13])[i14] = d11;
                                                                    break;
                                                            }
                                                        } else if (cls3.isAssignableFrom(BigDecimal.class)) {
                                                            ((BigDecimal[]) objArr2[i13])[i14] = bigDecimal2;
                                                        } else {
                                                            ((BigDecimal[]) objArr2[i13])[i14] = new BigDecimal(d11);
                                                        }
                                                    } else {
                                                        clsArr2 = parameterTypes;
                                                        int b12 = b(componentType);
                                                        if (b12 != 40) {
                                                            switch (b12) {
                                                                case 1:
                                                                    objArr2[i13] = new Byte((byte) d11);
                                                                    break;
                                                                case 2:
                                                                    objArr2[i13] = new Character((char) d11);
                                                                    break;
                                                                case 3:
                                                                    objArr2[i13] = new Short((short) d11);
                                                                    break;
                                                                case 4:
                                                                    objArr2[i13] = new Integer((int) d11);
                                                                    break;
                                                                case 5:
                                                                    objArr2[i13] = new Long((long) d11);
                                                                    break;
                                                                case 6:
                                                                    objArr2[i13] = new Float((float) d11);
                                                                    break;
                                                                case 7:
                                                                    objArr2[i13] = new Double(d11);
                                                                    break;
                                                                case 8:
                                                                    objArr2[i13] = new Boolean(d11 != 0.0d);
                                                                    break;
                                                            }
                                                        } else if (cls3.isAssignableFrom(BigDecimal.class)) {
                                                            objArr2[i13] = bigDecimal2;
                                                        } else {
                                                            objArr2[i13] = new BigDecimal(d11);
                                                        }
                                                    }
                                                    i14--;
                                                    zArr4 = zArr3;
                                                    c10 = cls6;
                                                    method3 = method4;
                                                    parameterTypes = clsArr2;
                                                } else {
                                                    bigDecimal = ((BigDecimal[]) objArr[i13])[i14];
                                                    d10 = bigDecimal.doubleValue();
                                                }
                                            } else if (isAssignableFrom) {
                                                bigDecimal2 = (BigDecimal) objArr[i13];
                                                zArr3 = zArr4;
                                                double d112 = d10;
                                                Class cls62 = c10;
                                                Method method42 = method3;
                                                if (isArray) {
                                                }
                                                i14--;
                                                zArr4 = zArr3;
                                                c10 = cls62;
                                                method3 = method42;
                                                parameterTypes = clsArr2;
                                            } else {
                                                bigDecimal = (BigDecimal) objArr[i13];
                                                d10 = bigDecimal.doubleValue();
                                            }
                                        } else if (cls3.isAssignableFrom(Byte.class) || cls3.isAssignableFrom(Character.class) || cls3.isAssignableFrom(Short.class) || cls3.isAssignableFrom(Integer.class) || cls3.isAssignableFrom(Long.class) || cls3.isAssignableFrom(Float.class) || cls3.isAssignableFrom(Double.class)) {
                                            d10 = Double.valueOf(objArr[i13].toString()).doubleValue();
                                        } else if (cls3.isAssignableFrom(Boolean.class)) {
                                            d10 = ((Boolean) objArr[i13]).booleanValue() ? 1.0d : 0.0d;
                                        }
                                        zArr3 = zArr4;
                                        bigDecimal2 = null;
                                        double d1122 = d10;
                                        Class cls622 = c10;
                                        Method method422 = method3;
                                        if (isArray) {
                                        }
                                        i14--;
                                        zArr4 = zArr3;
                                        c10 = cls622;
                                        method3 = method422;
                                        parameterTypes = clsArr2;
                                    }
                                    zArr = zArr4;
                                    cls2 = c10;
                                    cls4 = componentType;
                                    method = null;
                                }
                            } else if (isArray) {
                                Object newInstance = Array.newInstance(componentType, i11);
                                objArr2[i13] = newInstance;
                                if (isArray2) {
                                    for (int i15 = i11 - 1; i15 >= 0; i15--) {
                                        Array.set(objArr2[i13], i15, ((Object[]) objArr[i13])[i15]);
                                    }
                                } else {
                                    Array.set(newInstance, z10 ? 1 : 0, objArr[i13]);
                                }
                            } else if (isArray2) {
                                objArr2[i13] = Array.get(objArr[i13], z10 ? 1 : 0);
                            } else {
                                objArr2[i13] = objArr[i13];
                            }
                            zArr2 = zArr4;
                            cls5 = c10;
                            method2 = method3;
                            clsArr = parameterTypes;
                            cls3.isArray();
                            cls4 = componentType;
                        }
                        i13++;
                        zArr4 = zArr2;
                        c10 = cls5;
                        method3 = method2;
                        parameterTypes = clsArr;
                        z10 = false;
                        z11 = true;
                    }
                    zArr = zArr4;
                    cls2 = c10;
                    method = method3;
                }
            }
            i12++;
        }
        if (method == null) {
            if (cls3 == null || cls4 == null) {
                throw new RuntimeException("NoSuchMethodException Can't execute dynamic call " + str);
            }
            throw new RuntimeException("InvalidArguments: Can't execute dynamic call " + str + " - source argument(" + cls3.toString() + ") not compatible with expected function argument (" + cls4.toString() + ")");
        }
        try {
            method.invoke(cls2.getConstructor(f31133b).newInstance(new Integer(i10), u0Var), objArr2);
            d(objArr, objArr2, zArr);
            return true;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("IllegalAccessException Can't execute dynamic call " + str + " - " + e10.getMessage());
        } catch (InstantiationException e11) {
            throw new RuntimeException("InstantiationException Can't execute dynamic call " + str + e11.getMessage());
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("NoSuchMethodException Can't execute dynamic call " + str + " - " + e12.getMessage());
        } catch (InvocationTargetException e13) {
            throw new RuntimeException("java.lang.reflect.InvocationTargetException Can't execute dynamic call " + str + " - " + e13.getTargetException().getMessage(), e13);
        }
    }

    protected static int b(Class cls) {
        if (cls.isAssignableFrom(Byte.class) || cls.isAssignableFrom(Byte.TYPE)) {
            return 1;
        }
        if (cls.isAssignableFrom(Character.class) || cls.isAssignableFrom(Character.TYPE)) {
            return 2;
        }
        if (cls.isAssignableFrom(Short.class) || cls.isAssignableFrom(Short.TYPE)) {
            return 3;
        }
        if (cls.isAssignableFrom(Integer.class) || cls.isAssignableFrom(Integer.TYPE)) {
            return 4;
        }
        if (cls.isAssignableFrom(Long.class) || cls.isAssignableFrom(Long.TYPE)) {
            return 5;
        }
        if (cls.isAssignableFrom(Float.class) || cls.isAssignableFrom(Float.TYPE)) {
            return 6;
        }
        if (cls.isAssignableFrom(Double.class) || cls.isAssignableFrom(Double.TYPE)) {
            return 7;
        }
        if (cls.isAssignableFrom(BigDecimal.class)) {
            return 40;
        }
        return (cls.isAssignableFrom(Boolean.class) || cls.isAssignableFrom(Boolean.TYPE)) ? 8 : -1;
    }

    public static Class c(ClassLoader classLoader, String str, Boolean bool) {
        try {
            return classLoader == null ? Class.forName(str) : classLoader.loadClass(str);
        } catch (ClassNotFoundException e10) {
            if (!bool.booleanValue()) {
                return null;
            }
            throw new RuntimeException("ClassNotFoundException Can't execute dynamic call " + str + " - " + e10.getMessage());
        }
    }

    private static void d(Object[] objArr, Object[] objArr2, boolean[] zArr) {
        int i10;
        double doubleValue;
        for (int i11 = 0; i11 < zArr.length; i11++) {
            if (zArr[i11]) {
                Class<?> cls = objArr[i11].getClass();
                Class<?> componentType = objArr2[i11].getClass().getComponentType();
                boolean isArray = cls.isArray();
                if (isArray) {
                    i10 = Array.getLength(objArr[i11]);
                    cls = cls.getComponentType();
                } else {
                    i10 = 1;
                }
                for (int i12 = 0; i12 < i10; i12++) {
                    if (!componentType.equals(cls)) {
                        if (componentType.isPrimitive()) {
                            doubleValue = Array.getDouble(objArr2[i11], i12);
                        } else if (componentType.isAssignableFrom(BigDecimal.class)) {
                            doubleValue = ((BigDecimal[]) objArr2[i11])[i12].doubleValue();
                        } else if (componentType.isAssignableFrom(Byte.class) || componentType.isAssignableFrom(Character.class) || componentType.isAssignableFrom(Short.class) || componentType.isAssignableFrom(Integer.class) || componentType.isAssignableFrom(Long.class) || componentType.isAssignableFrom(Float.class) || componentType.isAssignableFrom(Double.class)) {
                            doubleValue = Double.valueOf(Array.get(objArr2[i11], i12).toString()).doubleValue();
                        } else {
                            System.err.println("updateParamsAfterInvoke error: " + componentType.toString() + " - " + cls.toString());
                            doubleValue = -1.0d;
                        }
                        int b10 = b(cls);
                        if (isArray) {
                            if (b10 != 40) {
                                switch (b10) {
                                    case 1:
                                        ((byte[]) objArr[i11])[i12] = (byte) doubleValue;
                                        break;
                                    case 2:
                                        ((char[]) objArr[i11])[i12] = (char) doubleValue;
                                        break;
                                    case 3:
                                        ((short[]) objArr[i11])[i12] = (short) doubleValue;
                                        break;
                                    case 4:
                                        ((int[]) objArr[i11])[i12] = (int) doubleValue;
                                        break;
                                    case 5:
                                        ((long[]) objArr[i11])[i12] = (long) doubleValue;
                                        break;
                                    case 6:
                                        ((float[]) objArr[i11])[i12] = (float) doubleValue;
                                        break;
                                    case 7:
                                        ((double[]) objArr[i11])[i12] = doubleValue;
                                        break;
                                }
                            } else {
                                ((BigDecimal[]) objArr[i11])[i12] = new BigDecimal(doubleValue);
                            }
                        } else if (b10 != 40) {
                            switch (b10) {
                                case 1:
                                    objArr[i11] = new Byte((byte) doubleValue);
                                    break;
                                case 2:
                                    objArr[i11] = new Character((char) doubleValue);
                                    break;
                                case 3:
                                    objArr[i11] = new Short((short) doubleValue);
                                    break;
                                case 4:
                                    objArr[i11] = new Integer((int) doubleValue);
                                    break;
                                case 5:
                                    objArr[i11] = new Long((long) doubleValue);
                                    break;
                                case 6:
                                    objArr[i11] = new Float((float) doubleValue);
                                    break;
                                case 7:
                                    objArr[i11] = new Double(doubleValue);
                                    break;
                            }
                        } else {
                            objArr[i11] = new BigDecimal(doubleValue);
                        }
                    } else if (isArray) {
                        Array.set(objArr[i11], i12, Array.get(objArr2[i11], i12));
                    } else {
                        objArr[i11] = Array.get(objArr2[i11], i12);
                    }
                }
            }
        }
    }
}
