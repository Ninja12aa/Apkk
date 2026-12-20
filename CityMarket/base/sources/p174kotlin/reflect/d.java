package p174kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    @NotNull
    public static final void a(@NotNull c cVar, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.r(obj)) {
            Intrinsics.d(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
        } else {
            throw new ClassCastException("Value cannot be cast to " + cVar.p());
        }
    }
}
