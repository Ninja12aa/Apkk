package x1;

import M1.A;
import M1.D;
import O5.p;
import P2.AbstractC0480j;
import P2.AbstractC0516p;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.s;
import y1.C1921c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final WeakReference f14020H;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f14021L;

    /* renamed from: M, reason: collision with root package name */
    public final HashSet f14022M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f14023Q;

    public f(View view, Handler handler, HashSet hashSet, String str) {
        G5.i.f("handler", handler);
        G5.i.f("listenerSet", hashSet);
        this.f14020H = new WeakReference(view);
        this.f14022M = hashSet;
        this.f14023Q = str;
        handler.postDelayed(this, 200L);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, x1.a] */
    public final void a(e eVar, View view, C1921c c1921c) {
        boolean z3;
        View a6 = eVar.a();
        if (a6 != null) {
            String str = eVar.f14019b;
            View.OnClickListener e5 = y1.h.e(a6);
            if ((e5 instanceof ViewOnClickListenerC1883a) && ((ViewOnClickListenerC1883a) e5).f14003X) {
                z3 = true;
            } else {
                z3 = false;
            }
            HashSet hashSet = this.f14022M;
            if (!hashSet.contains(str) && !z3) {
                View.OnClickListener onClickListener = null;
                if (!R1.a.b(c.class)) {
                    try {
                        ?? obj = new Object();
                        obj.f13999H = c1921c;
                        obj.f14000L = new WeakReference(a6);
                        obj.f14001M = new WeakReference(view);
                        obj.f14002Q = y1.h.e(a6);
                        obj.f14003X = true;
                        onClickListener = obj;
                    } catch (Throwable th) {
                        R1.a.a(th, c.class);
                    }
                }
                a6.setOnClickListener(onClickListener);
                hashSet.add(str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, x1.b] */
    public final void b(e eVar, View view, C1921c c1921c) {
        boolean z3;
        AdapterView adapterView = (AdapterView) eVar.a();
        if (adapterView != null) {
            String str = eVar.f14019b;
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if ((onItemClickListener instanceof C1884b) && ((C1884b) onItemClickListener).f14008X) {
                z3 = true;
            } else {
                z3 = false;
            }
            HashSet hashSet = this.f14022M;
            if (!hashSet.contains(str) && !z3) {
                AdapterView.OnItemClickListener onItemClickListener2 = null;
                if (!R1.a.b(c.class)) {
                    try {
                        ?? obj = new Object();
                        obj.f14004H = c1921c;
                        obj.f14005L = new WeakReference(adapterView);
                        obj.f14006M = new WeakReference(view);
                        obj.f14007Q = adapterView.getOnItemClickListener();
                        obj.f14008X = true;
                        onItemClickListener2 = obj;
                    } catch (Throwable th) {
                        R1.a.a(th, c.class);
                    }
                }
                adapterView.setOnItemClickListener(onItemClickListener2);
                hashSet.add(str);
            }
        }
    }

    public final void c(e eVar, View view, C1921c c1921c) {
        boolean z3;
        View a6 = eVar.a();
        if (a6 != null) {
            String str = eVar.f14019b;
            View.OnTouchListener f2 = y1.h.f(a6);
            if ((f2 instanceof h) && ((h) f2).f14035X) {
                z3 = true;
            } else {
                z3 = false;
            }
            HashSet hashSet = this.f14022M;
            if (!hashSet.contains(str) && !z3) {
                h hVar = null;
                if (!R1.a.b(i.class)) {
                    try {
                        hVar = new h(c1921c, view, a6);
                    } catch (Throwable th) {
                        R1.a.a(th, i.class);
                    }
                }
                a6.setOnTouchListener(hVar);
                hashSet.add(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        int i6;
        ArrayList arrayList = this.f14021L;
        if (arrayList != null) {
            WeakReference weakReference = this.f14020H;
            if (weakReference.get() != null) {
                int size = arrayList.size();
                int i7 = 0;
                int i8 = 0;
                while (i8 < size) {
                    C1921c c1921c = (C1921c) arrayList.get(i8);
                    View view = (View) weakReference.get();
                    if (c1921c != null) {
                        String str = c1921c.f14118d;
                        if (view != null) {
                            int length = str.length();
                            String str2 = this.f14023Q;
                            if (length == 0 || str.equals(str2)) {
                                List unmodifiableList = Collections.unmodifiableList(c1921c.f14116b);
                                G5.i.e("unmodifiableList(path)", unmodifiableList);
                                if (unmodifiableList.size() <= 25) {
                                    Iterator it = AbstractC0480j.a(view, unmodifiableList, i7, -1, str2).iterator();
                                    while (it.hasNext()) {
                                        e eVar = (e) it.next();
                                        try {
                                            View a6 = eVar.a();
                                            if (a6 != null) {
                                                y1.h hVar = y1.h.f14132a;
                                                View view2 = null;
                                                if (!R1.a.b(y1.h.class)) {
                                                    View view3 = a6;
                                                    while (true) {
                                                        if (view3 == null) {
                                                            break;
                                                        }
                                                        try {
                                                            y1.h hVar2 = y1.h.f14132a;
                                                            if (R1.a.b(hVar2)) {
                                                                i6 = i7;
                                                            } else {
                                                                try {
                                                                    i6 = view3.getClass().getName().equals("com.facebook.react.ReactRootView");
                                                                } catch (Throwable th) {
                                                                    R1.a.a(th, hVar2);
                                                                    i6 = 0;
                                                                }
                                                            }
                                                            if (i6 != 0) {
                                                                view2 = view3;
                                                                break;
                                                            }
                                                            Object parent = view3.getParent();
                                                            if (!(parent instanceof View)) {
                                                                break;
                                                            }
                                                            view3 = (View) parent;
                                                            i7 = 0;
                                                        } catch (Throwable th2) {
                                                            R1.a.a(th2, y1.h.class);
                                                        }
                                                    }
                                                }
                                                if (view2 != null && y1.h.f14132a.l(a6, view2)) {
                                                    c(eVar, view, c1921c);
                                                } else if (!p.g(a6.getClass().getName(), "com.facebook.react")) {
                                                    if (!(a6 instanceof AdapterView)) {
                                                        a(eVar, view, c1921c);
                                                    } else if (a6 instanceof ListView) {
                                                        b(eVar, view, c1921c);
                                                    }
                                                }
                                            }
                                        } catch (Exception unused) {
                                            R1.a.b(g.class);
                                            s sVar = s.f12996a;
                                        }
                                        i7 = 0;
                                    }
                                }
                            }
                        }
                    }
                    i8++;
                    i7 = 0;
                }
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        d();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        d();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!R1.a.b(this)) {
            try {
                A b6 = D.b(s.b());
                if (b6 != null && b6.f1971g) {
                    JSONArray jSONArray = b6.f1972h;
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray != null) {
                        try {
                            int length = jSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i6);
                                G5.i.e("array.getJSONObject(i)", jSONObject);
                                arrayList.add(AbstractC0516p.a(jSONObject));
                            }
                        } catch (IllegalArgumentException | JSONException unused) {
                        }
                    }
                    this.f14021L = arrayList;
                    View view = (View) this.f14020H.get();
                    if (view != null) {
                        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.addOnGlobalLayoutListener(this);
                            viewTreeObserver.addOnScrollChangedListener(this);
                        }
                        d();
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
