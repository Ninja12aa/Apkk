package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ProfilingManagerInfo_ProfilingTrigger.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends CrashlyticsReport.e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21876c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ProfilingManagerInfo_ProfilingTrigger.java */
    public static final class b extends CrashlyticsReport.e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f21878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f21879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f21880d;

        public final i a() {
            if (this.f21880d == 7) {
                return new i(this.f21877a, this.f21878b, this.f21879c);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f21880d & 1) == 0) {
                sb2.append(" trigger");
            }
            if ((this.f21880d & 2) == 0) {
                sb2.append(" isHeapDumpCollectionEnabled");
            }
            if ((this.f21880d & 4) == 0) {
                sb2.append(" wasHeapDumpGenerated");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private i(int i10, boolean z10, boolean z11) {
        this.f21874a = i10;
        this.f21875b = z10;
        this.f21876c = z11;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
    public final boolean a() {
        return this.f21875b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
    public final int b() {
        return this.f21874a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.b
    public final boolean c() {
        return this.f21876c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.b)) {
            return false;
        }
        CrashlyticsReport.e.b bVar = (CrashlyticsReport.e.b) obj;
        return this.f21874a == bVar.b() && this.f21875b == bVar.a() && this.f21876c == bVar.c();
    }

    public final int hashCode() {
        return ((((this.f21874a ^ 1000003) * 1000003) ^ (this.f21875b ? 1231 : 1237)) * 1000003) ^ (this.f21876c ? 1231 : 1237);
    }

    public final String toString() {
        return "ProfilingTrigger{trigger=" + this.f21874a + ", isHeapDumpCollectionEnabled=" + this.f21875b + ", wasHeapDumpGenerated=" + this.f21876c + "}";
    }
}
