package com.onesignal;

import com.google.android.gms.common.Scopes;

/* loaded from: classes3.dex */
class c5 extends b5 {
    c5(String str, boolean z10) {
        super(Scopes.EMAIL + str, z10);
    }

    @Override // com.onesignal.b5
    protected void a() {
    }

    @Override // com.onesignal.b5
    b5 p(String str) {
        return new c5(str, false);
    }
}
