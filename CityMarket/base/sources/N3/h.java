package N3;

import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MobileEngage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/emarsys/mobileengage/MobileEngage;", "Lcom/emarsys/mobileengage/MobileEngageApi;", "loggingInstance", "", "<init>", "(Z)V", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/emarsys/core/api/result/CompletionListener;)V", "setAuthenticatedContact", "openIdToken", "clearContact", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4992a;

    public h() {
        this(false, 1, null);
    }

    public h(boolean z10) {
        this.f4992a = z10;
    }

    public /* synthetic */ h(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // N3.i
    public final void a(@Nullable Integer num, @Nullable String str, @Nullable p321u3.b bVar) {
        (this.f4992a ? ((p193m3.j) W3.b.a()).u() : ((p193m3.j) W3.b.a()).y()).a(num, str, bVar);
    }

    @Override // N3.i
    public final void b(@Nullable p305t3.a aVar) {
        (this.f4992a ? ((p193m3.j) W3.b.a()).u() : ((p193m3.j) W3.b.a()).y()).b(aVar);
    }
}
