package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.AbstractC2403b;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ef, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1633ef extends AbstractC1750le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1806p2 f17994a;

    public C1633ef(InterfaceC1806p2 interfaceC1806p2) {
        this.f17994a = interfaceC1806p2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1750le
    public final AbstractC2403b a(final IOException iOException, Ce ce2) {
        if (!(iOException.getCause() instanceof C1603d2)) {
            return new com.google.common.util.concurrent.x.b(iOException);
        }
        com.google.common.util.concurrent.x xVarC = com.google.common.util.concurrent.t.c(this.f17994a);
        final Ne ne2 = ce2.f17329a;
        ne2.getClass();
        return com.google.common.util.concurrent.t.a(com.google.common.util.concurrent.t.f(xVarC, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Ke
            @Override // com.google.common.util.concurrent.j
            public final ListenableFuture apply(Object obj) throws IOException {
                Ne ne3 = ne2;
                ne3.c((Uri) com.google.common.util.concurrent.t.b(ne3.f17604b), obj);
                return com.google.common.util.concurrent.x.f21085b;
            }
        }), ne2.f17606d), IOException.class, new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.df
            @Override // com.google.common.util.concurrent.j
            public final /* synthetic */ ListenableFuture apply(Object obj) throws IOException {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, com.google.common.util.concurrent.C.a());
    }
}
