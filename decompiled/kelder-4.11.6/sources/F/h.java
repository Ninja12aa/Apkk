package F;

import X2.AbstractC0329u;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.AbstractC0926p5;
import com.google.android.gms.internal.measurement.F;
import com.google.android.gms.internal.measurement.I7;
import com.google.android.gms.internal.measurement.V7;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1431a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1431a) {
            case 0:
                return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
            case 1:
                return new SimpleDateFormat("HH:mm:ss", Locale.US);
            case 2:
                return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
            case 3:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return AbstractC0329u.d();
                }
                if (Looper.myLooper() != null) {
                    return new G.e(new Handler(Looper.myLooper()));
                }
                return null;
            case 4:
                return 0L;
            case 5:
                return new Random();
            case 6:
                F f6 = new F();
                f6.f6812S = 0;
                return f6;
            case 7:
                AbstractC0926p5.e(Thread.currentThread());
                V7 v7 = new V7();
                v7.f7164a = false;
                v7.f7165b = null;
                Thread currentThread = Thread.currentThread();
                WeakHashMap weakHashMap = I7.f6893c;
                synchronized (weakHashMap) {
                    weakHashMap.put(currentThread, v7);
                }
                return v7;
            default:
                return new Random();
        }
    }
}
