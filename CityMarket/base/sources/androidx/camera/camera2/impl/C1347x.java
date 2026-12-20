package androidx.camera.camera2.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {378}, m = "defaultNoFlashCapture", v = 1)
public final class C1347x extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CapturePipelineImpl f12389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f12390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CapturePipelineImpl.a f12391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f12392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12394g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1347x(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super C1347x> bVar) {
        super(bVar);
        this.f12393f = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12392e = obj;
        this.f12394g |= Integer.MIN_VALUE;
        return this.f12393f.h(null, 0, null, this);
    }
}
