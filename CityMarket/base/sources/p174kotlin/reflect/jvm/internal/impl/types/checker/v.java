package p174kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final P f32783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final v f32784b;

    public v(@NotNull P type, @Nullable v vVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f32783a = type;
        this.f32784b = vVar;
    }
}
