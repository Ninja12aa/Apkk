package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {544, 871, 551, 556}, m = "invokeScreenFlashPreCaptureTasks", v = 1)
public final class C extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AutoCloseable f11706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super C> bVar) {
        super(bVar);
        this.f11708d = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11707c = obj;
        this.f11709e |= Integer.MIN_VALUE;
        return this.f11708d.l(0, this);
    }
}
