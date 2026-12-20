package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {391, 398, 404, 436, 437, 445}, m = "processRequestOpen", v = 1)
public final class n1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s1 f13005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f13009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13010f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(h1 h1Var, p045cd.b<? super n1> bVar) {
        super(bVar);
        this.f13009e = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13008d = obj;
        this.f13010f |= Integer.MIN_VALUE;
        return this.f13009e.j(null, this);
    }
}
