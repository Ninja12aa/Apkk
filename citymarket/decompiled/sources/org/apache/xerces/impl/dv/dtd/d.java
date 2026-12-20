package org.apache.xerces.impl.dv.dtd;

import java.util.StringTokenizer;
import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class d implements org.apache.xerces.impl.dv.d {

    /* renamed from: a, reason: collision with root package name */
    final org.apache.xerces.impl.dv.d f32443a;

    public d(org.apache.xerces.impl.dv.d dVar) {
        this.f32443a = dVar;
    }

    @Override // org.apache.xerces.impl.dv.d
    public void a(String str, i iVar) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
        if (stringTokenizer.countTokens() == 0) {
            throw new org.apache.xerces.impl.dv.e("EmptyList", null);
        }
        while (stringTokenizer.hasMoreTokens()) {
            this.f32443a.a(stringTokenizer.nextToken(), iVar);
        }
    }
}
