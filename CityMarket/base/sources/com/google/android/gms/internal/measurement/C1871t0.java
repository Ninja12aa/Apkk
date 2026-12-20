package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1871t0 extends AbstractC1669h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Level f18369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f18370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f18371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871t0(String str, String str2, boolean z10, int i10, boolean z11, boolean z12) {
        super(str2);
        Level level = Level.ALL;
        Set set = C1888u0.f18396f;
        this.f18369b = level;
        this.f18370c = C1888u0.f18396f;
        this.f18371d = C1888u0.f18397g;
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final boolean b(Level level) {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final void c(E e10) {
        AbstractC1583c abstractC1583c = (AbstractC1583c) e10;
        String strA = (String) abstractC1583c.h().d(InterfaceC1955y.f18484a);
        if (strA == null) {
            strA = this.f18035a;
        }
        if (strA == null) {
            AbstractC1634f abstractC1634f = abstractC1583c.f17924d;
            if (abstractC1634f == null) {
                throw new IllegalStateException("cannot request log site information prior to postProcess()");
            }
            strA = abstractC1634f.a();
            int iIndexOf = strA.indexOf(36, strA.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
        }
        C1888u0.e(abstractC1583c, C1770n0.a(strA), this.f18369b, this.f18370c, this.f18371d);
    }
}
