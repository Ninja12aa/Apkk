package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.Configuration;
import androidx.work.Operation;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.j;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.m;
import androidx.work.p;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class g extends p {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13148j = i.f("WorkManagerImpl");

    /* renamed from: k, reason: collision with root package name */
    private static g f13149k = null;

    /* renamed from: l, reason: collision with root package name */
    private static g f13150l = null;

    /* renamed from: m, reason: collision with root package name */
    private static final Object f13151m = new Object();

    /* renamed from: a, reason: collision with root package name */
    private Context f13152a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f13153b;

    /* renamed from: c, reason: collision with root package name */
    private WorkDatabase f13154c;

    /* renamed from: d, reason: collision with root package name */
    private TaskExecutor f13155d;

    /* renamed from: e, reason: collision with root package name */
    private List f13156e;

    /* renamed from: f, reason: collision with root package name */
    private c f13157f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.work.impl.utils.f f13158g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13159h;

    /* renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f13160i;

    public g(Context context, Configuration configuration, TaskExecutor taskExecutor) {
        this(context, configuration, taskExecutor, context.getResources().getBoolean(m.f5340a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (k0.g.f13150l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        k0.g.f13150l = new k0.g(r4, r5, new androidx.work.impl.utils.taskexecutor.a(r5.l()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        k0.g.f13149k = k0.g.f13150l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(Context context, Configuration configuration) {
        synchronized (f13151m) {
            try {
                g gVar = f13149k;
                if (gVar != null && f13150l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } finally {
            }
        }
    }

    public static g l() {
        synchronized (f13151m) {
            try {
                g gVar = f13149k;
                if (gVar != null) {
                    return gVar;
                }
                return f13150l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g m(Context context) {
        g l6;
        synchronized (f13151m) {
            try {
                l6 = l();
                if (l6 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof Configuration.Provider) {
                        g(applicationContext, ((Configuration.Provider) applicationContext).a());
                        l6 = m(applicationContext);
                    } else {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l6;
    }

    private void s(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List list, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f13152a = applicationContext;
        this.f13153b = configuration;
        this.f13155d = taskExecutor;
        this.f13154c = workDatabase;
        this.f13156e = list;
        this.f13157f = cVar;
        this.f13158g = new androidx.work.impl.utils.f(workDatabase);
        this.f13159h = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f13155d.b(new ForceStopRunnable(applicationContext, this));
    }

    @Override // androidx.work.p
    public Operation a(String str) {
        androidx.work.impl.utils.a d6 = androidx.work.impl.utils.a.d(str, this);
        this.f13155d.b(d6);
        return d6.e();
    }

    @Override // androidx.work.p
    public Operation c(List list) {
        if (!list.isEmpty()) {
            return new e(this, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // androidx.work.p
    public Operation e(String str, androidx.work.e eVar, List list) {
        return new e(this, str, eVar, list).a();
    }

    public Operation h(UUID uuid) {
        androidx.work.impl.utils.a b7 = androidx.work.impl.utils.a.b(uuid, this);
        this.f13155d.b(b7);
        return b7.e();
    }

    public List i(Context context, Configuration configuration, TaskExecutor taskExecutor) {
        return Arrays.asList(d.a(context, this), new l0.b(context, configuration, taskExecutor, this));
    }

    public Context j() {
        return this.f13152a;
    }

    public Configuration k() {
        return this.f13153b;
    }

    public androidx.work.impl.utils.f n() {
        return this.f13158g;
    }

    public c o() {
        return this.f13157f;
    }

    public List p() {
        return this.f13156e;
    }

    public WorkDatabase q() {
        return this.f13154c;
    }

    public TaskExecutor r() {
        return this.f13155d;
    }

    public void t() {
        synchronized (f13151m) {
            try {
                this.f13159h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f13160i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f13160i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        androidx.work.impl.background.systemjob.d.b(j());
        q().B().u();
        d.b(k(), q(), p());
    }

    public void v(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f13151m) {
            try {
                this.f13160i = pendingResult;
                if (this.f13159h) {
                    pendingResult.finish();
                    this.f13160i = null;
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
        this.f13155d.b(new androidx.work.impl.utils.i(this, str, aVar));
    }

    public void y(String str) {
        this.f13155d.b(new j(this, str, true));
    }

    public void z(String str) {
        this.f13155d.b(new j(this, str, false));
    }

    public g(Context context, Configuration configuration, TaskExecutor taskExecutor, boolean z6) {
        this(context, configuration, taskExecutor, WorkDatabase.s(context.getApplicationContext(), taskExecutor.c(), z6));
    }

    public g(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        i.e(new i.a(configuration.j()));
        List i6 = i(applicationContext, configuration, taskExecutor);
        s(context, configuration, taskExecutor, workDatabase, i6, new c(context, configuration, taskExecutor, workDatabase, i6));
    }
}
