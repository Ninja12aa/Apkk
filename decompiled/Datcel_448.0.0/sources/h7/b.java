package h7;

import C5.e;
import J5.C0129g;
import Q4.i;
import Z4.d;
import Z6.f;
import Z6.j;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class b implements FlutterFirebasePlugin, V6.b, p {

    /* renamed from: a, reason: collision with root package name */
    public r f12395a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12396b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public f f12397c;

    public static e a(Map map) {
        Object obj = map.get("appName");
        Objects.requireNonNull(obj);
        i g2 = i.g((String) obj);
        Object obj2 = e.m;
        return (e) g2.d(C5.f.class);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f7.e(2, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(i iVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(16, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        f fVar = aVar.f7108c;
        r rVar = new r(fVar, "plugins.flutter.io/firebase_app_installations");
        rVar.b(this);
        this.f12397c = fVar;
        this.f12395a = rVar;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_app_installations", this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f12395a.b(null);
        this.f12395a = null;
        this.f12397c = null;
        HashMap hashMap = this.f12396b;
        for (j jVar : hashMap.keySet()) {
            ((Z6.i) hashMap.get(jVar)).a();
            jVar.a(null);
        }
        hashMap.clear();
    }

    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        Object obj;
        Task task;
        String str = oVar.f8214a;
        str.getClass();
        obj = oVar.f8215b;
        switch (str) {
            case "FirebaseInstallations#registerIdChangeListener":
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0787a(this, (Map) obj, taskCompletionSource, 2));
                task = taskCompletionSource.getTask();
                break;
            case "FirebaseInstallations#getToken":
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0787a(this, (Map) obj, taskCompletionSource2, 1));
                task = taskCompletionSource2.getTask();
                break;
            case "FirebaseInstallations#getId":
                TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0787a(this, taskCompletionSource3, (Map) obj));
                task = taskCompletionSource3.getTask();
                break;
            case "FirebaseInstallations#delete":
                TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0787a(this, (Map) obj, taskCompletionSource4, 3));
                task = taskCompletionSource4.getTask();
                break;
            default:
                ((Y6.i) qVar).b();
                return;
        }
        task.addOnCompleteListener(new C0129g(3, this, (Y6.i) qVar));
    }
}
