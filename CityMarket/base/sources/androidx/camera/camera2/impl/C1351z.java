package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {176}, m = "getFrameMetadata", v = 1)
public final class C1351z extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CapturePipelineImpl f12427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1351z(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super C1351z> bVar) {
        super(bVar);
        this.f12429c = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12428b = obj;
        this.f12430d |= Integer.MIN_VALUE;
        return this.f12429c.i(this);
    }
}
