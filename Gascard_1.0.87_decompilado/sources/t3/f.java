package t3;

import Y.k;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.q;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u2.ComponentCallbacks2C1805d;
import v2.v;
import w3.C1870a;
import w3.m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f13049k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public static final Y.f f13050l = new k(0);

    /* renamed from: a, reason: collision with root package name */
    public final Context f13051a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13052b;

    /* renamed from: c, reason: collision with root package name */
    public final h f13053c;

    /* renamed from: d, reason: collision with root package name */
    public final w3.e f13054d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f13055e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f13056f;

    /* renamed from: g, reason: collision with root package name */
    public final m f13057g;

    /* renamed from: h, reason: collision with root package name */
    public final H3.a f13058h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f13059i;
    public final CopyOnWriteArrayList j;

    /* JADX WARN: Type inference failed for: r12v2, types: [w3.d, java.lang.Object] */
    public f(Context context, String str, h hVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f13055e = atomicBoolean;
        this.f13056f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f13059i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.f13051a = context;
        v.d(str);
        this.f13052b = str;
        this.f13053c = hVar;
        C1719a c1719a = FirebaseInitProvider.f7100H;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList r6 = new q(context, 24, new io.flutter.plugin.editing.a(21, ComponentDiscoveryService.class)).r();
        Trace.endSection();
        Trace.beginSection("Runtime");
        x3.k kVar = x3.k.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(r6);
        int i6 = 2;
        arrayList.add(new I3.b(i6, new FirebaseCommonRegistrar()));
        arrayList.add(new I3.b(i6, new ExecutorsRegistrar()));
        arrayList2.add(C1870a.c(context, Context.class, new Class[0]));
        arrayList2.add(C1870a.c(this, f.class, new Class[0]));
        arrayList2.add(C1870a.c(hVar, h.class, new Class[0]));
        ?? obj = new Object();
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.f7101L.get()) {
            arrayList2.add(C1870a.c(c1719a, C1719a.class, new Class[0]));
        }
        w3.e eVar = new w3.e(kVar, arrayList, arrayList2, obj);
        this.f13054d = eVar;
        Trace.endSection();
        this.f13057g = new m(new F3.c(this, context));
        this.f13058h = eVar.d(F3.e.class);
        c cVar = new c(this);
        a();
        if (atomicBoolean.get()) {
            ComponentCallbacks2C1805d.f13511X.f13512H.get();
        }
        copyOnWriteArrayList.add(cVar);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f13049k) {
            try {
                Iterator it = ((Y.e) f13050l.values()).iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    fVar.a();
                    arrayList.add(fVar.f13052b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static f d() {
        f fVar;
        synchronized (f13049k) {
            try {
                fVar = (f) f13050l.get("[DEFAULT]");
                if (fVar != null) {
                    ((F3.e) fVar.f13058h.get()).b();
                } else {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C2.c.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static f e(String str) {
        f fVar;
        String str2;
        synchronized (f13049k) {
            try {
                fVar = (f) f13050l.get(str.trim());
                if (fVar != null) {
                    ((F3.e) fVar.f13058h.get()).b();
                } else {
                    ArrayList c6 = c();
                    if (c6.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", c6);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
            } finally {
            }
        }
        return fVar;
    }

    public static f h(Context context) {
        synchronized (f13049k) {
            try {
                if (f13050l.containsKey("[DEFAULT]")) {
                    return d();
                }
                h a6 = h.a(context);
                if (a6 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return i(context, "[DEFAULT]", a6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f i(Context context, String str, h hVar) {
        f fVar;
        AtomicReference atomicReference = d.f13046a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = d.f13046a;
            if (atomicReference2.get() == null) {
                Object obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ComponentCallbacks2C1805d.a(application);
                        ComponentCallbacks2C1805d componentCallbacks2C1805d = ComponentCallbacks2C1805d.f13511X;
                        componentCallbacks2C1805d.getClass();
                        synchronized (componentCallbacks2C1805d) {
                            componentCallbacks2C1805d.f13514M.add(obj);
                        }
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f13049k) {
            Y.f fVar2 = f13050l;
            v.i("FirebaseApp name " + trim + " already exists!", !fVar2.containsKey(trim));
            v.h("Application context cannot be null.", context);
            fVar = new f(context, trim, hVar);
            fVar2.put(trim, fVar);
        }
        fVar.g();
        return fVar;
    }

    public final void a() {
        v.i("FirebaseApp was deleted", !this.f13056f.get());
    }

    public final void b() {
        if (this.f13056f.compareAndSet(false, true)) {
            synchronized (f13049k) {
                f13050l.remove(this.f13052b);
            }
            Iterator it = this.j.iterator();
            if (!it.hasNext()) {
                return;
            }
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        fVar.a();
        return this.f13052b.equals(fVar.f13052b);
    }

    public final String f() {
        String encodeToString;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f13052b.getBytes(Charset.defaultCharset());
        String str = null;
        if (bytes == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bytes, 11);
        }
        sb.append(encodeToString);
        sb.append("+");
        a();
        byte[] bytes2 = this.f13053c.f13061b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void g() {
        Context context = this.f13051a;
        boolean isUserUnlocked = ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        String str = this.f13052b;
        if (!isUserUnlocked) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = e.f13047b;
            if (atomicReference.get() == null) {
                e eVar = new e(context);
                while (!atomicReference.compareAndSet(null, eVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.f13054d.h("[DEFAULT]".equals(str));
        ((F3.e) this.f13058h.get()).b();
    }

    public final int hashCode() {
        return this.f13052b.hashCode();
    }

    public final void j(boolean z3) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f13059i.iterator();
        while (it.hasNext()) {
            f fVar = ((c) it.next()).f13045a;
            if (!z3) {
                ((F3.e) fVar.f13058h.get()).b();
            }
        }
    }

    public final void k(Boolean bool) {
        a();
        M3.a aVar = (M3.a) this.f13057g.get();
        synchronized (aVar) {
            try {
                if (bool == null) {
                    aVar.f2115b.edit().remove("firebase_data_collection_default_enabled").apply();
                    aVar.b(aVar.a());
                } else {
                    boolean equals = Boolean.TRUE.equals(bool);
                    aVar.f2115b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                    aVar.b(equals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        q qVar = new q(this);
        qVar.n("name", this.f13052b);
        qVar.n(RRWebOptionsEvent.EVENT_TAG, this.f13053c);
        return qVar.toString();
    }
}
