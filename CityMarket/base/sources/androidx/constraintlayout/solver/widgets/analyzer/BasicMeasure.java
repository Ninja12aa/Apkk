package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BasicMeasure {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ConstraintWidget> f14147a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14148b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f14149c;

    public enum MeasureType {
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f14150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f14151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14154e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14155f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14156g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14157h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f14158i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f14159j;
    }

    public interface b {
    }

    public BasicMeasure(androidx.constraintlayout.solver.widgets.d dVar) {
        this.f14149c = dVar;
    }

    public final boolean a(b bVar, ConstraintWidget constraintWidget, boolean z10) {
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        a aVar = this.f14148b;
        aVar.f14150a = dimensionBehaviour;
        aVar.f14151b = dimensionBehaviourArr[1];
        aVar.f14152c = constraintWidget.m();
        aVar.f14153d = constraintWidget.j();
        aVar.f14158i = false;
        aVar.f14159j = z10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f14150a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = dimensionBehaviour2 == dimensionBehaviour3;
        boolean z12 = aVar.f14151b == dimensionBehaviour3;
        boolean z13 = z11 && constraintWidget.f14099N > 0.0f;
        boolean z14 = z12 && constraintWidget.f14099N > 0.0f;
        int[] iArr = constraintWidget.f14127l;
        if (z13 && iArr[0] == 4) {
            aVar.f14150a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z14 && iArr[1] == 4) {
            aVar.f14151b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ((ConstraintLayout.c) bVar).a(constraintWidget, aVar);
        constraintWidget.z(aVar.f14154e);
        constraintWidget.w(aVar.f14155f);
        constraintWidget.f14138w = aVar.f14157h;
        int i10 = aVar.f14156g;
        constraintWidget.f14103R = i10;
        constraintWidget.f14138w = i10 > 0;
        aVar.f14159j = false;
        return aVar.f14158i;
    }

    public final void b(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11) {
        int i12 = dVar.f14104S;
        int i13 = dVar.f14105T;
        dVar.f14104S = 0;
        dVar.f14105T = 0;
        dVar.z(i10);
        dVar.w(i11);
        if (i12 < 0) {
            dVar.f14104S = 0;
        } else {
            dVar.f14104S = i12;
        }
        if (i13 < 0) {
            dVar.f14105T = 0;
        } else {
            dVar.f14105T = i13;
        }
        this.f14149c.C();
    }
}
