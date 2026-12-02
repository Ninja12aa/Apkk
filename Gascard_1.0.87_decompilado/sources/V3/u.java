package V3;

import B.AbstractC0025m0;
import S3.E;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements E {

    /* renamed from: H, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4645H;

    /* renamed from: L, reason: collision with root package name */
    public final S3.h f4646L;

    /* renamed from: M, reason: collision with root package name */
    public final U3.i f4647M;

    /* renamed from: Q, reason: collision with root package name */
    public final ArrayList f4648Q;

    public u(io.sentry.internal.debugmeta.b bVar, S3.h hVar, U3.i iVar, C0625c c0625c, ArrayList arrayList) {
        this.f4645H = bVar;
        this.f4646L = hVar;
        this.f4647M = iVar;
        this.f4648Q = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (U3.s.f4481a.a(obj, accessibleObject)) {
        } else {
            throw new RuntimeException(AbstractC0025m0.l(X3.c.d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkedHashMap b(S3.l lVar, Z3.a aVar, Class cls, boolean z3, boolean z4) {
        boolean z6;
        Method method;
        T3.b bVar;
        Type type;
        ArrayList arrayList;
        Class cls2;
        int size;
        int i6;
        boolean z7;
        Field[] fieldArr;
        int i7;
        q qVar;
        boolean z8;
        Type type2;
        boolean z9;
        int i8;
        int i9;
        Method method2;
        boolean z10;
        boolean z11;
        q qVar2;
        boolean z12;
        S3.D d6;
        boolean z13;
        ArrayList arrayList2;
        u uVar = this;
        S3.l lVar2 = lVar;
        Class cls3 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls3.isInterface()) {
            Z3.a aVar2 = aVar;
            boolean z14 = z3;
            Class cls4 = cls3;
            while (true) {
                Type type3 = aVar2.f5348b;
                if (cls4 == Object.class) {
                    break;
                }
                Field[] declaredFields = cls4.getDeclaredFields();
                boolean z15 = true;
                boolean z16 = false;
                if (cls4 != cls3 && declaredFields.length > 0) {
                    S3.x e5 = U3.d.e(uVar.f4648Q);
                    if (e5 != S3.x.BLOCK_ALL) {
                        if (e5 == S3.x.BLOCK_INACCESSIBLE) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        throw new RuntimeException("ReflectionAccessFilter does not permit using reflection for " + cls4 + " (supertype of " + cls3 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                }
                int length = declaredFields.length;
                int i10 = 0;
                while (i10 < length) {
                    Field field = declaredFields[i10];
                    boolean c6 = uVar.c(field, z15);
                    boolean c7 = uVar.c(field, z16);
                    if (!c6 && !c7) {
                        type2 = type3;
                        cls2 = cls4;
                        fieldArr = declaredFields;
                        z7 = z15;
                        z9 = z16;
                        i7 = length;
                        i8 = i10;
                        z8 = z14;
                    } else {
                        if (z4) {
                            if (Modifier.isStatic(field.getModifiers())) {
                                z6 = z15;
                                c7 = z16;
                            } else {
                                z6 = z15;
                                method = X3.c.f5175a.a(cls4, field);
                                if (!z14) {
                                    X3.c.e(method);
                                }
                                if (method.getAnnotation(T3.b.class) != null && field.getAnnotation(T3.b.class) == null) {
                                    throw new RuntimeException(AbstractC0025m0.D("@SerializedName on ", X3.c.d(method, z16), " is not supported"));
                                }
                                if (!z14 && method == null) {
                                    X3.c.e(field);
                                }
                                boolean z17 = z14;
                                Type i11 = U3.d.i(type3, cls4, field.getGenericType(), new HashMap());
                                bVar = (T3.b) field.getAnnotation(T3.b.class);
                                if (bVar != null) {
                                    type = type3;
                                    arrayList2 = Collections.singletonList(uVar.f4646L.b(field));
                                } else {
                                    String value = bVar.value();
                                    String[] alternate = bVar.alternate();
                                    type = type3;
                                    if (alternate.length == 0) {
                                        arrayList2 = Collections.singletonList(value);
                                    } else {
                                        cls2 = cls4;
                                        arrayList = new ArrayList(alternate.length + 1);
                                        arrayList.add(value);
                                        Collections.addAll(arrayList, alternate);
                                        size = arrayList.size();
                                        q qVar3 = null;
                                        i6 = 0;
                                        while (i6 < size) {
                                            String str = (String) arrayList.get(i6);
                                            if (i6 != 0) {
                                                c6 = false;
                                            }
                                            ArrayList arrayList3 = arrayList;
                                            Z3.a aVar3 = new Z3.a(i11);
                                            Type type4 = i11;
                                            Class cls5 = aVar3.f5347a;
                                            if (cls5 != null && cls5.isPrimitive()) {
                                                i9 = length;
                                                method2 = method;
                                                z10 = c7;
                                                z11 = z6;
                                            } else {
                                                i9 = length;
                                                method2 = method;
                                                z10 = c7;
                                                z11 = false;
                                            }
                                            int modifiers = field.getModifiers();
                                            if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                                                qVar2 = qVar3;
                                                z12 = z6;
                                            } else {
                                                qVar2 = qVar3;
                                                z12 = false;
                                            }
                                            int i12 = i9;
                                            T3.a aVar4 = (T3.a) field.getAnnotation(T3.a.class);
                                            int i13 = size;
                                            if (aVar4 != null) {
                                                d6 = C0625c.a(uVar.f4645H, lVar2, aVar3, aVar4);
                                            } else {
                                                d6 = null;
                                            }
                                            int i14 = i10;
                                            if (d6 != null) {
                                                z13 = z6;
                                            } else {
                                                z13 = false;
                                            }
                                            if (d6 == null) {
                                                d6 = lVar2.c(aVar3);
                                            }
                                            Field[] fieldArr2 = declaredFields;
                                            boolean z18 = c6;
                                            Type type5 = type;
                                            q qVar4 = qVar2;
                                            int i15 = i6;
                                            boolean z19 = z17;
                                            Field field2 = field;
                                            boolean z20 = z6;
                                            qVar3 = (q) linkedHashMap.put(str, new q(str, field2, z18, z10, z19, method2, z13, d6, lVar2, aVar3, z11, z12));
                                            if (qVar4 != null) {
                                                qVar3 = qVar4;
                                            }
                                            int i16 = i15 + 1;
                                            lVar2 = lVar;
                                            field = field2;
                                            c6 = z18;
                                            c7 = z10;
                                            method = method2;
                                            type = type5;
                                            i10 = i14;
                                            z6 = z20;
                                            arrayList = arrayList3;
                                            i11 = type4;
                                            length = i12;
                                            size = i13;
                                            declaredFields = fieldArr2;
                                            z17 = z19;
                                            i6 = i16;
                                            uVar = this;
                                        }
                                        z7 = z6;
                                        fieldArr = declaredFields;
                                        i7 = length;
                                        Field field3 = field;
                                        qVar = qVar3;
                                        z8 = z17;
                                        type2 = type;
                                        z9 = false;
                                        i8 = i10;
                                        if (qVar != null) {
                                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + qVar.f4627a + "'; conflict is caused by fields " + X3.c.c(qVar.f4628b) + " and " + X3.c.c(field3));
                                        }
                                    }
                                }
                                cls2 = cls4;
                                arrayList = arrayList2;
                                size = arrayList.size();
                                q qVar32 = null;
                                i6 = 0;
                                while (i6 < size) {
                                }
                                z7 = z6;
                                fieldArr = declaredFields;
                                i7 = length;
                                Field field32 = field;
                                qVar = qVar32;
                                z8 = z17;
                                type2 = type;
                                z9 = false;
                                i8 = i10;
                                if (qVar != null) {
                                }
                            }
                        } else {
                            z6 = z15;
                        }
                        method = null;
                        if (!z14) {
                            X3.c.e(field);
                        }
                        boolean z172 = z14;
                        Type i112 = U3.d.i(type3, cls4, field.getGenericType(), new HashMap());
                        bVar = (T3.b) field.getAnnotation(T3.b.class);
                        if (bVar != null) {
                        }
                        cls2 = cls4;
                        arrayList = arrayList2;
                        size = arrayList.size();
                        q qVar322 = null;
                        i6 = 0;
                        while (i6 < size) {
                        }
                        z7 = z6;
                        fieldArr = declaredFields;
                        i7 = length;
                        Field field322 = field;
                        qVar = qVar322;
                        z8 = z172;
                        type2 = type;
                        z9 = false;
                        i8 = i10;
                        if (qVar != null) {
                        }
                    }
                    i10 = i8 + 1;
                    uVar = this;
                    lVar2 = lVar;
                    z14 = z8;
                    type3 = type2;
                    cls4 = cls2;
                    z15 = z7;
                    z16 = z9;
                    length = i7;
                    declaredFields = fieldArr;
                }
                Class cls6 = cls4;
                aVar2 = new Z3.a(U3.d.i(type3, cls6, cls6.getGenericSuperclass(), new HashMap()));
                cls4 = aVar2.f5347a;
                uVar = this;
                lVar2 = lVar;
                cls3 = cls;
                z14 = z14;
            }
        }
        return linkedHashMap;
    }

    public final boolean c(Field field, boolean z3) {
        List list;
        Class<?> type = field.getType();
        U3.i iVar = this.f4647M;
        iVar.getClass();
        if (!U3.i.b(type)) {
            iVar.a(z3);
            if ((136 & field.getModifiers()) == 0 && !field.isSynthetic() && !U3.i.b(field.getType())) {
                if (z3) {
                    list = iVar.f4451H;
                } else {
                    list = iVar.f4452L;
                }
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        boolean z3;
        Class cls = aVar.f5347a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        S3.x e5 = U3.d.e(this.f4648Q);
        if (e5 != S3.x.BLOCK_ALL) {
            if (e5 == S3.x.BLOCK_INACCESSIBLE) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z4 = z3;
            if (X3.c.f5175a.d(cls)) {
                return new t(cls, b(lVar, aVar, cls, z4, true), z4);
            }
            return new s(this.f4645H.A(aVar), b(lVar, aVar, cls, z4, false));
        }
        throw new RuntimeException("ReflectionAccessFilter does not permit using reflection for " + cls + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
