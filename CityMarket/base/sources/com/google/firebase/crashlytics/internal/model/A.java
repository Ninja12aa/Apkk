package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
/* JADX INFO: loaded from: classes.dex */
public final class A extends CrashlyticsReport.f.d.AbstractC0266f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<CrashlyticsReport.f.d.e> f21642a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
    public static final class b extends CrashlyticsReport.f.d.AbstractC0266f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<CrashlyticsReport.f.d.e> f21643a;
    }

    private A(List<CrashlyticsReport.f.d.e> list) {
        this.f21642a = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.AbstractC0266f
    @NonNull
    public final List<CrashlyticsReport.f.d.e> a() {
        return this.f21642a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.f.d.AbstractC0266f) {
            return this.f21642a.equals(((CrashlyticsReport.f.d.AbstractC0266f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21642a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f21642a + "}";
    }
}
