package androidx.camera.camera2.pipe.compat;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {526, 533}, m = "retrieveActiveCamera-RzXb1QE", v = 1)
public final class o1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f13027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f13028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1356b f13029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f13030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f13031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13032g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(h1 h1Var, p045cd.b<? super o1> bVar) {
        super(bVar);
        this.f13031f = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13030e = obj;
        this.f13032g |= Integer.MIN_VALUE;
        return this.f13031f.k(null, null, this);
    }
}
