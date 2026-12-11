package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import android.net.Uri;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class W6 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0910n7 f7176a;

    /* renamed from: b, reason: collision with root package name */
    public n3.h f7177b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f7178c;

    /* renamed from: d, reason: collision with root package name */
    public Uri f7179d;

    public ArrayList a(OutputStream outputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        ArrayList arrayList2 = this.f7178c;
        if (!arrayList2.isEmpty()) {
            int i5 = V6.f7162T;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
            V6 v6 = !arrayList3.isEmpty() ? new V6(outputStream, arrayList3) : null;
            if (v6 != null) {
                arrayList.add(v6);
            }
        }
        Iterator it2 = this.f7177b.iterator();
        if (!it2.hasNext()) {
            Collections.reverse(arrayList);
            return arrayList;
        }
        if (it2.next() != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
