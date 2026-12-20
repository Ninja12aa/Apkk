package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {214, 118}, m = "writeScope")
public final class O extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P f5632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f5635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P<Object> f5637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5638g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(P<Object> p10, p045cd.b<? super O> bVar) {
        super(bVar);
        this.f5637f = p10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5636e = obj;
        this.f5638g |= Integer.MIN_VALUE;
        return this.f5637f.c(null, this);
    }
}
