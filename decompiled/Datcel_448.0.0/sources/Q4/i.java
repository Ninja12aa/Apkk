package Q4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0544c;
import com.google.android.gms.common.internal.D;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.tika.utils.StringUtils;
import x.C1426d;
import x.C1427e;
import z5.C1562c;
import z5.C1563d;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f5447k = new Object();
    public static final C1427e l = new C1427e(0);

    /* renamed from: a, reason: collision with root package name */
    public final Context f5448a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5449b;

    /* renamed from: c, reason: collision with root package name */
    public final l f5450c;

    /* renamed from: d, reason: collision with root package name */
    public final Z4.e f5451d;

    /* renamed from: g, reason: collision with root package name */
    public final Z4.l f5454g;

    /* renamed from: h, reason: collision with root package name */
    public final B5.b f5455h;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f5452e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f5453f = new AtomicBoolean();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f5456i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f5457j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public i(l lVar, Context context, String str) {
        ?? arrayList;
        int i9 = 2;
        int i10 = 0;
        this.f5448a = context;
        D.d(str);
        this.f5449b = str;
        this.f5450c = lVar;
        a aVar = FirebaseInitProvider.f10972a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C5.b((String) it.next(), 1));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        a5.l lVar2 = a5.l.f8457a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new C5.b(new FirebaseCommonRegistrar(), i9));
        arrayList3.add(new C5.b(new ExecutorsRegistrar(), i9));
        arrayList4.add(Z4.a.c(context, Context.class, new Class[0]));
        arrayList4.add(Z4.a.c(this, i.class, new Class[0]));
        arrayList4.add(Z4.a.c(lVar, l.class, new Class[0]));
        C1563d c1563d = new C1563d(17);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.f10973b.get()) {
            arrayList4.add(Z4.a.c(aVar, a.class, new Class[0]));
        }
        Z4.e eVar = new Z4.e(arrayList3, arrayList4, c1563d);
        this.f5451d = eVar;
        Trace.endSection();
        this.f5454g = new Z4.l(new d(i10, this, context));
        this.f5455h = eVar.d(C1562c.class);
        a(new f() { // from class: Q4.e
            @Override // Q4.f
            public final void a(boolean z8) {
                i iVar = i.this;
                if (z8) {
                    iVar.getClass();
                } else {
                    ((C1562c) iVar.f5455h.get()).a();
                }
            }
        });
        Trace.endSection();
    }

    public static ArrayList e() {
        ArrayList arrayList = new ArrayList();
        synchronized (f5447k) {
            try {
                Iterator it = ((C1426d) l.values()).iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    iVar.b();
                    arrayList.add(iVar.f5449b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static i f() {
        i iVar;
        synchronized (f5447k) {
            try {
                iVar = (i) l.get("[DEFAULT]");
                if (iVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + B3.b.b() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C1562c) iVar.f5455h.get()).a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static i g(String str) {
        i iVar;
        String str2;
        synchronized (f5447k) {
            try {
                iVar = (i) l.get(str.trim());
                if (iVar == null) {
                    ArrayList e9 = e();
                    if (e9.isEmpty()) {
                        str2 = StringUtils.EMPTY;
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", e9);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((C1562c) iVar.f5455h.get()).a();
            } finally {
            }
        }
        return iVar;
    }

    public static i j(l lVar, Context context, String str) {
        i iVar;
        AtomicReference atomicReference = g.f5444a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = g.f5444a;
            if (atomicReference2.get() == null) {
                g gVar = new g();
                while (true) {
                    if (atomicReference2.compareAndSet(null, gVar)) {
                        ComponentCallbacks2C0544c.b(application);
                        ComponentCallbacks2C0544c.f10047e.a(gVar);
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
        synchronized (f5447k) {
            C1427e c1427e = l;
            D.i("FirebaseApp name " + trim + " already exists!", !c1427e.containsKey(trim));
            D.h(context, "Application context cannot be null.");
            iVar = new i(lVar, context, trim);
            c1427e.put(trim, iVar);
        }
        iVar.i();
        return iVar;
    }

    public static i k(Context context) {
        synchronized (f5447k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return f();
                }
                l a2 = l.a(context);
                if (a2 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return j(a2, context, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(f fVar) {
        b();
        if (this.f5452e.get() && ComponentCallbacks2C0544c.f10047e.f10048a.get()) {
            fVar.a(true);
        }
        this.f5456i.add(fVar);
    }

    public final void b() {
        D.i("FirebaseApp was deleted", !this.f5453f.get());
    }

    public final void c() {
        if (this.f5453f.compareAndSet(false, true)) {
            synchronized (f5447k) {
                l.remove(this.f5449b);
            }
            Iterator it = this.f5457j.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final Object d(Class cls) {
        b();
        return this.f5451d.a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        iVar.b();
        return this.f5449b.equals(iVar.f5449b);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder();
        b();
        byte[] bytes = this.f5449b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        b();
        byte[] bytes2 = this.f5450c.f5459b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final int hashCode() {
        return this.f5449b.hashCode();
    }

    public final void i() {
        HashMap hashMap;
        if (!((UserManager) this.f5448a.getSystemService(UserManager.class)).isUserUnlocked()) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            b();
            sb.append(this.f5449b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f5448a;
            AtomicReference atomicReference = h.f5445b;
            if (atomicReference.get() == null) {
                h hVar = new h(context);
                while (!atomicReference.compareAndSet(null, hVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(hVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        b();
        sb2.append(this.f5449b);
        Log.i("FirebaseApp", sb2.toString());
        Z4.e eVar = this.f5451d;
        b();
        boolean equals = "[DEFAULT]".equals(this.f5449b);
        AtomicReference atomicReference2 = eVar.f8142f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (atomicReference2.compareAndSet(null, valueOf)) {
                synchronized (eVar) {
                    hashMap = new HashMap(eVar.f8137a);
                }
                eVar.i(hashMap, equals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((C1562c) this.f5455h.get()).a();
    }

    public final void l(boolean z8) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f5456i.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(z8);
        }
    }

    public final void m(Boolean bool) {
        b();
        G5.a aVar = (G5.a) this.f5454g.get();
        synchronized (aVar) {
            try {
                if (bool == null) {
                    aVar.f2441b.edit().remove("firebase_data_collection_default_enabled").apply();
                    aVar.b(aVar.a());
                } else {
                    boolean equals = Boolean.TRUE.equals(bool);
                    aVar.f2441b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                    aVar.b(equals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        mVar.s(this.f5449b, "name");
        mVar.s(this.f5450c, "options");
        return mVar.toString();
    }
}
