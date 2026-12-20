package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: P0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", l = {430, 434}, m = "doRun")
public final class C0995o extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0994n.b f5779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object>.b f5781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0995o(C0994n<Object>.b bVar, p045cd.b<? super C0995o> bVar2) {
        super(bVar2);
        this.f5781c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5780b = obj;
        this.f5782d |= Integer.MIN_VALUE;
        return this.f5781c.a(this);
    }
}
