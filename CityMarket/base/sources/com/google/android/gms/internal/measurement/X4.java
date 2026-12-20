package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X4 extends AbstractC1606d5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17814d;

    public /* synthetic */ X4(String str, boolean z10, int i10, V4 v10, int i11, byte[] bArr) {
        this.f17812b = str;
        this.f17813c = i10;
        this.f17814d = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1606d5
    public final String a() {
        return this.f17812b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1606d5
    public final int b() {
        return this.f17813c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1606d5
    public final int c() {
        return this.f17814d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1606d5) {
            AbstractC1606d5 abstractC1606d5 = (AbstractC1606d5) obj;
            if (this.f17812b.equals(abstractC1606d5.a())) {
                int iB = abstractC1606d5.b();
                int i10 = this.f17813c;
                if (i10 == 0) {
                    throw null;
                }
                if (i10 == iB) {
                    int iC = abstractC1606d5.c();
                    if (this.f17814d == 0) {
                        throw null;
                    }
                    if (iC == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f17812b.hashCode() ^ 1000003;
        int i10 = this.f17813c;
        if (i10 == 0) {
            throw null;
        }
        int i11 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i10;
        if (this.f17814d != 0) {
            return (i11 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i10 = this.f17813c;
        if (i10 == 1) {
            str = "ALL_CHECKS";
        } else if (i10 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i10 != 3) {
            str = i10 != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.f17814d == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f17812b;
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + p183l7.i.e(73, str3) + 52 + 1);
        Dc.a.q(sb2, "FileComplianceOptions{fileOwner=", str3, ", hasDifferentDmaOwner=false, fileChecks=", str);
        sb2.append(", multipleProductIdGroupsResolver=null, filePurpose=");
        sb2.append(str2);
        sb2.append('}');
        return sb2.toString();
    }
}
