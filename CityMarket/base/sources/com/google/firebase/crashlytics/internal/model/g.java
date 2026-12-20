package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends CrashlyticsReport.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f21869b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    public static final class b extends CrashlyticsReport.d.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f21871b;

        public final g a() {
            byte[] bArr;
            String str = this.f21870a;
            if (str != null && (bArr = this.f21871b) != null) {
                return new g(str, bArr);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f21870a == null) {
                sb2.append(" filename");
            }
            if (this.f21871b == null) {
                sb2.append(" contents");
            }
            throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
        }
    }

    private g(String str, byte[] bArr) {
        this.f21868a = str;
        this.f21869b = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b
    @NonNull
    public final byte[] a() {
        return this.f21869b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b
    @NonNull
    public final String b() {
        return this.f21868a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.d.b)) {
            return false;
        }
        CrashlyticsReport.d.b bVar = (CrashlyticsReport.d.b) obj;
        if (this.f21868a.equals(bVar.b())) {
            if (Arrays.equals(this.f21869b, bVar instanceof g ? ((g) bVar).f21869b : bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f21868a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21869b);
    }

    public final String toString() {
        return "File{filename=" + this.f21868a + ", contents=" + Arrays.toString(this.f21869b) + "}";
    }
}
