package Ge;

import Ie.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @Nullable
    public static final p174kotlin.reflect.c<?> a(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof c) {
            return ((c) fVar).f2475b;
        }
        if (fVar instanceof c0) {
            return a(((c0) fVar).f3299a);
        }
        return null;
    }
}
