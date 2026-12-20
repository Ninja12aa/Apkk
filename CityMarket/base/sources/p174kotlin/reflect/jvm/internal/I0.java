package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.AbstractC2982f;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.g;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.f;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p183l7.h;
import p183l7.i;
import p394yd.M;
import p394yd.N;
import p394yd.O;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004\u0015\u0016\u0017\u0018B5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lkotlin/reflect/jvm/internal/I0;", "V", "Lkotlin/reflect/jvm/internal/z;", "Lkotlin/reflect/j;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", Constants.NAME, "signature", "Lyd/M;", "descriptorInitialValue", "", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "a", "c", "d", "b", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class I0<V> extends AbstractC3099z<V> implements j<V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final Object f31304m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final KDeclarationContainerImpl f31305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f31306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f31307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Object f31308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f31309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Y0.a<M> f31310l;

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lkotlin/reflect/jvm/internal/I0$a;", "PropertyType", "ReturnType", "Lkotlin/reflect/jvm/internal/z;", "Lkotlin/reflect/j$a;", "Lkotlin/reflect/g;", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/descriptors/f;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a<PropertyType, ReturnType> extends AbstractC3099z<ReturnType> implements g<ReturnType>, j.a<PropertyType> {
        @NotNull
        public abstract f A();

        @NotNull
        public abstract I0<PropertyType> B();

        @Override // p174kotlin.reflect.g
        public final boolean isExternal() {
            return A().isExternal();
        }

        @Override // p174kotlin.reflect.g
        public final boolean isInfix() {
            return A().isInfix();
        }

        @Override // p174kotlin.reflect.g
        public final boolean isInline() {
            return A().isInline();
        }

        @Override // p174kotlin.reflect.g
        public final boolean isOperator() {
            return A().isOperator();
        }

        @Override // p174kotlin.reflect.b
        public final boolean isSuspend() {
            return A().isSuspend();
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        @NotNull
        /* JADX INFO: renamed from: u */
        public final KDeclarationContainerImpl getF31305g() {
            return B().f31305g;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        @Nullable
        public final p174kotlin.reflect.jvm.internal.calls.a<?> v() {
            return null;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        public final boolean z() {
            return B().z();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/I0$b;", "", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/I0$c;", "V", "Lkotlin/reflect/jvm/internal/I0$a;", "Lkotlin/reflect/j$b;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c<V> extends a<V, V> implements j.b<V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f31311i = {J.f31221a.f(new B(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final Y0.a f31312g = Y0.a(null, new J0(this));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final Object f31313h = m.a(LazyThreadSafetyMode.PUBLICATION, new K0(this));

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final f A() {
            j<Object> jVar = f31311i[0];
            Object objInvoke = this.f31312g.invoke();
            Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
            return (N) objInvoke;
        }

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof c) && Intrinsics.a(B(), ((c) obj).B());
        }

        @Override // p174kotlin.reflect.b
        @NotNull
        /* JADX INFO: renamed from: getName */
        public final String getF31306h() {
            return h.h(new StringBuilder("<get-"), B().f31306h, '>');
        }

        public final int hashCode() {
            return B().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        @NotNull
        public final p174kotlin.reflect.jvm.internal.calls.a<?> t() {
            return (p174kotlin.reflect.jvm.internal.calls.a) this.f31313h.getValue();
        }

        @NotNull
        public final String toString() {
            return "getter of " + B();
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        public final CallableMemberDescriptor w() {
            j<Object> jVar = f31311i[0];
            Object objInvoke = this.f31312g.invoke();
            Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
            return (N) objInvoke;
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/I0$d;", "V", "Lkotlin/reflect/jvm/internal/I0$a;", "", "Lkotlin/reflect/h$a;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class d<V> extends a<V, Unit> implements kotlin.reflect.h.a<V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f31314i = {J.f31221a.f(new B(d.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final Y0.a f31315g = Y0.a(null, new L0(this));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final Object f31316h = m.a(LazyThreadSafetyMode.PUBLICATION, new M0(this));

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final f A() {
            j<Object> jVar = f31314i[0];
            Object objInvoke = this.f31315g.invoke();
            Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
            return (O) objInvoke;
        }

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof d) && Intrinsics.a(B(), ((d) obj).B());
        }

        @Override // p174kotlin.reflect.b
        @NotNull
        /* JADX INFO: renamed from: getName */
        public final String getF31306h() {
            return h.h(new StringBuilder("<set-"), B().f31306h, '>');
        }

        public final int hashCode() {
            return B().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        @NotNull
        public final p174kotlin.reflect.jvm.internal.calls.a<?> t() {
            return (p174kotlin.reflect.jvm.internal.calls.a) this.f31316h.getValue();
        }

        @NotNull
        public final String toString() {
            return "setter of " + B();
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
        public final CallableMemberDescriptor w() {
            j<Object> jVar = f31314i[0];
            Object objInvoke = this.f31315g.invoke();
            Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
            return (O) objInvoke;
        }
    }

    static {
        new b(null);
        f31304m = new Object();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    private I0(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, M m10, Object obj) {
        this.f31305g = kDeclarationContainerImpl;
        this.f31306h = str;
        this.f31307i = str2;
        this.f31308j = obj;
        this.f31309k = m.a(LazyThreadSafetyMode.PUBLICATION, new G0(this));
        Y0.a<M> aVarA = Y0.a(m10, new H0(this));
        Intrinsics.checkNotNullExpressionValue(aVarA, "lazySoft(...)");
        this.f31310l = aVarA;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strC = descriptor.getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        d1.f31445a.getClass();
        this(container, strC, d1.b(descriptor).getF32887f(), descriptor, AbstractC2982f.NO_RECEIVER);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [Zc.l, java.lang.Object] */
    @Nullable
    public final Member A() {
        if (!w().O()) {
            return null;
        }
        d1 d1Var = d1.f31445a;
        M mW = w();
        d1Var.getClass();
        AbstractC3078o abstractC3078oB = d1.b(mW);
        if (abstractC3078oB instanceof AbstractC3078o.c) {
            AbstractC3078o.c cVar = (AbstractC3078o.c) abstractC3078oB;
            JvmProtoBuf.d dVar = cVar.f32884c;
            if ((dVar.f32340b & 16) == 16) {
                JvmProtoBuf.c cVar2 = dVar.f32345g;
                int i10 = cVar2.f32329b;
                if ((i10 & 1) != 1 || (i10 & 2) != 2) {
                    return null;
                }
                int i11 = cVar2.f32330c;
                Qd.c cVar3 = cVar.f32885d;
                return this.f31305g.u(cVar3.getString(i11), cVar3.getString(cVar2.f32331d));
            }
        }
        return (Field) this.f31309k.getValue();
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final M w() {
        M mInvoke = this.f31310l.invoke();
        Intrinsics.checkNotNullExpressionValue(mInvoke, "invoke(...)");
        return mInvoke;
    }

    @NotNull
    public abstract c<V> C();

    public final boolean equals(@Nullable Object obj) {
        I0<?> i0C = f1.c(obj);
        return i0C != null && Intrinsics.a(this.f31305g, i0C.f31305g) && Intrinsics.a(this.f31306h, i0C.f31306h) && Intrinsics.a(this.f31307i, i0C.f31307i) && Intrinsics.a(this.f31308j, i0C.f31308j);
    }

    @Override // p174kotlin.reflect.b
    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getF31306h() {
        return this.f31306h;
    }

    public final int hashCode() {
        return this.f31307i.hashCode() + i.a(this.f31305g.hashCode() * 31, 31, this.f31306h);
    }

    @Override // p174kotlin.reflect.b
    public final boolean isSuspend() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    public final p174kotlin.reflect.jvm.internal.calls.a<?> t() {
        return C().t();
    }

    @NotNull
    public final String toString() {
        c1 c1Var = c1.f31399a;
        M mW = w();
        c1Var.getClass();
        return c1.c(mW);
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final KDeclarationContainerImpl getF31305g() {
        return this.f31305g;
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @Nullable
    public final p174kotlin.reflect.jvm.internal.calls.a<?> v() {
        C().getClass();
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    public final boolean z() {
        return this.f31308j != AbstractC2982f.NO_RECEIVER;
    }
}
