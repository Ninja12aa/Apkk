package p174kotlin.reflect.jvm.internal;

import Bd.C0545m;
import Bd.r;
import Ed.C0610f;
import Zd.l;
import java.util.Collection;
import java.util.List;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1514m;
import p046ce.C1516o;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.P;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p174kotlin.text.n;
import p183l7.h;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.M;
import p394yd.T;

/* JADX INFO: compiled from: KClassImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001\u0019B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, d2 = {"Lkotlin/reflect/jvm/internal/W;", "", "T", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/c;", "Lkotlin/reflect/jvm/internal/Y;", "Lkotlin/reflect/jvm/internal/V0;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lyd/b;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/name/b;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "classId", "LZd/l;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W<T> extends KDeclarationContainerImpl implements p174kotlin.reflect.c<T>, Y, V0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f31372f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Class<T> f31373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f31374e;

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/W$a;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$b;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/W;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f31375m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Y0.a f31376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Y0.a f31377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Y0.a f31378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final Object f31379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final Y0.a f31380g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final Y0.a f31381h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final Y0.a f31382i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final Y0.a f31383j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final Y0.a f31384k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public final Y0.a f31385l;

        static {
            B b10 = new B(a.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0);
            K k10 = J.f31221a;
            f31375m = new j[]{k10.f(b10), android.support.v4.media.session.c.p(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0, k10), android.support.v4.media.session.c.p(a.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0, k10), android.support.v4.media.session.c.p(a.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0, k10), android.support.v4.media.session.c.p(a.class, "constructors", "getConstructors()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0, k10), android.support.v4.media.session.c.p(a.class, "supertypes", "getSupertypes()Ljava/util/List;", 0, k10), android.support.v4.media.session.c.p(a.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0, k10), android.support.v4.media.session.c.p(a.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0, k10), android.support.v4.media.session.c.p(a.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0, k10)};
        }

        public a(W w10) {
            super(w10);
            this.f31376c = Y0.a(null, new B(w10));
            Y0.a(null, new M(this));
            this.f31377d = Y0.a(null, new N(w10, this));
            this.f31378e = Y0.a(null, new O(w10));
            Y0.a(null, new P(w10));
            Y0.a(null, new Q(this));
            this.f31379f = m.a(LazyThreadSafetyMode.PUBLICATION, new S(this, w10));
            Y0.a(null, new T(this, w10));
            Y0.a(null, new U(this, w10));
            Y0.a(null, new V(this));
            this.f31380g = Y0.a(null, new C(w10));
            this.f31381h = Y0.a(null, new D(w10));
            this.f31382i = Y0.a(null, new E(w10));
            this.f31383j = Y0.a(null, new F(w10));
            this.f31384k = Y0.a(null, new G(this));
            this.f31385l = Y0.a(null, new H(this));
            Y0.a(null, new I(this));
            Y0.a(null, new J(this));
        }

        @NotNull
        public final InterfaceC3364b a() {
            j<Object> jVar = f31375m[0];
            Object objInvoke = this.f31376c.invoke();
            Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
            return (InterfaceC3364b) objInvoke;
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31386a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f31386a = iArr;
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends C2986p implements Function2<p046ce.J, g, M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f31387a = new c();

        public c() {
            super(2, p046ce.J.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final M invoke(p046ce.J j10, g gVar) {
            p046ce.J p10 = j10;
            g p11 = gVar;
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return p10.f(p11);
        }
    }

    public W(@NotNull Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f31373d = jClass;
        this.f31374e = m.a(LazyThreadSafetyMode.PUBLICATION, new A(this));
    }

    public static C0545m G(p174kotlin.reflect.jvm.internal.impl.name.b bVar, Dd.j jVar) {
        C1514m c1514m = jVar.f1311a;
        C0545m c0545m = new C0545m(new r(c1514m.f16803b, bVar.f32385a), bVar.f(), Modality.FINAL, ClassKind.CLASS, C2979o.c(c1514m.f16803b.p().k("Any").u()), T.f38018a, false, c1514m.f16802a);
        c0545m.K0(new X(c0545m, c1514m.f16802a), EmptySet.f31178a, null);
        return c0545m;
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<M> A(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        l lVarS = a().u().s();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        Collection collectionB = lVarS.b(name, noLookupLocation);
        l lVarS2 = a().S();
        Intrinsics.checkNotNullExpressionValue(lVarS2, "getStaticScope(...)");
        return CollectionsKt.V(lVarS2.b(name, noLookupLocation), collectionB);
    }

    public final p174kotlin.reflect.jvm.internal.impl.name.b H() {
        PrimitiveType primitiveType;
        d1.f31445a.getClass();
        Class<T> klass = this.f31373d;
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            primitiveType = componentType.isPrimitive() ? JvmPrimitiveType.get(componentType.getSimpleName()).getPrimitiveType() : null;
            if (primitiveType != null) {
                return new p174kotlin.reflect.jvm.internal.impl.name.b(p.f37456l, primitiveType.getArrayTypeName());
            }
            kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVarG = p.a.f37500h.g();
            aVar.getClass();
            return kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarG);
        }
        if (klass.equals(Void.TYPE)) {
            return d1.f31446b;
        }
        primitiveType = klass.isPrimitive() ? JvmPrimitiveType.get(klass.getSimpleName()).getPrimitiveType() : null;
        if (primitiveType != null) {
            return new p174kotlin.reflect.jvm.internal.impl.name.b(p.f37456l, primitiveType.getTypeName());
        }
        p174kotlin.reflect.jvm.internal.impl.name.b bVarA = C0610f.a(klass);
        if (bVarA.f32387c) {
            return bVarA;
        }
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
        p174kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        p174kotlin.reflect.jvm.internal.impl.name.b bVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31526i.get(fqName.f32390a);
        return bVar != null ? bVar : bVarA;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.Y
    @NotNull
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3364b a() {
        return ((a) this.f31374e.getValue()).a();
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof W) && p188ld.a.c(this).equals(p188ld.a.c((p174kotlin.reflect.c) obj));
    }

    @Override // p174kotlin.reflect.c
    public final int hashCode() {
        return p188ld.a.c(this).hashCode();
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2983h
    @NotNull
    public final Class<T> k() {
        return this.f31373d;
    }

    @Override // p174kotlin.reflect.c
    public final boolean n() {
        return a().n();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.c
    @Nullable
    public final String p() {
        a aVar = (a) this.f31374e.getValue();
        aVar.getClass();
        j<Object> jVar = a.f31375m[3];
        return (String) aVar.f31378e.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.c
    @Nullable
    public final String q() {
        a aVar = (a) this.f31374e.getValue();
        aVar.getClass();
        j<Object> jVar = a.f31375m[2];
        return (String) aVar.f31377d.invoke();
    }

    @Override // p174kotlin.reflect.c
    public final boolean r(@Nullable Object obj) {
        List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
        Class<T> cls = this.f31373d;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Integer num = C0610f.f1776d.get(cls);
        if (num != null) {
            return P.f(num.intValue(), obj);
        }
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Class<T> cls2 = (Class) C0610f.f1775c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("class ");
        p174kotlin.reflect.jvm.internal.impl.name.b bVarH = H();
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = bVarH.f32385a;
        String strH = cVar.f32390a.c() ? "" : h.h(new StringBuilder(), cVar.f32390a.f32394a, '.');
        sb2.append(strH + n.n(bVarH.f32386b.f32390a.f32394a, '.', '$'));
        return sb2.toString();
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.c> v() {
        InterfaceC3364b interfaceC3364bA = a();
        if (interfaceC3364bA.f() == ClassKind.INTERFACE || interfaceC3364bA.f() == ClassKind.OBJECT) {
            return EmptyList.f31207a;
        }
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collectionM = interfaceC3364bA.m();
        Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
        return collectionM;
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<e> w(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        l lVarS = a().u().s();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> collectionG = lVarS.g(name, noLookupLocation);
        l lVarS2 = a().S();
        Intrinsics.checkNotNullExpressionValue(lVarS2, "getStaticScope(...)");
        return CollectionsKt.V(lVarS2.g(name, noLookupLocation), collectionG);
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    public final M x(int i10) {
        Class<?> declaringClass;
        Class<T> cls = this.f31373d;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((W) p188ld.a.e(declaringClass)).x(i10);
        }
        InterfaceC3364b interfaceC3364bA = a();
        p078ee.n nVar = interfaceC3364bA instanceof p078ee.n ? (p078ee.n) interfaceC3364bA : null;
        if (nVar == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.h.f<ProtoBuf$Class, List<g>> classLocalVariable = JvmProtoBuf.f32278j;
        Intrinsics.checkNotNullExpressionValue(classLocalVariable, "classLocalVariable");
        g gVar = (g) Qd.e.b(nVar.f27059f, classLocalVariable, i10);
        if (gVar == null) {
            return null;
        }
        C1516o c1516o = nVar.f27066m;
        return (M) f1.f(this.f31373d, gVar, c1516o.f16824b, c1516o.f16826d, nVar.f27060g, c.f31387a);
    }
}
