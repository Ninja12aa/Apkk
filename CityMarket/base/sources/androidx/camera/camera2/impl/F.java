package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {871, 585, 594}, m = "lockAf", v = 1)
public final class F extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AutoCloseable f11758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super F> bVar) {
        super(bVar);
        this.f11760e = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11759d = obj;
        this.f11761f |= Integer.MIN_VALUE;
        return CapturePipelineImpl.d(this.f11760e, 0L, false, this);
    }
}
