package p275r5;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p227o5.C3125b;

/* JADX INFO: renamed from: r5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3240i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f35595a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static m0 f35596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f35597c;

    @NonNull
    public static m0 a(@NonNull Context context) {
        synchronized (f35595a) {
            try {
                if (f35596b == null) {
                    f35596b = new m0(context.getApplicationContext(), context.getMainLooper(), null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f35596b;
    }

    public abstract C3125b b(j0 j0Var, c0 c0Var, String str, Executor executor);

    public abstract void c(j0 j0Var, ServiceConnection serviceConnection);
}
