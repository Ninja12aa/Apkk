package p173ke;

import com.medallia.digital.mobilesdk.W0;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.I;
import p174kotlin.collections.M;
import p174kotlin.collections.O;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.Regex;

/* JADX INFO: compiled from: OperatorNameConventions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f31141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final f f31142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final f f31143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final f f31144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final f f31145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final f f31146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final f f31147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final f f31148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final f f31149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final f f31150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final f f31151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final f f31152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final Regex f31153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final f f31154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final f f31155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final f f31156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final f f31157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final Set<f> f31158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final Set<f> f31159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final Set<f> f31160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final Object f31161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final Object f31162v;

    static {
        new t();
        f fVarJ = f.j("getValue");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f31141a = fVarJ;
        f fVarJ2 = f.j("setValue");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        f31142b = fVarJ2;
        f fVarJ3 = f.j("provideDelegate");
        Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
        f31143c = fVarJ3;
        f fVarJ4 = f.j("equals");
        Intrinsics.checkNotNullExpressionValue(fVarJ4, "identifier(...)");
        f31144d = fVarJ4;
        Intrinsics.checkNotNullExpressionValue(f.j("hashCode"), "identifier(...)");
        f fVarJ5 = f.j("compareTo");
        Intrinsics.checkNotNullExpressionValue(fVarJ5, "identifier(...)");
        f31145e = fVarJ5;
        f fVarJ6 = f.j("contains");
        Intrinsics.checkNotNullExpressionValue(fVarJ6, "identifier(...)");
        f31146f = fVarJ6;
        f fVarJ7 = f.j("invoke");
        Intrinsics.checkNotNullExpressionValue(fVarJ7, "identifier(...)");
        f31147g = fVarJ7;
        f fVarJ8 = f.j("iterator");
        Intrinsics.checkNotNullExpressionValue(fVarJ8, "identifier(...)");
        f31148h = fVarJ8;
        f fVarJ9 = f.j("get");
        Intrinsics.checkNotNullExpressionValue(fVarJ9, "identifier(...)");
        f31149i = fVarJ9;
        f fVarJ10 = f.j("set");
        Intrinsics.checkNotNullExpressionValue(fVarJ10, "identifier(...)");
        f31150j = fVarJ10;
        f fVarJ11 = f.j("next");
        Intrinsics.checkNotNullExpressionValue(fVarJ11, "identifier(...)");
        f31151k = fVarJ11;
        f fVarJ12 = f.j("hasNext");
        Intrinsics.checkNotNullExpressionValue(fVarJ12, "identifier(...)");
        f31152l = fVarJ12;
        Intrinsics.checkNotNullExpressionValue(f.j("toString"), "identifier(...)");
        f31153m = new Regex("component\\d+");
        f fVarJ13 = f.j("and");
        Intrinsics.checkNotNullExpressionValue(fVarJ13, "identifier(...)");
        f fVarJ14 = f.j("or");
        Intrinsics.checkNotNullExpressionValue(fVarJ14, "identifier(...)");
        f fVarJ15 = f.j("xor");
        Intrinsics.checkNotNullExpressionValue(fVarJ15, "identifier(...)");
        f fVarJ16 = f.j("inv");
        Intrinsics.checkNotNullExpressionValue(fVarJ16, "identifier(...)");
        f fVarJ17 = f.j("shl");
        Intrinsics.checkNotNullExpressionValue(fVarJ17, "identifier(...)");
        f fVarJ18 = f.j("shr");
        Intrinsics.checkNotNullExpressionValue(fVarJ18, "identifier(...)");
        f fVarJ19 = f.j("ushr");
        Intrinsics.checkNotNullExpressionValue(fVarJ19, "identifier(...)");
        f fVarJ20 = f.j("inc");
        Intrinsics.checkNotNullExpressionValue(fVarJ20, "identifier(...)");
        f31154n = fVarJ20;
        f fVarJ21 = f.j("dec");
        Intrinsics.checkNotNullExpressionValue(fVarJ21, "identifier(...)");
        f31155o = fVarJ21;
        f fVarJ22 = f.j("plus");
        Intrinsics.checkNotNullExpressionValue(fVarJ22, "identifier(...)");
        f fVarJ23 = f.j("minus");
        Intrinsics.checkNotNullExpressionValue(fVarJ23, "identifier(...)");
        f fVarJ24 = f.j("not");
        Intrinsics.checkNotNullExpressionValue(fVarJ24, "identifier(...)");
        f fVarJ25 = f.j("unaryMinus");
        Intrinsics.checkNotNullExpressionValue(fVarJ25, "identifier(...)");
        f fVarJ26 = f.j("unaryPlus");
        Intrinsics.checkNotNullExpressionValue(fVarJ26, "identifier(...)");
        f fVarJ27 = f.j("times");
        Intrinsics.checkNotNullExpressionValue(fVarJ27, "identifier(...)");
        f fVarJ28 = f.j("div");
        Intrinsics.checkNotNullExpressionValue(fVarJ28, "identifier(...)");
        f fVarJ29 = f.j("mod");
        Intrinsics.checkNotNullExpressionValue(fVarJ29, "identifier(...)");
        f fVarJ30 = f.j("rem");
        Intrinsics.checkNotNullExpressionValue(fVarJ30, "identifier(...)");
        f fVarJ31 = f.j("rangeTo");
        Intrinsics.checkNotNullExpressionValue(fVarJ31, "identifier(...)");
        f31156p = fVarJ31;
        f fVarJ32 = f.j("rangeUntil");
        Intrinsics.checkNotNullExpressionValue(fVarJ32, "identifier(...)");
        f31157q = fVarJ32;
        f fVarJ33 = f.j("timesAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ33, "identifier(...)");
        f fVarJ34 = f.j("divAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ34, "identifier(...)");
        f fVarJ35 = f.j("modAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ35, "identifier(...)");
        f fVarJ36 = f.j("remAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ36, "identifier(...)");
        f fVarJ37 = f.j("plusAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ37, "identifier(...)");
        f fVarJ38 = f.j("minusAssign");
        Intrinsics.checkNotNullExpressionValue(fVarJ38, "identifier(...)");
        f fVarJ39 = f.j("toDouble");
        Intrinsics.checkNotNullExpressionValue(fVarJ39, "identifier(...)");
        f fVarJ40 = f.j("toFloat");
        Intrinsics.checkNotNullExpressionValue(fVarJ40, "identifier(...)");
        f fVarJ41 = f.j("toLong");
        Intrinsics.checkNotNullExpressionValue(fVarJ41, "identifier(...)");
        f fVarJ42 = f.j("toInt");
        Intrinsics.checkNotNullExpressionValue(fVarJ42, "identifier(...)");
        f fVarJ43 = f.j("toChar");
        Intrinsics.checkNotNullExpressionValue(fVarJ43, "identifier(...)");
        f fVarJ44 = f.j("toShort");
        Intrinsics.checkNotNullExpressionValue(fVarJ44, "identifier(...)");
        f fVarJ45 = f.j("toByte");
        Intrinsics.checkNotNullExpressionValue(fVarJ45, "identifier(...)");
        f[] elements = {fVarJ20, fVarJ21, fVarJ26, fVarJ25, fVarJ24, fVarJ16};
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2978n.I(elements);
        f[] elements2 = {fVarJ26, fVarJ25, fVarJ24, fVarJ16};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        f31158r = C2978n.I(elements2);
        f[] elements3 = {fVarJ27, fVarJ22, fVarJ23, fVarJ28, fVarJ29, fVarJ30, fVarJ31, fVarJ32};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        Set<f> setI = C2978n.I(elements3);
        f31159s = setI;
        f[] elements4 = {fVarJ27, fVarJ22, fVarJ23, fVarJ28, fVarJ29, fVarJ30};
        Intrinsics.checkNotNullParameter(elements4, "elements");
        C2978n.I(elements4);
        f[] elements5 = {fVarJ13, fVarJ14, fVarJ15, fVarJ16, fVarJ17, fVarJ18, fVarJ19};
        Intrinsics.checkNotNullParameter(elements5, "elements");
        Set setI2 = C2978n.I(elements5);
        f[] elements6 = {fVarJ13, fVarJ14, fVarJ15, fVarJ17, fVarJ18, fVarJ19};
        Intrinsics.checkNotNullParameter(elements6, "elements");
        C2978n.I(elements6);
        LinkedHashSet linkedHashSetF = O.f(setI, setI2);
        f[] elements7 = {fVarJ4, fVarJ6, fVarJ5};
        Intrinsics.checkNotNullParameter(elements7, "elements");
        O.f(linkedHashSetF, C2978n.I(elements7));
        f[] elements8 = {fVarJ33, fVarJ34, fVarJ35, fVarJ36, fVarJ37, fVarJ38};
        Intrinsics.checkNotNullParameter(elements8, "elements");
        Set<f> setI3 = C2978n.I(elements8);
        f31160t = setI3;
        f[] elements9 = {fVarJ, fVarJ2, fVarJ3};
        Intrinsics.checkNotNullParameter(elements9, "elements");
        C2978n.I(elements9);
        f31161u = I.h(new Pair(fVarJ29, fVarJ30), new Pair(fVarJ35, fVarJ36));
        O.f(M.b(fVarJ10), setI3);
        f[] elements10 = {fVarJ39, fVarJ40, fVarJ41, fVarJ42, fVarJ44, fVarJ45, fVarJ43};
        Intrinsics.checkNotNullParameter(elements10, "elements");
        C2978n.I(elements10);
        f31162v = I.h(new Pair(fVarJ20, "++"), new Pair(fVarJ21, "--"), new Pair(fVarJ26, "+"), new Pair(fVarJ25, "-"), new Pair(fVarJ24, "!"), new Pair(fVarJ27, "*"), new Pair(fVarJ22, "+"), new Pair(fVarJ23, "-"), new Pair(fVarJ28, W0.f24417c), new Pair(fVarJ30, "%"), new Pair(fVarJ31, ".."), new Pair(fVarJ32, "..<"));
    }

    private t() {
    }
}
