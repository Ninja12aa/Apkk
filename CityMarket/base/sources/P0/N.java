package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
public final class N<R> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P f5626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K f5627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P<Object> f5630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5631f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(P<Object> p10, p045cd.b<? super N> bVar) {
        super(bVar);
        this.f5630e = p10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5629d = obj;
        this.f5631f |= Integer.MIN_VALUE;
        return this.f5630e.e(null, this);
    }
}
