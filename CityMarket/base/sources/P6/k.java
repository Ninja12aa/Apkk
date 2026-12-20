package P6;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5944a;

    static {
        new k(null);
    }

    private k(Object obj) {
        this.f5944a = obj;
    }

    public static k b(Context context) {
        if (context != null) {
            return new k(context);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // P6.l
    public final Object a() {
        return this.f5944a;
    }
}
