package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0920p extends X0 {

    /* renamed from: b, reason: collision with root package name */
    public final Level f7483b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f7484c;

    /* renamed from: d, reason: collision with root package name */
    public final I8 f7485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920p(String str) {
        super(str);
        Level level = Level.ALL;
        Set set = C0929q.f7501f;
        this.f7483b = level;
        this.f7484c = C0929q.f7501f;
        this.f7485d = C0929q.f7502g;
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final boolean e(Level level) {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void f(C0831f8 c0831f8) {
        String str = (String) c0831f8.d().j(z8.f7704a);
        if (str == null) {
            str = (String) this.f7183a;
        }
        if (str == null) {
            AbstractC0901m8 abstractC0901m8 = c0831f8.f7324d;
            if (abstractC0901m8 == null) {
                throw new IllegalStateException("cannot request log site information prior to postProcess()");
            }
            str = abstractC0901m8.a();
            int indexOf = str.indexOf(36, str.lastIndexOf(46));
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        }
        C0929q.m(c0831f8, AbstractC0842h.c(str), this.f7483b, this.f7484c, this.f7485d);
    }
}
