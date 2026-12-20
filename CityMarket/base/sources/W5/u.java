package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u<TResult, TContinuationResult> implements InterfaceC1242g<TContinuationResult>, InterfaceC1241f, InterfaceC1240e, F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1238c f8942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f8943c;

    public u(@NonNull Executor executor, @NonNull InterfaceC1238c interfaceC1238c, @NonNull K k10) {
        this.f8941a = executor;
        this.f8942b = interfaceC1238c;
        this.f8943c = k10;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        this.f8941a.execute(new t(this, task));
    }

    @Override // W5.InterfaceC1240e
    public final void b() {
        this.f8943c.q();
    }

    @Override // W5.InterfaceC1241f
    public final void onFailure(@NonNull Exception exc) {
        this.f8943c.p(exc);
    }

    @Override // W5.InterfaceC1242g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f8943c.n(tcontinuationresult);
    }
}
