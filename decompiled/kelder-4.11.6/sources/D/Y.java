package D;

import Y2.AbstractC0438i0;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.google.android.gms.common.api.Status;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import io.flutter.view.TextureRegistry;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import k3.AbstractC1497j;
import k3.C1488a;
import k3.C1498k;
import k3.InterfaceC1489b;
import k3.InterfaceC1492e;
import k3.InterfaceC1493f;
import r2.C1694a;
import t2.C1748h;
import t2.InterfaceC1746f;
import u2.InterfaceC1789b;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements androidx.concurrent.futures.l, InterfaceC1492e, InterfaceC1489b, InterfaceC1493f, InterfaceC1789b, InterfaceC1746f, H.a, B.q0 {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1026S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f1027T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f1028U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f1029V;

    public /* synthetic */ Y(Object obj, Object obj2, Object obj3, int i5) {
        this.f1026S = i5;
        this.f1027T = obj;
        this.f1028U = obj2;
        this.f1029V = obj3;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        C1694a c1694a = (C1694a) this.f1027T;
        C1748h c1748h = (C1748h) c1694a.f11598d;
        c1748h.getClass();
        m2.j jVar = (m2.j) this.f1028U;
        m2.i iVar = (m2.i) this.f1029V;
        String c6 = AbstractC0438i0.c("SQLiteEventStore");
        if (Log.isLoggable(c6, 3)) {
            Log.d(c6, "Storing event with priority=" + jVar.f10897c + ", name=" + iVar.f10886a + " for destination " + jVar.f10895a);
        }
        ((Long) c1748h.d(new Y(c1748h, iVar, jVar, 9))).getClass();
        c1694a.f11595a.a(jVar, 1, false);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0148 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:4:0x001c, B:10:0x002b, B:11:0x003f, B:14:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0065, B:20:0x00c4, B:22:0x00ca, B:24:0x00e2, B:26:0x00f4, B:28:0x00f8, B:29:0x0104, B:30:0x011e, B:32:0x0124, B:34:0x0132, B:36:0x013a, B:38:0x0148, B:40:0x015a, B:42:0x0170, B:49:0x017b, B:51:0x019b, B:53:0x019f, B:55:0x01a8, B:56:0x01c9, B:58:0x01cf, B:60:0x01df, B:62:0x01f7, B:64:0x01fc, B:65:0x0204, B:68:0x0207, B:69:0x020d, B:71:0x020f, B:72:0x0224), top: B:3:0x001c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016e  */
    @Override // t2.InterfaceC1746f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.common.util.concurrent.ListenableFuture apply(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.Y.apply(java.lang.Object):com.google.common.util.concurrent.ListenableFuture");
    }

    @Override // B.q0
    public void b(B.E0 request) {
        kotlin.jvm.internal.l.f(request, "request");
        Size size = request.f81b;
        kotlin.jvm.internal.l.e(size, "getResolution(...)");
        Object obj = ((x1.F) this.f1027T).f12412T.get((String) this.f1028U);
        kotlin.jvm.internal.l.c(obj);
        SurfaceTexture surfaceTexture = ((TextureRegistry.SurfaceTextureEntry) obj).surfaceTexture();
        kotlin.jvm.internal.l.e(surfaceTexture, "surfaceTexture(...)");
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        request.b(surface, (Executor) this.f1029V, new M.p(4, surface));
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$race$0;
        AbstractC1497j lambda$activate$2;
        AbstractC1497j lambda$createRealtimeConnection$0;
        switch (this.f1026S) {
            case 3:
                lambda$race$0 = CrashlyticsTasks.lambda$race$0((C1498k) this.f1027T, (AtomicBoolean) this.f1028U, (C1488a) this.f1029V, abstractC1497j);
                return lambda$race$0;
            case 4:
                lambda$activate$2 = ((FirebaseRemoteConfig) this.f1027T).lambda$activate$2((AbstractC1497j) this.f1028U, (AbstractC1497j) this.f1029V, abstractC1497j);
                return lambda$activate$2;
            default:
                lambda$createRealtimeConnection$0 = ((ConfigRealtimeHttpClient) this.f1027T).lambda$createRealtimeConnection$0((AbstractC1497j) this.f1028U, (AbstractC1497j) this.f1029V, abstractC1497j);
                return lambda$createRealtimeConnection$0;
        }
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        Bundle bundle;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        E1.e eVar = (E1.e) this.f1027T;
        eVar.getClass();
        boolean z2 = exc instanceof D2.l;
        D1.a aVar = (D1.a) this.f1029V;
        if (!z2) {
            if (((D2.d) exc).f1196S.f6718S == 8502) {
                eVar.h(eVar.f1264f);
                return;
            } else {
                aVar.b(3);
                return;
            }
        }
        Activity activity = (Activity) this.f1028U;
        if (activity == null) {
            aVar.b(3);
            return;
        }
        Status status = ((D2.l) exc).f1196S;
        if (status.f6718S != 6) {
            aVar.b(3);
            return;
        }
        try {
            int i5 = eVar.f1263e;
            PendingIntent pendingIntent = status.f6720U;
            if (pendingIntent != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                    bundle = pendingIntentBackgroundActivityStartMode.toBundle();
                } else {
                    bundle = null;
                }
                Bundle bundle2 = bundle;
                F2.C.h(pendingIntent);
                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i5, null, 0, 0, 0, bundle2);
            }
        } catch (IntentSender.SendIntentException unused) {
            aVar.b(3);
        }
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        ((RolloutsStateSubscriptionsHandler) this.f1027T).lambda$registerRolloutsStateSubscriber$1((AbstractC1497j) this.f1028U, (RolloutsStateSubscriber) this.f1029V, (ConfigContainer) obj);
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        androidx.concurrent.futures.n nVar = (androidx.concurrent.futures.n) this.f1027T;
        A.b bVar = new A.b(6, nVar);
        G.k kVar2 = (G.k) this.f1028U;
        kVar.a(bVar, kVar2);
        H.l.a(nVar, new Z(0, kVar), kVar2);
        return "surfaceList[" + ((List) this.f1029V) + "]";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a A[SYNTHETIC] */
    @Override // t2.InterfaceC1746f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.Y.apply(java.lang.Object):java.lang.Object");
    }
}
