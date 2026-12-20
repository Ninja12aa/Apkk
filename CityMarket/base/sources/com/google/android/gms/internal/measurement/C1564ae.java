package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ae, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1564ae {
    private C1564ae() {
    }

    public static C1564ae a() {
        return new C1564ae();
    }

    public static final InputStream b(Cd cd2) throws IOException {
        C1986zd c1986zdA;
        InputStream inputStreamA = cd2.f17325a.a(cd2.f17328d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(inputStreamA);
        ArrayList arrayList2 = cd2.f17327c;
        if (!arrayList2.isEmpty() && (c1986zdA = C1986zd.a(arrayList2, inputStreamA)) != null) {
            arrayList.add(c1986zdA);
        }
        Iterator<E> it = cd2.f17326b.iterator();
        if (it.hasNext()) {
            ((InterfaceC1700ie) it.next()).a((InputStream) com.google.common.collect.D.a(arrayList));
            throw null;
        }
        Collections.reverse(arrayList);
        return (InputStream) arrayList.get(0);
    }
}
