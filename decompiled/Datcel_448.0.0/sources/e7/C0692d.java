package e7;

import a1.C0355g;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import l0.AbstractActivityC0918A;
import q.f1;

/* renamed from: e7.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0692d implements FlutterFirebasePlugin, V6.b, W6.a, InterfaceC0705q {

    /* renamed from: v, reason: collision with root package name */
    public static final HashMap f11775v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public Z6.f f11776a;

    /* renamed from: b, reason: collision with root package name */
    public Z6.r f11777b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractActivityC0918A f11778c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f11779d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final C0699k f11780e = new C0699k();

    /* renamed from: f, reason: collision with root package name */
    public final C0700l f11781f = new C0700l();

    /* renamed from: t, reason: collision with root package name */
    public final C0701m f11782t = new C0701m();

    /* renamed from: u, reason: collision with root package name */
    public final C0355g f11783u = new C0355g(13);

    public static FirebaseAuth b(C0702n c0702n) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0702n.f11806a));
        String str = c0702n.f11807b;
        if (str != null) {
            firebaseAuth.f(str);
        }
        String str2 = (String) f7.d.f12017c.get(c0702n.f11806a);
        if (str2 != null) {
            firebaseAuth.e(str2);
        }
        String str3 = c0702n.f11808c;
        if (str3 != null) {
            firebaseAuth.e(str3);
        }
        return firebaseAuth;
    }

    public final void c() {
        HashMap hashMap = this.f11779d;
        for (Z6.j jVar : hashMap.keySet()) {
            Z6.i iVar = (Z6.i) hashMap.get(jVar);
            if (iVar != null) {
                iVar.a();
            }
            jVar.a(null);
        }
        hashMap.clear();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Z4.d(10, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(Q4.i iVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0691c(iVar, taskCompletionSource, 0));
        return taskCompletionSource.getTask();
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        this.f11778c = abstractActivityC0918A;
        this.f11780e.f11800a = abstractActivityC0918A;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Z6.f fVar = aVar.f7108c;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_auth", this);
        this.f11777b = new Z6.r(fVar, "plugins.flutter.io/firebase_auth");
        InterfaceC0705q.a(fVar, this);
        C0699k.b(fVar, this.f11780e);
        C0700l c0700l = this.f11781f;
        InterfaceC0688A.a(fVar, c0700l);
        InterfaceC0708u.b(fVar, c0700l);
        x.a(fVar, this.f11782t);
        C0355g.p(fVar, this.f11783u);
        this.f11776a = fVar;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f11778c = null;
        this.f11780e.f11800a = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f11778c = null;
        this.f11780e.f11800a = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f11777b.b(null);
        InterfaceC0705q.a(this.f11776a, null);
        C0699k.b(this.f11776a, null);
        InterfaceC0688A.a(this.f11776a, null);
        InterfaceC0708u.b(this.f11776a, null);
        x.a(this.f11776a, null);
        C0355g.p(this.f11776a, null);
        this.f11777b = null;
        this.f11776a = null;
        c();
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        this.f11778c = abstractActivityC0918A;
        this.f11780e.f11800a = abstractActivityC0918A;
    }
}
