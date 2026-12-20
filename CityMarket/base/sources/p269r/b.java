package p269r;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f35418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final a f35419c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final c f35420a = new c();

    private b() {
    }

    @NonNull
    public static b a() {
        if (f35418b != null) {
            return f35418b;
        }
        synchronized (b.class) {
            try {
                if (f35418b == null) {
                    f35418b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f35418b;
    }
}
