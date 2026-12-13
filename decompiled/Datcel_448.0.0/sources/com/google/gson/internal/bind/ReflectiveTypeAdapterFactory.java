package com.google.gson.internal.bind;

import B2.v;
import com.google.gson.i;
import com.google.gson.internal.Excluder;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements m {

    /* renamed from: a, reason: collision with root package name */
    public final b5.m f11139a;

    /* renamed from: b, reason: collision with root package name */
    public final Excluder f11140b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11141c;

    public static abstract class Adapter<T, A> extends l {

        /* renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f11142a;

        public Adapter(LinkedHashMap linkedHashMap) {
            this.f11142a = linkedHashMap;
        }

        @Override // com.google.gson.l
        public final Object b(U5.b bVar) {
            if (bVar.x() == 9) {
                bVar.t();
                return null;
            }
            Object d4 = d();
            try {
                bVar.b();
                while (bVar.k()) {
                    f fVar = (f) this.f11142a.get(bVar.r());
                    if (fVar != null && fVar.f11191e) {
                        f(d4, bVar, fVar);
                    }
                    bVar.D();
                }
                bVar.f();
                return e(d4);
            } catch (IllegalAccessException e9) {
                t2.c cVar = S5.c.f6291a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
            } catch (IllegalStateException e10) {
                throw new k(e10);
            }
        }

        @Override // com.google.gson.l
        public final void c(U5.c cVar, Object obj) {
            if (obj == null) {
                cVar.i();
                return;
            }
            cVar.c();
            try {
                Iterator it = this.f11142a.values().iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a(cVar, obj);
                }
                cVar.f();
            } catch (IllegalAccessException e9) {
                t2.c cVar2 = S5.c.f6291a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
            }
        }

        public abstract Object d();

        public abstract Object e(Object obj);

        public abstract void f(Object obj, U5.b bVar, f fVar);
    }

    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* renamed from: b, reason: collision with root package name */
        public final com.google.gson.internal.k f11143b;

        public FieldReflectionAdapter(com.google.gson.internal.k kVar, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f11143b = kVar;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return this.f11143b.k();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, U5.b bVar, f fVar) {
            Object b9 = fVar.f11194h.b(bVar);
            if (b9 == null && fVar.f11197k) {
                return;
            }
            Field field = fVar.f11188b;
            if (fVar.l) {
                throw new com.google.gson.f(U4.e.h("Cannot set value of 'static final' ", S5.c.d(field, false)));
            }
            field.set(obj, b9);
        }
    }

    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* renamed from: e, reason: collision with root package name */
        public static final HashMap f11144e;

        /* renamed from: b, reason: collision with root package name */
        public final Constructor f11145b;

        /* renamed from: c, reason: collision with root package name */
        public final Object[] f11146c;

        /* renamed from: d, reason: collision with root package name */
        public final HashMap f11147d;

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
            f11144e = hashMap;
        }

        public RecordAdapter(Class cls, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f11147d = new HashMap();
            t2.c cVar = S5.c.f6291a;
            Constructor m = cVar.m(cls);
            this.f11145b = m;
            S5.c.e(m);
            String[] o8 = cVar.o(cls);
            for (int i9 = 0; i9 < o8.length; i9++) {
                this.f11147d.put(o8[i9], Integer.valueOf(i9));
            }
            Class<?>[] parameterTypes = this.f11145b.getParameterTypes();
            this.f11146c = new Object[parameterTypes.length];
            for (int i10 = 0; i10 < parameterTypes.length; i10++) {
                this.f11146c[i10] = f11144e.get(parameterTypes[i10]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return (Object[]) this.f11146c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            Object[] objArr = (Object[]) obj;
            Constructor constructor = this.f11145b;
            try {
                return constructor.newInstance(objArr);
            } catch (IllegalAccessException e9) {
                t2.c cVar = S5.c.f6291a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
            } catch (IllegalArgumentException e10) {
                e = e10;
                throw new RuntimeException("Failed to invoke constructor '" + S5.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + S5.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + S5.c.b(constructor) + "' with args " + Arrays.toString(objArr), e12.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, U5.b bVar, f fVar) {
            Object[] objArr = (Object[]) obj;
            HashMap hashMap = this.f11147d;
            String str = fVar.f11189c;
            Integer num = (Integer) hashMap.get(str);
            if (num == null) {
                throw new IllegalStateException("Could not find the index in the constructor '" + S5.c.b(this.f11145b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
            int intValue = num.intValue();
            Object b9 = fVar.f11194h.b(bVar);
            if (b9 != null || !fVar.f11197k) {
                objArr[intValue] = b9;
            } else {
                StringBuilder l = h.e.l("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                l.append(bVar.h());
                throw new i(l.toString());
            }
        }
    }

    public ReflectiveTypeAdapterFactory(b5.m mVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, ArrayList arrayList) {
        this.f11139a = mVar;
        this.f11140b = excluder;
        this.f11141c = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkedHashMap a(com.google.gson.a aVar, T5.a aVar2, Class cls, boolean z8) {
        Method method;
        Field[] fieldArr;
        Q5.b bVar;
        List list;
        int size;
        int i9;
        int i10;
        int i11;
        f fVar;
        boolean z9;
        f fVar2;
        boolean z10;
        int i12;
        Method method2;
        boolean z11;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        com.google.gson.a aVar3 = aVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            T5.a aVar4 = aVar2;
            Class cls2 = cls;
            while (cls2 != Object.class) {
                Field[] declaredFields = cls2.getDeclaredFields();
                if (cls2 != cls && declaredFields.length > 0) {
                    com.google.gson.internal.d.e(reflectiveTypeAdapterFactory.f11141c);
                }
                int length = declaredFields.length;
                boolean z12 = false;
                int i13 = 0;
                while (i13 < length) {
                    int i14 = length;
                    Field field = declaredFields[i13];
                    boolean b9 = reflectiveTypeAdapterFactory.b(field, true);
                    boolean b10 = reflectiveTypeAdapterFactory.b(field, z12);
                    if (b9 || b10) {
                        if (z8) {
                            if (Modifier.isStatic(field.getModifiers())) {
                                b10 = z12;
                            } else {
                                method = S5.c.f6291a.k(cls2, field);
                                S5.c.e(method);
                                if (method.getAnnotation(Q5.b.class) != null && field.getAnnotation(Q5.b.class) == null) {
                                    throw new com.google.gson.f(v.k("@SerializedName on ", S5.c.d(method, z12), " is not supported"));
                                }
                                if (method == null) {
                                    S5.c.e(field);
                                }
                                boolean z13 = true;
                                fieldArr = declaredFields;
                                Type i15 = com.google.gson.internal.d.i(aVar4.g(), cls2, field.getGenericType(), new HashMap());
                                bVar = (Q5.b) field.getAnnotation(Q5.b.class);
                                if (bVar != null) {
                                    list = Collections.singletonList(field.getName());
                                } else {
                                    String value = bVar.value();
                                    String[] alternate = bVar.alternate();
                                    if (alternate.length == 0) {
                                        list = Collections.singletonList(value);
                                    } else {
                                        ArrayList arrayList = new ArrayList(alternate.length + 1);
                                        arrayList.add(value);
                                        Collections.addAll(arrayList, alternate);
                                        list = arrayList;
                                    }
                                }
                                size = list.size();
                                f fVar3 = null;
                                i9 = 0;
                                while (i9 < size) {
                                    String str = (String) list.get(i9);
                                    if (i9 != 0) {
                                        b9 = false;
                                    }
                                    int i16 = i13;
                                    boolean z14 = b10;
                                    T5.a<?> c3 = T5.a.c(i15);
                                    Class<? super Object> f9 = c3.f();
                                    if (f9 == null || !f9.isPrimitive()) {
                                        fVar2 = fVar3;
                                        z10 = false;
                                    } else {
                                        fVar2 = fVar3;
                                        z10 = z13;
                                    }
                                    int modifiers = field.getModifiers();
                                    if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                                        i12 = i14;
                                        method2 = method;
                                        z11 = z13;
                                    } else {
                                        i12 = i14;
                                        method2 = method;
                                        z11 = false;
                                    }
                                    List list2 = list;
                                    Q5.a aVar5 = (Q5.a) field.getAnnotation(Q5.a.class);
                                    l a2 = aVar5 != null ? JsonAdapterAnnotationTypeAdapterFactory.a(reflectiveTypeAdapterFactory.f11139a, aVar3, c3, aVar5) : null;
                                    int i17 = i9;
                                    boolean z15 = a2 != null ? z13 : false;
                                    if (a2 == null) {
                                        a2 = aVar3.c(c3);
                                    }
                                    f fVar4 = fVar2;
                                    int i18 = size;
                                    boolean z16 = b9;
                                    boolean z17 = z13;
                                    fVar3 = (f) linkedHashMap.put(str, new f(str, field, z16, z14, method2, z15, a2, aVar3, c3, z10, z11));
                                    if (fVar4 != null) {
                                        fVar3 = fVar4;
                                    }
                                    i9 = i17 + 1;
                                    reflectiveTypeAdapterFactory = this;
                                    aVar3 = aVar;
                                    b9 = z16;
                                    b10 = z14;
                                    method = method2;
                                    z13 = z17;
                                    i13 = i16;
                                    size = i18;
                                    i14 = i12;
                                    list = list2;
                                }
                                i10 = i13;
                                i11 = i14;
                                fVar = fVar3;
                                z9 = false;
                                if (fVar == null) {
                                    throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + fVar.f11187a + "'; conflict is caused by fields " + S5.c.c(fVar.f11188b) + " and " + S5.c.c(field));
                                }
                            }
                        }
                        method = null;
                        if (method == null) {
                        }
                        boolean z132 = true;
                        fieldArr = declaredFields;
                        Type i152 = com.google.gson.internal.d.i(aVar4.g(), cls2, field.getGenericType(), new HashMap());
                        bVar = (Q5.b) field.getAnnotation(Q5.b.class);
                        if (bVar != null) {
                        }
                        size = list.size();
                        f fVar32 = null;
                        i9 = 0;
                        while (i9 < size) {
                        }
                        i10 = i13;
                        i11 = i14;
                        fVar = fVar32;
                        z9 = false;
                        if (fVar == null) {
                        }
                    } else {
                        fieldArr = declaredFields;
                        z9 = z12;
                        i10 = i13;
                        i11 = i14;
                    }
                    i13 = i10 + 1;
                    reflectiveTypeAdapterFactory = this;
                    aVar3 = aVar;
                    z12 = z9;
                    declaredFields = fieldArr;
                    length = i11;
                }
                aVar4 = T5.a.c(com.google.gson.internal.d.i(aVar4.g(), cls2, cls2.getGenericSuperclass(), new HashMap()));
                cls2 = aVar4.f();
                reflectiveTypeAdapterFactory = this;
                aVar3 = aVar;
            }
        }
        return linkedHashMap;
    }

    public final boolean b(Field field, boolean z8) {
        Class<?> type = field.getType();
        Excluder excluder = this.f11140b;
        excluder.getClass();
        if (Excluder.b(type)) {
            return false;
        }
        excluder.a(z8);
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || Excluder.b(field.getType())) {
            return false;
        }
        List list = z8 ? excluder.f11109a : excluder.f11110b;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        Class f9 = aVar2.f();
        if (!Object.class.isAssignableFrom(f9)) {
            return null;
        }
        com.google.gson.internal.d.e(this.f11141c);
        return S5.c.f6291a.r(f9) ? new RecordAdapter(f9, a(aVar, aVar2, f9, true)) : new FieldReflectionAdapter(this.f11139a.N(aVar2), a(aVar, aVar2, f9, false));
    }
}
