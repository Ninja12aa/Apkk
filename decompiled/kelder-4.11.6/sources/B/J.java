package B;

import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import N1.InterfaceC0173n;
import X2.AbstractC0329u;
import X2.M2;
import android.location.Location;
import android.media.Image;
import android.os.SystemClock;
import android.util.Log;
import c5.C0770y;
import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.appevents.ml.ModelManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.common.Utils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import g.C1330a;
import g.InterfaceC1331b;
import io.flutter.Build;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore;
import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;
import k3.InterfaceC1492e;
import k3.InterfaceC1493f;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements InterfaceC0086i0, androidx.concurrent.futures.l, InterfaceC1491d, InterfaceC1493f, InterfaceC1492e, InterfaceC0173n, FileDownloadTask.Callback, H.a, InterfaceC1331b, Deferred.DeferredHandler, InterfaceC1489b, InterfaceC1496i {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f117S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f118T;

    public /* synthetic */ J(int i5, Object obj) {
        this.f117S = i5;
        this.f118T = obj;
    }

    @Override // g.InterfaceC1331b
    public void a(Object obj) {
        ((C0.p0) this.f118T).invoke((C1330a) obj);
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        return (ListenableFuture) ((C0.O) this.f118T).invoke(obj);
    }

    @Override // D.InterfaceC0086i0
    public void b(InterfaceC0088j0 interfaceC0088j0) {
        Image l6;
        switch (this.f117S) {
            case 1:
                n0 n0Var = (n0) this.f118T;
                synchronized (n0Var.f240S) {
                    n0Var.f242U++;
                }
                n0Var.f(interfaceC0088j0);
                return;
            case 2:
                C.l lVar = (C.l) this.f118T;
                try {
                    InterfaceC0021i0 acquireLatestImage = interfaceC0088j0.acquireLatestImage();
                    if (acquireLatestImage != null) {
                        lVar.m(acquireLatestImage);
                    } else {
                        C.p pVar = (C.p) lVar.f430T;
                        if (pVar != null) {
                            lVar.p(new C.e(pVar.f450a, new C0015f0("Failed to acquire latest image", null)));
                        }
                    }
                    return;
                } catch (IllegalStateException e6) {
                    C.p pVar2 = (C.p) lVar.f430T;
                    if (pVar2 != null) {
                        lVar.p(new C.e(pVar2.f450a, new C0015f0("Failed to acquire latest image", e6)));
                        return;
                    }
                    return;
                }
            default:
                T.a aVar = (T.a) this.f118T;
                synchronized (aVar.f3057a) {
                    try {
                        if (aVar.f3060d) {
                            return;
                        }
                        InterfaceC0021i0 j = interfaceC0088j0.j();
                        if (j != null && (l6 = j.l()) != null) {
                            if (aVar.f3063g) {
                                long j6 = aVar.f3064h;
                                if (j6 != -1) {
                                    l6.setTimestamp(j6);
                                }
                            }
                            aVar.f3058b.queueInputImage(l6);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // N1.InterfaceC0173n
    public void c(boolean z2) {
        String str = (String) this.f118T;
        if (z2) {
            try {
                T1.a aVar = new T1.a(str);
                if ((aVar.f3076b == null || aVar.f3077c == null) ? false : true) {
                    M2.g(aVar.f3075a, aVar.toString());
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        boolean onReportSendComplete;
        Object lambda$awaitEvenIfOnMainThread$0;
        AbstractC1497j lambda$submit$1;
        AbstractC1497j lambda$submitTaskOnSuccess$5;
        switch (this.f117S) {
            case Build.API_LEVELS.API_22 /* 22 */:
                onReportSendComplete = ((SessionReportingCoordinator) this.f118T).onReportSendComplete(abstractC1497j);
                return Boolean.valueOf(onReportSendComplete);
            case Build.API_LEVELS.API_23 /* 23 */:
                lambda$awaitEvenIfOnMainThread$0 = Utils.lambda$awaitEvenIfOnMainThread$0((CountDownLatch) this.f118T, abstractC1497j);
                return lambda$awaitEvenIfOnMainThread$0;
            case 24:
                lambda$submit$1 = CrashlyticsWorker.lambda$submit$1((Runnable) this.f118T, abstractC1497j);
                return lambda$submit$1;
            default:
                lambda$submitTaskOnSuccess$5 = CrashlyticsWorker.lambda$submitTaskOnSuccess$5((InterfaceC1496i) this.f118T, abstractC1497j);
                return lambda$submitTaskOnSuccess$5;
        }
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        switch (this.f117S) {
            case 20:
                ((CrashlyticsNativeComponentDeferredProxy) this.f118T).lambda$new$0(provider);
                break;
            default:
                RemoteConfigDeferredProxy.lambda$setupListener$0((CrashlyticsRemoteConfigListener) this.f118T, provider);
                break;
        }
    }

    @Override // com.facebook.appevents.internal.FileDownloadTask.Callback
    public void onComplete(File file) {
        ModelManager.TaskHandler.Companion.execute$lambda$1((List) this.f118T, file);
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        ((C1.g) this.f118T).b(2);
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        switch (this.f117S) {
            case 5:
                E1.e eVar = (E1.e) this.f118T;
                eVar.h(eVar.f1264f);
                break;
            default:
                ((C1.g) this.f118T).a((Location) obj);
                break;
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f117S) {
            case 3:
                C0009c0 c0009c0 = (C0009c0) this.f118T;
                c0009c0.getClass();
                AbstractC0329u.d().execute(new RunnableC0008c(14, c0009c0, kVar));
                return c0009c0 + " [fetch@" + SystemClock.uptimeMillis() + "]";
            case 10:
                M.m mVar = (M.m) this.f118T;
                mVar.f2426p = kVar;
                return "SettableFuture hashCode: " + mVar.hashCode();
            case 11:
                ((M.o) this.f118T).f2453c0 = kVar;
                return "SurfaceOutputImpl close future complete";
            case 15:
                C0770y c0770y = (C0770y) this.f118T;
                c0770y.u(new C0.p0(2, kVar, c0770y));
                return "Deferred.asListenableFuture";
            default:
                Y.c cVar = (Y.c) this.f118T;
                cVar.f4055a.execute(new V.J(4, cVar, kVar));
                return "AudioSource-release";
        }
    }

    @Override // k3.InterfaceC1496i
    public AbstractC1497j then(Object obj) {
        AbstractC1497j lambda$fetchFromBackendAndCacheResponse$4;
        lambda$fetchFromBackendAndCacheResponse$4 = ConfigFetchHandler.lambda$fetchFromBackendAndCacheResponse$4((ConfigFetchHandler.FetchResponse) this.f118T, (ConfigContainer) obj);
        return lambda$fetchFromBackendAndCacheResponse$4;
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        switch (this.f117S) {
            case 4:
                boolean k6 = abstractC1497j.k();
                E1.b bVar = (E1.b) this.f118T;
                if (!k6) {
                    bVar.f1247a.error(AbstractC0020i.b(3), AbstractC0020i.a(3), null);
                }
                b3.g gVar = (b3.g) abstractC1497j.i();
                if (gVar == null) {
                    bVar.f1247a.error(AbstractC0020i.b(3), AbstractC0020i.a(3), null);
                    break;
                } else {
                    b3.i iVar = gVar.f6368a.f6370T;
                    bVar.f1247a.success(Boolean.valueOf((iVar != null && iVar.f6371S) || (iVar != null && iVar.f6372T)));
                    break;
                }
                break;
            case Build.API_LEVELS.API_28 /* 28 */:
                FlutterFirebaseCorePlugin.lambda$listenToVoidResponse$2((GeneratedAndroidFirebaseCore.VoidResult) this.f118T, abstractC1497j);
                break;
            default:
                FlutterFirebaseCorePlugin.lambda$listenToResponse$1((GeneratedAndroidFirebaseCore.Result) this.f118T, abstractC1497j);
                break;
        }
    }
}
