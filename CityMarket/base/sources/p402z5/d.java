package p402z5;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f38255b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f38256a = null;

    @NonNull
    public static c a(@NonNull Context context) {
        c cVar;
        d dVar = f38255b;
        synchronized (dVar) {
            try {
                if (dVar.f38256a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    dVar.f38256a = new c(context);
                }
                cVar = dVar.f38256a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
