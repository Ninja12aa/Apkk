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
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: b, reason: collision with root package name */
    protected int[] f2190b;

    /* renamed from: e, reason: collision with root package name */
    protected int f2191e;

    /* renamed from: f, reason: collision with root package name */
    protected Context f2192f;

    /* renamed from: g, reason: collision with root package name */
    protected Helper f2193g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f2194h;

    /* renamed from: i, reason: collision with root package name */
    protected String f2195i;

    /* renamed from: j, reason: collision with root package name */
    protected String f2196j;

    /* renamed from: k, reason: collision with root package name */
    private View[] f2197k;

    /* renamed from: l, reason: collision with root package name */
    protected HashMap f2198l;

    public b(Context context) {
        super(context);
        this.f2190b = new int[32];
        this.f2194h = false;
        this.f2197k = null;
        this.f2198l = new HashMap();
        this.f2192f = context;
        i(null);
    }

    private void a(String str) {
        if (str != null && str.length() != 0 && this.f2192f != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
            }
            int h6 = h(trim);
            if (h6 != 0) {
                this.f2198l.put(Integer.valueOf(h6), trim);
                b(h6);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    private void b(int i6) {
        if (i6 == getId()) {
            return;
        }
        int i7 = this.f2191e + 1;
        int[] iArr = this.f2190b;
        if (i7 > iArr.length) {
            this.f2190b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2190b;
        int i8 = this.f2191e;
        iArr2[i8] = i6;
        this.f2191e = i8 + 1;
    }

    private void c(String str) {
        ConstraintLayout constraintLayout;
        if (str != null && str.length() != 0 && this.f2192f != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            } else {
                constraintLayout = null;
            }
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = constraintLayout.getChildAt(i6);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).f2117c0)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        b(childAt.getId());
                    }
                }
            }
        }
    }

    private int g(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f2192f.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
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

    private int h(String str) {
        ConstraintLayout constraintLayout;
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        int i6 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object g6 = constraintLayout.g(0, str);
            if (g6 instanceof Integer) {
                i6 = ((Integer) g6).intValue();
            }
        }
        if (i6 == 0 && constraintLayout != null) {
            i6 = g(constraintLayout, str);
        }
        if (i6 == 0) {
            try {
                i6 = g.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (i6 == 0) {
            return this.f2192f.getResources().getIdentifier(str, OSOutcomeConstants.OUTCOME_ID, this.f2192f.getPackageName());
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            e((ConstraintLayout) parent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i6 = 0; i6 < this.f2191e; i6++) {
            View i7 = constraintLayout.i(this.f2190b[i6]);
            if (i7 != null) {
                i7.setVisibility(visibility);
                if (elevation > 0.0f) {
                    i7.setTranslationZ(i7.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2190b, this.f2191e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f2418n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.G1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2195i = string;
                    setIds(string);
                } else if (index == h.H1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2196j = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public abstract void j(n.e eVar, boolean z6);

    public void n(ConstraintLayout constraintLayout) {
        String str;
        int g6;
        if (isInEditMode()) {
            setIds(this.f2195i);
        }
        Helper helper = this.f2193g;
        if (helper == null) {
            return;
        }
        helper.c();
        for (int i6 = 0; i6 < this.f2191e; i6++) {
            int i7 = this.f2190b[i6];
            View i8 = constraintLayout.i(i7);
            if (i8 == null && (g6 = g(constraintLayout, (str = (String) this.f2198l.get(Integer.valueOf(i7))))) != 0) {
                this.f2190b[i6] = g6;
                this.f2198l.put(Integer.valueOf(g6), str);
                i8 = constraintLayout.i(g6);
            }
            if (i8 != null) {
                this.f2193g.b(constraintLayout.p(i8));
            }
        }
        this.f2193g.a(constraintLayout.f2090f);
    }

    public void o() {
        if (this.f2193g != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).f2155v0 = (n.e) this.f2193g;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2195i;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f2196j;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f2194h) {
            super.onMeasure(i6, i7);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f2195i = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2191e = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                a(str.substring(i6));
                return;
            } else {
                a(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f2196j = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2191e = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                c(str.substring(i6));
                return;
            } else {
                c(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2195i = null;
        this.f2191e = 0;
        for (int i6 : iArr) {
            b(i6);
        }
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f2195i == null) {
            b(i6);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2190b = new int[32];
        this.f2194h = false;
        this.f2197k = null;
        this.f2198l = new HashMap();
        this.f2192f = context;
        i(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(ConstraintLayout constraintLayout) {
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    public void l(ConstraintLayout constraintLayout) {
    }

    public void m(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }
}
