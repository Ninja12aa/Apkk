package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Barrier extends b {

    /* renamed from: m, reason: collision with root package name */
    private int f2085m;

    /* renamed from: n, reason: collision with root package name */
    private int f2086n;

    /* renamed from: o, reason: collision with root package name */
    private n.a f2087o;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void p(n.e eVar, int i6, boolean z6) {
        this.f2086n = i6;
        if (z6) {
            int i7 = this.f2085m;
            if (i7 == 5) {
                this.f2086n = 1;
            } else if (i7 == 6) {
                this.f2086n = 0;
            }
        } else {
            int i8 = this.f2085m;
            if (i8 == 5) {
                this.f2086n = 0;
            } else if (i8 == 6) {
                this.f2086n = 1;
            }
        }
        if (eVar instanceof n.a) {
            ((n.a) eVar).A1(this.f2086n);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f2087o.u1();
    }

    public int getMargin() {
        return this.f2087o.w1();
    }

    public int getType() {
        return this.f2085m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.b
    public void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f2087o = new n.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f2418n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.D1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == h.C1) {
                    this.f2087o.z1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == h.E1) {
                    this.f2087o.B1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2193g = this.f2087o;
        o();
    }

    @Override // androidx.constraintlayout.widget.b
    public void j(n.e eVar, boolean z6) {
        p(eVar, this.f2085m, z6);
    }

    public void setAllowsGoneWidget(boolean z6) {
        this.f2087o.z1(z6);
    }

    public void setDpMargin(int i6) {
        this.f2087o.B1((int) ((i6 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i6) {
        this.f2087o.B1(i6);
    }

    public void setType(int i6) {
        this.f2085m = i6;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
