package P0;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataStoreInMemoryCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LP0/H;", "T", "", "<init>", "()V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class H<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p363we.V f5609a;

    public H() {
        y0 y0Var = y0.f5868b;
        Intrinsics.d(y0Var, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f5609a = p363we.W.a(y0Var);
    }

    @NotNull
    public final u0<T> a() {
        return (u0) this.f5609a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final void b(@NotNull u0 newState) {
        p363we.V v10;
        Object value;
        u0 u0Var;
        Intrinsics.checkNotNullParameter(newState, "newState");
        do {
            v10 = this.f5609a;
            value = v10.getValue();
            u0Var = (u0) value;
            if (u0Var instanceof j0 ? true : Intrinsics.a(u0Var, y0.f5868b)) {
                u0Var = newState;
            } else if (u0Var instanceof C0986f) {
                if (newState.f5848a > u0Var.f5848a) {
                    u0Var = newState;
                }
            } else if (!(u0Var instanceof T)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!v10.j(value, u0Var));
    }
}
