package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2394s;
import com.google.common.collect.AbstractC2395t;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Qe implements com.google.common.util.concurrent.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f17655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ye f17656b;

    public /* synthetic */ Qe(Ye ye2, byte[] bArr) {
        Objects.requireNonNull(ye2);
        this.f17656b = ye2;
    }

    @Override // com.google.common.util.concurrent.i
    public final ListenableFuture call() throws IOException {
        Ye ye2 = this.f17656b;
        Mf mfA = ye2.f17848h.a("Initialize ".concat(String.valueOf(ye2.f17841a)), zzze.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (ye2.f17847g) {
                try {
                    if (this.f17655a == null) {
                        this.f17655a = ye2.f17849i;
                        ye2.f17849i = Collections.emptyList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.f17655a.size());
            Xe xe2 = new Xe(this.f17656b, null);
            Iterator it = this.f17655a.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((com.google.common.util.concurrent.j) it.next()).apply(xe2));
                } catch (Exception e10) {
                    arrayList.add(new com.google.common.util.concurrent.x.b(e10));
                }
            }
            com.google.common.util.concurrent.t.a aVar = new com.google.common.util.concurrent.t.a(true, AbstractC2395t.p(arrayList), null);
            Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.Pe
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Qe qe2 = this.f17639a;
                    synchronized (qe2.f17656b.f17847g) {
                        qe2.f17655a = null;
                    }
                    return null;
                }
            };
            com.google.common.util.concurrent.l lVar = new com.google.common.util.concurrent.l((AbstractC2394s<? extends ListenableFuture<?>>) aVar.f21082b, aVar.f21081a, com.google.common.util.concurrent.C.a(), callable);
            mfA.a(lVar);
            mfA.close();
            return lVar;
        } catch (Throwable th2) {
            try {
                mfA.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
