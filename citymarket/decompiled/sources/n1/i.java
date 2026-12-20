package n1;

import android.graphics.Path;
import android.graphics.PointF;

/* loaded from: classes.dex */
public class i extends x1.a {

    /* renamed from: q, reason: collision with root package name */
    private Path f31490q;

    /* renamed from: r, reason: collision with root package name */
    private final x1.a f31491r;

    public i(k1.i iVar, x1.a aVar) {
        super(iVar, (PointF) aVar.f35842b, (PointF) aVar.f35843c, aVar.f35844d, aVar.f35845e, aVar.f35846f, aVar.f35847g, aVar.f35848h);
        this.f31491r = aVar;
        j();
    }

    public void j() {
        Object obj;
        Object obj2;
        Object obj3 = this.f35843c;
        boolean z10 = (obj3 == null || (obj2 = this.f35842b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f35842b;
        if (obj4 == null || (obj = this.f35843c) == null || z10) {
            return;
        }
        x1.a aVar = this.f31491r;
        this.f31490q = w1.l.d((PointF) obj4, (PointF) obj, aVar.f35855o, aVar.f35856p);
    }

    Path k() {
        return this.f31490q;
    }
}
