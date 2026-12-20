package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class wg extends C1786o {
    public wg(String str, Class cls, boolean z10) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.gms.internal.measurement.C1786o
    public final void a(Iterator it, InterfaceC1769n interfaceC1769n) {
        if (it.hasNext()) {
            Object next = it.next();
            boolean zHasNext = it.hasNext();
            String str = this.f18189a;
            if (!zHasNext) {
                interfaceC1769n.a(next, str);
                return;
            }
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(next);
            do {
                sb2.append(',');
                sb2.append(it.next());
            } while (it.hasNext());
            sb2.append(']');
            interfaceC1769n.a(sb2.toString(), str);
        }
    }
}
