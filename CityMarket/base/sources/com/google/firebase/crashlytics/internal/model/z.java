package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
/* JADX INFO: loaded from: classes.dex */
public final class z extends CrashlyticsReport.f.d.e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22059b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
    public static final class b extends CrashlyticsReport.f.d.e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22061b;

        public final z a() {
            String str;
            String str2 = this.f22060a;
            if (str2 != null && (str = this.f22061b) != null) {
                return new z(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f22060a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f22061b == null) {
                sb2.append(" variantId");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private z(String str, String str2) {
        this.f22058a = str;
        this.f22059b = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e.b
    @NonNull
    public final String a() {
        return this.f22058a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.f.d.e.b
    @NonNull
    public final String b() {
        return this.f22059b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.f.d.e.b)) {
            return false;
        }
        CrashlyticsReport.f.d.e.b bVar = (CrashlyticsReport.f.d.e.b) obj;
        return this.f22058a.equals(bVar.a()) && this.f22059b.equals(bVar.b());
    }

    public final int hashCode() {
        return ((this.f22058a.hashCode() ^ 1000003) * 1000003) ^ this.f22059b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f22058a);
        sb2.append(", variantId=");
        return p246p8.a.h(this.f22059b, "}", sb2);
    }
}
