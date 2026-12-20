package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends CrashlyticsReport.f.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21920a;

    private l(String str) {
        this.f21920a = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.a.b
    @NonNull
    public final String a() {
        return this.f21920a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.f.a.b) {
            return this.f21920a.equals(((CrashlyticsReport.f.a.b) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21920a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return p246p8.a.h(this.f21920a, "}", new StringBuilder("Organization{clsId="));
    }
}
