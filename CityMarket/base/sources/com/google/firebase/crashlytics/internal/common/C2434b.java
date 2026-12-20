package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2434b extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsReport f21565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f21567c;

    public C2434b(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport == null) {
            throw new NullPointerException("Null report");
        }
        this.f21565a = crashlyticsReport;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f21566b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f21567c = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.E
    public final CrashlyticsReport a() {
        return this.f21565a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.E
    public final File b() {
        return this.f21567c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.E
    public final String c() {
        return this.f21566b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f21565a.equals(e10.a()) && this.f21566b.equals(e10.c()) && this.f21567c.equals(e10.b());
    }

    public final int hashCode() {
        return ((((this.f21565a.hashCode() ^ 1000003) * 1000003) ^ this.f21566b.hashCode()) * 1000003) ^ this.f21567c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f21565a + ", sessionId=" + this.f21566b + ", reportFile=" + this.f21567c + "}";
    }
}
