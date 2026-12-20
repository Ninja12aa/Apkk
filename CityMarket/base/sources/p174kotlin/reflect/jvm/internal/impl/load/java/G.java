package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.I;
import p174kotlin.collections.O;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p378xd.p;

/* JADX INFO: compiled from: JvmAnnotationNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f31609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f31610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final c f31611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f31612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final c f31613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final c f31614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final c f31615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final c f31616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final c f31617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final Object f31624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final c f31625q;

    static {
        c cVar = new c("org.jspecify.nullness.Nullable");
        c cVar2 = new c("org.jspecify.nullness.NullMarked");
        f31609a = cVar2;
        c cVar3 = new c("org.jspecify.nullness.NullnessUnspecified");
        c cVar4 = new c("org.jspecify.annotations.NonNull");
        c cVar5 = new c("org.jspecify.annotations.Nullable");
        c cVar6 = new c("org.jspecify.annotations.NullMarked");
        f31610b = cVar6;
        c cVar7 = new c("org.jspecify.annotations.NullnessUnspecified");
        c cVar8 = new c("org.jspecify.annotations.NullUnmarked");
        f31611c = cVar8;
        f31612d = new c("javax.annotation.meta.TypeQualifier");
        f31613e = new c("javax.annotation.meta.TypeQualifierNickname");
        f31614f = new c("javax.annotation.meta.TypeQualifierDefault");
        c cVar9 = new c("javax.annotation.Nonnull");
        f31615g = cVar9;
        c cVar10 = new c("javax.annotation.Nullable");
        c cVar11 = new c("javax.annotation.CheckForNull");
        f31616h = new c("javax.annotation.ParametersAreNonnullByDefault");
        f31617i = new c("javax.annotation.ParametersAreNullableByDefault");
        c[] elements = {cVar9, cVar11};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f31618j = C2978n.I(elements);
        c[] elements2 = {F.f31599h, cVar4, new c("android.annotation.NonNull"), new c("androidx.annotation.NonNull"), new c("androidx.annotation.RecentlyNonNull"), new c("androidx.annotation.NonNull"), new c("com.android.annotations.NonNull"), new c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new c("org.checkerframework.checker.nullness.qual.NonNull"), new c("edu.umd.cs.findbugs.annotations.NonNull"), new c("io.reactivex.annotations.NonNull"), new c("io.reactivex.rxjava3.annotations.NonNull"), new c("org.eclipse.jdt.annotation.NonNull"), new c("lombok.NonNull")};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        Set<c> setI = C2978n.I(elements2);
        f31619k = setI;
        c[] elements3 = {F.f31600i, cVar, cVar5, cVar10, cVar11, new c("android.annotation.Nullable"), new c("androidx.annotation.Nullable"), new c("androidx.annotation.RecentlyNullable"), new c("androidx.annotation.Nullable"), new c("com.android.annotations.Nullable"), new c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new c("org.checkerframework.checker.nullness.qual.Nullable"), new c("edu.umd.cs.findbugs.annotations.Nullable"), new c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new c("edu.umd.cs.findbugs.annotations.CheckForNull"), new c("io.reactivex.annotations.Nullable"), new c("io.reactivex.rxjava3.annotations.Nullable"), new c("org.eclipse.jdt.annotation.Nullable")};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        Set<c> setI2 = C2978n.I(elements3);
        f31620l = setI2;
        c[] elements4 = {cVar3, cVar7};
        Intrinsics.checkNotNullParameter(elements4, "elements");
        f31621m = C2978n.I(elements4);
        O.g(O.g(O.g(O.g(O.f(O.f(new LinkedHashSet(), setI), setI2), cVar9), cVar2), cVar6), cVar8);
        c[] elements5 = {F.f31602k, F.f31603l};
        Intrinsics.checkNotNullParameter(elements5, "elements");
        f31622n = C2978n.I(elements5);
        c[] elements6 = {F.f31601j, F.f31604m};
        Intrinsics.checkNotNullParameter(elements6, "elements");
        f31623o = C2978n.I(elements6);
        f31624p = I.h(new Pair(F.f31594c, p.a.f37513u), new Pair(F.f31595d, p.a.f37516x), new Pair(F.f31596e, p.a.f37506n), new Pair(F.f31597f, p.a.f37517y));
        f31625q = new c("kotlin.annotations.jvm.UnderMigration");
    }
}
