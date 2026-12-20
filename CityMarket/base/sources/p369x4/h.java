package p369x4;

import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p193m3.j;
import p305t3.a;
import p401z4.b;

/* JADX INFO: compiled from: PredictRestricted.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/emarsys/predict/PredictRestricted;", "Lcom/emarsys/predict/PredictRestrictedApi;", "loggingInstance", "", "<init>", "(Z)V", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "openIdToken", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "clearPredictOnlyContact", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37340a;

    public h() {
        this(false, 1, null);
    }

    public h(boolean z10) {
        this.f37340a = z10;
    }

    public /* synthetic */ h(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // p369x4.i
    public final void f(@Nullable a aVar) {
        (this.f37340a ? ((j) b.a()).v() : ((j) b.a()).C()).f(aVar);
    }

    @Override // p369x4.i
    public final void h(int i10, @Nullable String str, @Nullable p321u3.b bVar) {
        (this.f37340a ? ((j) b.a()).v() : ((j) b.a()).C()).h(i10, str, bVar);
    }
}
