package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class y extends r {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f64a;
    final /* synthetic */ ab b;

    y(ab abVar, IBinder iBinder) {
        this.b = abVar;
        this.f64a = iBinder;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        x xVar;
        List list;
        List list2;
        ac acVar = this.b.f51a;
        xVar = acVar.j;
        acVar.o = (IInterface) xVar.a(this.f64a);
        ac.r(this.b.f51a);
        this.b.f51a.h = false;
        list = this.b.f51a.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        list2 = this.b.f51a.e;
        list2.clear();
    }
}
