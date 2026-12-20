package p336v2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import org.jetbrains.annotations.NotNull;
import p083f3.d;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/emarsys/core/concurrency/CoreHandler;", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "<init>", "(Landroid/os/HandlerThread;)V", "dispatchMessage", "", "msg", "Landroid/os/Message;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull HandlerThread handlerThread) {
        super(handlerThread.getLooper());
        Intrinsics.checkNotNullParameter(handlerThread, "handlerThread");
    }

    @Override // android.os.Handler
    public final void dispatchMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            super.dispatchMessage(msg);
        } catch (Exception e10) {
            d.a aVar = d.f27256h;
            p098g3.b bVar = new p098g3.b(e10, null, 2, null);
            aVar.getClass();
            d.a.b(bVar);
        }
    }
}
