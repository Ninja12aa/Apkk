package p234oc;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f34000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34001b;

    public /* synthetic */ d(e eVar, boolean z10) {
        this.f34000a = eVar;
        this.f34001b = z10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = this.f34000a;
        if (Intrinsics.a(eVar.f34006e, Boolean.valueOf(this.f34001b))) {
            eVar.f34006e = null;
        }
        return Unit.f31176a;
    }
}
