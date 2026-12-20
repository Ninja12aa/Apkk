package com.google.android.gms.internal.measurement;

import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.mb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1764mb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1764mb f18161c = new C1764mb(C1646fb.f18013b, C1561ab.F());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1646fb f18162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1561ab f18163b;

    private C1764mb(C1646fb c1646fb, C1561ab c1561ab) {
        c1646fb.getClass();
        this.f18162a = c1646fb;
        this.f18163b = c1561ab;
    }

    public static C1764mb a(AbstractC1805p1 abstractC1805p1) throws C1603d2 {
        C1646fb c1646fbA;
        int iB = abstractC1805p1.B();
        if (iB > 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iB).length() + 44);
            sb2.append("Unsupported version: ");
            sb2.append(iB);
            sb2.append(". Current version is: 1");
            throw new C1603d2(sb2.toString());
        }
        abstractC1805p1.B();
        int iH = abstractC1805p1.H(abstractC1805p1.z());
        A1 a10 = A1.f17265b;
        int i10 = C1585c1.f17929a;
        C1561ab c1561abE = C1561ab.E(abstractC1805p1, A1.f17266c);
        abstractC1805p1.a(iH);
        C1612db c1612dbA = C1612db.a();
        try {
            int iZ = abstractC1805p1.z();
            Inflater inflater = c1612dbA.f17966a;
            if (iZ > 12288) {
                int iH2 = abstractC1805p1.H(iZ);
                int i11 = C1730kb.f18119a;
                try {
                    c1646fbA = C1646fb.a(AbstractC1805p1.h(new InflaterInputStream(new C1595cb(c1612dbA, abstractC1805p1), inflater, 4096)));
                    inflater.reset();
                    int iB2 = abstractC1805p1.b();
                    if (iB2 > 0) {
                        abstractC1805p1.g(iB2);
                    }
                    abstractC1805p1.a(iH2);
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            } else {
                byte[] bArrE = abstractC1805p1.e(iZ);
                C1747lb c1747lb = new Object() { // from class: com.google.android.gms.internal.measurement.lb
                };
                inflater.setInput(bArrE);
                try {
                    AbstractC1805p1 abstractC1805p1H = AbstractC1805p1.h(new C1578bb(c1612dbA));
                    c1747lb.getClass();
                    c1646fbA = C1646fb.a(abstractC1805p1H);
                    inflater.reset();
                } catch (Throwable th2) {
                    inflater.reset();
                    throw th2;
                }
            }
            c1612dbA.close();
            return new C1764mb(c1646fbA, c1561abE);
        } catch (Throwable th3) {
            try {
                c1612dbA.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
