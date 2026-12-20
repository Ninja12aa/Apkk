package p174kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;

/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Regex f32401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f32402b;

    static {
        new g();
        f32401a = new Regex("[^\\p{L}\\p{Digit}]");
        f32402b = "$context_receiver";
    }

    private g() {
    }

    @NotNull
    public static final f a(int i10) {
        f fVarJ = f.j(f32402b + '_' + i10);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return fVarJ;
    }
}
