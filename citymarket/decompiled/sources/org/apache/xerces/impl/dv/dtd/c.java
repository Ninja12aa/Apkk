package org.apache.xerces.impl.dv.dtd;

import hc.u;
import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class c implements org.apache.xerces.impl.dv.d {
    @Override // org.apache.xerces.impl.dv.d
    public void a(String str, i iVar) {
        if (iVar.d()) {
            if (!u.q(str)) {
                throw new org.apache.xerces.impl.dv.e("IDREFInvalidWithNamespaces", new Object[]{str});
            }
        } else if (!u.r(str)) {
            throw new org.apache.xerces.impl.dv.e("IDREFInvalid", new Object[]{str});
        }
        iVar.e(str);
    }
}
