package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.f4;

/* loaded from: classes3.dex */
class q1 extends f4 {
    protected q1(f4.a aVar) {
        super(aVar);
        AnalyticsBridge.getInstance().reportInternalErrorEvent(aVar.a(), aVar.b());
    }
}
