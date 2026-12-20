package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {544, 497}, m = "runIfNeeded")
public final class l0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f5729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.a f5730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f5732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, p045cd.b<? super l0> bVar) {
        super(bVar);
        this.f5732d = m0Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5731c = obj;
        this.f5733e |= Integer.MIN_VALUE;
        return this.f5732d.b(this);
    }
}
