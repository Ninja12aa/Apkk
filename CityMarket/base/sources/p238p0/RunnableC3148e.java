package p238p0;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: p0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC3148e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f34241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34242b;

    public RunnableC3148e(Object obj, Object obj2) {
        this.f34241a = obj;
        this.f34242b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = C3149f.f34246d;
            Object obj = this.f34242b;
            Object obj2 = this.f34241a;
            if (method != null) {
                method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
            } else {
                C3149f.f34247e.invoke(obj2, obj, Boolean.FALSE);
            }
        } catch (RuntimeException e10) {
            if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                throw e10;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
