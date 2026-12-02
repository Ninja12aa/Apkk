package t2;

import B0.C0038a;
import B0.H;
import B0.Y;
import V4.D;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import q2.AbstractC1565i;
import u2.C1791A;
import u2.C1795E;
import u2.C1796F;
import u2.C1797G;
import u2.C1801K;
import u2.C1802a;
import u2.C1803b;
import u2.C1807f;
import u2.C1811j;
import u2.FragmentC1800J;
import u2.InterfaceC1810i;
import u2.r;
import u2.w;
import v.u;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1711g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13024a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13025b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.util.q f13026c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1707c f13027d;

    /* renamed from: e, reason: collision with root package name */
    public final C1803b f13028e;

    /* renamed from: f, reason: collision with root package name */
    public final Looper f13029f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13030g;

    /* renamed from: h, reason: collision with root package name */
    public final w f13031h;

    /* renamed from: i, reason: collision with root package name */
    public final C1802a f13032i;
    public final C1807f j;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0081, code lost:
    
        if (r0 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (r2 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c8, code lost:
    
        if (r0 == null) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC1711g(Context context, Activity activity, io.sentry.util.q qVar, InterfaceC1706b interfaceC1706b, C1710f c1710f) {
        String str;
        InterfaceC1810i interfaceC1810i;
        C1801K c1801k;
        v.h("Null context is not permitted.", context);
        v.h("Api must not be null.", qVar);
        v.h("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.", c1710f);
        Context applicationContext = context.getApplicationContext();
        v.h("The provided context did not have an application context.", applicationContext);
        this.f13024a = applicationContext;
        if (Build.VERSION.SDK_INT >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.f13025b = str;
        this.f13026c = qVar;
        this.f13027d = interfaceC1706b;
        this.f13029f = c1710f.f13023b;
        C1803b c1803b = new C1803b(qVar, interfaceC1706b, str);
        this.f13028e = c1803b;
        this.f13031h = new w(this);
        C1807f g6 = C1807f.g(applicationContext);
        this.j = g6;
        this.f13030g = g6.f13527h.getAndIncrement();
        this.f13032i = c1710f.f13022a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            if (activity instanceof H) {
                H h6 = (H) activity;
                WeakHashMap weakHashMap = C1801K.f13505Q0;
                Y j = h6.j();
                WeakHashMap weakHashMap2 = C1801K.f13505Q0;
                WeakReference weakReference = (WeakReference) weakHashMap2.get(h6);
                if (weakReference != null) {
                    InterfaceC1810i interfaceC1810i2 = (C1801K) weakReference.get();
                    interfaceC1810i = interfaceC1810i2;
                }
                try {
                    C1801K c1801k2 = (C1801K) j.D("SLifecycleFragmentImpl");
                    if (c1801k2 != null) {
                        boolean z3 = c1801k2.f373e0;
                        c1801k = c1801k2;
                    }
                    C1801K c1801k3 = new C1801K();
                    C0038a c0038a = new C0038a(j);
                    c0038a.e(0, c1801k3, "SLifecycleFragmentImpl");
                    c0038a.d(true);
                    c1801k = c1801k3;
                    weakHashMap2.put(h6, new WeakReference(c1801k));
                    interfaceC1810i = c1801k;
                } catch (ClassCastException e5) {
                    throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e5);
                }
            } else {
                WeakHashMap weakHashMap3 = FragmentC1800J.f13503L;
                WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
                if (weakReference2 != null) {
                    InterfaceC1810i interfaceC1810i3 = (FragmentC1800J) weakReference2.get();
                    interfaceC1810i = interfaceC1810i3;
                }
                try {
                    FragmentC1800J fragmentC1800J = (FragmentC1800J) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (fragmentC1800J == null || fragmentC1800J.isRemoving()) {
                        fragmentC1800J = new FragmentC1800J();
                        activity.getFragmentManager().beginTransaction().add(fragmentC1800J, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    InterfaceC1810i interfaceC1810i4 = fragmentC1800J;
                    weakHashMap3.put(activity, new WeakReference(interfaceC1810i4));
                    interfaceC1810i = interfaceC1810i4;
                } catch (ClassCastException e6) {
                    throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e6);
                }
            }
            r e7 = interfaceC1810i.e();
            if (e7 == null) {
                Object obj = s2.e.f12776c;
                e7 = new r(interfaceC1810i, g6);
            }
            e7.f13552Y.add(c1803b);
            g6.a(e7);
        }
        I2.e eVar = g6.f13532n;
        eVar.sendMessage(eVar.obtainMessage(7, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v.u] */
    public final u a() {
        ?? obj = new Object();
        Set set = Collections.EMPTY_SET;
        if (((Y.g) obj.f13680a) == null) {
            obj.f13680a = new Y.g(0);
        }
        ((Y.g) obj.f13680a).addAll(set);
        Context context = this.f13024a;
        obj.f13682c = context.getClass().getName();
        obj.f13681b = context.getPackageName();
        return obj;
    }

    public final b3.o b(C1811j c1811j, int i6) {
        v.h("Listener key cannot be null.", c1811j);
        C1807f c1807f = this.j;
        c1807f.getClass();
        b3.j jVar = new b3.j();
        c1807f.f(jVar, i6, this);
        C1791A c1791a = new C1791A(new C1796F(c1811j, jVar), c1807f.f13528i.get(), this);
        I2.e eVar = c1807f.f13532n;
        eVar.sendMessage(eVar.obtainMessage(13, c1791a));
        return jVar.f6233a;
    }

    public final void c(int i6, AbstractC1565i abstractC1565i) {
        boolean z3 = true;
        if (!abstractC1565i.f6548i && !((Boolean) BasePendingResult.j.get()).booleanValue()) {
            z3 = false;
        }
        abstractC1565i.f6548i = z3;
        C1807f c1807f = this.j;
        c1807f.getClass();
        C1791A c1791a = new C1791A(new C1795E(i6, abstractC1565i), c1807f.f13528i.get(), this);
        I2.e eVar = c1807f.f13532n;
        eVar.sendMessage(eVar.obtainMessage(4, c1791a));
    }

    public final b3.o d(int i6, D d6) {
        b3.j jVar = new b3.j();
        C1807f c1807f = this.j;
        c1807f.getClass();
        c1807f.f(jVar, d6.f4675b, this);
        C1791A c1791a = new C1791A(new C1797G(i6, d6, jVar, this.f13032i), c1807f.f13528i.get(), this);
        I2.e eVar = c1807f.f13532n;
        eVar.sendMessage(eVar.obtainMessage(4, c1791a));
        return jVar.f6233a;
    }
}
