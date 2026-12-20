package p162k3;

import Cc.g;
import K3.b;
import O.RunnableC0950a;
import android.os.Handler;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.a;

/* JADX INFO: compiled from: DelegatorCompletionHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/emarsys/core/worker/DelegatorCompletionHandler;", "Lcom/emarsys/core/CoreCompletionHandler;", "handler", "Landroid/os/Handler;", "completionHandler", "<init>", "(Landroid/os/Handler;Lcom/emarsys/core/CoreCompletionHandler;)V", "getHandler", "()Landroid/os/Handler;", "getCompletionHandler", "()Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Handler f31040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f31041b;

    public c(@NotNull Handler handler, @NotNull a completionHandler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        this.f31040a = handler;
        this.f31041b = completionHandler;
    }

    @Override // p224o2.a
    public final void a(@NotNull String id2, @NotNull Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f31040a.post(new g(9, this, id2, cause));
    }

    @Override // p224o2.a
    public final void b(@NotNull String id2, @NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f31040a.post(new b(11, this, id2, responseModel));
    }

    @Override // p224o2.a
    public final void d(@NotNull String id2, @NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f31040a.post(new RunnableC0950a(14, this, id2, responseModel));
    }
}
