package P0;

import com.appsflyer.attribution.RequestError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SingleProcessCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, RequestError.NO_DEV_KEY}, m = "lock")
public final class r0<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.d f5823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f5825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5826e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, p045cd.b<? super r0> bVar) {
        super(bVar);
        this.f5825d = t0Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5824c = obj;
        this.f5826e |= Integer.MIN_VALUE;
        return this.f5825d.c(null, this);
    }
}
