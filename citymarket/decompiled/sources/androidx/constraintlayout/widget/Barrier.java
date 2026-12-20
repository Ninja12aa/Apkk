package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class Barrier extends b {

    /* renamed from: i, reason: collision with root package name */
    private int f2233i;

    /* renamed from: j, reason: collision with root package name */
    private int f2234j;

    /* renamed from: k, reason: collision with root package name */
    private t.a f2235k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x000f, code lost:
    
        if (r6 == 6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0019, code lost:
    
        if (r6 == 6) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m(t.e eVar, int i10, boolean z10) {
        this.f2234j = i10;
        if (z10) {
            int i11 = this.f2233i;
            if (i11 != 5) {
            }
            this.f2234j = 1;
        } else {
            int i12 = this.f2233i;
            if (i12 != 5) {
            }
            this.f2234j = 0;
        }
        if (eVar instanceof t.a) {
            ((t.a) eVar).L0(this.f2234j);
        }
    }

    @Override // androidx.constraintlayout.widget.b
    protected void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        this.f2235k = new t.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f2404a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == g.f2446h1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == g.f2440g1) {
                    this.f2235k.K0(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == g.f2452i1) {
                    this.f2235k.M0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f2306d = this.f2235k;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public void f(t.e eVar, boolean z10) {
        m(eVar, this.f2233i, z10);
    }

    public int getMargin() {
        return this.f2235k.I0();
    }

    public int getType() {
        return this.f2233i;
    }

    public boolean l() {
        return this.f2235k.G0();
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f2235k.K0(z10);
    }

    public void setDpMargin(int i10) {
        this.f2235k.M0((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f2235k.M0(i10);
    }

    public void setType(int i10) {
        this.f2233i = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
