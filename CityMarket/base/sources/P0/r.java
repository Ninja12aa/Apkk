package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
public final class r extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0994n f5817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.d f5818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5821e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0994n<Object> c0994n, p045cd.b<? super r> bVar) {
        super(bVar);
        this.f5820d = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5819c = obj;
        this.f5821e |= Integer.MIN_VALUE;
        return C0994n.b(this.f5820d, this);
    }
}
