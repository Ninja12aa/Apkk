package V3;

import B.AbstractC0025m0;
import O2.R5;
import a4.C0673b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t extends r {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f4641e;

    /* renamed from: b, reason: collision with root package name */
    public final Constructor f4642b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f4643c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4644d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        f4641e = hashMap;
    }

    public t(Class cls, LinkedHashMap linkedHashMap, boolean z3) {
        super(linkedHashMap);
        this.f4644d = new HashMap();
        R5 r52 = X3.c.f5175a;
        Constructor b6 = r52.b(cls);
        this.f4642b = b6;
        if (z3) {
            u.a(null, b6);
        } else {
            X3.c.e(b6);
        }
        String[] c6 = r52.c(cls);
        for (int i6 = 0; i6 < c6.length; i6++) {
            this.f4644d.put(c6[i6], Integer.valueOf(i6));
        }
        Class<?>[] parameterTypes = this.f4642b.getParameterTypes();
        this.f4643c = new Object[parameterTypes.length];
        for (int i7 = 0; i7 < parameterTypes.length; i7++) {
            this.f4643c[i7] = f4641e.get(parameterTypes[i7]);
        }
    }

    @Override // V3.r
    public final Object c() {
        return (Object[]) this.f4643c.clone();
    }

    @Override // V3.r
    public final Object d(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f4642b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e5) {
            R5 r52 = X3.c.f5175a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e5);
        } catch (IllegalArgumentException e6) {
            e = e6;
            throw new RuntimeException("Failed to invoke constructor '" + X3.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e7) {
            e = e7;
            throw new RuntimeException("Failed to invoke constructor '" + X3.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("Failed to invoke constructor '" + X3.c.b(constructor) + "' with args " + Arrays.toString(objArr), e8.getCause());
        }
    }

    @Override // V3.r
    public final void e(Object obj, C0673b c0673b, q qVar) {
        Object[] objArr = (Object[]) obj;
        String str = qVar.f4629c;
        Integer num = (Integer) this.f4644d.get(str);
        if (num != null) {
            int intValue = num.intValue();
            Object a6 = qVar.f4635i.a(c0673b);
            if (a6 == null && qVar.f4637l) {
                StringBuilder q6 = AbstractC0025m0.q("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                q6.append(c0673b.o());
                throw new RuntimeException(q6.toString());
            }
            objArr[intValue] = a6;
            return;
        }
        throw new IllegalStateException("Could not find the index in the constructor '" + X3.c.b(this.f4642b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
    }
}
