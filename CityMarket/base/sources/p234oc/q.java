package p234oc;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.common.A;
import p079f.l;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f34080b;

    public /* synthetic */ q(t tVar, int i10) {
        this.f34079a = i10;
        this.f34080b = tVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.f34079a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                new Handler(Looper.getMainLooper()).post(new l(10, this.f34080b, it));
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "error");
                f fVar = this.f34080b.f34085b;
                fVar.getClass();
                Intrinsics.checkNotNullParameter("MOBILE_SCANNER_BARCODE_ERROR", "errorCode");
                Intrinsics.checkNotNullParameter(it, "errorMessage");
                new Handler(Looper.getMainLooper()).post(new A(10, fVar, it));
                break;
        }
        return Unit.f31176a;
    }
}
