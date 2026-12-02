package P1;

import G5.i;
import O2.AbstractC0206f1;
import O2.AbstractC0216g1;
import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f3395a = Process.myUid();

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f3396b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c, reason: collision with root package name */
    public static String f3397c = "";

    /* renamed from: d, reason: collision with root package name */
    public static final E1.c f3398d = new E1.c(9);

    public static final void a(ActivityManager activityManager) {
        if (!R1.a.b(a.class)) {
            try {
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                        if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f3395a) {
                            Thread thread = Looper.getMainLooper().getThread();
                            i.e("getMainLooper().thread", thread);
                            StackTraceElement[] stackTrace = thread.getStackTrace();
                            JSONArray jSONArray = new JSONArray();
                            i.e("stackTrace", stackTrace);
                            for (StackTraceElement stackTraceElement : stackTrace) {
                                jSONArray.put(stackTraceElement.toString());
                            }
                            String jSONArray2 = jSONArray.toString();
                            if (!i.a(jSONArray2, f3397c) && AbstractC0216g1.d(thread)) {
                                f3397c = jSONArray2;
                                AbstractC0206f1.a(processErrorStateInfo.shortMsg, jSONArray2).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, a.class);
            }
        }
    }
}
