package L1;

import I.AbstractC0057f;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k.AbstractC0899i;
import k.AbstractC0900j;
import k.m;
import k.x;
import x.C1423a;
import x.C1428f;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f4298b;

    public /* synthetic */ f(Context context, int i9) {
        this.f4297a = i9;
        this.f4298b = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Q.d dVar;
        Object obj;
        Context context;
        switch (this.f4297a) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(this.f4298b, 1));
                break;
            case 1:
                d.t(this.f4298b, new b(0), d.f4285a, false);
                break;
            default:
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 33) {
                    Context context2 = this.f4298b;
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i9 < 33) {
                            dVar = m.f13573c;
                            break;
                        } else {
                            C1428f c1428f = m.f13577t;
                            c1428f.getClass();
                            C1423a c1423a = new C1423a(c1428f);
                            while (true) {
                                if (c1423a.hasNext()) {
                                    m mVar = (m) ((WeakReference) c1423a.next()).get();
                                    if (mVar != null && (context = ((x) mVar).f13656x) != null) {
                                        obj = context.getSystemService("locale");
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            if (obj != null) {
                                dVar = new Q.d(new Q.e(AbstractC0900j.a(obj)));
                                if (dVar.f5373a.f5374a.isEmpty()) {
                                    String e9 = AbstractC0057f.e(context2);
                                    Object systemService = context2.getSystemService("locale");
                                    if (systemService != null) {
                                        AbstractC0900j.b(systemService, AbstractC0899i.a(e9));
                                    }
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                            dVar = Q.d.f5372b;
                            if (dVar.f5373a.f5374a.isEmpty()) {
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        }
                    }
                }
                m.f13576f = true;
                break;
        }
    }
}
