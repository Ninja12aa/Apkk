package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import t.h;

/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: a, reason: collision with root package name */
    protected int[] f2303a;

    /* renamed from: b, reason: collision with root package name */
    protected int f2304b;

    /* renamed from: c, reason: collision with root package name */
    protected Context f2305c;

    /* renamed from: d, reason: collision with root package name */
    protected h f2306d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f2307e;

    /* renamed from: f, reason: collision with root package name */
    protected String f2308f;

    /* renamed from: g, reason: collision with root package name */
    private View[] f2309g;

    /* renamed from: h, reason: collision with root package name */
    private HashMap f2310h;

    public b(Context context) {
        super(context);
        this.f2303a = new int[32];
        this.f2307e = false;
        this.f2309g = null;
        this.f2310h = new HashMap();
        this.f2305c = context;
        e(null);
    }

    private void a(String str) {
        if (str == null || str.length() == 0 || this.f2305c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int d10 = d(trim);
        if (d10 != 0) {
            this.f2310h.put(Integer.valueOf(d10), trim);
            b(d10);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f2304b + 1;
        int[] iArr = this.f2303a;
        if (i11 > iArr.length) {
            this.f2303a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2303a;
        int i12 = this.f2304b;
        iArr2[i12] = i10;
        this.f2304b = i12 + 1;
    }

    private int c(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f2305c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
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
        return 0;
    }

    private int d(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i10 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                i10 = ((Integer) designInformation).intValue();
            }
        }
        if (i10 == 0 && constraintLayout != null) {
            i10 = c(constraintLayout, str);
        }
        if (i10 == 0) {
            try {
                i10 = f.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i10 == 0 ? this.f2305c.getResources().getIdentifier(str, "id", this.f2305c.getPackageName()) : i10;
    }

    protected void e(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f2404a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == g.f2464k1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2308f = string;
                    setIds(string);
                }
            }
        }
    }

    public abstract void f(t.e eVar, boolean z10);

    public void g(ConstraintLayout constraintLayout) {
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2303a, this.f2304b);
    }

    public void h(ConstraintLayout constraintLayout) {
    }

    public void i(ConstraintLayout constraintLayout) {
    }

    public void j(ConstraintLayout constraintLayout) {
        String str;
        int c10;
        if (isInEditMode()) {
            setIds(this.f2308f);
        }
        h hVar = this.f2306d;
        if (hVar == null) {
            return;
        }
        hVar.b();
        for (int i10 = 0; i10 < this.f2304b; i10++) {
            int i11 = this.f2303a[i10];
            View viewById = constraintLayout.getViewById(i11);
            if (viewById == null && (c10 = c(constraintLayout, (str = (String) this.f2310h.get(Integer.valueOf(i11))))) != 0) {
                this.f2303a[i10] = c10;
                this.f2310h.put(Integer.valueOf(c10), str);
                viewById = constraintLayout.getViewById(c10);
            }
            if (viewById != null) {
                this.f2306d.c(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f2306d.a(constraintLayout.mLayoutWidget);
    }

    public void k() {
        if (this.f2306d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f2264n0 = (t.e) this.f2306d;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2308f;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f2307e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f2308f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f2304b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2308f = null;
        this.f2304b = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2303a = new int[32];
        this.f2307e = false;
        this.f2309g = null;
        this.f2310h = new HashMap();
        this.f2305c = context;
        e(attributeSet);
    }
}
