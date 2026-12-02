package androidx.work.impl.constraints;

import android.content.Context;
import androidx.work.i;
import androidx.work.impl.constraints.controllers.ConstraintController;
import androidx.work.impl.constraints.controllers.c;
import androidx.work.impl.constraints.controllers.d;
import androidx.work.impl.constraints.controllers.e;
import androidx.work.impl.constraints.controllers.f;
import androidx.work.impl.constraints.controllers.g;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ConstraintController.OnConstraintUpdatedCallback {

    /* renamed from: d, reason: collision with root package name */
    private static final String f5068d = i.f("WorkConstraintsTracker");

    /* renamed from: a, reason: collision with root package name */
    private final WorkConstraintsCallback f5069a;

    /* renamed from: b, reason: collision with root package name */
    private final ConstraintController[] f5070b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f5071c;

    public b(Context context, TaskExecutor taskExecutor, WorkConstraintsCallback workConstraintsCallback) {
        Context applicationContext = context.getApplicationContext();
        this.f5069a = workConstraintsCallback;
        this.f5070b = new ConstraintController[]{new androidx.work.impl.constraints.controllers.a(applicationContext, taskExecutor), new androidx.work.impl.constraints.controllers.b(applicationContext, taskExecutor), new g(applicationContext, taskExecutor), new c(applicationContext, taskExecutor), new f(applicationContext, taskExecutor), new e(applicationContext, taskExecutor), new d(applicationContext, taskExecutor)};
        this.f5071c = new Object();
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController.OnConstraintUpdatedCallback
    public void a(List list) {
        synchronized (this.f5071c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (c(str)) {
                        i.c().a(f5068d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                WorkConstraintsCallback workConstraintsCallback = this.f5069a;
                if (workConstraintsCallback != null) {
                    workConstraintsCallback.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController.OnConstraintUpdatedCallback
    public void b(List list) {
        synchronized (this.f5071c) {
            try {
                WorkConstraintsCallback workConstraintsCallback = this.f5069a;
                if (workConstraintsCallback != null) {
                    workConstraintsCallback.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f5071c) {
            try {
                for (ConstraintController constraintController : this.f5070b) {
                    if (constraintController.d(str)) {
                        i.c().a(f5068d, String.format("Work %s constrained by %s", str, constraintController.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.f5071c) {
            try {
                for (ConstraintController constraintController : this.f5070b) {
                    constraintController.g(null);
                }
                for (ConstraintController constraintController2 : this.f5070b) {
                    constraintController2.e(iterable);
                }
                for (ConstraintController constraintController3 : this.f5070b) {
                    constraintController3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f5071c) {
            try {
                for (ConstraintController constraintController : this.f5070b) {
                    constraintController.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
