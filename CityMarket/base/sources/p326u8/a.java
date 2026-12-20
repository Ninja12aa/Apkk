package p326u8;

import J8.b;
import J8.j;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncExec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f36532a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("SeqIO"), new ThreadPoolExecutor.AbortPolicy());

    public static void a(Runnable runnable) {
        try {
            f36532a.execute(new j(runnable));
        } catch (Exception e10) {
            Log.e("HmsPushThreads", "submit seq io task failed, Exception:" + e10);
        }
    }
}
