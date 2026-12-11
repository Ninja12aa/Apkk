package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0888l5 extends C0994x2 {

    /* renamed from: T, reason: collision with root package name */
    public final B.B0 f7430T;

    public C0888l5(B.B0 b02) {
        this.f7430T = b02;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.C0994x2, com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        char c6;
        C0888l5 c0888l5;
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    c6 = 0;
                    c0888l5 = this;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    c0888l5 = this;
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    c0888l5 = this;
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    c0888l5 = this;
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    c6 = 5;
                    c0888l5 = this;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
            case 1570616835:
                if (str.equals("setEventName")) {
                    c0888l5 = this;
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                c0888l5 = this;
                break;
            default:
                c6 = 65535;
                c0888l5 = this;
                break;
        }
        B.B0 b02 = c0888l5.f7430T;
        if (c6 == 0) {
            AbstractC0801c8.c("getEventName", 0, arrayList);
            return new D2(((C0782b) b02.f64U).f7245a);
        }
        if (c6 == 1) {
            AbstractC0801c8.c("getParamValue", 1, arrayList);
            String zzc = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc();
            HashMap hashMap = ((C0782b) b02.f64U).f7247c;
            return AbstractC0842h.b(hashMap.containsKey(zzc) ? hashMap.get(zzc) : null);
        }
        if (c6 == 2) {
            AbstractC0801c8.c("getParams", 0, arrayList);
            HashMap hashMap2 = ((C0782b) b02.f64U).f7247c;
            C0994x2 c0994x2 = new C0994x2();
            for (String str2 : hashMap2.keySet()) {
                c0994x2.l(str2, AbstractC0842h.b(hashMap2.get(str2)));
            }
            return c0994x2;
        }
        if (c6 == 3) {
            AbstractC0801c8.c("getTimestamp", 0, arrayList);
            return new C0904n1(Double.valueOf(((C0782b) b02.f64U).f7246b));
        }
        if (c6 == 4) {
            AbstractC0801c8.c("setEventName", 1, arrayList);
            A2 e6 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0));
            if (A2.f6728I.equals(e6) || A2.f6729J.equals(e6)) {
                throw new IllegalArgumentException("Illegal event name");
            }
            ((C0782b) b02.f64U).f7245a = e6.zzc();
            return new D2(e6.zzc());
        }
        if (c6 != 5) {
            return super.j(str, g32, arrayList);
        }
        AbstractC0801c8.c("setParamValue", 2, arrayList);
        String zzc2 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc();
        A2 e7 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1));
        C0782b c0782b = (C0782b) b02.f64U;
        Object m6 = AbstractC0801c8.m(e7);
        HashMap hashMap3 = c0782b.f7247c;
        if (m6 == null) {
            hashMap3.remove(zzc2);
            return e7;
        }
        hashMap3.put(zzc2, C0782b.b(hashMap3.get(zzc2), zzc2, m6));
        return e7;
    }
}
