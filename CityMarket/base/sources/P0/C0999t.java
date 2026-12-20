package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: P0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
public final class C0999t extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0994n f5835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC3302s f5836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0999t(C0994n<Object> c0994n, p045cd.b<? super C0999t> bVar) {
        super(bVar);
        this.f5838e = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5837d = obj;
        this.f5839f |= Integer.MIN_VALUE;
        return C0994n.c(this.f5838e, null, this);
    }
}
