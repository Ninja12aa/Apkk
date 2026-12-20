package Bd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bd.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0552u extends p409zd.b implements p409zd.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p394yd.M f795b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0552u(@NotNull p409zd.g annotations, @NotNull p394yd.M correspondingProperty) {
        super(annotations);
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(correspondingProperty, "correspondingProperty");
        this.f795b = correspondingProperty;
    }
}
