package p174kotlin.reflect.jvm.internal.calls;

import Ed.C0610f;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.c;
import p347vd.e;

/* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u0010\u0011BA\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/a;", "", "Ljava/lang/Class;", "jClass", "", "", "parameterNames", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "callMode", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "origin", "Ljava/lang/reflect/Method;", "methods", "<init>", "(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V", "CallMode", "Origin", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnnotationConstructorCaller implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f31402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<String> f31403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CallMode f31404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<Method> f31405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f31406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f31407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f31408g;

    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "<init>", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CallMode {
        CALL_BY_NAME,
        POSITIONAL_CALL;

        private static final /* synthetic */ a $ENTRIES = b.a(values());
    }

    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Origin {
        JAVA,
        KOTLIN;

        private static final /* synthetic */ a $ENTRIES = b.a(values());
    }

    public AnnotationConstructorCaller(@NotNull Class<?> jClass, @NotNull List<String> parameterNames, @NotNull CallMode callMode, @NotNull Origin origin, @NotNull List<Method> methods) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(parameterNames, "parameterNames");
        Intrinsics.checkNotNullParameter(callMode, "callMode");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.f31402a = jClass;
        this.f31403b = parameterNames;
        this.f31404c = callMode;
        this.f31405d = methods;
        List<Method> list = methods;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f31406e = arrayList;
        List<Method> list2 = this.f31405d;
        ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            Intrinsics.c(returnType);
            List<c<? extends Object>> list3 = C0610f.f1773a;
            Intrinsics.checkNotNullParameter(returnType, "<this>");
            Class<? extends Object> cls = C0610f.f1775c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList2.add(returnType);
        }
        this.f31407f = arrayList2;
        List<Method> list4 = this.f31405d;
        ArrayList arrayList3 = new ArrayList(q.m(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.f31408g = arrayList3;
        if (this.f31404c == CallMode.POSITIONAL_CALL && origin == Origin.JAVA) {
            List<String> list5 = this.f31403b;
            Intrinsics.checkNotNullParameter(list5, "<this>");
            ArrayList arrayList4 = new ArrayList(q.m(list5, 10));
            boolean z10 = false;
            for (Object obj : list5) {
                boolean z11 = true;
                if (!z10 && Intrinsics.a(obj, "value")) {
                    z10 = true;
                    z11 = false;
                }
                if (z11) {
                    arrayList4.add(obj);
                }
            }
            if (!arrayList4.isEmpty()) {
                throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            }
        }
    }

    public /* synthetic */ AnnotationConstructorCaller(Class cls, List list, CallMode callMode, Origin origin, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        if ((i10 & 16) != 0) {
            List list4 = list;
            ArrayList arrayList = new ArrayList(q.m(list4, 10));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list3 = arrayList;
        } else {
            list3 = list2;
        }
        this(cls, list, callMode, origin, list3);
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final List<Type> a() {
        return this.f31406e;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @Nullable
    public final Object call(@NotNull Object[] args) {
        Object obj;
        String strP;
        Intrinsics.checkNotNullParameter(args, "args");
        a.C0386a.a(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            List<String> list = this.f31403b;
            if (i10 >= length) {
                return e.a(this.f31402a, I.n(CollectionsKt.n0(list, arrayList)), this.f31405d);
            }
            Object array = args[i10];
            int i12 = i11 + 1;
            ArrayList arrayList2 = this.f31407f;
            if (array == null && this.f31404c == CallMode.CALL_BY_NAME) {
                obj = this.f31408g.get(i11);
            } else {
                Class cls = (Class) arrayList2.get(i11);
                if (array instanceof Class) {
                    obj = null;
                } else {
                    if (array instanceof c) {
                        array = p188ld.a.b((c) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            obj = null;
                        } else if (objArr instanceof c[]) {
                            Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                            c[] cVarArr = (c[]) array;
                            ArrayList arrayList3 = new ArrayList(cVarArr.length);
                            for (c cVar : cVarArr) {
                                arrayList3.add(p188ld.a.b(cVar));
                            }
                            array = arrayList3.toArray(new Class[0]);
                        } else {
                            array = objArr;
                        }
                    }
                    obj = cls.isInstance(array) ? array : null;
                }
            }
            if (obj == null) {
                String str = list.get(i11);
                Class cls2 = (Class) arrayList2.get(i11);
                c cVarB = Intrinsics.a(cls2, Class.class) ? J.f31221a.b(c.class) : (cls2.isArray() && Intrinsics.a(cls2.getComponentType(), Class.class)) ? J.f31221a.b(c[].class) : p188ld.a.e(cls2);
                if (Intrinsics.a(cVarB.p(), J.f31221a.b(Object[].class).p())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cVarB.p());
                    sb2.append('<');
                    Class<?> componentType = p188ld.a.b(cVarB).getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    sb2.append(p188ld.a.e(componentType).p());
                    sb2.append('>');
                    strP = sb2.toString();
                } else {
                    strP = cVarB.p();
                }
                throw new IllegalArgumentException("Argument #" + i11 + ' ' + str + " is not of the required type " + strP);
            }
            arrayList.add(obj);
            i10++;
            i11 = i12;
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    /* JADX INFO: renamed from: getReturnType */
    public final Type getF31411b() {
        return this.f31402a;
    }
}
