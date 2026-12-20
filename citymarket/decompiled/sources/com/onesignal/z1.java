package com.onesignal;

import com.onesignal.w3;

/* loaded from: classes3.dex */
public class z1 extends x1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(w3.z zVar, boolean z10) {
        zVar.a(z10 ? w3.c0.PERMISSION_GRANTED : w3.c0.PERMISSION_DENIED);
    }

    @Override // com.onesignal.x1
    String a() {
        return "push";
    }

    @Override // com.onesignal.x1
    void b(final w3.z zVar) {
        w3.i1(true, new w3.d0() { // from class: com.onesignal.y1
            @Override // com.onesignal.w3.d0
            public final void a(boolean z10) {
                z1.f(w3.z.this, z10);
            }
        });
    }
}
