package D7;

import G.t;
import Ie.T;
import O.A;
import S0.i;
import android.content.Context;
import androidx.camera.camera2.impl.P0;
import androidx.camera.camera2.impl.e1;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.InterfaceC1434v;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.medallia.digital.mobilesdk.BaseFormCommunicator;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.TypeReference;
import p174kotlin.reflect.KTypeProjection;
import p174kotlin.reflect.j;
import p174kotlin.reflect.n;
import p234oc.m;
import p234oc.r;
import p234oc.y;
import p316te.C3304t;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1154b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f1153a = i10;
        this.f1154b = obj;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        String strValueOf;
        Object obj = this.f1154b;
        switch (this.f1153a) {
            case 0:
                Context context = (Context) it;
                j<Object>[] jVarArr = g.f1173d;
                Intrinsics.checkNotNullParameter(context, "it");
                String sharedPreferencesName = ((g) obj).f1174a;
                LinkedHashSet keysToMigrate = i.f6734a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
                Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
                return C2979o.c(new R0.a(context, sharedPreferencesName, null, new S0.h(keysToMigrate, null), new S0.g(null), 4, null));
            case 1:
                Ge.a buildSerialDescriptor = (Ge.a) it;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : ((Ee.f) obj).f1807e.entrySet()) {
                    Ge.a.a(buildSerialDescriptor, (String) entry.getKey(), ((Ee.b) entry.getValue()).a());
                }
                return Unit.f31176a;
            case 2:
                ((t) obj).f2375f.addLast((T) it);
                return Unit.f31176a;
            case 3:
                Ge.a buildSerialDescriptor2 = (Ge.a) it;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor2, "$this$buildSerialDescriptor");
                List<? extends Annotation> list = ((T) obj).f3278b;
                buildSerialDescriptor2.getClass();
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                buildSerialDescriptor2.f2468b = list;
                return Unit.f31176a;
            case 4:
                int iIntValue = ((Integer) it).intValue();
                return obj.k(iIntValue) + ": " + obj.m(iIntValue).getF2487a();
            case 5:
                int i10 = A.f5247p;
                return Boolean.valueOf(Intrinsics.a(((A.b) it).f5263a, (InterfaceC1434v) obj));
            case 6:
                ((P0) obj).f11878j = null;
                return Unit.f31176a;
            case 7:
                CameraGraph.a config = (CameraGraph.a) it;
                Intrinsics.checkNotNullParameter(config, "config");
                return ((e1) obj).f12140a.b(config);
            case 8:
                Unit unit = Unit.f31176a;
                ((C3304t) obj).W(unit);
                return unit;
            case 9:
                return ((BaseFormCommunicator) obj).lambda$sendFeedbackToMobileSdk$4((Boolean) it);
            case 10:
                KTypeProjection it2 = (KTypeProjection) it;
                TypeReference.a aVar = TypeReference.f31232e;
                Intrinsics.checkNotNullParameter(it2, "it");
                ((TypeReference) obj).getClass();
                if (it2.f31269a == null) {
                    return "*";
                }
                n nVar = it2.f31270b;
                TypeReference typeReference = nVar instanceof TypeReference ? (TypeReference) nVar : null;
                if (typeReference == null || (strValueOf = typeReference.a(true)) == null) {
                    strValueOf = String.valueOf(nVar);
                }
                int i11 = TypeReference.b.f31237a[it2.f31269a.ordinal()];
                if (i11 == 1) {
                    return strValueOf;
                }
                if (i11 == 2) {
                    return "in ".concat(strValueOf);
                }
                if (i11 == 3) {
                    return "out ".concat(strValueOf);
                }
                throw new NoWhenBranchMatchedException();
            case 11:
                List list2 = (List) it;
                m.c cVar = m.f34041z;
                Intrinsics.c(list2);
                List<Barcode> list3 = list2;
                ArrayList arrayList = new ArrayList(q.m(list3, 10));
                for (Barcode barcode : list3) {
                    Intrinsics.c(barcode);
                    arrayList.add(y.c(barcode));
                }
                ((r) obj).invoke(arrayList);
                return Unit.f31176a;
            case 12:
                Double d10 = (Double) it;
                d10.doubleValue();
                ((p234oc.t) obj).f34085b.a(I.h(new Pair(Constants.NAME, "zoomScaleState"), new Pair("data", d10)));
                return Unit.f31176a;
            case 13:
                Intrinsics.checkNotNullParameter(it, "it");
                return ((Function0) obj).invoke();
            default:
                ((A3.b) obj).invoke(null, (Throwable) it);
                return Unit.f31176a;
        }
    }
}
