package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f14392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f14394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p159k0.a f14395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<Integer, String> f14397f;

    public b(Context context) {
        super(context);
        this.f14392a = new int[32];
        this.f14397f = new HashMap<>();
        this.f14394c = context;
        e(null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14392a = new int[32];
        this.f14397f = new HashMap<>();
        this.f14394c = context;
        e(attributeSet);
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14392a = new int[32];
        this.f14397f = new HashMap<>();
        this.f14394c = context;
        e(attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    public final void a(String str) {
        Context context;
        int identifier;
        HashMap<String, Integer> map;
        if (str == null || str.length() == 0 || (context = this.f14394c) == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            identifier = 0;
        } else {
            Integer num = (strTrim == null || (map = constraintLayout.f14313m) == null || !map.containsKey(strTrim)) ? null : constraintLayout.f14313m.get(strTrim);
            if (num instanceof Integer) {
                identifier = num.intValue();
            } else {
                identifier = 0;
            }
        }
        if (identifier == 0 && constraintLayout != null) {
            identifier = d(constraintLayout, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = p176l0.c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
        }
        if (identifier != 0) {
            this.f14397f.put(Integer.valueOf(identifier), strTrim);
            b(identifier);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f14393b + 1;
        int[] iArr = this.f14392a;
        if (i11 > iArr.length) {
            this.f14392a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f14392a;
        int i12 = this.f14393b;
        iArr2[i12] = i10;
        this.f14393b = i12 + 1;
    }

    public final void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f14393b; i10++) {
            View view = constraintLayout.f14301a.get(this.f14392a[i10]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final int d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f14394c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void e(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p176l0.d.f33015b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 19) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f14396e = string;
                    setIds(string);
                }
            }
        }
    }

    public void f(ConstraintWidget constraintWidget, boolean z10) {
    }

    public final void g() {
        if (this.f14395d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f14366l0 = this.f14395d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f14392a, this.f14393b);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f14396e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f14396e = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f14393b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f14396e = null;
        this.f14393b = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }
}
