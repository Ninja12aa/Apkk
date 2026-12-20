package p192m2;

import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.a;
import p256q2.f;
import p304t2.b;
import p304t2.c;

/* JADX INFO: compiled from: DefaultConfigInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0016¨\u0006\f"}, d2 = {"com/emarsys/config/DefaultConfigInternal$fetchRemoteConfigSignature$1", "Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<c<String>> f33180a;

    public i(b<c<String>> bVar) {
        this.f33180a = bVar;
    }

    @Override // p224o2.a
    public final void a(String id2, Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        c.f36034c.getClass();
        this.f33180a.a(c.a.a(cause));
    }

    @Override // p224o2.a
    public final void b(String id2, Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        c.a aVar = c.f36034c;
        f fVar = new f(responseModel.f10163a, responseModel.f10164b, responseModel.f10167e);
        aVar.getClass();
        this.f33180a.a(c.a.a(fVar));
    }

    @Override // p224o2.a
    public final void d(String id2, Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        c.a aVar = c.f36034c;
        String str = responseModel.f10167e;
        Intrinsics.c(str);
        aVar.getClass();
        this.f33180a.a(new c(str, null));
    }
}
