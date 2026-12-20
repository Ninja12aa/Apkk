package Jd;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyJavaStaticScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 extends W {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e0(@NotNull Id.k c10) {
        super(c10, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    @Override // Jd.W
    public void n(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // Jd.W
    @Nullable
    public final p394yd.P p() {
        return null;
    }

    @Override // Jd.W
    @NotNull
    public final W.a s(@NotNull Md.q method, @NotNull ArrayList methodTypeParameters, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P returnType, @NotNull List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        return new W.a(returnType, null, valueParameters, methodTypeParameters, false, EmptyList.f31207a);
    }
}
