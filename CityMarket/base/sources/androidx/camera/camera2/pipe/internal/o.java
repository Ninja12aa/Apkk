package androidx.camera.camera2.pipe.internal;

import G.C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: GraphSessionLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.internal.GraphSessionLock", f = "GraphSessionLock.kt", l = {98}, m = "use", v = 1)
public final class o<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f13244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f13246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, p045cd.b<? super o> bVar) {
        super(bVar);
        this.f13246c = qVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13245b = obj;
        this.f13247d |= Integer.MIN_VALUE;
        return q.a(this.f13246c, null, null, this);
    }
}
