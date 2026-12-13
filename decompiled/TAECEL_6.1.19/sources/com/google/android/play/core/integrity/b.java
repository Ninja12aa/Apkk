package com.google.android.play.core.integrity;

import android.app.PendingIntent;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class b extends ba {

    /* renamed from: a, reason: collision with root package name */
    private String f28a;
    private com.google.android.play.integrity.internal.q b;
    private PendingIntent c;

    b() {
    }

    @Override // com.google.android.play.core.integrity.ba
    final ba a(PendingIntent pendingIntent) {
        this.c = pendingIntent;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ba
    final ba b(com.google.android.play.integrity.internal.q qVar) {
        if (qVar == null) {
            throw new NullPointerException("Null logger");
        }
        this.b = qVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ba
    final ba c(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f28a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ba
    final bb d() {
        com.google.android.play.integrity.internal.q qVar;
        String str = this.f28a;
        if (str != null && (qVar = this.b) != null) {
            return new bb(str, qVar, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f28a == null) {
            sb.append(" token");
        }
        if (this.b == null) {
            sb.append(" logger");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
