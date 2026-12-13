package v4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public abstract class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f17137a;

    public z() {
        this.f17137a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f17137a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.f17137a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e9) {
            a(e9);
        }
    }

    public z(TaskCompletionSource taskCompletionSource) {
        this.f17137a = taskCompletionSource;
    }
}
