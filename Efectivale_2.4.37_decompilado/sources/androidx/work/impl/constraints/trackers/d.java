package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.i;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5083f = i.f("ConstraintTracker");

    /* renamed from: a, reason: collision with root package name */
    protected final TaskExecutor f5084a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f5085b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f5086c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Set f5087d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    Object f5088e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f5089b;

        a(List list) {
            this.f5089b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5089b.iterator();
            while (it.hasNext()) {
                ((ConstraintListener) it.next()).a(d.this.f5088e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, TaskExecutor taskExecutor) {
        this.f5085b = context.getApplicationContext();
        this.f5084a = taskExecutor;
    }

    public void a(ConstraintListener constraintListener) {
        synchronized (this.f5086c) {
            try {
                if (this.f5087d.add(constraintListener)) {
                    if (this.f5087d.size() == 1) {
                        this.f5088e = b();
                        i.c().a(f5083f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f5088e), new Throwable[0]);
                        e();
                    }
                    constraintListener.a(this.f5088e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object b();

    public void c(ConstraintListener constraintListener) {
        synchronized (this.f5086c) {
            try {
                if (this.f5087d.remove(constraintListener) && this.f5087d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Object obj) {
        synchronized (this.f5086c) {
            try {
                Object obj2 = this.f5088e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f5088e = obj;
                    this.f5084a.a().execute(new a(new ArrayList(this.f5087d)));
                }
            } finally {
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
