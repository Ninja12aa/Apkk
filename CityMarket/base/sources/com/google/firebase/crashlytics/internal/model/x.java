package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* JADX INFO: loaded from: classes.dex */
public final class x extends CrashlyticsReport.f.d.AbstractC0265d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22047a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    public static final class b extends CrashlyticsReport.f.d.AbstractC0265d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22048a;
    }

    private x(String str) {
        this.f22047a = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.AbstractC0265d
    @NonNull
    public final String a() {
        return this.f22047a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.f.d.AbstractC0265d) {
            return this.f22047a.equals(((CrashlyticsReport.f.d.AbstractC0265d) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f22047a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return p246p8.a.h(this.f22047a, "}", new StringBuilder("Log{content="));
    }
}
