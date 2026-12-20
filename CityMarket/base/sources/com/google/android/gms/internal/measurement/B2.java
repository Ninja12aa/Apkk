package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B2 implements InterfaceC1772n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1806p2 f17288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f17290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17291d;

    public B2(InterfaceC1806p2 interfaceC1806p2, String str, Object[] objArr) {
        this.f17288a = interfaceC1806p2;
        this.f17289b = str;
        this.f17290c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f17291d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f17291d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    public final String a() {
        return this.f17289b;
    }

    public final Object[] b() {
        return this.f17290c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1772n2
    public final boolean zza() {
        return (this.f17291d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1772n2
    public final InterfaceC1806p2 zzb() {
        return this.f17288a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1772n2
    public final int zzc() {
        int i10 = this.f17291d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
