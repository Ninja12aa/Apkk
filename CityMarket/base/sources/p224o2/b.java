package p224o2;

import Z2.c;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p256q2.f;
import p304t2.a;

/* JADX INFO: compiled from: DefaultCoreCompletionHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015H\u0012R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/DefaultCoreCompletionHandler;", "Lcom/emarsys/core/CoreCompletionHandler;", "Lcom/emarsys/core/Registry;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/api/result/CompletionListener;", "completionListenerMap", "", "", "<init>", "(Ljava/util/Map;)V", "register", "", "model", "listener", "onSuccess", "id", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callCompletionListener", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements a, d<W2.b, a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, a> f33836a;

    public b(@NotNull Map<String, a> completionListenerMap) {
        Intrinsics.checkNotNullParameter(completionListenerMap, "completionListenerMap");
        this.f33836a = completionListenerMap;
    }

    @Override // p224o2.a
    public final void a(@NotNull String id2, @NotNull Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Map<String, a> map = this.f33836a;
        a aVar = map.get(id2);
        if (aVar != null) {
            aVar.a(cause);
            map.remove(id2);
        }
    }

    @Override // p224o2.a
    public final void b(@NotNull String id2, @NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        f fVar = new f(responseModel.f10163a, responseModel.f10164b, responseModel.f10167e);
        Map<String, a> map = this.f33836a;
        a aVar = map.get(id2);
        if (aVar != null) {
            aVar.a(fVar);
            map.remove(id2);
        }
    }

    @Override // p224o2.d
    public final void c(W2.b bVar, a aVar) {
        W2.b model = bVar;
        a aVar2 = aVar;
        Intrinsics.checkNotNullParameter(model, "model");
        if (aVar2 != null) {
            this.f33836a.put(model.f8817f, aVar2);
        }
    }

    @Override // p224o2.a
    public final void d(@NotNull String id2, @NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        Map<String, a> map = this.f33836a;
        a aVar = map.get(id2);
        if (aVar != null) {
            aVar.a(null);
            map.remove(id2);
        }
    }
}
