package Ce;

import com.medallia.digital.mobilesdk.BaseFormCommunicator;
import com.medallia.digital.mobilesdk.FormTriggerType;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.json.JSONObject;
import p174kotlin.Unit;
import p203md.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1094b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f1093a = i10;
        this.f1094b = obj;
    }

    @Override // p203md.n
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f1094b;
        switch (this.f1093a) {
            case 0:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i.f1097c;
                ((i) obj4).d();
                return Unit.f31176a;
            default:
                return ((BaseFormCommunicator) obj4).lambda$sendFeedbackToMobileSdk$1((JSONObject) obj, (String) obj2, (FormTriggerType) obj3);
        }
    }
}
