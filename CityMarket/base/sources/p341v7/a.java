package p341v7;

import W5.C1237b;
import W5.C1246k;
import W5.K;
import androidx.profileinstaller.e;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsTasks.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f36685a = new e();

    private a() {
    }

    public static K a(Task task, Task task2) {
        C1237b c1237b = new C1237b();
        C1246k c1246k = new C1246k(c1237b.f8919a);
        X.e eVar = new X.e(c1246k, new AtomicBoolean(false), c1237b);
        e eVar2 = f36685a;
        task.h(eVar2, eVar);
        task2.h(eVar2, eVar);
        return c1246k.f8920a;
    }
}
