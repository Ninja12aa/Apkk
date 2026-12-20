package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.function.Function;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.rc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1849rc implements InterfaceC1833qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Vb f18306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1816pc f18307b;

    public /* synthetic */ C1849rc(Vb vb2, byte[] bArr) {
        this.f18306a = vb2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    public final C1816pc a(final C1898ua c1898ua) {
        final Vb vb2 = this.f18306a;
        Vb vb3 = C1816pc.f18233j;
        if (vb2 != vb3) {
            final C1782nc c1782nc = C1816pc.f18232i;
            c1782nc.getClass();
            final boolean[] zArr = new boolean[1];
            final String str = "";
            Wb wb2 = (Wb) c1782nc.f18185a.computeIfAbsent(vb2.a(c1898ua.f18416b), new Function(vb2, str, zArr) { // from class: com.google.android.gms.internal.measurement.lc

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Vb f18144b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean[] f18145c;

                {
                    this.f18145c = zArr;
                }

                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    Wb wb3 = new Wb(new C1816pc(this.f18143a, this.f18144b, "", null), null);
                    this.f18145c[0] = true;
                    return wb3;
                }
            });
            if (zArr[0]) {
                zzaea zzaeaVar = zzaea.FILE;
                C1834qd c1834qd = c1898ua.f18421g;
                c1834qd.getClass();
                boolean zA = C1814pa.a();
                Context context = c1898ua.f18416b;
                if (zA) {
                    Tc.a(context, null, new Sc(c1782nc) { // from class: com.google.android.gms.internal.measurement.ic
                    });
                } else {
                    C1848rb c1848rbD = c1834qd.d();
                    if (c1848rbD.A() && c1848rbD.F().contains(zzaeaVar) && c1848rbD.L()) {
                        Tc.a(context, null, new Sc(c1782nc) { // from class: com.google.android.gms.internal.measurement.ic
                        });
                    } else {
                        Tc.a(context, new C1714jc(c1782nc), new Sc(c1782nc) { // from class: com.google.android.gms.internal.measurement.kc
                        });
                    }
                }
            }
            this.f18307b = wb2.f17799a;
            this.f18306a = vb3;
        }
        return this.f18307b;
    }
}
