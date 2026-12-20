package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends C3032b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final P f32655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull List<? extends g<?>> value, @NotNull P type) {
        super(value, new x(type));
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f32655c = type;
    }
}
