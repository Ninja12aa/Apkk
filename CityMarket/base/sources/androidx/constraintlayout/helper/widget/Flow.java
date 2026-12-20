package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.h;
import p176l0.d;
import p176l0.e;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.e f14016i;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // p176l0.e, androidx.constraintlayout.widget.b
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        this.f14016i = new androidx.constraintlayout.solver.widgets.e();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f33015b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f14016i.f14241J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    androidx.constraintlayout.solver.widgets.e eVar = this.f14016i;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar.f14282g0 = dimensionPixelSize;
                    eVar.f14283h0 = dimensionPixelSize;
                    eVar.f14284i0 = dimensionPixelSize;
                    eVar.f14285j0 = dimensionPixelSize;
                } else if (index == 11) {
                    androidx.constraintlayout.solver.widgets.e eVar2 = this.f14016i;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar2.f14284i0 = dimensionPixelSize2;
                    eVar2.f14286k0 = dimensionPixelSize2;
                    eVar2.f14287l0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f14016i.f14285j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f14016i.f14286k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f14016i.f14282g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f14016i.f14287l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f14016i.f14283h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f14016i.f14239H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f14016i.f14248r0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f14016i.f14249s0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f14016i.f14250t0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f14016i.f14252v0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f14016i.f14251u0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f14016i.f14253w0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f14016i.f14254x0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f14016i.f14256z0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f14016i.f14233B0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f14016i.f14232A0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f14016i.f14234C0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f14016i.f14255y0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f14016i.f14237F0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f14016i.f14238G0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f14016i.f14235D0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f14016i.f14236E0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f14016i.f14240I0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f14395d = this.f14016i;
        g();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void f(ConstraintWidget constraintWidget, boolean z10) {
        androidx.constraintlayout.solver.widgets.e eVar = this.f14016i;
        int i10 = eVar.f14284i0;
        if (i10 > 0 || eVar.f14285j0 > 0) {
            if (z10) {
                eVar.f14286k0 = eVar.f14285j0;
                eVar.f14287l0 = i10;
            } else {
                eVar.f14286k0 = i10;
                eVar.f14287l0 = eVar.f14285j0;
            }
        }
    }

    @Override // p176l0.e
    public final void h(h hVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (hVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            hVar.D(mode, size, mode2, size2);
            setMeasuredDimension(hVar.f14289n0, hVar.f14290o0);
        }
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    @SuppressLint({"WrongCall"})
    public final void onMeasure(int i10, int i11) {
        h(this.f14016i, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f14016i.f14256z0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f14016i.f14250t0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f14016i.f14232A0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f14016i.f14251u0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f14016i.f14237F0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f14016i.f14254x0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f14016i.f14235D0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f14016i.f14248r0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f14016i.f14240I0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f14016i.f14241J0 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        androidx.constraintlayout.solver.widgets.e eVar = this.f14016i;
        eVar.f14282g0 = i10;
        eVar.f14283h0 = i10;
        eVar.f14284i0 = i10;
        eVar.f14285j0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f14016i.f14283h0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f14016i.f14286k0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f14016i.f14287l0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f14016i.f14282g0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f14016i.f14238G0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f14016i.f14255y0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f14016i.f14236E0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f14016i.f14249s0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f14016i.f14239H0 = i10;
        requestLayout();
    }
}
