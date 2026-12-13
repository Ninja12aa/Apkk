package f7;

import J5.RunnableC0139q;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import j7.C0879a;
import java.util.HashMap;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f12021b;

    public /* synthetic */ e(int i9, TaskCompletionSource taskCompletionSource) {
        this.f12020a = i9;
        this.f12021b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task task;
        TaskCompletionSource taskCompletionSource = this.f12021b;
        switch (this.f12020a) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(taskCompletionSource);
                break;
            case 1:
                HashMap hashMap = g7.d.f12297e;
                try {
                    taskCompletionSource.setResult(new HashMap());
                    break;
                } catch (Exception e9) {
                    taskCompletionSource.setException(e9);
                    return;
                }
            case 2:
                try {
                    taskCompletionSource.setResult(null);
                    break;
                } catch (Exception e10) {
                    taskCompletionSource.setException(e10);
                    return;
                }
            case 3:
                taskCompletionSource.setResult(null);
                break;
            case 4:
                try {
                    FirebaseMessaging c3 = FirebaseMessaging.c();
                    if (c3.f() == null) {
                        task = Tasks.forResult(null);
                    } else {
                        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                        Executors.newSingleThreadExecutor(new C3.a("Firebase-Messaging-Network-Io")).execute(new RunnableC0139q(c3, taskCompletionSource2, 1));
                        task = taskCompletionSource2.getTask();
                    }
                    Tasks.await(task);
                    taskCompletionSource.setResult(null);
                    break;
                } catch (Exception e11) {
                    taskCompletionSource.setException(e11);
                    return;
                }
            default:
                HashMap hashMap2 = C0879a.f13419c;
                taskCompletionSource.setResult(new HashMap());
                break;
        }
    }
}
