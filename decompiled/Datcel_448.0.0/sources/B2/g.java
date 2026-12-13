package B2;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f328c;

    public /* synthetic */ g(int i9, int i10, Context context) {
        this.f326a = i10;
        this.f327b = i9;
        this.f328c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f326a) {
            case 0:
                int i9 = this.f327b;
                Context context = this.f328c;
                if (!O2.a.b(h.class)) {
                    try {
                        h.e.m(i9, "$billingClientVersion");
                        h hVar = h.f329a;
                        String packageName = context.getPackageName();
                        kotlin.jvm.internal.k.e(packageName, "context.packageName");
                        hVar.a(i9, packageName);
                        break;
                    } catch (Throwable th) {
                        O2.a.a(th, h.class);
                        return;
                    }
                }
                break;
            default:
                int i10 = this.f327b;
                Context context2 = this.f328c;
                if (!O2.a.b(h.class)) {
                    try {
                        h.e.m(i10, "$billingClientVersion");
                        h hVar2 = h.f329a;
                        String packageName2 = context2.getPackageName();
                        kotlin.jvm.internal.k.e(packageName2, "context.packageName");
                        hVar2.a(i10, packageName2);
                        break;
                    } catch (Throwable th2) {
                        O2.a.a(th2, h.class);
                    }
                }
                break;
        }
    }
}
