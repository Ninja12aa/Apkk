package com.genexus.android.layout;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class CustomScrollView extends NestedScrollView {
    private float E;
    private float F;
    private float G;
    private float H;
    private ArrayList I;

    public CustomScrollView(Context context) {
        super(context);
        this.I = new ArrayList();
    }

    public boolean b0() {
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            if (getHeight() != 0 && childAt.getHeight() != 0 && getHeight() >= childAt.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (b0()) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i10 = iArr[0];
                int i11 = iArr[1];
                if (new Rect(i10, i11, view.getWidth() + i10, view.getHeight() + i11).contains((int) rawX, (int) rawY)) {
                    return false;
                }
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.F = 0.0f;
            this.E = 0.0f;
            this.G = motionEvent.getX();
            this.H = motionEvent.getY();
        } else if (action == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.E += Math.abs(x10 - this.G);
            float abs = this.F + Math.abs(y10 - this.H);
            this.F = abs;
            this.G = x10;
            this.H = y10;
            if (this.E > abs) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && b0()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public CustomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = new ArrayList();
    }
}
