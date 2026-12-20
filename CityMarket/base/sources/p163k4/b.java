package p163k4;

import A3.f;
import A3.h;
import N3.e;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.ComponentCallbacksC1470g;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import androidx.fragment.app.t;
import com.google.android.material.search.SearchView;
import com.onesignal.common.threading.N;
import io.flutter.plugin.common.EventChannel;
import java.lang.reflect.Method;
import p171kc.a;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.l;
import p193m3.j;
import p207n1.n;
import p238p0.C3149f;
import p238p0.RunnableC3146c;
import p238p0.RunnableC3147d;
import p357w7.o;
import p381y0.c;
import p400z3.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31049b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f31048a = i10;
        this.f31049b = obj;
    }

    public /* synthetic */ b(c.d dVar, int i10) {
        this.f31048a = 13;
        this.f31049b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [p0.f$a] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r10;
        ?? r11;
        ?? r12;
        int i10 = 1;
        String reference = null;
        int i11 = 0;
        switch (this.f31048a) {
            case 0:
                ((c) this.f31049b).f31050a.b();
                return;
            case 1:
                p171kc.b bVar = (p171kc.b) this.f31049b;
                EventChannel.EventSink eventSink = bVar.f31093b;
                ConnectivityManager connectivityManager = bVar.f31092a.f31090a;
                eventSink.success(a.a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                return;
            case 2:
                ((l) this.f31049b).f33217a.i();
                return;
            case 3:
                int i12 = j.f33243x1;
                ActivityC1473j activityC1473j = (ActivityC1473j) this.f31049b;
                ComponentCallbacksC1470g componentCallbacksC1470gE = activityC1473j.getSupportFragmentManager().E("MOBILE_ENGAGE_IAM_DIALOG_TAG");
                if (componentCallbacksC1470gE instanceof DialogInterfaceOnCancelListenerC1469f) {
                    ((DialogInterfaceOnCancelListenerC1469f) componentCallbacksC1470gE).e();
                }
                if (componentCallbacksC1470gE != null) {
                    t supportFragmentManager = activityC1473j.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    C1464a c1464a = new C1464a(supportFragmentManager);
                    c1464a.h(componentCallbacksC1470gE);
                    if (c1464a.f14906g) {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                    c1464a.f14984q.B(c1464a, false);
                    return;
                }
                return;
            case 4:
                int i13 = p207n1.a.f33427m;
                p207n1.a this$0 = (p207n1.a) this.f31049b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f33433f.execute(this$0.f33439l);
                return;
            case 5:
                n this$1 = (n) this.f31049b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                try {
                    p207n1.j jVar = this$1.f33511f;
                    if (jVar != null) {
                        this$1.f33509d = jVar.I1(this$1.f33512g, this$1.f33506a);
                        p207n1.l lVar = this$1.f33507b;
                        n.a aVar = this$1.f33510e;
                        if (aVar != null) {
                            lVar.a(aVar);
                            return;
                        } else {
                            Intrinsics.l("observer");
                            throw null;
                        }
                    }
                    return;
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
                    return;
                }
            case 6:
                o3.c.a aVar2 = p225o3.c.f33842b;
                SharedPreferences sharedPreferences = ((p400z3.b) d.a()).c();
                h hVar = (h) this.f31049b;
                hVar.getClass();
                Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
                ((p400z3.b) d.a()).a().post(new f(i11, hVar, sharedPreferences));
                return;
            case 7:
                p304t2.a aVar3 = (p304t2.a) this.f31049b;
                if (aVar3 != null) {
                    aVar3.a(null);
                    return;
                }
                return;
            case 8:
                com.onesignal.core.internal.application.impl.a.C0298a c0298a = com.onesignal.core.internal.application.impl.a.f25769m;
                N waiter = (N) this.f31049b;
                Intrinsics.checkNotNullParameter(waiter, "$waiter");
                waiter.b();
                return;
            case 9:
                Activity activity = (Activity) this.f31049b;
                if (activity.isFinishing()) {
                    return;
                }
                ?? r13 = Build.VERSION.SDK_INT;
                if (r13 >= 28) {
                    Class<?> cls = C3149f.f34243a;
                    activity.recreate();
                    return;
                }
                Class<?> cls2 = C3149f.f34243a;
                C3149f.a aVar4 = 27;
                Application application = 26;
                boolean z10 = r13 == 26 || r13 == 27;
                Method method = C3149f.f34248f;
                if ((!z10 || method != null) && (C3149f.f34247e != null || C3149f.f34246d != null)) {
                    try {
                        Object obj2 = C3149f.f34245c.get(activity);
                        if (obj2 != null && (obj = C3149f.f34244b.get(activity)) != null) {
                            application = activity.getApplication();
                            aVar4 = new C3149f.a(activity);
                            application.registerActivityLifecycleCallbacks(aVar4);
                            r13 = C3149f.f34249g;
                            r13.post(new RunnableC3146c(aVar4, obj2));
                            if (r13 != 26 && r13 != 27) {
                                i10 = 0;
                            }
                            try {
                                if (i10 != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r12 = r13;
                                        r11 = aVar4;
                                        r10 = application;
                                        r12.post(new RunnableC3147d(r10, r11));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                r13.post(new RunnableC3147d(application, aVar4));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r12 = r13;
                                r11 = aVar4;
                                r10 = application;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 10:
                Toolbar.f fVar = ((Toolbar) this.f31049b).f11417M;
                androidx.appcompat.view.menu.h hVar2 = fVar != null ? fVar.f11456b : null;
                if (hVar2 != null) {
                    hVar2.collapseActionView();
                    return;
                }
                return;
            case 11:
                ((p320u2.a) this.f31049b).f36506a.b(new e(i10));
                return;
            case 12:
                o oVar = (o) this.f31049b;
                synchronized (oVar.f36864g) {
                    try {
                        if (oVar.f36864g.isMarked()) {
                            reference = oVar.f36864g.getReference();
                            oVar.f36864g.set(reference, false);
                        } else {
                            i10 = 0;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                if (i10 != 0) {
                    oVar.f36858a.i(oVar.f36860c, reference);
                    return;
                }
                return;
            case 13:
                c.C0499c c0499c = ((c.d) this.f31049b).f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.getClass();
                return;
            default:
                ((SearchView) this.f31049b).i();
                return;
        }
    }
}
