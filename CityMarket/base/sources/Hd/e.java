package Hd;

import Jd.C0858j;
import Md.InterfaceC0894a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.F;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f2882a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f2883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f2884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.f f2885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object f2886e;

    static {
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j("message");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f2883b = fVarJ;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ2 = p174kotlin.reflect.jvm.internal.impl.name.f.j("allowedTargets");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        f2884c = fVarJ2;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ3 = p174kotlin.reflect.jvm.internal.impl.name.f.j("value");
        Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
        f2885d = fVarJ3;
        f2886e = I.h(new Pair(xd.p.a.f37513u, F.f31594c), new Pair(xd.p.a.f37516x, F.f31595d), new Pair(xd.p.a.f37517y, F.f31597f));
    }

    private e() {
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public static p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c kotlinName, @NotNull Md.d annotationOwner, @NotNull Id.k c10) {
        InterfaceC0894a interfaceC0894aA;
        Intrinsics.checkNotNullParameter(kotlinName, "kotlinName");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        Intrinsics.checkNotNullParameter(c10, "c");
        if (Intrinsics.a(kotlinName, xd.p.a.f37506n)) {
            p174kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = F.f31596e;
            Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC0894a interfaceC0894aA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (interfaceC0894aA2 != null) {
                return new i(interfaceC0894aA2, c10);
            }
        }
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = (p174kotlin.reflect.jvm.internal.impl.name.c) f2886e.get(kotlinName);
        if (cVar == null || (interfaceC0894aA = annotationOwner.a(cVar)) == null) {
            return null;
        }
        f2882a.getClass();
        return b(c10, interfaceC0894aA, false);
    }

    @Nullable
    public static p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f b(@NotNull Id.k c10, @NotNull InterfaceC0894a annotation, boolean z10) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c10, "c");
        p174kotlin.reflect.jvm.internal.impl.name.b bVarF = annotation.f();
        kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        p174kotlin.reflect.jvm.internal.impl.name.c TARGET_ANNOTATION = F.f31594c;
        Intrinsics.checkNotNullExpressionValue(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        aVar.getClass();
        if (bVarF.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(TARGET_ANNOTATION))) {
            return new o(annotation, c10);
        }
        p174kotlin.reflect.jvm.internal.impl.name.c RETENTION_ANNOTATION = F.f31595d;
        Intrinsics.checkNotNullExpressionValue(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (bVarF.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(RETENTION_ANNOTATION))) {
            return new m(annotation, c10);
        }
        p174kotlin.reflect.jvm.internal.impl.name.c DOCUMENTED_ANNOTATION = F.f31597f;
        Intrinsics.checkNotNullExpressionValue(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (bVarF.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(DOCUMENTED_ANNOTATION))) {
            return new d(c10, annotation, xd.p.a.f37517y);
        }
        p174kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = F.f31596e;
        Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (bVarF.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C0858j(c10, annotation, z10);
    }
}
