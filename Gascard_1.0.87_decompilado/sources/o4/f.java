package o4;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import u1.C1777l;
import v2.v;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12201b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static f f12202c;

    /* renamed from: a, reason: collision with root package name */
    public w3.e f12203a;

    public static f c() {
        boolean z3;
        f fVar;
        synchronized (f12201b) {
            if (f12202c != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            v.i("MlKitContext has not been initialized", z3);
            fVar = f12202c;
            v.g(fVar);
        }
        return fVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o4.f] */
    public static f d(Context context, Executor executor) {
        boolean z3;
        f fVar;
        synchronized (f12201b) {
            if (f12202c == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            v.i("MlKitContext is already initialized", z3);
            ?? obj = new Object();
            f12202c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList r6 = new io.sentry.util.q(context, 24, new io.flutter.plugin.editing.a(21, MlKitComponentDiscoveryService.class)).r();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C1777l c1777l = w3.d.f13951W;
            arrayList.addAll(r6);
            arrayList2.add(C1870a.c(context, Context.class, new Class[0]));
            arrayList2.add(C1870a.c(obj, f.class, new Class[0]));
            w3.e eVar = new w3.e(executor, arrayList, arrayList2, c1777l);
            obj.f12203a = eVar;
            eVar.h(true);
            fVar = f12202c;
        }
        return fVar;
    }

    public final Object a(Class cls) {
        boolean z3;
        if (f12202c == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.i("MlKitContext has been deleted", z3);
        v.g(this.f12203a);
        return this.f12203a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
