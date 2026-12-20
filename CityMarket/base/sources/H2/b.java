package H2;

import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceEndpointProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "", "serviceUrlStorage", "Lcom/emarsys/core/storage/Storage;", "", "defaultEndpoint", "<init>", "(Lcom/emarsys/core/storage/Storage;Ljava/lang/String;)V", "provideEndpointHost", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<String> f2783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f2784b;

    public b(@NotNull i<String> serviceUrlStorage, @NotNull String defaultEndpoint) {
        Intrinsics.checkNotNullParameter(serviceUrlStorage, "serviceUrlStorage");
        Intrinsics.checkNotNullParameter(defaultEndpoint, "defaultEndpoint");
        this.f2783a = serviceUrlStorage;
        this.f2784b = defaultEndpoint;
    }

    @NotNull
    public final String a() {
        String str = this.f2783a.get();
        return str == null ? this.f2784b : str;
    }
}
