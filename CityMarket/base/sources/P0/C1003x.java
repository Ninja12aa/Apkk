package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: P0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
public final class C1003x extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0994n f5857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0 f5858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5862f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1003x(C0994n<Object> c0994n, p045cd.b<? super C1003x> bVar) {
        super(bVar);
        this.f5861e = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5860d = obj;
        this.f5862f |= Integer.MIN_VALUE;
        return C0994n.e(this.f5861e, false, this);
    }
}
