package u4;

import B0.AbstractC0050m;
import O2.C8;
import O2.F8;
import O2.K;
import O3.q;
import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import q4.C1623b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final o4.f f13598b;

    public d(o4.f fVar) {
        super(5);
        this.f13598b = fVar;
    }

    @Override // B0.AbstractC0050m
    public final Object a(Object obj) {
        String str;
        g hVar;
        C1623b c1623b = (C1623b) obj;
        o4.f fVar = this.f13598b;
        Context b6 = fVar.b();
        if (true != AbstractC1814a.c()) {
            str = "play-services-mlkit-barcode-scanning";
        } else {
            str = "barcode-scanning";
        }
        C8 b7 = F8.b(str);
        K k6 = h.f13612h;
        if (G2.f.a(b6, ModuleDescriptor.MODULE_ID) <= 0) {
            s2.f.f12779b.getClass();
            if (s2.f.a(b6) < 204500000) {
                hVar = new q(b6, c1623b, b7);
                return new f(fVar, c1623b, hVar, b7);
            }
        }
        hVar = new h(b6, c1623b, b7);
        return new f(fVar, c1623b, hVar, b7);
    }
}
