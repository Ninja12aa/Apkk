package P0;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
public final class A extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f5566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f5567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f5570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5572i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C0994n<Object> c0994n, p045cd.b<? super A> bVar) {
        super(bVar);
        this.f5571h = c0994n;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5570g = obj;
        this.f5572i |= Integer.MIN_VALUE;
        return C0994n.f(this.f5571h, false, this);
    }
}
