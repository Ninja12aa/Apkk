package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f14493a;

    /* JADX INFO: compiled from: Constraints.java */
    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final float f14494m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f14495n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final float f14496o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final float f14497p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final float f14498q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final float f14499r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final float f14500s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final float f14501t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final float f14502u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final float f14503v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final float f14504w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final float f14505x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final float f14506y0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f14494m0 = 1.0f;
            this.f14495n0 = false;
            this.f14496o0 = 0.0f;
            this.f14497p0 = 0.0f;
            this.f14498q0 = 0.0f;
            this.f14499r0 = 0.0f;
            this.f14500s0 = 1.0f;
            this.f14501t0 = 1.0f;
            this.f14502u0 = 0.0f;
            this.f14503v0 = 0.0f;
            this.f14504w0 = 0.0f;
            this.f14505x0 = 0.0f;
            this.f14506y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14494m0 = 1.0f;
            this.f14495n0 = false;
            this.f14496o0 = 0.0f;
            this.f14497p0 = 0.0f;
            this.f14498q0 = 0.0f;
            this.f14499r0 = 0.0f;
            this.f14500s0 = 1.0f;
            this.f14501t0 = 1.0f;
            this.f14502u0 = 0.0f;
            this.f14503v0 = 0.0f;
            this.f14504w0 = 0.0f;
            this.f14505x0 = 0.0f;
            this.f14506y0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33017d);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    this.f14494m0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14494m0);
                } else if (index == 28) {
                    this.f14496o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14496o0);
                    this.f14495n0 = true;
                } else if (index == 23) {
                    this.f14498q0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14498q0);
                } else if (index == 24) {
                    this.f14499r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14499r0);
                } else if (index == 22) {
                    this.f14497p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14497p0);
                } else if (index == 20) {
                    this.f14500s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14500s0);
                } else if (index == 21) {
                    this.f14501t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14501t0);
                } else if (index == 16) {
                    this.f14502u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14502u0);
                } else if (index == 17) {
                    this.f14503v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14503v0);
                } else if (index == 18) {
                    this.f14504w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14504w0);
                } else if (index == 19) {
                    this.f14505x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14505x0);
                } else if (index == 27) {
                    this.f14506y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f14506y0);
                }
            }
        }

        public a(a aVar) {
            super((ConstraintLayout.b) aVar);
            this.f14494m0 = 1.0f;
            this.f14495n0 = false;
            this.f14496o0 = 0.0f;
            this.f14497p0 = 0.0f;
            this.f14498q0 = 0.0f;
            this.f14499r0 = 0.0f;
            this.f14500s0 = 1.0f;
            this.f14501t0 = 1.0f;
            this.f14502u0 = 0.0f;
            this.f14503v0 = 0.0f;
            this.f14504w0 = 0.0f;
            this.f14505x0 = 0.0f;
            this.f14506y0 = 0.0f;
        }
    }

    public d(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public c getConstraintSet() {
        if (this.f14493a == null) {
            this.f14493a = new c();
        }
        c cVar = this.f14493a;
        cVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, c.a> map = cVar.f14402c;
        map.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            a aVar = (a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f14401b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new c.a());
            }
            c.a aVar2 = map.get(Integer.valueOf(id2));
            if (childAt instanceof b) {
                b bVar = (b) childAt;
                aVar2.c(id2, aVar);
                if (bVar instanceof androidx.constraintlayout.widget.a) {
                    c.b bVar2 = aVar2.f14406d;
                    bVar2.f14441c0 = 1;
                    androidx.constraintlayout.widget.a aVar3 = (androidx.constraintlayout.widget.a) bVar;
                    bVar2.f14437a0 = aVar3.getType();
                    bVar2.f14443d0 = aVar3.getReferencedIds();
                    bVar2.f14439b0 = aVar3.getMargin();
                }
            }
            aVar2.c(id2, aVar);
        }
        return this.f14493a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
