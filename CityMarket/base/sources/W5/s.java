package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1238c f8937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f8938c;

    public s(@NonNull Executor executor, @NonNull InterfaceC1238c interfaceC1238c, @NonNull K k10) {
        this.f8936a = executor;
        this.f8937b = interfaceC1238c;
        this.f8938c = k10;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        this.f8936a.execute(new r(this, task));
    }
}
