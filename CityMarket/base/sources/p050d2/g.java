package p050d2;

/* JADX INFO: compiled from: LocationAccuracyManager.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f26408a;

    private g() {
    }

    public static synchronized g a() {
        try {
            if (f26408a == null) {
                f26408a = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26408a;
    }
}
