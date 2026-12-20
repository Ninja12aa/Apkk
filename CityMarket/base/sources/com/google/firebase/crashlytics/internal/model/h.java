package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ProfilingManagerInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends CrashlyticsReport.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsReport.e.b f21872a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ProfilingManagerInfo.java */
    public static final class b extends CrashlyticsReport.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CrashlyticsReport.e.b f21873a;
    }

    private h(CrashlyticsReport.e.b bVar) {
        this.f21872a = bVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e
    @NonNull
    public final CrashlyticsReport.e.b a() {
        return this.f21872a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e) {
            return this.f21872a.equals(((CrashlyticsReport.e) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21872a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ProfilingManagerInfo{profilingTrigger=" + this.f21872a + "}";
    }
}
