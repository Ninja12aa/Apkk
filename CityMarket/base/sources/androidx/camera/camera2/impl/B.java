package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {563, 875, 570}, m = "invokeScreenFlashPostCaptureTasks", v = 1)
public final class B extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AutoCloseable f11700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super B> bVar) {
        super(bVar);
        this.f11702d = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11701c = obj;
        this.f11703e |= Integer.MIN_VALUE;
        return this.f11702d.k(0, this);
    }
}
