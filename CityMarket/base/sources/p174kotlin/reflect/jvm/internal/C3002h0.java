package p174kotlin.reflect.jvm.internal;

import J5.w5;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.AbstractC2982f;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.InterfaceC2985n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.g;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p203md.a;
import p203md.b;
import p203md.c;
import p203md.d;
import p203md.e;
import p203md.f;
import p203md.h;
import p203md.i;
import p203md.j;
import p203md.k;
import p203md.l;
import p203md.m;
import p203md.n;
import p203md.o;
import p203md.p;
import p203md.q;
import p203md.r;
import p203md.s;
import p203md.t;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.f0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KFunctionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0002B7\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlin/reflect/jvm/internal/h0;", "Lkotlin/reflect/jvm/internal/z;", "", "Lkotlin/reflect/g;", "Lkotlin/jvm/internal/n;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", Constants.NAME, "signature", "Lkotlin/reflect/jvm/internal/impl/descriptors/e;", "descriptorInitialValue", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3002h0 extends AbstractC3099z<Object> implements InterfaceC2985n<Object>, g<Object>, Function0, Function1, a, b, c, d, e, f, p203md.g, h, i, j, Function2, k, l, m, n, o, p, q, r, s, t {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f31463m = {J.f31221a.f(new B(C3002h0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final KDeclarationContainerImpl f31464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f31465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Object f31466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Y0.a f31467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f31468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Object f31469l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3002h0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    private C3002h0(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, Object obj) {
        this.f31464g = kDeclarationContainerImpl;
        this.f31465h = str2;
        this.f31466i = obj;
        this.f31467j = Y0.a(eVar, new C2996e0(this, str));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f31468k = kotlin.m.a(lazyThreadSafetyMode, new C2998f0(this));
        this.f31469l = kotlin.m.a(lazyThreadSafetyMode, new C3000g0(this));
    }

    public /* synthetic */ C3002h0(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, eVar, (i10 & 16) != 0 ? AbstractC2982f.NO_RECEIVER : obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3002h0(@NotNull KDeclarationContainerImpl container, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.e descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strC = descriptor.getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        d1.f31445a.getClass();
        this(container, strC, d1.c(descriptor).getF32873b(), descriptor, null, 16, null);
    }

    public final p174kotlin.reflect.jvm.internal.calls.b<Constructor<?>> A(Constructor<?> constructor, p174kotlin.reflect.jvm.internal.impl.descriptors.e descriptor, boolean z10) {
        Object obj = this.f31466i;
        if (!z10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar = descriptor instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.b ? (p174kotlin.reflect.jvm.internal.impl.descriptors.b) descriptor : null;
            if (bVar != null && !C3376n.e(bVar.getVisibility())) {
                InterfaceC3364b interfaceC3364bC = bVar.C();
                Intrinsics.checkNotNullExpressionValue(interfaceC3364bC, "getConstructedClass(...)");
                if (!Td.j.f(interfaceC3364bC) && !Td.i.q(bVar.C())) {
                    List<f0> listH = bVar.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    List<f0> list = listH;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            P type = ((f0) it.next()).getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            if (w5.e(type)) {
                                return z() ? new kotlin.reflect.jvm.internal.calls.b.a(constructor, p347vd.i.a(obj, w())) : new p174kotlin.reflect.jvm.internal.calls.b.C0387b(constructor);
                            }
                        }
                    }
                }
            }
        }
        return z() ? new kotlin.reflect.jvm.internal.calls.b.c(constructor, p347vd.i.a(obj, w())) : new kotlin.reflect.jvm.internal.calls.b.e(constructor);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public final kotlin.reflect.jvm.internal.calls.b.h B(Method method, boolean z10) {
        P type;
        if (!z()) {
            return new kotlin.reflect.jvm.internal.calls.b.h.g(method);
        }
        p394yd.P pF0 = w().f0();
        Object objA = this.f31466i;
        if (pF0 == null || (type = pF0.getType()) == null || !Td.j.c(type)) {
            objA = p347vd.i.a(objA, w());
        } else {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) C2978n.v(parameterTypes);
            if (cls == null || !cls.isInterface()) {
                objA = p347vd.i.a(objA, w());
            }
        }
        return new kotlin.reflect.jvm.internal.calls.b.h.c(method, z10, objA);
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e w() {
        p174kotlin.reflect.j<Object> jVar = f31463m[0];
        Object objInvoke = this.f31467j.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.e) objInvoke;
    }

    @Override // p203md.n
    @Nullable
    public final Object a(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3) {
        return call(obj, obj2, obj3);
    }

    public final boolean equals(@Nullable Object obj) {
        C3002h0 c3002h0B = f1.b(obj);
        return c3002h0B != null && Intrinsics.a(this.f31464g, c3002h0B.f31464g) && Intrinsics.a(getF31306h(), c3002h0B.getF31306h()) && Intrinsics.a(this.f31465h, c3002h0B.f31465h) && Intrinsics.a(this.f31466i, c3002h0B.f31466i);
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2985n
    public final int getArity() {
        return p347vd.g.a(t());
    }

    @Override // p174kotlin.reflect.b
    @NotNull
    /* JADX INFO: renamed from: getName */
    public final String getF31306h() {
        String strC = w().getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return strC;
    }

    public final int hashCode() {
        return this.f31465h.hashCode() + ((getF31306h().hashCode() + (this.f31464g.hashCode() * 31)) * 31);
    }

    @Override // p174kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // p174kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Object obj) {
        return call(obj);
    }

    @Override // p174kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2) {
        return call(obj, obj2);
    }

    @Override // p174kotlin.reflect.g
    public final boolean isExternal() {
        return w().isExternal();
    }

    @Override // p174kotlin.reflect.g
    public final boolean isInfix() {
        return w().isInfix();
    }

    @Override // p174kotlin.reflect.g
    public final boolean isInline() {
        return w().isInline();
    }

    @Override // p174kotlin.reflect.g
    public final boolean isOperator() {
        return w().isOperator();
    }

    @Override // p174kotlin.reflect.b
    public final boolean isSuspend() {
        return w().isSuspend();
    }

    @Override // p203md.o
    @Nullable
    public final Object k(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    public final p174kotlin.reflect.jvm.internal.calls.a<?> t() {
        return (p174kotlin.reflect.jvm.internal.calls.a) this.f31468k.getValue();
    }

    @NotNull
    public final String toString() {
        c1 c1Var = c1.f31399a;
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarW = w();
        c1Var.getClass();
        return c1.b(eVarW);
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final KDeclarationContainerImpl getF31464g() {
        return this.f31464g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    @Nullable
    public final p174kotlin.reflect.jvm.internal.calls.a<?> v() {
        return (p174kotlin.reflect.jvm.internal.calls.a) this.f31469l.getValue();
    }

    @Override // p174kotlin.reflect.jvm.internal.AbstractC3099z
    public final boolean z() {
        return this.f31466i != AbstractC2982f.NO_RECEIVER;
    }
}
