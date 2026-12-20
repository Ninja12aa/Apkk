package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", l = {211, 47, 48}, m = "lock")
public final class c0<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y f5684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5685f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Y y10, p045cd.b<? super c0> bVar) {
        super(bVar);
        this.f5684e = y10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5683d = obj;
        this.f5685f |= Integer.MIN_VALUE;
        return this.f5684e.c(null, this);
    }
}
