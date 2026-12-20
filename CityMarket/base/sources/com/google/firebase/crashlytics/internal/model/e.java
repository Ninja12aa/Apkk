package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends CrashlyticsReport.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21861b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    public static final class b extends CrashlyticsReport.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21863b;

        public final e a() {
            String str;
            String str2 = this.f21862a;
            if (str2 != null && (str = this.f21863b) != null) {
                return new e(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21862a == null) {
                sb2.append(" key");
            }
            if (this.f21863b == null) {
                sb2.append(" value");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private e(String str, String str2) {
        this.f21860a = str;
        this.f21861b = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.c
    @NonNull
    public final String a() {
        return this.f21860a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.c
    @NonNull
    public final String b() {
        return this.f21861b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.c)) {
            return false;
        }
        CrashlyticsReport.c cVar = (CrashlyticsReport.c) obj;
        return this.f21860a.equals(cVar.a()) && this.f21861b.equals(cVar.b());
    }

    public final int hashCode() {
        return ((this.f21860a.hashCode() ^ 1000003) * 1000003) ^ this.f21861b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f21860a);
        sb2.append(", value=");
        return p246p8.a.h(this.f21861b, "}", sb2);
    }
}
