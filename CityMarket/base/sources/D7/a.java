package D7;

import G.p;
import Ge.k;
import Ie.h0;
import P0.C0984d;
import Q.n;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1356b;
import androidx.camera.camera2.pipe.compat.Q;
import androidx.camera.camera2.pipe.compat.h1;
import androidx.camera.camera2.pipe.compat.p1;
import androidx.camera.core.C0;
import androidx.camera.core.CameraState;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemaps.ResultCompat;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.StringCompanionObject;
import p174kotlin.reflect.j;
import p234oc.m;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1152b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1151a = i10;
        this.f1152b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        SensorManager sensorManager;
        Sensor defaultSensor;
        p234oc.e eVar;
        int i10 = 1;
        char c10 = 1;
        char c11 = 1;
        Map map = null;
        Object[] objArr = 0;
        switch (this.f1151a) {
            case 0:
                C0984d ex = (C0984d) obj;
                j<Object>[] jVarArr = g.f1173d;
                Intrinsics.checkNotNullParameter(ex, "ex");
                Log.w(J.f31221a.b(g.class).q(), "CorruptionException in " + ((g) this.f1152b).f1174a + " DataStore running in process " + Process.myPid(), ex);
                return new T0.b(map, c11 == true ? 1 : 0, c10 == true ? 1 : 0, objArr == true ? 1 : 0);
            case 1:
                Ge.a buildSerialDescriptor = (Ge.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                Fe.a.b(StringCompanionObject.f31225a).getClass();
                Ge.a.a(buildSerialDescriptor, S0.f24292a, h0.f3314b);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Sealed<");
                Ee.f fVar = (Ee.f) this.f1152b;
                sb2.append(fVar.f1803a.q());
                sb2.append('>');
                Ge.a.a(buildSerialDescriptor, "value", Ge.j.a(sb2.toString(), k.a.f2502a, new Ge.f[0], new b(fVar, i10)));
                List<? extends Annotation> list = fVar.f1804b;
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                buildSerialDescriptor.f2468b = list;
                return Unit.f31176a;
            case 2:
                ((p) this.f1152b).f2361e.addLast((T) obj);
                return Unit.f31176a;
            case 3:
                n nVar = (n) this.f1152b;
                nVar.k(nVar.f6098n.apply((I) obj));
                return Unit.f31176a;
            case 4:
                Q q10 = (Q) this.f1152b;
                Q.c cVar = Q.f12672F;
                Intrinsics.checkNotNullParameter((Unit) obj, "<unused var>");
                synchronized (q10.f12695q) {
                    z10 = q10.f12696r;
                }
                return Boolean.valueOf(z10);
            case 5:
                C1356b activeCamera = (C1356b) obj;
                Intrinsics.checkNotNullParameter(activeCamera, "activeCamera");
                ((h1) this.f1152b).f12913e.b(new p1(activeCamera));
                return Unit.f31176a;
            case 6:
                return ResultCompat.Companion.asCompatCallback$lambda$0((Function1) this.f1152b, (Result) obj);
            case 7:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((ArrayList) this.f1152b).add(it);
                return Unit.f31176a;
            case 8:
                m.c cVar2 = m.f34041z;
                ((b) this.f1152b).invoke(Double.valueOf(((C0) obj).d()));
                return Unit.f31176a;
            case 9:
                m.c cVar3 = m.f34041z;
                int i11 = m.d.f34068a[((CameraState) obj).b().ordinal()];
                m mVar = (m) this.f1152b;
                if (i11 == 1) {
                    p234oc.e eVar2 = mVar.f34058q;
                    if (eVar2 != null) {
                        if (!eVar2.f34004c && (sensorManager = eVar2.f34002a) != null && (defaultSensor = sensorManager.getDefaultSensor(5)) != null) {
                            eVar2.f34004c = sensorManager.registerListener(eVar2, defaultSensor, 3);
                        }
                        eVar2.f34006e = null;
                        Boolean bool = eVar2.f34005d;
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            if (!bool.equals(eVar2.f34006e)) {
                                eVar2.f34006e = bool;
                                eVar2.f34003b.invoke(bool, new p234oc.d(eVar2, zBooleanValue));
                            }
                        }
                    }
                } else if (i11 != 2 && (eVar = mVar.f34058q) != null && eVar.f34004c) {
                    SensorManager sensorManager2 = eVar.f34002a;
                    if (sensorManager2 != null) {
                        sensorManager2.unregisterListener(eVar);
                    }
                    eVar.f34004c = false;
                }
                return Unit.f31176a;
            case 10:
                Exception it2 = (Exception) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                new Handler(Looper.getMainLooper()).post(new RunnableC2457z(10, it2, (MethodChannel.Result) this.f1152b));
                return Unit.f31176a;
            default:
                ((A3.b) this.f1152b).invoke(null, (Throwable) obj);
                return Unit.f31176a;
        }
    }
}
