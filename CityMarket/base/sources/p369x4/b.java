package p369x4;

import com.google.firebase.crashlytics.internal.common.A;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.List;
import p079f.l;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.a;
import p304t2.c;

/* JADX INFO: compiled from: DefaultPredictInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0016¨\u0006\f"}, d2 = {"com/emarsys/predict/DefaultPredictInternal$recommendProducts$1", "Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f37336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p304t2.b<c<List<p385y4.c>>> f37337b;

    public b(a aVar, p304t2.b<c<List<p385y4.c>>> bVar) {
        this.f37336a = aVar;
        this.f37337b = bVar;
    }

    @Override // p224o2.a
    public final void a(String id2, Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f37336a.f37330c.b(new l(12, this.f37337b, cause));
    }

    @Override // p224o2.a
    public final void b(String id2, Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f37336a.f37330c.b(new A(15, this.f37337b, responseModel));
    }

    @Override // p224o2.a
    public final void d(String id2, Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        a aVar = this.f37336a;
        aVar.f37332e.getClass();
        aVar.f37330c.b(new RunnableC2457z(16, this.f37337b, g.c(responseModel)));
    }
}
