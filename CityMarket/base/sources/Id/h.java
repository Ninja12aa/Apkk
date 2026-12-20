package Id;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    @NotNull
    public static final g a(@NotNull k kVar, @NotNull Md.d annotationsOwner) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(annotationsOwner, "annotationsOwner");
        return new g(kVar, annotationsOwner, false, 4, null);
    }
}
