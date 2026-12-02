package B0;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public boolean f426a = false;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f427b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public G5.g f428c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f429d;

    public O(Y y2) {
        this.f429d = y2;
    }

    public final void a() {
        boolean K6 = Y.K(3);
        Y y2 = this.f429d;
        if (K6) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + y2);
        }
        C0038a c0038a = y2.f462h;
        if (c0038a != null) {
            c0038a.f503q = false;
            c0038a.d(false);
            y2.A(true);
            y2.E();
            Iterator it = y2.f466m.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        y2.f462h = null;
    }
}
