package org.apache.xerces.impl.dv.dtd;

import hc.u;
import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class b implements org.apache.xerces.impl.dv.d {
    @Override // org.apache.xerces.impl.dv.d
    public void a(String str, i iVar) {
        if (iVar.d()) {
            if (!u.q(str)) {
                throw new org.apache.xerces.impl.dv.e("IDInvalidWithNamespaces", new Object[]{str});
            }
        } else if (!u.r(str)) {
            throw new org.apache.xerces.impl.dv.e("IDInvalid", new Object[]{str});
        }
        if (iVar.f(str)) {
            throw new org.apache.xerces.impl.dv.e("IDNotUnique", new Object[]{str});
        }
        iVar.c(str);
    }
}
