package p165k6;

import E0.L;
import E0.V;
import F0.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.chip.Chip;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p308t6.i;
import p308t6.k;
import p308t6.s;

/* JADX INFO: compiled from: ChipGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f31061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p308t6.b<Chip> f31062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final f f31064j;

    /* JADX INFO: compiled from: ChipGroup.java */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: ChipGroup.java */
    public class b implements e {
        public b(d dVar) {
        }
    }

    /* JADX INFO: renamed from: k6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipGroup.java */
    public static class C0382c extends ViewGroup.MarginLayoutParams {
        public C0382c(int i10, int i11) {
            super(i10, i11);
        }

        public C0382c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0382c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0382c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* JADX INFO: compiled from: ChipGroup.java */
    @Deprecated
    public interface d {
    }

    /* JADX INFO: compiled from: ChipGroup.java */
    public interface e {
    }

    /* JADX INFO: compiled from: ChipGroup.java */
    public class f implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ViewGroup.OnHierarchyChangeListener f31067a;

        private f() {
        }

        public /* synthetic */ f(c cVar, a aVar) {
            this();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            c cVar = c.this;
            if (view == cVar && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    view2.setId(View.generateViewId());
                }
                p308t6.b<Chip> bVar = cVar.f31062h;
                Chip chip = (Chip) view2;
                bVar.f36057a.put(Integer.valueOf(chip.getId()), chip);
                if (chip.isChecked()) {
                    bVar.a(chip);
                }
                chip.setInternalOnCheckedChangeListener(new p308t6.a(bVar));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f31067a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            c cVar = c.this;
            if (view == cVar && (view2 instanceof Chip)) {
                p308t6.b<Chip> bVar = cVar.f31062h;
                Chip chip = (Chip) view2;
                bVar.getClass();
                chip.setInternalOnCheckedChangeListener(null);
                bVar.f36057a.remove(Integer.valueOf(chip.getId()));
                bVar.f36058b.remove(Integer.valueOf(chip.getId()));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f31067a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public c(Context context) {
        this(context, null);
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ChipGroup), attributeSet, i10);
        p308t6.b<Chip> bVar = new p308t6.b<>();
        this.f31062h = bVar;
        f fVar = new f(this, null);
        this.f31064j = fVar;
        TypedArray typedArrayD = s.d(getContext(), attributeSet, p006a6.a.f10558h, i10, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayD.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayD.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayD.getBoolean(5, false));
        setSingleSelection(typedArrayD.getBoolean(6, false));
        setSelectionRequired(typedArrayD.getBoolean(4, false));
        this.f31063i = typedArrayD.getResourceId(0, -1);
        typedArrayD.recycle();
        bVar.f36059c = new a();
        super.setOnHierarchyChangeListener(fVar);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setImportantForAccessibility(1);
    }

    private int getVisibleChipCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof Chip) && getChildAt(i11).getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    @Override // p308t6.i
    public final boolean a() {
        return this.f36132c;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0382c);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0382c(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0382c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0382c(layoutParams);
    }

    public int getCheckedChipId() {
        return this.f31062h.c();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.f31062h.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f31059e;
    }

    public int getChipSpacingVertical() {
        return this.f31060f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f31063i;
        if (i10 != -1) {
            p308t6.b<Chip> bVar = this.f31062h;
            k<T> kVar = (k) bVar.f36057a.get(Integer.valueOf(i10));
            if (kVar != 0 && bVar.a(kVar)) {
                bVar.d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        h.m(accessibilityNodeInfo).k(new h.e(AccessibilityNodeInfo.CollectionInfo.obtain(getRowCount(), this.f36132c ? getVisibleChipCount() : -1, false, this.f31062h.f36060d ? 1 : 2)));
    }

    public void setChipSpacing(int i10) {
        setChipSpacingHorizontal(i10);
        setChipSpacingVertical(i10);
    }

    public void setChipSpacingHorizontal(int i10) {
        if (this.f31059e != i10) {
            this.f31059e = i10;
            setItemSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i10) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingResource(int i10) {
        setChipSpacing(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingVertical(int i10) {
        if (this.f31060f != i10) {
            this.f31060f = i10;
            setLineSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i10) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i10));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i10) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(d dVar) {
        if (dVar == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new b(dVar));
        }
    }

    public void setOnCheckedStateChangeListener(e eVar) {
        this.f31061g = eVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f31064j.f31067a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z10) {
        this.f31062h.f36061e = z10;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i10) {
        setSingleLine(getResources().getBoolean(i10));
    }

    @Override // p308t6.i
    public void setSingleLine(boolean z10) {
        super.setSingleLine(z10);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    public void setSingleSelection(boolean z10) {
        p308t6.b<Chip> bVar = this.f31062h;
        if (bVar.f36060d != z10) {
            bVar.f36060d = z10;
            boolean zIsEmpty = bVar.f36058b.isEmpty();
            Iterator it = bVar.f36057a.values().iterator();
            while (it.hasNext()) {
                bVar.e((k) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            bVar.d();
        }
    }
}
