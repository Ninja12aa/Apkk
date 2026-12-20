package A;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: A.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipelineTorchCorrection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.compat.workaround.CapturePipelineTorchCorrection", f = "CapturePipelineTorchCorrection.kt", l = {75}, m = "submitStillCaptures-BvXKQx0", v = 1)
public final class C0523h extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f41b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0522g f42c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0523h(C0522g c0522g, p045cd.b<? super C0523h> bVar) {
        super(bVar);
        this.f42c = c0522g;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f41b = obj;
        this.f43d |= Integer.MIN_VALUE;
        return this.f42c.a(null, 0, null, 0, 0, 0, this);
    }
}
