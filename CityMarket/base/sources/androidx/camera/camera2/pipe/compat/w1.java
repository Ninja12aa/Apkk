package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.RetryingCameraStateOpenerImpl", f = "RetryingCameraStateOpener.kt", l = {418, 423, 476}, m = "openCameraWithRetry-aeCOTgg", v = 1)
public final class w1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1391p0 f13087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f13088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p174kotlin.jvm.internal.G f13089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AutoCloseable f13090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B0.a f13091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u1 f13094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13095j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(u1 u1Var, p045cd.b<? super w1> bVar) {
        super(bVar);
        this.f13094i = u1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13093h = obj;
        this.f13095j |= Integer.MIN_VALUE;
        return this.f13094i.a(null, null, null, this);
    }
}
