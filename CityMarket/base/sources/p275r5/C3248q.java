package p275r5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: r5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3248q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C3248q f35637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f35638c = new r(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f35639a;

    private C3248q() {
    }

    @NonNull
    public static synchronized C3248q a() {
        try {
            if (f35637b == null) {
                f35637b = new C3248q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35637b;
    }
}
