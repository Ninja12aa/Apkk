package com.medallia.digital.mobilesdk;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O4 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2633y3 f24155b;

    public /* synthetic */ O4(C2633y3 c2633y3, int i10) {
        this.f24154a = i10;
        this.f24155b = c2633y3;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24154a) {
            case 0:
                return Boolean.valueOf(C2633y3.d(this.f24155b));
            case 1:
                return Boolean.valueOf(C2633y3.e(this.f24155b));
            case 2:
                return Boolean.valueOf(C2633y3.l(this.f24155b));
            default:
                return Boolean.valueOf(C2633y3.a(this.f24155b));
        }
    }
}
