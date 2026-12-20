package p183l7;

import A0.m;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import io.flutter.plugins.firebase.analytics.Constants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p259q5.ComponentCallbacks2C3185c;
import p261q7.g;
import p261q7.n;
import p275r5.C3246o;
import p275r5.C3247p;
import p370x5.e;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f33067k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p080f0.a f33068l = new p080f0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f33071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f33072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f33073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f33074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n<T7.a> f33075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N7.b<com.google.firebase.heartbeatinfo.a> f33076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f33077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f33078j;

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    public static class b implements ComponentCallbacks2C3185c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AtomicReference<b> f33079a = new AtomicReference<>();

        private b() {
        }

        public static void b(Context context) {
            if (context.getApplicationContext() instanceof Application) {
                Application application = (Application) context.getApplicationContext();
                AtomicReference<b> atomicReference = f33079a;
                if (atomicReference.get() == null) {
                    b bVar = new b();
                    while (!atomicReference.compareAndSet(null, bVar)) {
                        if (atomicReference.get() != null) {
                            return;
                        }
                    }
                    ComponentCallbacks2C3185c.a(application);
                    ComponentCallbacks2C3185c componentCallbacks2C3185c = ComponentCallbacks2C3185c.f35071e;
                    componentCallbacks2C3185c.getClass();
                    synchronized (componentCallbacks2C3185c) {
                        componentCallbacks2C3185c.f35074c.add(bVar);
                    }
                }
            }
        }

        @Override // p259q5.ComponentCallbacks2C3185c.a
        public final void a(boolean z10) {
            synchronized (f.f33067k) {
                try {
                    for (f fVar : new ArrayList(f.f33068l.values())) {
                        if (fVar.f33073e.get()) {
                            fVar.l(z10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final AtomicReference<c> f33080b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f33081a;

        public c(Context context) {
            this.f33081a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (f.f33067k) {
                try {
                    Iterator it = ((f0.a.e) f.f33068l.values()).iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f33081a.unregisterReceiver(this);
        }
    }

    public f(Context context, String str, k kVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f33073e = atomicBoolean;
        this.f33074f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f33077i = copyOnWriteArrayList;
        this.f33078j = new CopyOnWriteArrayList();
        C3247p.h(context);
        this.f33069a = context;
        C3247p.e(str);
        this.f33070b = str;
        C3247p.h(kVar);
        this.f33071c = kVar;
        p183l7.a aVar = FirebaseInitProvider.f22407a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayListA = new p261q7.c(context, new q7.c.b(ComponentDiscoveryService.class)).a();
        Trace.endSection();
        Trace.beginSection("Runtime");
        g.b bVar = new g.b(UiExecutor.INSTANCE);
        ArrayList arrayList = bVar.f35233b;
        arrayList.addAll(arrayListA);
        arrayList.add(new p261q7.f(new FirebaseCommonRegistrar()));
        arrayList.add(new p261q7.f(new ExecutorsRegistrar()));
        bVar.a(p261q7.a.c(context, Context.class, new Class[0]));
        bVar.a(p261q7.a.c(this, f.class, new Class[0]));
        bVar.a(p261q7.a.c(kVar, k.class, new Class[0]));
        bVar.f35235d = new p040c8.a();
        if (m.a(context) && FirebaseInitProvider.f22408b.get()) {
            bVar.a(p261q7.a.c(aVar, l.class, new Class[0]));
        }
        g gVar = new g(bVar.f35232a, arrayList, bVar.f35234c, bVar.f35235d);
        this.f33072d = gVar;
        Trace.endSection();
        this.f33075g = new n<>((N7.b) new d(0, this, context));
        this.f33076h = gVar.b(com.google.firebase.heartbeatinfo.a.class);
        a aVar2 = new a() { // from class: l7.e
            @Override // l7.f.a
            public final void a(boolean z10) {
                f fVar = this.f33066a;
                if (!z10) {
                    fVar.f33076h.get().d();
                } else {
                    Object obj = f.f33067k;
                    fVar.getClass();
                }
            }
        };
        a();
        if (atomicBoolean.get() && ComponentCallbacks2C3185c.f35071e.f35072a.get()) {
            aVar2.a(true);
        }
        copyOnWriteArrayList.add(aVar2);
        Trace.endSection();
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList();
        synchronized (f33067k) {
            try {
                Iterator it = ((f0.a.e) f33068l.values()).iterator();
                while (it.hasNext()) {
                    arrayList.add(((f) it.next()).getName());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static f e() {
        f fVar;
        synchronized (f33067k) {
            try {
                fVar = (f) f33068l.get("[DEFAULT]");
                if (fVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + e.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                fVar.f33076h.get().d();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static f f(@NonNull String str) {
        f fVar;
        String str2;
        synchronized (f33067k) {
            try {
                fVar = (f) f33068l.get(str.trim());
                if (fVar == null) {
                    ArrayList arrayListD = d();
                    if (arrayListD.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListD);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                fVar.f33076h.get().d();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @NonNull
    public static List<f> getApps(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (f33067k) {
            arrayList = new ArrayList(f33068l.values());
        }
        return arrayList;
    }

    public static f i(@NonNull Context context) {
        synchronized (f33067k) {
            try {
                if (f33068l.containsKey("[DEFAULT]")) {
                    return e();
                }
                k kVarA = k.a(context);
                if (kVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return j(context, "[DEFAULT]", kVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static f j(@NonNull Context context, @NonNull String str, @NonNull k kVar) {
        f fVar;
        b.b(context);
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f33067k) {
            p080f0.a aVar = f33068l;
            C3247p.j("FirebaseApp name " + strTrim + " already exists!", !aVar.containsKey(strTrim));
            C3247p.i(context, "Application context cannot be null.");
            fVar = new f(context, strTrim, kVar);
            aVar.put(strTrim, fVar);
        }
        fVar.h();
        return fVar;
    }

    public final void a() {
        C3247p.j("FirebaseApp was deleted", !this.f33074f.get());
    }

    public final void b() {
        if (this.f33074f.compareAndSet(false, true)) {
            synchronized (f33067k) {
                f33068l.remove(this.f33070b);
            }
            Iterator it = this.f33078j.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a();
            }
        }
    }

    public final <T> T c(Class<T> cls) {
        a();
        return (T) this.f33072d.get(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return this.f33070b.equals(((f) obj).getName());
    }

    public final String g() {
        StringBuilder sb2 = new StringBuilder();
        byte[] bytes = getName().getBytes(Charset.defaultCharset());
        sb2.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb2.append("+");
        a();
        byte[] bytes2 = this.f33071c.f33085b.getBytes(Charset.defaultCharset());
        sb2.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb2.toString();
    }

    @NonNull
    public String getName() {
        a();
        return this.f33070b;
    }

    public final void h() {
        Context context = this.f33069a;
        if (m.a(context)) {
            Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + getName());
            this.f33072d.h("[DEFAULT]".equals(getName()));
            this.f33076h.get().d();
            return;
        }
        Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + getName());
        AtomicReference<c> atomicReference = c.f33080b;
        if (atomicReference.get() == null) {
            c cVar = new c(context);
            while (!atomicReference.compareAndSet(null, cVar)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final int hashCode() {
        return this.f33070b.hashCode();
    }

    public final boolean k() {
        boolean z10;
        a();
        T7.a aVar = this.f33075g.get();
        synchronized (aVar) {
            z10 = aVar.f7955c;
        }
        return z10;
    }

    public final void l(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f33077i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z10);
        }
    }

    @Deprecated
    public final void m(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        a();
        T7.a aVar = this.f33075g.get();
        synchronized (aVar) {
            boolean zEquals = Boolean.TRUE.equals(boolValueOf);
            aVar.f7953a.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
            synchronized (aVar) {
                if (aVar.f7955c != zEquals) {
                    aVar.f7955c = zEquals;
                    aVar.f7954b.a(new K7.a<>(p183l7.b.class, new p183l7.b(zEquals)));
                }
            }
        }
    }

    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f33070b, Constants.NAME);
        aVarB.a(this.f33071c, "options");
        return aVarB.toString();
    }
}
