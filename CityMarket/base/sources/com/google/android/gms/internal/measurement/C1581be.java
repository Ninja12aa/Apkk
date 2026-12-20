package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.be, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1581be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nd[] f17917a;

    private C1581be() {
    }

    public static C1581be b() {
        return new C1581be();
    }

    public final Object a(Cd cd2) throws IOException {
        Ad adA;
        OutputStream outputStreamD = cd2.f17325a.d(cd2.f17328d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStreamD);
        ArrayList arrayList2 = cd2.f17327c;
        if (!arrayList2.isEmpty() && (adA = Ad.a(arrayList2, outputStreamD)) != null) {
            arrayList.add(adA);
        }
        Iterator<E> it = cd2.f17326b.iterator();
        if (it.hasNext()) {
            ((InterfaceC1700ie) it.next()).b((OutputStream) com.google.common.collect.D.a(arrayList));
            throw null;
        }
        Collections.reverse(arrayList);
        Nd[] ndArr = this.f17917a;
        if (ndArr != null) {
            Nd nd2 = ndArr[0];
            nd2.getClass();
            OutputStream outputStream = (OutputStream) com.google.common.collect.D.a(arrayList);
            if (outputStream instanceof Vd) {
                nd2.f17602b = (Vd) outputStream;
                nd2.f17601a = (OutputStream) arrayList.get(0);
            }
        }
        return (OutputStream) arrayList.get(0);
    }
}
