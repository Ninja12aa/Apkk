package p157je;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.Y;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y f30810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final P f30811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final P f30812c;

    public e(@NotNull Y typeParameter, @NotNull P inProjection, @NotNull P outProjection) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(inProjection, "inProjection");
        Intrinsics.checkNotNullParameter(outProjection, "outProjection");
        this.f30810a = typeParameter;
        this.f30811b = inProjection;
        this.f30812c = outProjection;
    }
}
