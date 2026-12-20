package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {772}, m = "isPhysicalFlashRequired", v = 1)
public final class D extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f11730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11732c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super D> bVar) {
        super(bVar);
        this.f11731b = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11730a = obj;
        this.f11732c |= Integer.MIN_VALUE;
        return this.f11731b.m(0, this);
    }
}
