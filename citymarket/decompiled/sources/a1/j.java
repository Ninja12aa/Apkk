package a1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.l;
import androidx.work.o;
import androidx.work.r;
import androidx.work.v;
import c1.m;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class j extends v {

    /* renamed from: j, reason: collision with root package name */
    private static final String f381j = l.f("WorkManagerImpl");

    /* renamed from: k, reason: collision with root package name */
    private static j f382k = null;

    /* renamed from: l, reason: collision with root package name */
    private static j f383l = null;

    /* renamed from: m, reason: collision with root package name */
    private static final Object f384m = new Object();

    /* renamed from: a, reason: collision with root package name */
    private Context f385a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.b f386b;

    /* renamed from: c, reason: collision with root package name */
    private WorkDatabase f387c;

    /* renamed from: d, reason: collision with root package name */
    private j1.a f388d;

    /* renamed from: e, reason: collision with root package name */
    private List f389e;

    /* renamed from: f, reason: collision with root package name */
    private d f390f;

    /* renamed from: g, reason: collision with root package name */
    private i1.h f391g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f392h;

    /* renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f393i;

    public j(Context context, androidx.work.b bVar, j1.a aVar) {
        this(context, bVar, aVar, context.getResources().getBoolean(r.f5200a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (a1.j.f383l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        a1.j.f383l = new a1.j(r4, r5, new j1.b(r5.l()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        a1.j.f382k = a1.j.f383l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(Context context, androidx.work.b bVar) {
        synchronized (f384m) {
            try {
                j jVar = f382k;
                if (jVar != null && f383l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } finally {
            }
        }
    }

    public static j l() {
        synchronized (f384m) {
            try {
                j jVar = f382k;
                if (jVar != null) {
                    return jVar;
                }
                return f383l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static j m(Context context) {
        j l10;
        synchronized (f384m) {
            try {
                l10 = l();
                if (l10 == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l10;
    }

    private void s(Context context, androidx.work.b bVar, j1.a aVar, WorkDatabase workDatabase, List list, d dVar) {
        boolean isDeviceProtectedStorage;
        Context applicationContext = context.getApplicationContext();
        this.f385a = applicationContext;
        this.f386b = bVar;
        this.f388d = aVar;
        this.f387c = workDatabase;
        this.f389e = list;
        this.f390f = dVar;
        this.f391g = new i1.h(workDatabase);
        this.f392h = false;
        if (Build.VERSION.SDK_INT >= 24) {
            isDeviceProtectedStorage = applicationContext.isDeviceProtectedStorage();
            if (isDeviceProtectedStorage) {
                throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
            }
        }
        this.f388d.b(new ForceStopRunnable(applicationContext, this));
    }

    @Override // androidx.work.v
    public o a(String str) {
        i1.a d10 = i1.a.d(str, this);
        this.f388d.b(d10);
        return d10.e();
    }

    @Override // androidx.work.v
    public o b(UUID uuid) {
        i1.a b10 = i1.a.b(uuid, this);
        this.f388d.b(b10);
        return b10.e();
    }

    @Override // androidx.work.v
    public o d(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    @Override // androidx.work.v
    public o f(String str, androidx.work.f fVar, List list) {
        return new g(this, str, fVar, list).a();
    }

    public List i(Context context, androidx.work.b bVar, j1.a aVar) {
        return Arrays.asList(f.a(context, this), new b1.b(context, bVar, aVar, this));
    }

    public Context j() {
        return this.f385a;
    }

    public androidx.work.b k() {
        return this.f386b;
    }

    public i1.h n() {
        return this.f391g;
    }

    public d o() {
        return this.f390f;
    }

    public List p() {
        return this.f389e;
    }

    public WorkDatabase q() {
        return this.f387c;
    }

    public j1.a r() {
        return this.f388d;
    }

    public void t() {
        synchronized (f384m) {
            try {
                this.f392h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f393i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f393i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        if (Build.VERSION.SDK_INT >= 23) {
            m.b(j());
        }
        q().B().t();
        f.b(k(), q(), p());
    }

    public void v(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f384m) {
            try {
                this.f393i = pendingResult;
                if (this.f392h) {
                    pendingResult.finish();
                    this.f393i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(String str) {
        x(str, null);
    }

    public void x(String str, WorkerParameters.a aVar) {
        this.f388d.b(new i1.l(this, str, aVar));
    }

    public void y(String str) {
        this.f388d.b(new i1.m(this, str, true));
    }

    public void z(String str) {
        this.f388d.b(new i1.m(this, str, false));
    }

    public j(Context context, androidx.work.b bVar, j1.a aVar, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        l.e(new l.a(bVar.j()));
        List i10 = i(applicationContext, bVar, aVar);
        s(context, bVar, aVar, workDatabase, i10, new d(context, bVar, aVar, workDatabase, i10));
    }

    public j(Context context, androidx.work.b bVar, j1.a aVar, boolean z10) {
        this(context, bVar, aVar, WorkDatabase.s(context.getApplicationContext(), aVar.c(), z10));
    }
}
