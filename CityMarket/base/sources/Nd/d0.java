package Nd;

import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0932h f5183a = new C0932h(NullabilityQualifier.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0932h f5184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0932h f5185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f5186d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        f5184b = new C0932h(nullabilityQualifier, null, false, false, 8, null);
        f5185c = new C0932h(nullabilityQualifier, null, true, false, 8, null);
        p174kotlin.reflect.jvm.internal.impl.load.kotlin.F f10 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f31718a;
        f10.getClass();
        String strF = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f("Object");
        String strE = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("Predicate");
        String strE2 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("Function");
        String strE3 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("Consumer");
        String strE4 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("BiFunction");
        String strE5 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("BiConsumer");
        String strE6 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("UnaryOperator");
        String strG = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("stream/Stream");
        String strG2 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("Optional");
        l0 l0Var = new l0();
        new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("Iterator")).a("forEachRemaining", null, new C0935k(strE3));
        new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f("Iterable")).a("spliterator", null, new C0945v(f10));
        l0.a aVar = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("Collection"));
        aVar.a("removeIf", null, new G(strE));
        aVar.a("stream", null, new S(strG));
        aVar.a("parallelStream", null, new X(strG));
        l0.a aVar2 = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("List"));
        aVar2.a("replaceAll", null, new Y(strE6));
        aVar2.a("addFirst", "2.1", new Z(strF));
        aVar2.a("addLast", "2.1", new a0(strF));
        aVar2.a("removeFirst", "2.1", new b0(strF));
        aVar2.a("removeLast", "2.1", new c0(strF));
        l0.a aVar3 = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("LinkedList"));
        aVar3.a("addFirst", "2.1", new C0936l(strF));
        aVar3.a("addLast", "2.1", new C0937m(strF));
        aVar3.a("removeFirst", "2.1", new C0938n(strF));
        aVar3.a("removeLast", "2.1", new C0939o(strF));
        l0.a aVar4 = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("LinkedHashSet"));
        aVar4.a("addFirst", "2.2", new C0940p(strF));
        aVar4.a("addLast", "2.2", new C0941q(strF));
        aVar4.a("removeFirst", "2.2", new r(strF));
        aVar4.a("removeLast", "2.2", new C0942s(strF));
        aVar4.a("getFirst", "2.2", new C0943t(strF));
        aVar4.a("getLast", "2.2", new C0944u(strF));
        l0.a aVar5 = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("Map"));
        aVar5.a("forEach", null, new C0946w(strE5));
        aVar5.a("putIfAbsent", null, new C0947x(strF));
        aVar5.a("replace", null, new C0948y(strF));
        aVar5.a("replace", null, new C0949z(strF));
        aVar5.a("replaceAll", null, new A(strE4));
        aVar5.a("compute", null, new B(strF, strE4));
        aVar5.a("computeIfAbsent", null, new C(strF, strE2));
        aVar5.a("computeIfPresent", null, new D(strF, strE4));
        aVar5.a("merge", null, new E(strF, strE4));
        l0.a aVar6 = new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("LinkedHashMap"));
        aVar6.a("putFirst", "2.2", new F(strF));
        aVar6.a("putLast", "2.2", new H(strF));
        l0.a aVar7 = new l0.a(l0Var, strG2);
        aVar7.a("empty", null, new I(strG2));
        aVar7.a("of", null, new J(strF, strG2));
        aVar7.a("ofNullable", null, new K(strF, strG2));
        aVar7.a("get", null, new L(strF));
        aVar7.a("ifPresent", null, new M(strE3));
        new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f("ref/Reference")).a("get", null, new N(strF));
        new l0.a(l0Var, strE).a("test", null, new O(strF));
        new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("BiPredicate")).a("test", null, new P(strF));
        new l0.a(l0Var, strE3).a("accept", null, new Q(strF));
        new l0.a(l0Var, strE5).a("accept", null, new T(strF));
        new l0.a(l0Var, strE2).a("apply", null, new U(strF));
        new l0.a(l0Var, strE4).a("apply", null, new V(strF));
        new l0.a(l0Var, p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.e("Supplier")).a("get", null, new W(strF));
        f5186d = l0Var.f5216a;
    }
}
