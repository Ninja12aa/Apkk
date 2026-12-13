package o4;

import V7.v;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import p4.p;

/* renamed from: o4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1034d {

    /* renamed from: a, reason: collision with root package name */
    public final C1041k f14634a;

    /* renamed from: b, reason: collision with root package name */
    public final C1033c f14635b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f14636c;

    public C1034d(C1041k c1041k, C1033c c1033c, Context context) {
        new Handler(Looper.getMainLooper());
        this.f14634a = c1041k;
        this.f14635b = c1033c;
        this.f14636c = context;
    }

    public static void c(C1031a c1031a, Activity activity, C1043m c1043m) {
        if (activity == null || c1031a == null || c1031a.b(c1043m) == null || c1031a.f14622j) {
            return;
        }
        c1031a.f14622j = true;
        activity.startIntentSenderForResult(c1031a.b(c1043m).getIntentSender(), 1276, null, 0, 0, 0, null);
    }

    public final Task a() {
        String packageName = this.f14636c.getPackageName();
        C1041k c1041k = this.f14634a;
        p pVar = c1041k.f14652a;
        if (pVar == null) {
            Object[] objArr = {-9};
            v vVar = C1041k.f14650e;
            vVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", v.e(vVar.f7155b, "onError(%d)", objArr));
            }
            return Tasks.forException(new r(-9));
        }
        C1041k.f14650e.d("requestUpdateInfo(%s)", packageName);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pVar.a().post(new C1037g(pVar, taskCompletionSource, taskCompletionSource, new C1037g(c1041k, taskCompletionSource, packageName, taskCompletionSource), 2));
        return taskCompletionSource.getTask();
    }

    public final synchronized void b(F6.b bVar) {
        C1033c c1033c = this.f14635b;
        synchronized (c1033c) {
            c1033c.f14629a.d("registerListener", new Object[0]);
            c1033c.f14632d.add(bVar);
            c1033c.a();
        }
    }
}
