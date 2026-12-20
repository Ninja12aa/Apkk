package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: P0.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure")
public final class C1002w extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0994n f5852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1002w(C0994n<Object> c0994n, p045cd.b<? super C1002w> bVar) {
        super(bVar);
        this.f5855d = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5854c = obj;
        this.f5856e |= Integer.MIN_VALUE;
        int i10 = C0994n.f5737m;
        return this.f5855d.h(this);
    }
}
