package org.apache.xerces.impl.dv.dtd;

import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class a implements org.apache.xerces.impl.dv.d {
    @Override // org.apache.xerces.impl.dv.d
    public void a(String str, i iVar) {
        if (!iVar.b(str)) {
            throw new org.apache.xerces.impl.dv.e("ENTITYNotUnparsed", new Object[]{str});
        }
    }
}
