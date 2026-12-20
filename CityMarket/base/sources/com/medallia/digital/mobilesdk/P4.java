package com.medallia.digital.mobilesdk;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class P4 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24168b;

    public /* synthetic */ P4(Object obj, int i10) {
        this.f24167a = i10;
        this.f24168b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24167a) {
            case 0:
                return Boolean.valueOf(C2633y3.j((C2633y3) this.f24168b));
            case 1:
                return Boolean.valueOf(C2633y3.k((C2633y3) this.f24168b));
            case 2:
                return Boolean.valueOf(C2633y3.g((C2633y3) this.f24168b));
            case 3:
                return Boolean.valueOf(C2633y3.c((C2633y3) this.f24168b));
            default:
                return MDCustomFormData.a((MDCustomFormData) this.f24168b);
        }
    }
}
