package i2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f28949a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static ArrayList f28950b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private static WeakHashMap f28951c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static WeakHashMap f28952d = new WeakHashMap();

    class a implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28953a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f28954b;

        a(Activity activity, Bundle bundle) {
            this.f28953a = activity;
            this.f28954b = bundle;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.c(this.f28953a, this.f28954b);
            return null;
        }
    }

    /* renamed from: i2.b$b, reason: collision with other inner class name */
    class C0227b implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28955a;

        C0227b(Activity activity) {
            this.f28955a = activity;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.h(this.f28955a);
            return null;
        }
    }

    class c implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28956a;

        c(Activity activity) {
            this.f28956a = activity;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.f(this.f28956a);
            return null;
        }
    }

    class d implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28957a;

        d(Activity activity) {
            this.f28957a = activity;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.g(this.f28957a);
            return null;
        }
    }

    class e implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28958a;

        e(Activity activity) {
            this.f28958a = activity;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.a(this.f28958a);
            return null;
        }
    }

    class f implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28959a;

        f(Activity activity) {
            this.f28959a = activity;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.e(this.f28959a);
            return null;
        }
    }

    class g implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28960a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f28961b;

        g(Activity activity, Intent intent) {
            this.f28960a = activity;
            this.f28961b = intent;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.i(this.f28960a, this.f28961b);
            return null;
        }
    }

    class h implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28962a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f28963b;

        h(Activity activity, Bundle bundle) {
            this.f28962a = activity;
            this.f28963b = bundle;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.d(this.f28962a, this.f28963b);
            return null;
        }
    }

    class i implements x3.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f28964a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28965b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28966c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Intent f28967d;

        i(Activity activity, int i10, int i11, Intent intent) {
            this.f28964a = activity;
            this.f28965b = i10;
            this.f28966c = i11;
            this.f28967d = intent;
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i2.i iVar) {
            iVar.b(this.f28964a, this.f28965b, this.f28966c, this.f28967d);
            return null;
        }
    }

    private static ArrayList a(Activity activity) {
        ArrayList arrayList = (ArrayList) f28951c.get(activity);
        ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : new ArrayList();
        arrayList2.addAll(0, f28950b);
        return arrayList2;
    }

    public static i2.i b(Activity activity, Class cls) {
        synchronized (f28949a) {
            try {
                ArrayList arrayList = (ArrayList) f28951c.get(activity);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        i2.i iVar = (i2.i) it.next();
                        if (cls.isInstance(iVar)) {
                            return (i2.i) cls.cast(iVar);
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static i2.i c(Activity activity, Class cls, x3.b bVar) {
        synchronized (f28949a) {
            try {
                ArrayList arrayList = (ArrayList) f28951c.get(activity);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        i2.i iVar = (i2.i) it.next();
                        if (cls.isInstance(iVar)) {
                            return (i2.i) cls.cast(iVar);
                        }
                    }
                }
                if (bVar == null) {
                    return null;
                }
                i2.i iVar2 = (i2.i) bVar.a(activity);
                n(activity, cls, iVar2);
                return iVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(Activity activity, x3.b bVar) {
        synchronized (f28949a) {
            try {
                Iterator it = a(activity).iterator();
                while (it.hasNext()) {
                    bVar.a((i2.i) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(Activity activity, int i10, int i11, Intent intent) {
        d(activity, new i(activity, i10, i11, intent));
    }

    public static void f(Activity activity, Bundle bundle) {
        synchronized (f28949a) {
            d(activity, new a(activity, bundle));
            f28952d.put(activity, bundle);
        }
    }

    public static void g(Activity activity) {
        d(activity, new f(activity));
        f28951c.remove(activity);
    }

    public static void h(Activity activity, Intent intent) {
        d(activity, new g(activity, intent));
    }

    public static void i(Activity activity) {
        d(activity, new d(activity));
    }

    public static void j(Activity activity) {
        d(activity, new c(activity));
    }

    public static void k(Activity activity, Bundle bundle) {
        d(activity, new h(activity, bundle));
    }

    public static void l(Activity activity) {
        d(activity, new C0227b(activity));
    }

    public static void m(Activity activity) {
        d(activity, new e(activity));
    }

    public static void n(Activity activity, Class cls, i2.i iVar) {
        synchronized (f28949a) {
            try {
                ArrayList arrayList = (ArrayList) f28951c.get(activity);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    f28951c.put(activity, arrayList);
                }
                iVar.c(activity, (Bundle) f28952d.get(activity));
                arrayList.add(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
