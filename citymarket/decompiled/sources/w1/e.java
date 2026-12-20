package w1;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import k1.w;

/* loaded from: classes.dex */
public class e implements w {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f35367a = new HashSet();

    @Override // k1.w
    public void a(String str, Throwable th) {
        if (k1.e.f29948a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // k1.w
    public void b(String str) {
        c(str, null);
    }

    public void c(String str, Throwable th) {
        if (k1.e.f29948a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // k1.w
    public void d(String str) {
        e(str, null);
    }

    @Override // k1.w
    public void e(String str, Throwable th) {
        Set set = f35367a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }
}
