package E1;

import android.content.Context;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f799H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ v f800L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Context f801M;

    public /* synthetic */ f(v vVar, Context context, int i6) {
        this.f799H = i6;
        this.f800L = vVar;
        this.f801M = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f799H) {
            case 0:
                v vVar = this.f800L;
                Context context = this.f801M;
                if (!R1.a.b(g.class)) {
                    try {
                        G5.i.f("$billingClientVersion", vVar);
                        G5.i.f("$context", context);
                        g gVar = g.f802a;
                        String packageName = context.getPackageName();
                        G5.i.e("context.packageName", packageName);
                        gVar.a(vVar, packageName);
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, g.class);
                        return;
                    }
                }
                return;
            default:
                v vVar2 = this.f800L;
                Context context2 = this.f801M;
                if (!R1.a.b(g.class)) {
                    try {
                        G5.i.f("$billingClientVersion", vVar2);
                        G5.i.f("$context", context2);
                        g gVar2 = g.f802a;
                        String packageName2 = context2.getPackageName();
                        G5.i.e("context.packageName", packageName2);
                        gVar2.a(vVar2, packageName2);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, g.class);
                        return;
                    }
                }
                return;
        }
    }
}
