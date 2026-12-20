package A;

import Ie.W;
import Y7.C1301x;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.T0;
import androidx.camera.camera2.impl.W0;
import androidx.camera.camera2.impl.o1;
import androidx.camera.core.CameraX;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.p0;
import com.emarsys.common.feature.InnerFeature;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0521f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32b;

    public /* synthetic */ C0521f(Object obj, int i10) {
        this.f31a = i10;
        this.f32b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.f32b;
        switch (this.f31a) {
            case 0:
                return ((C0522g) obj).f35a.get();
            case 1:
                return ((B.y) obj).f306a.get();
            case 2:
                C.g gVar = (C.g) obj;
                androidx.camera.camera2.pipe.g gVar2 = gVar.f898a;
                CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) gVar2.l0(SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap != null) {
                    return new p380y.p(streamConfigurationMap, new A(gVar.f898a, streamConfigurationMap));
                }
                throw new IllegalArgumentException("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
            case 3:
                return (Executor) ((Function0) obj).invoke();
            case 4:
                return Ie.C.c(((W) obj).f3284b != null ? new ArrayList(0) : null);
            case 5:
                Y7.A a10 = Y7.A.f9908a;
                Context context = ((C1301x) obj).f10085a;
                a10.getClass();
                return Y7.A.b(context);
            case 6:
                Z3.g gVar3 = ((Z3.a) obj).f10188k;
                gVar3.getClass();
                Intent intent = new Intent("com.emarsys.sdk.GEOFENCE_ACTION");
                Context context2 = gVar3.f10208a;
                intent.setPackage(context2.getPackageName());
                p051d3.a.f26437a.getClass();
                if (Build.VERSION.SDK_INT >= 31) {
                    PendingIntent broadcast = PendingIntent.getBroadcast(context2, 0, intent, 167772160);
                    Intrinsics.c(broadcast);
                    return broadcast;
                }
                PendingIntent broadcast2 = PendingIntent.getBroadcast(context2, 0, intent, 134217728);
                Intrinsics.c(broadcast2);
                return broadcast2;
            case 7:
                return ((T0) obj).f11898e.get();
            case 8:
                return ((W0) obj).f11930a.get();
            case 9:
                o1 o1Var = (o1) obj;
                return new p364x.E(1.0f, o1Var.f12293b, o1Var.f12294c);
            case 10:
                Object obj2 = CameraX.f13435s;
                return new p0((Context) obj);
            case 11:
                p161k2.c.f31020a.getClass();
                p193m3.n.f33370a.getClass();
                p369x4.i iVar = I2.a.c(InnerFeature.PREDICT) ? ((p193m3.j) p193m3.m.a()).f33357w : ((p193m3.j) p193m3.m.a()).f33360x;
                p193m3.j jVar = (p193m3.j) W3.b.a();
                Object objNewProxyInstance = Proxy.newProxyInstance(iVar.getClass().getClassLoader(), iVar.getClass().getInterfaces(), new p256q2.d(iVar));
                if (objNewProxyInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
                }
                p369x4.i iVar2 = (p369x4.i) objNewProxyInstance;
                Object objNewProxyInstance2 = Proxy.newProxyInstance(iVar2.getClass().getClassLoader(), iVar2.getClass().getInterfaces(), new p256q2.b(iVar2, jVar.f33307f, 5L));
                if (objNewProxyInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
                }
                ((p369x4.i) objNewProxyInstance2).f((p305t3.a) obj);
                return Unit.f31176a;
            case 12:
                p255q1.e eVar = (p255q1.e) obj;
                eVar.getLifecycle().a(new p255q1.a(eVar));
                return Unit.f31176a;
            case 13:
                x.i.a aVar = p364x.i.f37214k;
                androidx.camera.camera2.pipe.g.a aVar2 = androidx.camera.camera2.pipe.g.f13131T2;
                androidx.camera.camera2.pipe.g metadata = ((p364x.i) obj).f37215a.getF12302c();
                aVar2.getClass();
                return Boolean.valueOf(androidx.camera.camera2.pipe.g.a.c(metadata));
            case 14:
                D.b.a aVar3 = D.b.f1116d;
                InterfaceC1334q cameraProperties = ((p364x.y) obj).f37294a;
                aVar3.getClass();
                Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
                return new D.b(cameraProperties, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            case 15:
                x.C.a aVar4 = p364x.C.f37127h;
                SessionConfig.g gVar4 = new SessionConfig.g();
                p364x.C c10 = (p364x.C) obj;
                for (UseCase useCase : c10.f37128a) {
                    p364x.C.f37127h.getClass();
                    gVar4.a(x.C.a.a(useCase, c10.f37129b));
                }
                return gVar4;
            default:
                androidx.camera.camera2.pipe.g gVar5 = ((p364x.G) obj).f37149b;
                CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP2, "SCALER_STREAM_CONFIGURATION_MAP");
                Object objL0 = gVar5.l0(SCALER_STREAM_CONFIGURATION_MAP2);
                if (objL0 != null) {
                    return (StreamConfigurationMap) objL0;
                }
                throw new IllegalStateException("Required value was null.");
        }
    }
}
