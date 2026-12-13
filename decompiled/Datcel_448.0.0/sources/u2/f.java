package u2;

import J2.C0094v;
import J2.C0097y;
import P7.p;
import a.AbstractC0345a;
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
import q2.s;
import v2.C1385a;
import v2.C1389e;

/* loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f16504a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f16505b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f16506c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16507d;

    public f(View view, Handler handler, HashSet listenerSet, String str) {
        kotlin.jvm.internal.k.f(handler, "handler");
        kotlin.jvm.internal.k.f(listenerSet, "listenerSet");
        this.f16504a = new WeakReference(view);
        this.f16506c = listenerSet;
        this.f16507d = str;
        handler.postDelayed(this, 200L);
    }

    public final void a(e eVar, View view, C1385a c1385a) {
        boolean z8;
        HashSet hashSet;
        String str;
        View a2 = eVar.a();
        if (a2 == null) {
            return;
        }
        View.OnClickListener e9 = C1389e.e(a2);
        if (e9 instanceof ViewOnClickListenerC1281a) {
            kotlin.jvm.internal.k.d(e9, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
            if (((ViewOnClickListenerC1281a) e9).f16487e) {
                z8 = true;
                hashSet = this.f16506c;
                str = eVar.f16503b;
                if (!hashSet.contains(str) || z8) {
                }
                ViewOnClickListenerC1281a viewOnClickListenerC1281a = null;
                if (!O2.a.b(c.class)) {
                    try {
                        ViewOnClickListenerC1281a viewOnClickListenerC1281a2 = new ViewOnClickListenerC1281a();
                        viewOnClickListenerC1281a2.f16483a = c1385a;
                        viewOnClickListenerC1281a2.f16484b = new WeakReference(a2);
                        viewOnClickListenerC1281a2.f16485c = new WeakReference(view);
                        viewOnClickListenerC1281a2.f16486d = C1389e.e(a2);
                        viewOnClickListenerC1281a2.f16487e = true;
                        viewOnClickListenerC1281a = viewOnClickListenerC1281a2;
                    } catch (Throwable th) {
                        O2.a.a(th, c.class);
                    }
                }
                a2.setOnClickListener(viewOnClickListenerC1281a);
                hashSet.add(str);
                return;
            }
        }
        z8 = false;
        hashSet = this.f16506c;
        str = eVar.f16503b;
        if (hashSet.contains(str)) {
        }
    }

    public final void b(e eVar, View view, C1385a c1385a) {
        boolean z8;
        HashSet hashSet;
        String str;
        AdapterView adapterView = (AdapterView) eVar.a();
        if (adapterView == null) {
            return;
        }
        AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
        if (onItemClickListener instanceof b) {
            kotlin.jvm.internal.k.d(onItemClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
            if (((b) onItemClickListener).f16492e) {
                z8 = true;
                hashSet = this.f16506c;
                str = eVar.f16503b;
                if (!hashSet.contains(str) || z8) {
                }
                b bVar = null;
                if (!O2.a.b(c.class)) {
                    try {
                        b bVar2 = new b();
                        bVar2.f16488a = c1385a;
                        bVar2.f16489b = new WeakReference(adapterView);
                        bVar2.f16490c = new WeakReference(view);
                        bVar2.f16491d = adapterView.getOnItemClickListener();
                        bVar2.f16492e = true;
                        bVar = bVar2;
                    } catch (Throwable th) {
                        O2.a.a(th, c.class);
                    }
                }
                adapterView.setOnItemClickListener(bVar);
                hashSet.add(str);
                return;
            }
        }
        z8 = false;
        hashSet = this.f16506c;
        str = eVar.f16503b;
        if (hashSet.contains(str)) {
        }
    }

    public final void c(e eVar, View view, C1385a c1385a) {
        boolean z8;
        HashSet hashSet;
        String str;
        View a2 = eVar.a();
        if (a2 == null) {
            return;
        }
        View.OnTouchListener f9 = C1389e.f(a2);
        if (f9 instanceof h) {
            kotlin.jvm.internal.k.d(f9, "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
            if (((h) f9).f16519e) {
                z8 = true;
                hashSet = this.f16506c;
                str = eVar.f16503b;
                if (!hashSet.contains(str) || z8) {
                }
                h hVar = null;
                if (!O2.a.b(i.class)) {
                    try {
                        hVar = new h(c1385a, view, a2);
                    } catch (Throwable th) {
                        O2.a.a(th, i.class);
                    }
                }
                a2.setOnTouchListener(hVar);
                hashSet.add(str);
                return;
            }
        }
        z8 = false;
        hashSet = this.f16506c;
        str = eVar.f16503b;
        if (hashSet.contains(str)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        int i9;
        ArrayList arrayList = this.f16505b;
        if (arrayList != null) {
            WeakReference weakReference = this.f16504a;
            if (weakReference.get() != null) {
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    C1385a c1385a = (C1385a) arrayList.get(i11);
                    View view = (View) weakReference.get();
                    if (c1385a != null && view != null) {
                        String str = c1385a.f17088d;
                        int length = str.length();
                        String str2 = this.f16507d;
                        if (length == 0 || str.equals(str2)) {
                            List unmodifiableList = Collections.unmodifiableList(c1385a.f17086b);
                            kotlin.jvm.internal.k.e(unmodifiableList, "unmodifiableList(path)");
                            if (unmodifiableList.size() <= 25) {
                                Iterator it = AbstractC0345a.f(view, unmodifiableList, i10, -1, str2).iterator();
                                while (it.hasNext()) {
                                    e eVar = (e) it.next();
                                    try {
                                        View a2 = eVar.a();
                                        if (a2 != null) {
                                            C1389e c1389e = C1389e.f17102a;
                                            View view2 = null;
                                            if (!O2.a.b(C1389e.class)) {
                                                View view3 = a2;
                                                while (true) {
                                                    if (view3 == null) {
                                                        break;
                                                    }
                                                    try {
                                                        C1389e c1389e2 = C1389e.f17102a;
                                                        if (O2.a.b(c1389e2)) {
                                                            i9 = i10;
                                                        } else {
                                                            try {
                                                                i9 = view3.getClass().getName().equals("com.facebook.react.ReactRootView");
                                                            } catch (Throwable th) {
                                                                O2.a.a(th, c1389e2);
                                                                i9 = 0;
                                                            }
                                                        }
                                                        if (i9 == 0) {
                                                            Object parent = view3.getParent();
                                                            if (!(parent instanceof View)) {
                                                                break;
                                                            }
                                                            view3 = (View) parent;
                                                            i10 = 0;
                                                        } else {
                                                            view2 = view3;
                                                            break;
                                                        }
                                                    } catch (Throwable th2) {
                                                        O2.a.a(th2, C1389e.class);
                                                    }
                                                }
                                            }
                                            if (view2 != null && C1389e.f17102a.l(a2, view2)) {
                                                c(eVar, view, c1385a);
                                            } else if (!p.D(a2.getClass().getName(), "com.facebook.react")) {
                                                if (!(a2 instanceof AdapterView)) {
                                                    a(eVar, view, c1385a);
                                                } else if (a2 instanceof ListView) {
                                                    b(eVar, view, c1385a);
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        O2.a.b(g.class);
                                        s sVar = s.f15565a;
                                    }
                                    i10 = 0;
                                }
                            }
                        }
                    }
                    i11++;
                    i10 = 0;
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
        if (O2.a.b(this)) {
            return;
        }
        try {
            C0094v b9 = C0097y.b(s.b());
            if (b9 != null && b9.f3632g) {
                JSONArray jSONArray = b9.f3633h;
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null) {
                    try {
                        int length = jSONArray.length();
                        for (int i9 = 0; i9 < length; i9++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i9);
                            kotlin.jvm.internal.k.e(jSONObject, "array.getJSONObject(i)");
                            arrayList.add(android.support.v4.media.session.b.o(jSONObject));
                        }
                    } catch (IllegalArgumentException | JSONException unused) {
                    }
                }
                this.f16505b = arrayList;
                View view = (View) this.f16504a.get();
                if (view == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                }
                d();
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
