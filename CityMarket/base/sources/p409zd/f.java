package p409zd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.k;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.w;
import p378xd.j;
import p378xd.p;

/* JADX INFO: compiled from: annotationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f38354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f38355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f38356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f38357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f38358e;

    static {
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j("message");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f38354a = fVarJ;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ2 = p174kotlin.reflect.jvm.internal.impl.name.f.j("replaceWith");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        f38355b = fVarJ2;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ3 = p174kotlin.reflect.jvm.internal.impl.name.f.j("level");
        Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
        f38356c = fVarJ3;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ4 = p174kotlin.reflect.jvm.internal.impl.name.f.j("expression");
        Intrinsics.checkNotNullExpressionValue(fVarJ4, "identifier(...)");
        f38357d = fVarJ4;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ5 = p174kotlin.reflect.jvm.internal.impl.name.f.j("imports");
        Intrinsics.checkNotNullExpressionValue(fVarJ5, "identifier(...)");
        f38358e = fVarJ5;
    }

    @NotNull
    public static final k a(@NotNull j jVar, @NotNull String message, @NotNull String replaceWith, @NotNull String level, boolean z10) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Intrinsics.checkNotNullParameter(level, "level");
        k kVar = new k(jVar, p.a.f37508p, I.h(new Pair(f38357d, new w(replaceWith)), new Pair(f38358e, new C3032b(EmptyList.f31207a, new e(jVar)))), false, 8, null);
        c cVar = p.a.f37506n;
        Pair pair = new Pair(f38354a, new w(message));
        Pair pair2 = new Pair(f38355b, new C3031a(kVar));
        b.a aVar = b.f32384d;
        c cVar2 = p.a.f37507o;
        aVar.getClass();
        b bVarB = b.a.b(cVar2);
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(level);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new k(jVar, cVar, I.h(pair, pair2, new Pair(f38356c, new k(bVarB, fVarJ))), z10);
    }
}
