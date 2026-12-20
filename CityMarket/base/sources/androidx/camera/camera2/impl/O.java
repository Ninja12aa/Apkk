package androidx.camera.camera2.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {330, 331, 341}, m = "torchAsFlashCapture", v = 1)
public final class O extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CapturePipelineImpl.a f11856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f11857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11861f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super O> bVar) {
        super(bVar);
        this.f11860e = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11859d = obj;
        this.f11861f |= Integer.MIN_VALUE;
        return this.f11860e.q(null, 0, 0, null, this);
    }
}
