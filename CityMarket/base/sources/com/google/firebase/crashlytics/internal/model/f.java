package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends CrashlyticsReport.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<CrashlyticsReport.d.b> f21864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21865b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    public static final class b extends CrashlyticsReport.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<CrashlyticsReport.d.b> f21866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21867b;

        public b() {
        }

        public b(CrashlyticsReport.d dVar) {
            this.f21866a = dVar.a();
            this.f21867b = dVar.b();
        }
    }

    private f(List<CrashlyticsReport.d.b> list, String str) {
        this.f21864a = list;
        this.f21865b = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d
    @NonNull
    public final List<CrashlyticsReport.d.b> a() {
        return this.f21864a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d
    public final String b() {
        return this.f21865b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.d)) {
            return false;
        }
        CrashlyticsReport.d dVar = (CrashlyticsReport.d) obj;
        if (this.f21864a.equals(dVar.a())) {
            String str = this.f21865b;
            if (str == null) {
                if (dVar.b() == null) {
                    return true;
                }
            } else if (str.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f21864a.hashCode() ^ 1000003) * 1000003;
        String str = this.f21865b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f21864a);
        sb2.append(", orgId=");
        return p246p8.a.h(this.f21865b, "}", sb2);
    }
}
