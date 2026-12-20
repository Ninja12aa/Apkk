package p079f;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class s extends C2986p implements Function0<Unit> {
    public s(Object obj) {
        super(0, obj, p.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ((p) this.receiver).e();
        return Unit.f31176a;
    }
}
