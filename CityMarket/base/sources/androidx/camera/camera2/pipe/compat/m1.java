package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {478, 485}, m = "processRequestCloseById", v = 1)
public final class m1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r1 f12994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f12997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(h1 h1Var, p045cd.b<? super m1> bVar) {
        super(bVar);
        this.f12997d = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12996c = obj;
        this.f12998e |= Integer.MIN_VALUE;
        return this.f12997d.i(null, this);
    }
}
