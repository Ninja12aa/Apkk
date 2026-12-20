package p174kotlin.reflect.jvm.internal;

import Bd.C0543k;
import Dd.e;
import Ed.C0610f;
import Zd.l;
import Zd.o;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.InterfaceC2983h;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/h;", "<init>", "()V", "b", "MemberBelonginess", "c", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class KDeclarationContainerImpl implements InterfaceC2983h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f31323a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f31324b = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Regex f31325c = new Regex("<v#(\\d+)>");

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "DECLARED", "INHERITED", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum MemberBelonginess {
        DECLARED,
        INHERITED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        public final boolean accept(@NotNull CallableMemberDescriptor member) {
            Intrinsics.checkNotNullParameter(member, "member");
            return member.f().isReal() == (this == DECLARED);
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "", "<init>", "()V", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$b;", "", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public abstract class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f31326b = {J.f31221a.f(new B(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Y0.a f31327a;

        public b(KDeclarationContainerImpl kDeclarationContainerImpl) {
            this.f31327a = Y0.a(null, new C2994d0(kDeclarationContainerImpl));
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$c;", "", "", "Ljava/lang/Class;", Constants.PARAMETERS, "returnType", "<init>", "(Ljava/util/List;Ljava/lang/Class;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<Class<?>> f31328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Class<?> f31329b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull List<? extends Class<?>> parameters, @Nullable Class<?> cls) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f31328a = parameters;
            this.f31329b = cls;
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"kotlin/reflect/jvm/internal/KDeclarationContainerImpl$d", "Lkotlin/reflect/jvm/internal/j;", "Lkotlin/reflect/jvm/internal/impl/descriptors/c;", "descriptor", "", "data", "Lkotlin/reflect/jvm/internal/z;", "visitConstructorDescriptor", "(Lorg/jetbrains/kotlin/descriptors/ConstructorDescriptor;Lkotlin/Unit;)Lkotlin/reflect/jvm/internal/z;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends C3068j {
        public d(KDeclarationContainerImpl kDeclarationContainerImpl) {
            super(kDeclarationContainerImpl);
        }

        @Override // Bd.C0549q, p394yd.InterfaceC3371i
        public final Object a(C0543k descriptor, Object obj) {
            Unit data = (Unit) obj;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    public static Method B(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        Class<?> clsA;
        Method methodB;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodF = F(cls, str, clsArr, cls2);
        if (methodF != null) {
            return methodF;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodB = B(superclass, str, clsArr, cls2, z10)) != null) {
            return methodB;
        }
        ArrayIterator arrayIteratorA = C2981c.a(cls.getInterfaces());
        while (arrayIteratorA.hasNext()) {
            Class cls3 = (Class) arrayIteratorA.next();
            Intrinsics.c(cls3);
            Method methodB2 = B(cls3, str, clsArr, cls2, z10);
            if (methodB2 != null) {
                return methodB2;
            }
            if (z10 && (clsA = e.a(C0610f.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodF2 = F(clsA, str, clsArr, cls2);
                if (methodF2 != null) {
                    return methodF2;
                }
            }
        }
        return null;
    }

    public static Constructor E(List list, Class cls) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method F(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics.a(method.getName(), str) && Intrinsics.a(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static void s(ArrayList arrayList, List list, boolean z10) {
        Object objQ = CollectionsKt.Q(list);
        Class<?> cls = f31324b;
        if (Intrinsics.a(objQ, cls)) {
            list = list.subList(0, list.size() - 1);
        }
        arrayList.addAll(list);
        int size = (list.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        if (!z10) {
            cls = Object.class;
        }
        Intrinsics.c(cls);
        arrayList.add(cls);
    }

    @NotNull
    public abstract Collection<M> A(@NotNull f fVar);

    public final c C(String str, boolean z10) {
        int iE;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (str.charAt(i10) != ')') {
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (StringsKt.C("VZCBSIFJD", cCharAt)) {
                iE = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new W0("Unknown type prefix in the method signature: ".concat(str));
                }
                iE = StringsKt.E(str, ';', i10, false, 4) + 1;
            }
            arrayList.add(D(i10, iE, str));
            i10 = iE;
        }
        return new c(arrayList, z10 ? D(i10 + 1, str.length(), str) : null);
    }

    public final Class D(int i10, int i11, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = C0610f.d(k());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(n.n(strSubstring, '/', '.'));
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class clsD = D(i10 + 1, i11, str);
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = f1.f31453a;
            Intrinsics.checkNotNullParameter(clsD, "<this>");
            return Array.newInstance((Class<?>) clsD, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new W0("Unknown type prefix in the method signature: ".concat(str));
        }
    }

    @Nullable
    public final Method t(@NotNull String name, @NotNull String desc, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.a(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(k());
        }
        c cVarC = C(desc, true);
        s(arrayList, cVarC.f31328a, false);
        Class<?> clsZ = z();
        String strL = androidx.camera.camera2.pipe.internal.j.l(name, "$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> cls = cVarC.f31329b;
        Intrinsics.c(cls);
        return B(clsZ, strL, clsArr, cls, z10);
    }

    @Nullable
    public final Method u(@NotNull String name, @NotNull String desc) {
        Method methodB;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.a(name, "<init>")) {
            return null;
        }
        c cVarC = C(desc, true);
        Class[] clsArr = (Class[]) cVarC.f31328a.toArray(new Class[0]);
        Class<?> cls = cVarC.f31329b;
        Intrinsics.c(cls);
        Method methodB2 = B(z(), name, clsArr, cls, false);
        if (methodB2 != null) {
            return methodB2;
        }
        if (!z().isInterface() || (methodB = B(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodB;
    }

    @NotNull
    public abstract Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.c> v();

    @NotNull
    public abstract Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.e> w(@NotNull f fVar);

    @Nullable
    public abstract M x(int i10);

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    @NotNull
    public final Collection<AbstractC3099z<?>> y(@NotNull l scope, @NotNull MemberBelonginess belonginess) {
        AbstractC3099z abstractC3099z;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(belonginess, "belonginess");
        d dVar = new d(this);
        Collection<InterfaceC3369g> collectionA = o.a.a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC3369g interfaceC3369g : collectionA) {
            if (interfaceC3369g instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) interfaceC3369g;
                if (Intrinsics.a(callableMemberDescriptor.getVisibility(), C3376n.f38049h) || !belonginess.accept(callableMemberDescriptor)) {
                    abstractC3099z = null;
                } else {
                    abstractC3099z = (AbstractC3099z) interfaceC3369g.x(dVar, Unit.f31176a);
                }
            } else {
                abstractC3099z = null;
            }
            if (abstractC3099z != null) {
                arrayList.add(abstractC3099z);
            }
        }
        return CollectionsKt.i0(arrayList);
    }

    @NotNull
    public Class<?> z() {
        Class<?> clsK = k();
        List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
        Intrinsics.checkNotNullParameter(clsK, "<this>");
        Class<? extends Object> cls = C0610f.f1775c.get(clsK);
        return cls == null ? k() : cls;
    }
}
