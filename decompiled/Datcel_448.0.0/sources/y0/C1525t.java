package y0;

import android.os.Handler;
import java.util.ArrayList;

/* renamed from: y0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525t {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f17725b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17726a;

    public C1525t(Handler handler) {
        this.f17726a = handler;
    }

    public static C1524s b() {
        C1524s c1524s;
        ArrayList arrayList = f17725b;
        synchronized (arrayList) {
            try {
                c1524s = arrayList.isEmpty() ? new C1524s() : (C1524s) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1524s;
    }

    public final C1524s a(int i9, Object obj) {
        C1524s b9 = b();
        b9.f17724a = this.f17726a.obtainMessage(i9, obj);
        return b9;
    }

    public final boolean c(Runnable runnable) {
        return this.f17726a.post(runnable);
    }

    public final void d(int i9) {
        AbstractC1506a.c(i9 != 0);
        this.f17726a.removeMessages(i9);
    }

    public final boolean e(int i9) {
        return this.f17726a.sendEmptyMessage(i9);
    }
}
