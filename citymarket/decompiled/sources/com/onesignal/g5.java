package com.onesignal;

/* loaded from: classes3.dex */
class g5 extends b5 {
    g5(String str, boolean z10) {
        super("sms" + str, z10);
    }

    @Override // com.onesignal.b5
    protected void a() {
    }

    @Override // com.onesignal.b5
    b5 p(String str) {
        return new g5(str, false);
    }
}
