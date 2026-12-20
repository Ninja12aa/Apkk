package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.a f14391i;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.b
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        this.f14391i = new androidx.constraintlayout.solver.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p176l0.d.f33015b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f14391i.f14145h0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f14391i.f14146i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.f14395d = this.f14391i;
        g();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void f(ConstraintWidget constraintWidget, boolean z10) {
        int i10 = this.f14389g;
        this.f14390h = i10;
        if (z10) {
            if (i10 == 5) {
                this.f14390h = 1;
            } else if (i10 == 6) {
                this.f14390h = 0;
            }
        } else if (i10 == 5) {
            this.f14390h = 0;
        } else if (i10 == 6) {
            this.f14390h = 1;
        }
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f14144g0 = this.f14390h;
        }
    }

    public int getMargin() {
        return this.f14391i.f14146i0;
    }

    public int getType() {
        return this.f14389g;
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f14391i.f14145h0 = z10;
    }

    public void setDpMargin(int i10) {
        this.f14391i.f14146i0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f14391i.f14146i0 = i10;
    }

    public void setType(int i10) {
        this.f14389g = i10;
    }
}
