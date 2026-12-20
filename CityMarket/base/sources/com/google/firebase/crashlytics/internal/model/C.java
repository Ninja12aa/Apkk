package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* JADX INFO: loaded from: classes.dex */
public final class C extends CrashlyticsReport.f.AbstractC0267f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21653a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    public static final class b extends CrashlyticsReport.f.AbstractC0267f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21654a;
    }

    private C(String str) {
        this.f21653a = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.AbstractC0267f
    @NonNull
    public final String a() {
        return this.f21653a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.f.AbstractC0267f) {
            return this.f21653a.equals(((CrashlyticsReport.f.AbstractC0267f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21653a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return p246p8.a.h(this.f21653a, "}", new StringBuilder("User{identifier="));
    }
}
