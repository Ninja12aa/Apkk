package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f31566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final f f31567b;

    static {
        f fVarJ = f.j("getFirst");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f31566a = fVarJ;
        f fVarJ2 = f.j("getLast");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        f31567b = fVarJ2;
    }
}
