package I8;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static G f2971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2972c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2973a;

    private G() {
    }

    public static G a() {
        if (f2971b == null) {
            synchronized (G.class) {
                if (f2971b == null) {
                    f2971b = new G();
                }
            }
        }
        return f2971b;
    }
}
