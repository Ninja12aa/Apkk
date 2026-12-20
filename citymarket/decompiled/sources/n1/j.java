package n1;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes.dex */
public class j extends g {

    /* renamed from: i, reason: collision with root package name */
    private final PointF f31492i;

    /* renamed from: j, reason: collision with root package name */
    private final float[] f31493j;

    /* renamed from: k, reason: collision with root package name */
    private final PathMeasure f31494k;

    /* renamed from: l, reason: collision with root package name */
    private i f31495l;

    public j(List list) {
        super(list);
        this.f31492i = new PointF();
        this.f31493j = new float[2];
        this.f31494k = new PathMeasure();
    }

    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(x1.a aVar, float f10) {
        PointF pointF;
        i iVar = (i) aVar;
        Path k10 = iVar.k();
        if (k10 == null) {
            return (PointF) aVar.f35842b;
        }
        x1.c cVar = this.f31467e;
        if (cVar != null && (pointF = (PointF) cVar.b(iVar.f35847g, iVar.f35848h.floatValue(), (PointF) iVar.f35842b, (PointF) iVar.f35843c, e(), f10, f())) != null) {
            return pointF;
        }
        if (this.f31495l != iVar) {
            this.f31494k.setPath(k10, false);
            this.f31495l = iVar;
        }
        PathMeasure pathMeasure = this.f31494k;
        pathMeasure.getPosTan(f10 * pathMeasure.getLength(), this.f31493j, null);
        PointF pointF2 = this.f31492i;
        float[] fArr = this.f31493j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f31492i;
    }
}
