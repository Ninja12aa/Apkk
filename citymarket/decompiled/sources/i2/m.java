package i2;

/* loaded from: classes.dex */
public abstract class m {
    public static int a() {
        if (u3.g0.f34478w.e(new String[]{"android.permission.ACCESS_FINE_LOCATION"})) {
            return 2;
        }
        return u3.g0.f34478w.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION"}) ? 1 : 0;
    }
}
