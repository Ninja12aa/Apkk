package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends o {

    /* renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport f10383a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10384b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(CrashlyticsReport crashlyticsReport, String str) {
        if (crashlyticsReport != null) {
            this.f10383a = crashlyticsReport;
            if (str != null) {
                this.f10384b = str;
                return;
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }

    @Override // com.google.firebase.crashlytics.internal.common.o
    public CrashlyticsReport b() {
        return this.f10383a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.o
    public String c() {
        return this.f10384b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f10383a.equals(oVar.b()) && this.f10384b.equals(oVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f10383a.hashCode() ^ 1000003) * 1000003) ^ this.f10384b.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f10383a + ", sessionId=" + this.f10384b + "}";
    }
}
