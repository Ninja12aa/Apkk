package Dd;

import Ed.C0610f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.A;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C3023d;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f1303c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f1304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final KotlinClassHeader f1305b;

    /* JADX INFO: compiled from: ReflectKotlinClass.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        @Nullable
        public static f a(@NotNull Class klass) {
            KotlinClassHeader kotlinClassHeader;
            Intrinsics.checkNotNullParameter(klass, "klass");
            p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.a aVar = new p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.a();
            c.f1301a.getClass();
            c.b(klass, aVar);
            Rd.e eVar = Rd.e.f6625g;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (aVar.f31766h == null || aVar.f31759a == null) {
                kotlinClassHeader = null;
            } else {
                Rd.e eVar2 = new Rd.e(aVar.f31759a, (aVar.f31761c & 8) != 0);
                if (eVar2.b(eVar)) {
                    KotlinClassHeader.Kind kind = aVar.f31766h;
                    if ((kind == KotlinClassHeader.Kind.CLASS || kind == KotlinClassHeader.Kind.FILE_FACADE || kind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) && aVar.f31763e == null) {
                        kotlinClassHeader = null;
                    }
                } else {
                    aVar.f31765g = aVar.f31763e;
                    aVar.f31763e = null;
                }
                String[] strArr = aVar.f31767i;
                kotlinClassHeader = new KotlinClassHeader(aVar.f31766h, eVar2, aVar.f31763e, aVar.f31765g, aVar.f31764f, aVar.f31760b, aVar.f31761c, aVar.f31762d, strArr != null ? Rd.a.a(strArr) : null);
            }
            if (kotlinClassHeader == null) {
                return null;
            }
            return new f(klass, kotlinClassHeader, defaultConstructorMarker);
        }
    }

    private f(Class<?> cls, KotlinClassHeader kotlinClassHeader) {
        this.f1304a = cls;
        this.f1305b = kotlinClassHeader;
    }

    public /* synthetic */ f(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.x
    @NotNull
    public final KotlinClassHeader a() {
        return this.f1305b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.x
    public final void b(@NotNull C3023d memberVisitor) throws InvocationTargetException {
        c cVar;
        Intrinsics.checkNotNullParameter(memberVisitor, "visitor");
        c.f1301a.getClass();
        Class<?> klass = this.f1304a;
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(memberVisitor, "memberVisitor");
        ArrayIterator arrayIteratorA = C2981c.a(klass.getDeclaredMethods());
        while (true) {
            boolean zHasNext = arrayIteratorA.hasNext();
            cVar = c.f1301a;
            if (!zHasNext) {
                break;
            }
            Method method = (Method) arrayIteratorA.next();
            p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(method.getName());
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            l.f1315a.getClass();
            Intrinsics.checkNotNullParameter(method, "method");
            StringBuilder sb2 = new StringBuilder("(");
            ArrayIterator arrayIteratorA2 = C2981c.a(method.getParameterTypes());
            while (arrayIteratorA2.hasNext()) {
                Class cls = (Class) arrayIteratorA2.next();
                Intrinsics.c(cls);
                sb2.append(C0610f.b(cls));
            }
            sb2.append(")");
            Class<?> returnType = method.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            sb2.append(C0610f.b(returnType));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C3023d.a aVarA = memberVisitor.a(fVarJ, string);
            ArrayIterator arrayIteratorA3 = C2981c.a(method.getDeclaredAnnotations());
            while (arrayIteratorA3.hasNext()) {
                Annotation annotation = (Annotation) arrayIteratorA3.next();
                Intrinsics.c(annotation);
                c.c(aVarA, annotation);
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
            Annotation[][] annotationArr = parameterAnnotations;
            int length = annotationArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                ArrayIterator arrayIteratorA4 = C2981c.a(annotationArr[i10]);
                while (arrayIteratorA4.hasNext()) {
                    Annotation annotation2 = (Annotation) arrayIteratorA4.next();
                    Class clsB = p188ld.a.b(p188ld.a.a(annotation2));
                    x.a aVarC = aVarA.c(i10, C0610f.a(clsB), new b(annotation2));
                    if (aVarC != null) {
                        cVar.getClass();
                        c.d(aVarC, annotation2, clsB);
                    }
                }
            }
            aVarA.a();
        }
        ArrayIterator arrayIteratorA5 = C2981c.a(klass.getDeclaredConstructors());
        while (arrayIteratorA5.hasNext()) {
            Constructor constructor = (Constructor) arrayIteratorA5.next();
            p174kotlin.reflect.jvm.internal.impl.name.f fVar = p174kotlin.reflect.jvm.internal.impl.name.h.f32408f;
            l lVar = l.f1315a;
            Intrinsics.c(constructor);
            lVar.getClass();
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            StringBuilder sb3 = new StringBuilder("(");
            ArrayIterator arrayIteratorA6 = C2981c.a(constructor.getParameterTypes());
            while (arrayIteratorA6.hasNext()) {
                Class cls2 = (Class) arrayIteratorA6.next();
                Intrinsics.c(cls2);
                sb3.append(C0610f.b(cls2));
            }
            sb3.append(")V");
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C3023d.a aVarA2 = memberVisitor.a(fVar, string2);
            ArrayIterator arrayIteratorA7 = C2981c.a(constructor.getDeclaredAnnotations());
            while (arrayIteratorA7.hasNext()) {
                Annotation annotation3 = (Annotation) arrayIteratorA7.next();
                Intrinsics.c(annotation3);
                c.c(aVarA2, annotation3);
            }
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            Intrinsics.c(parameterAnnotations2);
            if (parameterAnnotations2.length != 0) {
                int length2 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length3 = parameterAnnotations2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    ArrayIterator arrayIteratorA8 = C2981c.a(parameterAnnotations2[i11]);
                    while (arrayIteratorA8.hasNext()) {
                        Annotation annotation4 = (Annotation) arrayIteratorA8.next();
                        Class clsB2 = p188ld.a.b(p188ld.a.a(annotation4));
                        ArrayIterator arrayIterator = arrayIteratorA5;
                        int i12 = length2;
                        x.a aVarC2 = aVarA2.c(i11 + length2, C0610f.a(clsB2), new b(annotation4));
                        if (aVarC2 != null) {
                            cVar.getClass();
                            c.d(aVarC2, annotation4, clsB2);
                        }
                        arrayIteratorA5 = arrayIterator;
                        length2 = i12;
                    }
                }
            }
            ArrayIterator arrayIterator2 = arrayIteratorA5;
            aVarA2.a();
            arrayIteratorA5 = arrayIterator2;
        }
        ArrayIterator arrayIteratorA9 = C2981c.a(klass.getDeclaredFields());
        while (arrayIteratorA9.hasNext()) {
            Field field = (Field) arrayIteratorA9.next();
            p174kotlin.reflect.jvm.internal.impl.name.f name = p174kotlin.reflect.jvm.internal.impl.name.f.j(field.getName());
            Intrinsics.checkNotNullExpressionValue(name, "identifier(...)");
            l.f1315a.getClass();
            Intrinsics.checkNotNullParameter(field, "field");
            Class<?> type = field.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String desc = C0610f.b(type);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            A.a aVar = A.f31711b;
            String strC = name.c();
            Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
            aVar.getClass();
            C3023d.b bVar = new C3023d.b(memberVisitor, A.a.a(strC, desc));
            ArrayIterator arrayIteratorA10 = C2981c.a(field.getDeclaredAnnotations());
            while (arrayIteratorA10.hasNext()) {
                Annotation annotation5 = (Annotation) arrayIteratorA10.next();
                Intrinsics.c(annotation5);
                c.c(bVar, annotation5);
            }
            bVar.a();
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.x
    public final void c(@NotNull x.c visitor) throws InvocationTargetException {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        c.f1301a.getClass();
        c.b(this.f1304a, visitor);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof f) {
            if (Intrinsics.a(this.f1304a, ((f) obj).f1304a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.x
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.b f() {
        return C0610f.a(this.f1304a);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.x
    @NotNull
    public final String getLocation() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f1304a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(n.n(name, '.', '/'));
        sb2.append(".class");
        return sb2.toString();
    }

    public final int hashCode() {
        return this.f1304a.hashCode();
    }

    @NotNull
    public final String toString() {
        return f.class.getName() + ": " + this.f1304a;
    }
}
