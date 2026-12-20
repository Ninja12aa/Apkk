package androidx.camera.camera2.pipe.compat;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {606}, m = "connectPendingRequestOpens", v = 1)
public final class i1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f12937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h1.b f12938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f12940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(h1 h1Var, p045cd.b<? super i1> bVar) {
        super(bVar);
        this.f12940d = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12939c = obj;
        this.f12941e |= Integer.MIN_VALUE;
        return this.f12940d.d(null, this);
    }
}
