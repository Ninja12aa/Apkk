package B;

import H.AbstractServiceC0109x0;
import H.C0092o0;
import H.C0105v0;
import H.C0107w0;
import H.S0;
import O2.AbstractC0161a6;
import O2.AbstractC0212f7;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import d3.InterfaceFutureC0908a;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;
import u.C1753m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: r, reason: collision with root package name */
    public static final Object f60r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static final SparseArray f61s = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final C f64c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f65d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f66e;

    /* renamed from: f, reason: collision with root package name */
    public final HandlerThread f67f;

    /* renamed from: g, reason: collision with root package name */
    public C1753m f68g;

    /* renamed from: h, reason: collision with root package name */
    public u.F f69h;

    /* renamed from: i, reason: collision with root package name */
    public u.I f70i;
    public io.sentry.internal.debugmeta.b j;

    /* renamed from: k, reason: collision with root package name */
    public O3.y f71k;

    /* renamed from: l, reason: collision with root package name */
    public final v0 f72l;

    /* renamed from: m, reason: collision with root package name */
    public final a0.m f73m;

    /* renamed from: n, reason: collision with root package name */
    public final H.G f74n;

    /* renamed from: o, reason: collision with root package name */
    public EnumC0037z f75o;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f77q;

    /* renamed from: a, reason: collision with root package name */
    public final H.K f62a = new H.K();

    /* renamed from: b, reason: collision with root package name */
    public final Object f63b = new Object();

    /* renamed from: p, reason: collision with root package name */
    public InterfaceFutureC0908a f76p = K.k.f1612M;

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0261, code lost:
    
        r5 = r10;
        r10 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public A(Context context, V.c cVar) {
        ComponentCallbacks2 componentCallbacks2;
        B b6;
        String str;
        Bundle bundle;
        int i6;
        v0 s02;
        a0.m a6;
        this.f75o = EnumC0037z.UNINITIALIZED;
        if (cVar != null) {
            this.f64c = cVar.f4543a;
        } else {
            Context a7 = O2.K0.a(context);
            while (true) {
                if (a7 instanceof ContextWrapper) {
                    if (a7 instanceof Application) {
                        componentCallbacks2 = (Application) a7;
                        break;
                    }
                    a7 = ((ContextWrapper) a7).getBaseContext();
                } else {
                    componentCallbacks2 = null;
                    break;
                }
            }
            if (componentCallbacks2 instanceof B) {
                b6 = (B) componentCallbacks2;
            } else {
                try {
                    Context a8 = O2.K0.a(context);
                    Bundle bundle2 = a8.getPackageManager().getServiceInfo(new ComponentName(a8, (Class<?>) MetadataHolderService.class), 640).metaData;
                    if (bundle2 != null) {
                        str = bundle2.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER");
                    } else {
                        str = null;
                    }
                } catch (PackageManager.NameNotFoundException e5) {
                    e = e5;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (IllegalAccessException e7) {
                    e = e7;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (InstantiationException e8) {
                    e = e8;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (NoSuchMethodException e9) {
                    e = e9;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (NullPointerException e10) {
                    e = e10;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                } catch (InvocationTargetException e11) {
                    e = e11;
                    E1.x.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
                    b6 = null;
                    if (b6 == null) {
                    }
                }
                if (str == null) {
                    E1.x.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                    b6 = null;
                } else {
                    b6 = (B) Class.forName(str).getDeclaredConstructor(null).newInstance(null);
                }
            }
            if (b6 == null) {
                this.f64c = b6.getCameraXConfig();
            } else {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
        }
        C0105v0 c0105v0 = (C0105v0) this.f64c.f96H.h(C.f93d0, null);
        if (c0105v0 != null) {
            E1.x.a("CameraX", "QuirkSettings from CameraXConfig: " + c0105v0);
        } else {
            try {
                bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC0109x0.class), 640).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                E1.x.a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            }
            if (bundle == null) {
                E1.x.m("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
                c0105v0 = null;
                E1.x.a("CameraX", "QuirkSettings from app metadata: " + c0105v0);
            } else {
                c0105v0 = O2.F0.a(context, bundle);
                E1.x.a("CameraX", "QuirkSettings from app metadata: " + c0105v0);
            }
        }
        if (c0105v0 == null) {
            c0105v0 = C0107w0.f1377b;
            E1.x.a("CameraX", "QuirkSettings by default: " + c0105v0);
        }
        C0092o0 c0092o0 = C0107w0.f1378c.f1379a;
        synchronized (c0092o0.f1358a) {
            try {
                if (!Objects.equals(c0092o0.f1359b.getAndSet(c0105v0), c0105v0)) {
                    int i7 = c0092o0.f1360c + 1;
                    c0092o0.f1360c = i7;
                    if (!c0092o0.f1361d) {
                        c0092o0.f1361d = true;
                        Iterator it = c0092o0.f1363f.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ((H.I0) it.next()).a(i7);
                            } else {
                                synchronized (c0092o0.f1358a) {
                                    if (c0092o0.f1360c == i7) {
                                        break;
                                    }
                                    Iterator it2 = c0092o0.f1363f.iterator();
                                    int i8 = c0092o0.f1360c;
                                }
                            }
                        }
                        c0092o0.f1361d = false;
                    }
                }
            } finally {
            }
        }
        ((Integer) this.f64c.f96H.h(C.f94e0, -1)).getClass();
        Executor executor = (Executor) this.f64c.f96H.h(C.f87X, null);
        Handler handler = (Handler) this.f64c.f96H.h(C.f88Y, null);
        executor = executor == null ? new r() : executor;
        this.f65d = executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f67f = handlerThread;
            handlerThread.start();
            this.f66e = AbstractC0212f7.a(handlerThread.getLooper());
        } else {
            this.f67f = null;
            this.f66e = handler;
        }
        Integer num = (Integer) this.f64c.h(C.f89Z, null);
        this.f77q = num;
        synchronized (f60r) {
            try {
                if (num != null) {
                    AbstractC1394c.c("minLogLevel", num.intValue(), 3, 6);
                    SparseArray sparseArray = f61s;
                    if (sparseArray.get(num.intValue()) != null) {
                        i6 = ((Integer) sparseArray.get(num.intValue())).intValue() + 1;
                    } else {
                        i6 = 1;
                    }
                    sparseArray.put(num.intValue(), Integer.valueOf(i6));
                    b();
                }
            } finally {
            }
        }
        v0 v0Var = (v0) this.f64c.f96H.h(C.f92c0, v0.f324a);
        Objects.requireNonNull(v0Var);
        long b7 = v0Var.b();
        if (v0Var instanceof H.J) {
            switch (((H.J) v0Var).f1182b) {
                case 0:
                    s02 = new H.J(b7, 0);
                    break;
                default:
                    s02 = new H.J(b7, 1);
                    break;
            }
        } else {
            s02 = new S0(b7, v0Var);
        }
        this.f72l = s02;
        this.f74n = new H.G(executor);
        synchronized (this.f63b) {
            AbstractC1394c.f("CameraX.initInternal() should only be called once per instance", this.f75o == EnumC0037z.UNINITIALIZED);
            this.f75o = EnumC0037z.INITIALIZING;
            a6 = AbstractC0161a6.a(new A.h(this, 1, context));
        }
        this.f73m = a6;
    }

    public static void a(Integer num) {
        synchronized (f60r) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = f61s;
                int intValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (intValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(intValue));
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        SparseArray sparseArray = f61s;
        if (sparseArray.size() == 0) {
            E1.x.f896a = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            E1.x.f896a = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            E1.x.f896a = 4;
        } else if (sparseArray.get(5) != null) {
            E1.x.f896a = 5;
        } else if (sparseArray.get(6) != null) {
            E1.x.f896a = 6;
        }
    }
}
