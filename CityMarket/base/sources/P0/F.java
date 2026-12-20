package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {348}, m = "writeData$datastore_core_release")
public final class F extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.G f5598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(C0994n<Object> c0994n, p045cd.b<? super F> bVar) {
        super(bVar);
        this.f5600c = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5599b = obj;
        this.f5601d |= Integer.MIN_VALUE;
        return this.f5600c.j(null, false, this);
    }
}
