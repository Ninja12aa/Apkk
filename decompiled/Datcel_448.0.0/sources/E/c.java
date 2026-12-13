package E;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class c extends View {

    /* renamed from: a, reason: collision with root package name */
    public int[] f1608a;

    /* renamed from: b, reason: collision with root package name */
    public int f1609b;

    /* renamed from: c, reason: collision with root package name */
    public Context f1610c;

    /* renamed from: d, reason: collision with root package name */
    public C.i f1611d;

    /* renamed from: e, reason: collision with root package name */
    public String f1612e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f1613f;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        Context context;
        int i9;
        HashMap hashMap;
        if (str == null || str.length() == 0 || (context = this.f1610c) == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (isInEditMode() && constraintLayout != null) {
            Object obj = (trim == null || (hashMap = constraintLayout.f8782z) == null || !hashMap.containsKey(trim)) ? null : constraintLayout.f8782z.get(trim);
            if (obj instanceof Integer) {
                i9 = ((Integer) obj).intValue();
                if (i9 == 0 && constraintLayout != null) {
                    i9 = d(constraintLayout, trim);
                }
                if (i9 == 0) {
                    try {
                        i9 = q.class.getField(trim).getInt(null);
                    } catch (Exception unused) {
                    }
                }
                if (i9 == 0) {
                    i9 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
                }
                if (i9 == 0) {
                    this.f1613f.put(Integer.valueOf(i9), trim);
                    b(i9);
                    return;
                } else {
                    Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
                    return;
                }
            }
        }
        i9 = 0;
        if (i9 == 0) {
            i9 = d(constraintLayout, trim);
        }
        if (i9 == 0) {
        }
        if (i9 == 0) {
        }
        if (i9 == 0) {
        }
    }

    public final void b(int i9) {
        if (i9 == getId()) {
            return;
        }
        int i10 = this.f1609b + 1;
        int[] iArr = this.f1608a;
        if (i10 > iArr.length) {
            this.f1608a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1608a;
        int i11 = this.f1609b;
        iArr2[i11] = i9;
        this.f1609b = i11 + 1;
    }

    public final void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i9 = 0; i9 < this.f1609b; i9++) {
            View view = (View) constraintLayout.f8770a.get(this.f1608a[i9]);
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
        String str2;
        if (str != null && (resources = this.f1610c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = constraintLayout.getChildAt(i9);
                if (childAt.getId() != -1) {
                    try {
                        str2 = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        str2 = null;
                    }
                    if (str.equals(str2)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public void e(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f1780b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == 19) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f1612e = string;
                    setIds(string);
                }
            }
        }
    }

    public abstract void f(C.d dVar, boolean z8);

    public final void g() {
        if (this.f1611d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof e) {
            ((e) layoutParams).f1660k0 = this.f1611d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1608a, this.f1609b);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1612e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f1612e = str;
        if (str == null) {
            return;
        }
        int i9 = 0;
        this.f1609b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i9);
            if (indexOf == -1) {
                a(str.substring(i9));
                return;
            } else {
                a(str.substring(i9, indexOf));
                i9 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1612e = null;
        this.f1609b = 0;
        for (int i9 : iArr) {
            b(i9);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
