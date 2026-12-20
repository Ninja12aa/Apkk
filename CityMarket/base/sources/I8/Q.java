package I8;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f3000b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Q f3001c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0649q f3002a = new C0649q();

    private Q() {
    }

    public static Q a() {
        if (f3001c == null) {
            synchronized (Q.class) {
                if (f3001c == null) {
                    f3001c = new Q();
                }
            }
        }
        return f3001c;
    }
}
