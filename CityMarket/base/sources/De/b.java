package De;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.Result;
import kotlin.q;
import p174kotlin.Metadata;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class b<TResult> implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3285j<Object> f1317a;

    public b(InterfaceC3285j<Object> interfaceC3285j) {
        this.f1317a = interfaceC3285j;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<Object> task) {
        Exception exception = task.getException();
        InterfaceC3285j<Object> interfaceC3285j = this.f1317a;
        if (exception != null) {
            Result.a aVar = Result.f10350b;
            interfaceC3285j.resumeWith(q.a(exception));
        } else if (task.j()) {
            interfaceC3285j.s(null);
        } else {
            Result.a aVar2 = Result.f10350b;
            interfaceC3285j.resumeWith(task.getResult());
        }
    }
}
