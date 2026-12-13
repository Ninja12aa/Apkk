package S1;

import U.L;
import android.widget.FrameLayout;
import com.linn.datcel.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import x.C1427e;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6261a;

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f6262b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f6263c;

    static {
        a aVar = new a();
        aVar.f6201J = new ArrayList();
        aVar.f6204M = false;
        aVar.f6205N = 0;
        aVar.f6202K = false;
        aVar.G(new i(2));
        aVar.G(new g());
        aVar.G(new i(1));
        f6261a = aVar;
        f6262b = new ThreadLocal();
        f6263c = new ArrayList();
    }

    public static void a(FrameLayout frameLayout, m mVar) {
        ArrayList arrayList = f6263c;
        if (arrayList.contains(frameLayout)) {
            return;
        }
        WeakHashMap weakHashMap = L.f6624a;
        if (frameLayout.isLaidOut()) {
            arrayList.add(frameLayout);
            if (mVar == null) {
                mVar = f6261a;
            }
            m clone = mVar.clone();
            ArrayList arrayList2 = (ArrayList) b().get(frameLayout);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).u(frameLayout);
                }
            }
            if (clone != null) {
                clone.h(frameLayout, true);
            }
            if (frameLayout.getTag(R.id.transition_current_scene) != null) {
                throw new ClassCastException();
            }
            frameLayout.setTag(R.id.transition_current_scene, null);
            if (clone != null) {
                p pVar = new p();
                pVar.f6259a = clone;
                pVar.f6260b = frameLayout;
                frameLayout.addOnAttachStateChangeListener(pVar);
                frameLayout.getViewTreeObserver().addOnPreDrawListener(pVar);
            }
        }
    }

    public static C1427e b() {
        C1427e c1427e;
        ThreadLocal threadLocal = f6262b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c1427e = (C1427e) weakReference.get()) != null) {
            return c1427e;
        }
        C1427e c1427e2 = new C1427e(0);
        threadLocal.set(new WeakReference(c1427e2));
        return c1427e2;
    }
}
