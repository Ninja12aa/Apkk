package com.google.android.gms.internal.measurement;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H0 extends I0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzadg f17453c;

    private H0(C c10, int i10, zzadg zzadgVar) {
        super(c10, i10);
        this.f17453c = zzadgVar;
        StringBuilder sb2 = new StringBuilder("%");
        c10.f(sb2);
        sb2.append(true != c10.e() ? 't' : 'T');
        sb2.append(zzadgVar.zzb());
    }

    public static H0 b(C c10, int i10, zzadg zzadgVar) {
        return new H0(c10, i10, zzadgVar);
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void a(A a10, Object obj) {
        boolean z10 = obj instanceof Date;
        zzadg zzadgVar = this.f17453c;
        StringBuilder sb2 = a10.f17263e;
        if (!z10 && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            char cZzb = zzadgVar.zzb();
            StringBuilder sb3 = new StringBuilder(String.valueOf(cZzb).length() + 2);
            sb3.append("%t");
            sb3.append(cZzb);
            A.b(sb2, obj, sb3.toString());
            return;
        }
        StringBuilder sb4 = new StringBuilder("%");
        C c10 = this.f17479b;
        c10.f(sb4);
        sb4.append(true != c10.e() ? 't' : 'T');
        sb4.append(zzadgVar.zzb());
        sb2.append(String.format(G.f17415a, sb4.toString(), obj));
    }
}
