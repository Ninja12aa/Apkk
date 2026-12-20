package h2;

import com.genexus.GxSilentTrnSdt;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes.dex */
public class o extends p {
    public o(Class cls, String str, String str2, int i10) {
        this.f28426c = cls;
        this.f28427d = str;
        this.f28428e = str;
        this.f28429f = str2;
        this.f28430g = i10;
    }

    @Override // h2.p
    public Vector i0() {
        Vector vector = new Vector();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            GxSilentTrnSdt gxSilentTrnSdt = (GxSilentTrnSdt) it.next();
            try {
                vector.add(gxSilentTrnSdt.getClass().getMethod("getStruct", new Class[0]).invoke(gxSilentTrnSdt, null));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return vector;
    }

    public boolean j0() {
        Iterator<E> it = iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            z10 &= ((GxSilentTrnSdt) it.next()).m();
        }
        return z10;
    }
}
