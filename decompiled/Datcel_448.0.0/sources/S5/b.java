package S5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class b extends t2.c {

    /* renamed from: j, reason: collision with root package name */
    public final Method f6289j = Class.class.getMethod("isRecord", new Class[0]);

    /* renamed from: k, reason: collision with root package name */
    public final Method f6290k;
    public final Method l;
    public final Method m;

    public b() {
        Method method = Class.class.getMethod("getRecordComponents", new Class[0]);
        this.f6290k = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.l = componentType.getMethod("getName", new Class[0]);
        this.m = componentType.getMethod("getType", new Class[0]);
    }

    @Override // t2.c
    public final Method k(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), new Class[0]);
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    @Override // t2.c
    public final Constructor m(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f6290k.invoke(cls, new Object[0]);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i9 = 0; i9 < objArr.length; i9++) {
                clsArr[i9] = (Class) this.m.invoke(objArr[i9], new Object[0]);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    @Override // t2.c
    public final String[] o(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f6290k.invoke(cls, new Object[0]);
            String[] strArr = new String[objArr.length];
            for (int i9 = 0; i9 < objArr.length; i9++) {
                strArr[i9] = (String) this.l.invoke(objArr[i9], new Object[0]);
            }
            return strArr;
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    @Override // t2.c
    public final boolean r(Class cls) {
        try {
            return ((Boolean) this.f6289j.invoke(cls, new Object[0])).booleanValue();
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }
}
