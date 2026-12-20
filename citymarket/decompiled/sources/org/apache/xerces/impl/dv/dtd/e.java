package org.apache.xerces.impl.dv.dtd;

import hc.u;
import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class e implements org.apache.xerces.impl.dv.d {
    @Override // org.apache.xerces.impl.dv.d
    public void a(String str, i iVar) {
        if (!u.s(str)) {
            throw new org.apache.xerces.impl.dv.e("NMTOKENInvalid", new Object[]{str});
        }
    }
}
