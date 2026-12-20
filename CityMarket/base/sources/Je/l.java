package Je;

import Ie.H;
import Ie.h0;
import O.n0;
import Y7.C1299v;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.camera.core.impl.SurfaceConfig;
import com.emarsys.mobileengage.geofence.GeofenceBroadcastReceiver;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.medallia_digital.MedalliaCustomInterceptCallback;
import com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi;
import com.medallia.digital.medallia_digital.MedalliaFormCallback;
import com.medallia.digital.medallia_digital.MedalliaInterceptCallback;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import java.util.ArrayList;
import java.util.UUID;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4089a;

    public /* synthetic */ l(int i10) {
        this.f4089a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4089a) {
            case 0:
                m mVar = m.f4090a;
                u.f4096a.getClass();
                return u.f4097b;
            case 1:
                O4.c.a aVar = O4.c.a.f5465a;
                return new O4.g();
            case 2:
                Y7.B.Companion bVar = Y7.B.INSTANCE;
                return new H(h0.f3313a, C1299v.a.f10084a);
            case 3:
                int i10 = GeofenceBroadcastReceiver.f17005c;
                return ((p193m3.j) W3.b.a()).f33307f;
            case 4:
                return MedalliaCustomInterceptCallback.codec_delegate$lambda$0();
            case 5:
                return MedalliaDigitalNativeBindingApi.Companion.codec_delegate$lambda$0();
            case 6:
                return MedalliaFormCallback.codec_delegate$lambda$0();
            case 7:
                return MedalliaInterceptCallback.codec_delegate$lambda$0();
            case 8:
                return FirebaseAnalyticsHostApi.Companion.codec_delegate$lambda$0();
            case 9:
                return FirebaseCrashlyticsHostApi.Companion.codec_delegate$lambda$0();
            case 10:
                int i11 = p193m3.j.f33243x1;
                return new p322u4.b(null);
            case 11:
                int i12 = p193m3.j.f33243x1;
                return new p226o4.e(null);
            case 12:
                int i13 = p193m3.j.f33243x1;
                return new R2.a();
            case 13:
                int i14 = p194m4.d.f33376f;
                return (p194m4.a) ((p193m3.j) W3.b.a()).f33295Z0.getValue();
            case 14:
                return Boolean.TRUE;
            case 15:
                p254q0.b bVar2 = p254q0.c.f34870a;
                Build.BRAND.equals("google");
                String[] elements = {"frankel", "blazer", "mustang", "rango"};
                Intrinsics.checkNotNullParameter(elements, "elements");
                return Boolean.valueOf(C2978n.I(elements).contains(Build.PRODUCT));
            case 16:
                int i15 = p271r1.b.f35438i;
                return Unit.f31176a;
            case 17:
                p364x.x.f37291a.getClass();
                ArrayList arrayList = new ArrayList();
                n0 n0Var = new n0();
                SurfaceConfig.a aVar2 = SurfaceConfig.f13671e;
                SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
                SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1080P_16_9;
                n0 n0VarG = p246p8.a.g(n0Var, SurfaceConfig.a.b(aVar2, configType, configSize), arrayList, n0Var);
                SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.S720P_16_9;
                n0VarG.a(SurfaceConfig.a.b(aVar2, configType, configSize2));
                arrayList.add(n0VarG);
                SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM_16_9;
                arrayList.addAll(p364x.x.a(configSize, configSize3));
                SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.UHD;
                arrayList.addAll(p364x.x.a(configSize, configSize4));
                arrayList.addAll(p364x.x.a(configSize, SurfaceConfig.ConfigSize.S1440P_16_9));
                arrayList.addAll(p364x.x.a(configSize, configSize));
                arrayList.addAll(p364x.x.a(configSize2, configSize3));
                arrayList.addAll(p364x.x.a(configSize2, configSize4));
                arrayList.addAll(p364x.x.a(configSize2, configSize));
                SurfaceConfig.ConfigSize configSize5 = SurfaceConfig.ConfigSize.X_VGA;
                SurfaceConfig.ConfigSize configSize6 = SurfaceConfig.ConfigSize.MAXIMUM_4_3;
                arrayList.addAll(p364x.x.a(configSize5, configSize6));
                arrayList.addAll(p364x.x.a(SurfaceConfig.ConfigSize.S1080P_4_3, configSize6));
                return arrayList;
            case 18:
                int i16 = p400z3.b.f38223w;
                D3.a.f1137a.getClass();
                HandlerThread handlerThread = new HandlerThread("FlutterWrapperSDKHandlerThread-" + UUID.randomUUID());
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                int i17 = p400z3.b.f38223w;
                return new C3.a();
            case 20:
                int i18 = p400z3.b.f38223w;
                return new B3.c();
            default:
                int i19 = p400z3.b.f38223w;
                return new B3.d();
        }
    }
}
