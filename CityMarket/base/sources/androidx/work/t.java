package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: WorkerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16178a = l.g("WorkerFactory");

    public final k a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        Class clsAsSubclass;
        String str2 = f16178a;
        k kVar = null;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(k.class);
        } catch (Throwable th) {
            l.e().d(str2, "Invalid class: " + str, th);
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                kVar = (k) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                l.e().d(str2, "Could not instantiate " + str, th2);
            }
        }
        if (kVar == null || !kVar.isUsed()) {
            return kVar;
        }
        throw new IllegalStateException(androidx.camera.camera2.pipe.internal.j.n("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
