package androidx.camera.camera2.pipe.compat;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {576}, m = "openCameraWithRetry-zDSwpeU", v = 1)
public final class j1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f12955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p316te.G f12956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f12958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12959f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(h1 h1Var, p045cd.b<? super j1> bVar) {
        super(bVar);
        this.f12958e = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12957d = obj;
        this.f12959f |= Integer.MIN_VALUE;
        return this.f12958e.f(null, null, null, null, this);
    }
}
