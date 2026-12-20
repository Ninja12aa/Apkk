package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.RefreshUserOperationExecutor", f = "RefreshUserOperationExecutor.kt", l = {66}, m = "getUser")
public final class o extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f8132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.i f8133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f8135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(n nVar, p045cd.b<? super o> bVar) {
        super(bVar);
        this.f8135d = nVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8134c = obj;
        this.f8136e |= Integer.MIN_VALUE;
        int i10 = n.f8120j;
        return this.f8135d.d(null, this);
    }
}
