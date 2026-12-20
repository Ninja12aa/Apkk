package p234oc;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f34082b;

    public /* synthetic */ r(t tVar, int i10) {
        this.f34081a = i10;
        this.f34082b = tVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34081a) {
            case 0:
                List it = (List) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                new Handler(Looper.getMainLooper()).post(new A(12, this.f34082b, it));
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                this.f34082b.f34085b.a(I.h(new Pair(Constants.NAME, "torchState"), new Pair("data", num)));
                break;
        }
        return Unit.f31176a;
    }
}
