package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends p159k0.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f14282g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f14283h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f14284i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f14285j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f14286k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f14287l0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f14288m0 = false;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f14289n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f14290o0 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final BasicMeasure.a f14291p0 = new BasicMeasure.a();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public BasicMeasure.b f14292q0 = null;

    @Override // p159k0.a
    public final void C() {
        for (int i10 = 0; i10 < this.f31001f0; i10++) {
            ConstraintWidget constraintWidget = this.f31000e0[i10];
        }
    }

    public void D(int i10, int i11, int i12, int i13) {
    }

    public final void E(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        BasicMeasure.b bVar;
        ConstraintWidget constraintWidget2;
        while (true) {
            bVar = this.f14292q0;
            if (bVar != null || (constraintWidget2 = this.f14096K) == null) {
                break;
            } else {
                this.f14292q0 = ((d) constraintWidget2).f14220h0;
            }
        }
        BasicMeasure.a aVar = this.f14291p0;
        aVar.f14150a = dimensionBehaviour;
        aVar.f14151b = dimensionBehaviour2;
        aVar.f14152c = i10;
        aVar.f14153d = i11;
        ((ConstraintLayout.c) bVar).a(constraintWidget, aVar);
        constraintWidget.z(aVar.f14154e);
        constraintWidget.w(aVar.f14155f);
        constraintWidget.f14138w = aVar.f14157h;
        int i12 = aVar.f14156g;
        constraintWidget.f14103R = i12;
        constraintWidget.f14138w = i12 > 0;
    }
}
