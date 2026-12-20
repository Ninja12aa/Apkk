package T3;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultClientServiceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/emarsys/mobileengage/client/DefaultClientServiceInternal;", "Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "<init>", "(Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;)V", "trackDeviceInfo", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U2.b f7945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p242p4.a f7946b;

    public b(@NotNull U2.b requestManager, @NotNull p242p4.a requestModelFactory) {
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        this.f7945a = requestManager;
        this.f7946b = requestModelFactory;
    }

    @Override // T3.a
    public final void a(@Nullable p304t2.a aVar) {
        try {
            this.f7945a.a(this.f7946b.e(), aVar);
        } catch (IllegalArgumentException e10) {
            if (aVar != null) {
                aVar.a(e10);
            }
        }
    }
}
