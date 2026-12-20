package Cc;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.lang.ref.WeakReference;
import p238p0.C3152i;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1065b;

    public /* synthetic */ f(Context context, int i10) {
        this.f1064a = i10;
        this.f1065b = context;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        A0.h hVarB;
        Object systemService;
        Context contextF;
        Context context = this.f1065b;
        switch (this.f1064a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.attachToEngine$lambda$0(context);
                break;
            case 1:
                androidx.profileinstaller.f.b(context, new androidx.profileinstaller.e(), androidx.profileinstaller.f.f15435a, false);
                break;
            default:
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33) {
                    k.f.c cVar = p158k.f.f30818a;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i10 >= 33) {
                            p080f0.b<WeakReference<p158k.f>> bVar = p158k.f.f30824g;
                            bVar.getClass();
                            f0.b.a aVar = new f0.b.a();
                            while (true) {
                                if (aVar.hasNext()) {
                                    p158k.f fVar = (p158k.f) ((WeakReference) aVar.next()).get();
                                    if (fVar != null && (contextF = fVar.f()) != null) {
                                        systemService = contextF.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                hVarB = A0.h.b(k.f.b.a(systemService));
                            } else {
                                hVarB = A0.h.f73b;
                            }
                        } else {
                            hVarB = p158k.f.f30820c;
                            if (hVarB == null) {
                                hVarB = A0.h.f73b;
                            }
                        }
                        if (hVarB.f74a.isEmpty()) {
                            String strB = C3152i.b(context);
                            Object systemService2 = context.getSystemService("locale");
                            if (systemService2 != null) {
                                k.f.b.b(systemService2, k.f.a.a(strB));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                p158k.f.f30823f = true;
                break;
        }
    }
}
