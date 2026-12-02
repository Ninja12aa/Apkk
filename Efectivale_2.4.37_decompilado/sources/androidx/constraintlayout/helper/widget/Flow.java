package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.i;
import n.e;
import n.g;
import n.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Flow extends i {

    /* renamed from: o, reason: collision with root package name */
    private g f2084o;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.i, androidx.constraintlayout.widget.b
    public void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f2084o = new g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f2418n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.f2425o1) {
                    this.f2084o.D2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.f2432p1) {
                    this.f2084o.I1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f2502z1) {
                    this.f2084o.N1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.A1) {
                    this.f2084o.K1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f2439q1) {
                    this.f2084o.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f2446r1) {
                    this.f2084o.O1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f2453s1) {
                    this.f2084o.M1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f2460t1) {
                    this.f2084o.J1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.Z1) {
                    this.f2084o.I2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.P1) {
                    this.f2084o.x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.Y1) {
                    this.f2084o.H2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.J1) {
                    this.f2084o.r2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.R1) {
                    this.f2084o.z2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.L1) {
                    this.f2084o.t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.T1) {
                    this.f2084o.B2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.N1) {
                    this.f2084o.v2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.I1) {
                    this.f2084o.q2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.Q1) {
                    this.f2084o.y2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.K1) {
                    this.f2084o.s2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.S1) {
                    this.f2084o.A2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.W1) {
                    this.f2084o.F2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.M1) {
                    this.f2084o.u2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == h.V1) {
                    this.f2084o.E2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == h.O1) {
                    this.f2084o.w2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.X1) {
                    this.f2084o.G2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.U1) {
                    this.f2084o.C2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2193g = this.f2084o;
        o();
    }

    @Override // androidx.constraintlayout.widget.b
    public void j(e eVar, boolean z6) {
        this.f2084o.t1(z6);
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    protected void onMeasure(int i6, int i7) {
        p(this.f2084o, i6, i7);
    }

    @Override // androidx.constraintlayout.widget.i
    public void p(k kVar, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (kVar != null) {
            kVar.C1(mode, size, mode2, size2);
            setMeasuredDimension(kVar.x1(), kVar.w1());
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setFirstHorizontalBias(float f6) {
        this.f2084o.q2(f6);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i6) {
        this.f2084o.r2(i6);
        requestLayout();
    }

    public void setFirstVerticalBias(float f6) {
        this.f2084o.s2(f6);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i6) {
        this.f2084o.t2(i6);
        requestLayout();
    }

    public void setHorizontalAlign(int i6) {
        this.f2084o.u2(i6);
        requestLayout();
    }

    public void setHorizontalBias(float f6) {
        this.f2084o.v2(f6);
        requestLayout();
    }

    public void setHorizontalGap(int i6) {
        this.f2084o.w2(i6);
        requestLayout();
    }

    public void setHorizontalStyle(int i6) {
        this.f2084o.x2(i6);
        requestLayout();
    }

    public void setLastHorizontalBias(float f6) {
        this.f2084o.y2(f6);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i6) {
        this.f2084o.z2(i6);
        requestLayout();
    }

    public void setLastVerticalBias(float f6) {
        this.f2084o.A2(f6);
        requestLayout();
    }

    public void setLastVerticalStyle(int i6) {
        this.f2084o.B2(i6);
        requestLayout();
    }

    public void setMaxElementsWrap(int i6) {
        this.f2084o.C2(i6);
        requestLayout();
    }

    public void setOrientation(int i6) {
        this.f2084o.D2(i6);
        requestLayout();
    }

    public void setPadding(int i6) {
        this.f2084o.I1(i6);
        requestLayout();
    }

    public void setPaddingBottom(int i6) {
        this.f2084o.J1(i6);
        requestLayout();
    }

    public void setPaddingLeft(int i6) {
        this.f2084o.L1(i6);
        requestLayout();
    }

    public void setPaddingRight(int i6) {
        this.f2084o.M1(i6);
        requestLayout();
    }

    public void setPaddingTop(int i6) {
        this.f2084o.O1(i6);
        requestLayout();
    }

    public void setVerticalAlign(int i6) {
        this.f2084o.E2(i6);
        requestLayout();
    }

    public void setVerticalBias(float f6) {
        this.f2084o.F2(f6);
        requestLayout();
    }

    public void setVerticalGap(int i6) {
        this.f2084o.G2(i6);
        requestLayout();
    }

    public void setVerticalStyle(int i6) {
        this.f2084o.H2(i6);
        requestLayout();
    }

    public void setWrapMode(int i6) {
        this.f2084o.I2(i6);
        requestLayout();
    }
}
