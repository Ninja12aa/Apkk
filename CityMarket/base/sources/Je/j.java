package Je;

import O.n0;
import android.os.Build;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.internal.compat.quirk.BackportedFixQuirk;
import com.emarsys.mobileengage.geofence.GeofenceBroadcastReceiver;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.medallia_digital.MedalliaFeedbackCallback;
import com.medallia.digital.medallia_digital.MedalliaTouchEventCallback;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.text.CharDirectionality;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4087a;

    public /* synthetic */ j(int i10) {
        this.f4087a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        WeakReference weakReference = null;
        switch (this.f4087a) {
            case 0:
                m mVar = m.f4090a;
                E.f4041a.getClass();
                return E.f4042b;
            case 1:
                m mVar2 = m.f4090a;
                C.f4036a.getClass();
                return C.f4037b;
            case 2:
                BackportedFixQuirk.a aVar = BackportedFixQuirk.f13854b;
                return new p254q0.a();
            case 3:
                int i10 = GeofenceBroadcastReceiver.f17005c;
                return ((p193m3.j) W3.b.a()).M();
            case 4:
                return MedalliaFeedbackCallback.codec_delegate$lambda$0();
            case 5:
                return MedalliaTouchEventCallback.codec_delegate$lambda$0();
            case 6:
                return FirebaseCoreHostApi.Companion.codec_delegate$lambda$0();
            case 7:
                return SharedPreferencesAsyncApi.Companion.codec_delegate$lambda$0();
            case 8:
                return CharDirectionality.directionalityMap_delegate$lambda$0();
            case 9:
                int i11 = p193m3.j.f33243x1;
                return new Z2.b(new ArrayList());
            case 10:
                int i12 = p193m3.j.f33243x1;
                return new p224o2.b(new LinkedHashMap());
            case 11:
                int i13 = p193m3.j.f33243x1;
                return new Y3.d(p161k2.c.class);
            case 12:
                int i14 = p193m3.j.f33243x1;
                return new Y3.a();
            case 13:
                int i15 = p193m3.j.f33243x1;
                return new p226o4.h(null);
            case 14:
                int i16 = p193m3.j.f33243x1;
                return new p180l4.e(p161k2.c.class);
            case 15:
                int i17 = p193m3.j.f33243x1;
                return new p020b4.f(p161k2.c.class);
            case 16:
                int i18 = p193m3.j.f33243x1;
                return new p226o4.d(p161k2.c.class);
            case 17:
                int i19 = p193m3.j.f33243x1;
                return new N2.a(weakReference, new N2.b(), 1, null == true ? 1 : 0);
            case 18:
                int i20 = p194m4.d.f33376f;
                return ((p193m3.j) W3.b.a()).k();
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                int i21 = p194m4.d.f33376f;
                return ((p193m3.j) W3.b.a()).A();
            case 20:
                return 33554432;
            case 21:
                p254q0.b bVar = p254q0.c.f34870a;
                return Boolean.valueOf(Build.BRAND.equals("robolectric"));
            case io.flutter.Build.API_LEVELS.API_22 /* 22 */:
                p364x.x.f37291a.getClass();
                ArrayList arrayList = new ArrayList();
                n0 n0Var = new n0();
                SurfaceConfig.a aVar2 = SurfaceConfig.f13671e;
                SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
                SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.S1080P_16_9;
                p183l7.h.j(n0Var, SurfaceConfig.a.b(aVar2, configType, configSize), aVar2, configType, configSize);
                n0 n0VarF = p183l7.i.f(arrayList, n0Var);
                n0VarF.a(SurfaceConfig.a.b(aVar2, configType, configSize));
                n0 n0VarG = p246p8.a.g(n0VarF, SurfaceConfig.a.b(aVar2, configType, SurfaceConfig.ConfigSize.S1440P_16_9), arrayList, n0VarF);
                n0VarG.a(SurfaceConfig.a.b(aVar2, configType, configSize));
                n0 n0VarG2 = p246p8.a.g(n0VarG, SurfaceConfig.a.b(aVar2, configType, SurfaceConfig.ConfigSize.UHD), arrayList, n0VarG);
                n0VarG2.a(SurfaceConfig.a.b(aVar2, configType, configSize));
                p183l7.h.j(n0VarG2, SurfaceConfig.a.b(aVar2, SurfaceConfig.ConfigType.YUV, configSize), aVar2, configType, configSize);
                arrayList.add(n0VarG2);
                return arrayList;
            case io.flutter.Build.API_LEVELS.API_23 /* 23 */:
                int i22 = p400z3.b.f38223w;
                return new E3.a();
            case 24:
                int i23 = p400z3.b.f38223w;
                return new B3.b();
            case 25:
                int i24 = p400z3.b.f38223w;
                return new B3.f();
            default:
                int i25 = p400z3.b.f38223w;
                D3.b.f1138a.getClass();
                return D3.b.a();
        }
    }
}
