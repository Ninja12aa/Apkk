package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: DataMatrixReader.java */
/* loaded from: classes5.dex */
public final class h1 implements o6 {
    private static final u6[] b = new u6[0];
    private final t1 a = new t1();

    @Override // com.huawei.hms.scankit.p.o6
    public s6 a(p pVar, Map<l1, ?> map) throws a {
        j2 a = new d2(pVar.b()).a();
        try {
            w1 a2 = this.a.a(a.a(), map);
            return new s6(a2.d(), a2.c(), a.d(), BarcodeFormat.DATA_MATRIX);
        } catch (a e) {
            if (a.d() != null && !r3.c) {
                double sqrt = Math.sqrt(Math.pow(a.d()[0].b() - a.d()[1].b(), 2.0d) + Math.pow(a.d()[0].c() - a.d()[1].c(), 2.0d));
                double sqrt2 = Math.sqrt(Math.pow(a.d()[0].b() - a.d()[3].b(), 2.0d) + Math.pow(a.d()[0].c() - a.d()[3].c(), 2.0d));
                if (this.a.a() != null && Math.abs(sqrt - sqrt2) / sqrt < 0.1d) {
                    return new s6(null, null, a.d(), BarcodeFormat.DATA_MATRIX);
                }
                throw e;
            }
            throw e;
        }
    }
}
