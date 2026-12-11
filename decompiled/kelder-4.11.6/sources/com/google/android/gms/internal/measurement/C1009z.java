package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.AbstractC0629l;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1009z extends AbstractC0629l {

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1000y f7687c;

    public C1009z(C8 c8, int i5, EnumC1000y enumC1000y) {
        super(c8, i5);
        this.f7687c = enumC1000y;
        StringBuilder sb = new StringBuilder("%");
        c8.d(sb);
        sb.append(true != c8.c() ? 't' : 'T');
        sb.append(enumC1000y.f7669S);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void z(H0.p pVar, Object obj) {
        boolean z2 = obj instanceof Date;
        EnumC1000y enumC1000y = this.f7687c;
        StringBuilder sb = (StringBuilder) pVar.f1798g;
        if (!z2 && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            char c6 = enumC1000y.f7669S;
            StringBuilder sb2 = new StringBuilder(String.valueOf(c6).length() + 2);
            sb2.append("%t");
            sb2.append(c6);
            H0.p.h(sb, obj, sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("%");
        C8 c8 = (C8) this.f5757b;
        c8.d(sb3);
        sb3.append(true != c8.c() ? 't' : 'T');
        sb3.append(enumC1000y.f7669S);
        sb.append(String.format(E8.f6810a, sb3.toString(), obj));
    }
}
