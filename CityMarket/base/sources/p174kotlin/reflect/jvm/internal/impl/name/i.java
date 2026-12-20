package p174kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.H;
import p174kotlin.collections.O;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f32411a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f32412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final c f32413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f32414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final c f32415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final c f32416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final c f32417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final c f32418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f32419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final b f32420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final b f32421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final b f32422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final b f32423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final b f32424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final b f32425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final b f32426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final b f32427q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final b f32428r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final Set<b> f32429s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final Set<b> f32430t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final b f32431u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final b f32432v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final b f32433w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public static final b f32434x;

    static {
        c cVar = new c("kotlin");
        f32412b = cVar;
        f fVarJ = f.j("reflect");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        c cVarA = cVar.a(fVarJ);
        f32413c = cVarA;
        f fVarJ2 = f.j("collections");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        c cVarA2 = cVar.a(fVarJ2);
        f32414d = cVarA2;
        f fVarJ3 = f.j("ranges");
        Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
        c cVarA3 = cVar.a(fVarJ3);
        f32415e = cVarA3;
        f fVarJ4 = f.j("jvm");
        Intrinsics.checkNotNullExpressionValue(fVarJ4, "identifier(...)");
        c cVarA4 = cVar.a(fVarJ4);
        f fVarJ5 = f.j("annotations");
        Intrinsics.checkNotNullExpressionValue(fVarJ5, "identifier(...)");
        c cVarA5 = cVar.a(fVarJ5);
        f fVarJ6 = f.j("jvm");
        Intrinsics.checkNotNullExpressionValue(fVarJ6, "identifier(...)");
        cVarA5.a(fVarJ6);
        f fVarJ7 = f.j("internal");
        Intrinsics.checkNotNullExpressionValue(fVarJ7, "identifier(...)");
        cVarA4.a(fVarJ7);
        f fVarJ8 = f.j("functions");
        Intrinsics.checkNotNullExpressionValue(fVarJ8, "identifier(...)");
        cVarA4.a(fVarJ8);
        f fVarJ9 = f.j("annotation");
        Intrinsics.checkNotNullExpressionValue(fVarJ9, "identifier(...)");
        c cVarA6 = cVar.a(fVarJ9);
        f32416f = cVarA6;
        f fVarJ10 = f.j("internal");
        Intrinsics.checkNotNullExpressionValue(fVarJ10, "identifier(...)");
        c cVarA7 = cVar.a(fVarJ10);
        f fVarJ11 = f.j("ir");
        Intrinsics.checkNotNullExpressionValue(fVarJ11, "identifier(...)");
        cVarA7.a(fVarJ11);
        f fVarJ12 = f.j("coroutines");
        Intrinsics.checkNotNullExpressionValue(fVarJ12, "identifier(...)");
        c cVarA8 = cVar.a(fVarJ12);
        f32417g = cVarA8;
        f fVarJ13 = f.j("enums");
        Intrinsics.checkNotNullExpressionValue(fVarJ13, "identifier(...)");
        f32418h = cVar.a(fVarJ13);
        f fVarJ14 = f.j("contracts");
        Intrinsics.checkNotNullExpressionValue(fVarJ14, "identifier(...)");
        cVar.a(fVarJ14);
        f fVarJ15 = f.j("concurrent");
        Intrinsics.checkNotNullExpressionValue(fVarJ15, "identifier(...)");
        cVar.a(fVarJ15);
        f fVarJ16 = f.j("test");
        Intrinsics.checkNotNullExpressionValue(fVarJ16, "identifier(...)");
        cVar.a(fVarJ16);
        c[] elements = {cVar, cVarA2, cVarA3, cVarA6};
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2978n.I(elements);
        c[] elements2 = {cVar, cVarA2, cVarA3, cVarA6, cVarA, cVarA7, cVarA8};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        C2978n.I(elements2);
        j.a("Nothing");
        f32419i = j.a("Unit");
        f32420j = j.a("Any");
        f32421k = j.a("Enum");
        j.a("Annotation");
        f32422l = j.a("Array");
        b bVarA = j.a("Boolean");
        b bVarA2 = j.a("Char");
        b bVarA3 = j.a("Byte");
        b bVarA4 = j.a("Short");
        b bVarA5 = j.a("Int");
        b bVarA6 = j.a("Long");
        b bVarA7 = j.a("Float");
        b bVarA8 = j.a("Double");
        f32423m = j.g(bVarA3);
        f32424n = j.g(bVarA4);
        f32425o = j.g(bVarA5);
        f32426p = j.g(bVarA6);
        j.a("CharSequence");
        f32427q = j.a("String");
        j.a("Throwable");
        j.a("Cloneable");
        j.f("KProperty");
        j.f("KMutableProperty");
        j.f("KProperty0");
        j.f("KMutableProperty0");
        j.f("KProperty1");
        j.f("KMutableProperty1");
        j.f("KProperty2");
        j.f("KMutableProperty2");
        f32428r = j.f("KFunction");
        j.f("KClass");
        j.f("KCallable");
        j.f("KType");
        j.a("Comparable");
        j.a("Number");
        j.a("Function");
        b[] elements3 = {bVarA, bVarA2, bVarA3, bVarA4, bVarA5, bVarA6, bVarA7, bVarA8};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        Set<b> setI = C2978n.I(elements3);
        f32429s = setI;
        b[] elements4 = {bVarA3, bVarA4, bVarA5, bVarA6};
        Intrinsics.checkNotNullParameter(elements4, "elements");
        C2978n.I(elements4);
        int iC = H.c(q.m(setI, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj : setI) {
            linkedHashMap.put(obj, j.d(((b) obj).f()));
        }
        j.c(linkedHashMap);
        b[] elements5 = {f32423m, f32424n, f32425o, f32426p};
        Intrinsics.checkNotNullParameter(elements5, "elements");
        Set<b> setI2 = C2978n.I(elements5);
        f32430t = setI2;
        int iC2 = H.c(q.m(setI2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC2 >= 16 ? iC2 : 16);
        for (Object obj2 : setI2) {
            linkedHashMap2.put(obj2, j.d(((b) obj2).f()));
        }
        j.c(linkedHashMap2);
        Set<b> set = f32429s;
        Set<b> set2 = f32430t;
        LinkedHashSet linkedHashSetF = O.f(set, set2);
        b bVar = f32427q;
        O.g(linkedHashSetF, bVar);
        f32411a.getClass();
        c cVar2 = f32417g;
        f fVarJ17 = f.j("Continuation");
        Intrinsics.checkNotNullExpressionValue(fVarJ17, "identifier(...)");
        new b(cVar2, fVarJ17);
        j.b("Iterator");
        j.b("Iterable");
        j.b("Collection");
        j.b("List");
        j.b("ListIterator");
        j.b("Set");
        b bVarB = j.b("Map");
        j.b("MutableIterator");
        j.b("CharIterator");
        j.b("MutableIterable");
        j.b("MutableCollection");
        f32431u = j.b("MutableList");
        j.b("MutableListIterator");
        f32432v = j.b("MutableSet");
        b bVarB2 = j.b("MutableMap");
        f32433w = bVarB2;
        f fVarJ18 = f.j("Entry");
        Intrinsics.checkNotNullExpressionValue(fVarJ18, "identifier(...)");
        bVarB.d(fVarJ18);
        f fVarJ19 = f.j("MutableEntry");
        Intrinsics.checkNotNullExpressionValue(fVarJ19, "identifier(...)");
        bVarB2.d(fVarJ19);
        j.a("Result");
        j.e("IntRange");
        j.e("LongRange");
        j.e("CharRange");
        c cVar3 = f32416f;
        f fVarJ20 = f.j("AnnotationRetention");
        Intrinsics.checkNotNullExpressionValue(fVarJ20, "identifier(...)");
        new b(cVar3, fVarJ20);
        f fVarJ21 = f.j("AnnotationTarget");
        Intrinsics.checkNotNullExpressionValue(fVarJ21, "identifier(...)");
        new b(cVar3, fVarJ21);
        j.a("DeprecationLevel");
        c cVar4 = f32418h;
        f fVarJ22 = f.j("EnumEntries");
        Intrinsics.checkNotNullExpressionValue(fVarJ22, "identifier(...)");
        f32434x = new b(cVar4, fVarJ22);
        O.g(O.g(O.g(O.g(O.f(set, set2), bVar), f32419i), f32420j), f32421k);
    }

    private i() {
    }
}
