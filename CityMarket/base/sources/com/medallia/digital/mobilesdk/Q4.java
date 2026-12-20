package com.medallia.digital.mobilesdk;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q4 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24206b;

    public /* synthetic */ Q4(Object obj, int i10) {
        this.f24205a = i10;
        this.f24206b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24205a) {
            case 0:
                return Boolean.valueOf(C2633y3.i((C2633y3) this.f24206b));
            case 1:
                return Boolean.valueOf(C2633y3.b((C2633y3) this.f24206b));
            case 2:
                return Boolean.valueOf(C2633y3.h((C2633y3) this.f24206b));
            case 3:
                return Boolean.valueOf(C2633y3.f((C2633y3) this.f24206b));
            default:
                return ((BaseFormCommunicator) this.f24206b).lambda$sendFeedbackToMobileSdk$0();
        }
    }
}
