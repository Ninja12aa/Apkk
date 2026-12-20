package p159k0;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import p143j0.a;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends ConstraintWidget {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ArrayList<ConstraintWidget> f31002e0;

    public b() {
        this.f31002e0 = new ArrayList<>();
    }

    public b(int i10, int i11) {
        super(i10, i11);
        this.f31002e0 = new ArrayList<>();
    }

    public b(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
        this.f31002e0 = new ArrayList<>();
    }

    public void C() {
        ArrayList<ConstraintWidget> arrayList = this.f31002e0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f31002e0.get(i10);
            if (constraintWidget instanceof b) {
                ((b) constraintWidget).C();
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void t() {
        this.f31002e0.clear();
        super.t();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void v(a aVar) {
        super.v(aVar);
        int size = this.f31002e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f31002e0.get(i10).v(aVar);
        }
    }
}
