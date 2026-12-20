package com.google.android.datatransport.cct.internal;

import W4.m;

/* JADX INFO: compiled from: AutoValue_ComplianceData.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ComplianceData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f17077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComplianceData.ProductIdOrigin f17078b;

    /* JADX INFO: compiled from: AutoValue_ComplianceData.java */
    public static final class b extends ComplianceData.a {
    }

    private c(m mVar, ComplianceData.ProductIdOrigin productIdOrigin) {
        this.f17077a = mVar;
        this.f17078b = productIdOrigin;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public final m a() {
        return this.f17077a;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public final ComplianceData.ProductIdOrigin b() {
        return this.f17078b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComplianceData)) {
            return false;
        }
        ComplianceData complianceData = (ComplianceData) obj;
        m mVar = this.f17077a;
        if (mVar != null ? mVar.equals(complianceData.a()) : complianceData.a() == null) {
            ComplianceData.ProductIdOrigin productIdOrigin = this.f17078b;
            if (productIdOrigin == null) {
                if (complianceData.b() == null) {
                    return true;
                }
            } else if (productIdOrigin.equals(complianceData.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        m mVar = this.f17077a;
        int iHashCode = ((mVar == null ? 0 : mVar.hashCode()) ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin productIdOrigin = this.f17078b;
        return (productIdOrigin != null ? productIdOrigin.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f17077a + ", productIdOrigin=" + this.f17078b + "}";
    }
}
