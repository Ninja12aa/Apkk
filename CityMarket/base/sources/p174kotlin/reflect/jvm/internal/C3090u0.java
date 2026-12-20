package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import Zd.l;
import android.support.v4.media.session.c;
import java.util.Collection;
import java.util.List;
import kotlin.Triple;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KPackageImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/u0;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "LZd/l;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3090u0 extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f32904f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Class<?> f32905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f32906e;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.u0$a */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/u0$a;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$b;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/u0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f32907g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Y0.a f32908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Y0.a f32909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Object f32910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final Object f32911f;

        static {
            B b10 = new B(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
            K k10 = J.f31221a;
            f32907g = new j[]{k10.f(b10), c.p(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, k10), c.p(a.class, "members", "getMembers()Ljava/util/Collection;", 0, k10)};
        }

        public a(C3090u0 c3090u0) {
            super(c3090u0);
            this.f32908c = Y0.a(null, new C3081p0(c3090u0));
            this.f32909d = Y0.a(null, new C3083q0(this));
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            this.f32910e = m.a(lazyThreadSafetyMode, new C3084r0(this, c3090u0));
            this.f32911f = m.a(lazyThreadSafetyMode, new C3086s0(this));
            Y0.a(null, new C3088t0(c3090u0, this));
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.u0$b */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends C2986p implements Function2<p046ce.J, g, M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f32912a = new b();

        public b() {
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

    public C3090u0(@NotNull Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f32905d = jClass;
        this.f32906e = m.a(LazyThreadSafetyMode.PUBLICATION, new C3079o0(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<M> A(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a aVar = (a) this.f32906e.getValue();
        aVar.getClass();
        j<Object> jVar = a.f32907g[1];
        Object objInvoke = aVar.f32909d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return ((l) objInvoke).b(name, NoLookupLocation.FROM_REFLECTION);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C3090u0) {
            if (Intrinsics.a(this.f32905d, ((C3090u0) obj).f32905d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f32905d.hashCode();
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2983h
    @NotNull
    public final Class<?> k() {
        return this.f32905d;
    }

    @NotNull
    public final String toString() {
        return "file class " + C0610f.a(this.f32905d).a();
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.c> v() {
        return EmptyList.f31207a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<e> w(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a aVar = (a) this.f32906e.getValue();
        aVar.getClass();
        j<Object> jVar = a.f32907g[1];
        Object objInvoke = aVar.f32909d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return ((l) objInvoke).g(name, NoLookupLocation.FROM_REFLECTION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    public final M x(int i10) {
        Triple triple = (Triple) ((a) this.f32906e.getValue()).f32911f.getValue();
        if (triple == null) {
            return null;
        }
        Rd.f fVar = (Rd.f) triple.f10360a;
        p174kotlin.reflect.jvm.internal.impl.metadata.e eVar = (p174kotlin.reflect.jvm.internal.impl.metadata.e) triple.f10361b;
        Rd.e eVar2 = (Rd.e) triple.f10362c;
        h.f<p174kotlin.reflect.jvm.internal.impl.metadata.e, List<g>> packageLocalVariable = JvmProtoBuf.f32282n;
        Intrinsics.checkNotNullExpressionValue(packageLocalVariable, "packageLocalVariable");
        g gVar = (g) Qd.e.b(eVar, packageLocalVariable, i10);
        if (gVar == null) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.metadata.j jVar = eVar.f32164g;
        Intrinsics.checkNotNullExpressionValue(jVar, "getTypeTable(...)");
        return (M) f1.f(this.f32905d, gVar, fVar, new Qd.g(jVar), eVar2, b.f32912a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Class<?> z() {
        Class<?> cls = (Class) ((a) this.f32906e.getValue()).f32910e.getValue();
        return cls == null ? this.f32905d : cls;
    }
}
