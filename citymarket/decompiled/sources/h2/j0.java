package h2;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class j0 extends b0 {
    @Override // h2.b0
    public short S(com.genexus.xml.j jVar, String str) {
        return (short) 0;
    }

    @Override // h2.b0
    public short T(com.genexus.xml.j jVar, String str, String str2) {
        return (short) 0;
    }

    @Override // h2.b0
    public void f0(com.genexus.xml.k kVar, String str, String str2, String str3, String str4) {
        g0(kVar, str, str2, str3, str4, true);
    }

    @Override // h2.b0
    public void g0(com.genexus.xml.k kVar, String str, String str2, String str3, String str4, boolean z10) {
        try {
            kVar.y(str);
            Enumeration elements = elements();
            while (elements.hasMoreElements()) {
                ((com.genexus.xml.c) elements.nextElement()).writexml(kVar, "", "", z10);
            }
            kVar.t();
        } catch (Exception e10) {
            System.err.println(e10.toString());
        }
    }
}
