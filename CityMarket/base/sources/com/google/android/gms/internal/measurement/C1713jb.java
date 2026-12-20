package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.hash.Hashing;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.jb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1713jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.io.a.c f18095a = com.google.common.io.a.f20934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.A f18096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.base.A f18097c;

    public C1713jb(final AbstractC1754m1 abstractC1754m1, final String str, String str2) {
        this.f18096b = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.ib
            @Override // com.google.common.base.A
            public final Object get() {
                com.google.common.io.a.c cVar = this.f18078a.f18095a;
                byte[] bArrQ = abstractC1754m1.q();
                cVar.getClass();
                int length = bArrQ.length;
                com.google.common.base.o.k(0, length, bArrQ.length);
                StringBuilder sb2 = new StringBuilder(cVar.a(length));
                try {
                    cVar.b(sb2, bArrQ, length);
                    return sb2.toString();
                } catch (IOException e10) {
                    throw new AssertionError(e10);
                }
            }
        });
        final String str3 = "";
        this.f18097c = Suppliers.a(new com.google.common.base.A(str, str3) { // from class: com.google.android.gms.internal.measurement.gb

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f18029b;

            @Override // com.google.common.base.A
            public final Object get() {
                C1713jb c1713jb = this.f18028a;
                c1713jb.getClass();
                int i10 = Hashing.f20902a;
                com.google.common.hash.c cVarA = com.google.common.hash.n.f20917b.a();
                byte[] bytes = this.f18029b.getBytes();
                cVarA.f(bytes.length, bytes);
                cVarA.e((byte) 0);
                byte[] bArrA = cVarA.a("".getBytes()).d().a();
                com.google.common.io.a.c cVar = c1713jb.f18095a;
                cVar.getClass();
                int length = bArrA.length;
                com.google.common.base.o.k(0, length, bArrA.length);
                StringBuilder sb2 = new StringBuilder(cVar.a(length));
                try {
                    cVar.b(sb2, bArrA, length);
                    return sb2.toString();
                } catch (IOException e10) {
                    throw new AssertionError(e10);
                }
            }
        });
    }

    public final File a() {
        String str = (String) this.f18096b.get();
        String str2 = (String) this.f18097c.get();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb2.append(str);
        sb2.append('/');
        sb2.append(str2);
        sb2.append(".pb");
        return new File(sb2.toString());
    }
}
