package p178l2;

import W3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p193m3.j;

/* JADX INFO: compiled from: ClientService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/emarsys/clientservice/ClientService;", "Lcom/emarsys/clientservice/ClientServiceApi;", "loggingInstance", "", "<init>", "(Z)V", "trackDeviceInfo", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33028a;

    public a() {
        this(false, 1, null);
    }

    public a(boolean z10) {
        this.f33028a = z10;
    }

    public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // p178l2.b
    public final void a() {
        (this.f33028a ? (T3.a) ((j) b.a()).f33259H0.getValue() : ((j) b.a()).b()).a(null);
    }
}
