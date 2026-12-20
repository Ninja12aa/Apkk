package androidx.camera.camera2.pipe.compat;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.PruningCamera2DeviceManager", f = "Camera2DeviceManager.kt", l = {493, 498}, m = "processRequestCloseAll", v = 1)
public final class l1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q1 f12977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f12978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f12980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12981e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(h1 h1Var, p045cd.b<? super l1> bVar) {
        super(bVar);
        this.f12980d = h1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12979c = obj;
        this.f12981e |= Integer.MIN_VALUE;
        return this.f12980d.h(null, this);
    }
}
