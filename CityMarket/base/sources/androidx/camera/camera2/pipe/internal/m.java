package androidx.camera.camera2.pipe.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: GraphSessionLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.internal.GraphSessionLock", f = "GraphSessionLock.kt", l = {105}, m = "acquireToken$camera_camera2_pipe", v = 1)
public final class m extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ce.d f13237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f13239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, p045cd.b<? super m> bVar) {
        super(bVar);
        this.f13239c = qVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13238b = obj;
        this.f13240d |= Integer.MIN_VALUE;
        return this.f13239c.b(this);
    }
}
