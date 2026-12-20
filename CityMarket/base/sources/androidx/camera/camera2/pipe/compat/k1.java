package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {465, 469}, m = "processRequestClose", v = 1)
public final class k1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1 f12966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f12968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(h1 h1Var, p045cd.b<? super k1> bVar) {
        super(bVar);
        this.f12968c = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12967b = obj;
        this.f12969d |= Integer.MIN_VALUE;
        return this.f12968c.g(null, this);
    }
}
