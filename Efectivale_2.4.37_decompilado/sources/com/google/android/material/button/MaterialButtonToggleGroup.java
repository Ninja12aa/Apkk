package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import androidx.core.view.g;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.m;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: n, reason: collision with root package name */
    private static final int f9225n = j.f14877q;

    /* renamed from: b, reason: collision with root package name */
    private final List f9226b;

    /* renamed from: e, reason: collision with root package name */
    private final d f9227e;

    /* renamed from: f, reason: collision with root package name */
    private final LinkedHashSet f9228f;

    /* renamed from: g, reason: collision with root package name */
    private final Comparator f9229g;

    /* renamed from: h, reason: collision with root package name */
    private Integer[] f9230h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9231i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f9232j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f9233k;

    /* renamed from: l, reason: collision with root package name */
    private final int f9234l;

    /* renamed from: m, reason: collision with root package name */
    private Set f9235m;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnButtonCheckedListener {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            return Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            pVar.e0(p.c.a(0, 1, MaterialButtonToggleGroup.this.i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: e, reason: collision with root package name */
        private static final CornerSize f9238e = new h3.a(0.0f);

        /* renamed from: a, reason: collision with root package name */
        CornerSize f9239a;

        /* renamed from: b, reason: collision with root package name */
        CornerSize f9240b;

        /* renamed from: c, reason: collision with root package name */
        CornerSize f9241c;

        /* renamed from: d, reason: collision with root package name */
        CornerSize f9242d;

        c(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
            this.f9239a = cornerSize;
            this.f9240b = cornerSize3;
            this.f9241c = cornerSize4;
            this.f9242d = cornerSize2;
        }

        public static c a(c cVar) {
            CornerSize cornerSize = f9238e;
            return new c(cornerSize, cVar.f9242d, cornerSize, cVar.f9241c);
        }

        public static c b(c cVar, View view) {
            if (ViewUtils.h(view)) {
                return c(cVar);
            }
            return d(cVar);
        }

        public static c c(c cVar) {
            CornerSize cornerSize = cVar.f9239a;
            CornerSize cornerSize2 = cVar.f9242d;
            CornerSize cornerSize3 = f9238e;
            return new c(cornerSize, cornerSize2, cornerSize3, cornerSize3);
        }

        public static c d(c cVar) {
            CornerSize cornerSize = f9238e;
            return new c(cornerSize, cornerSize, cVar.f9240b, cVar.f9241c);
        }

        public static c e(c cVar, View view) {
            if (ViewUtils.h(view)) {
                return d(cVar);
            }
            return c(cVar);
        }

        public static c f(c cVar) {
            CornerSize cornerSize = cVar.f9239a;
            CornerSize cornerSize2 = f9238e;
            return new c(cornerSize, cornerSize2, cVar.f9240b, cornerSize2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements MaterialButton.OnPressedChangeListener {
        private d() {
        }

        @Override // com.google.android.material.button.MaterialButton.OnPressedChangeListener
        public void a(MaterialButton materialButton, boolean z6) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ d(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14729u);
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i6 = firstVisibleChildIndex + 1; i6 < getChildCount(); i6++) {
            MaterialButton h6 = h(i6);
            int min = Math.min(h6.getStrokeWidth(), h(i6 - 1).getStrokeWidth());
            LinearLayout.LayoutParams d6 = d(h6);
            if (getOrientation() == 0) {
                g.c(d6, 0);
                g.d(d6, -min);
                d6.topMargin = 0;
            } else {
                d6.bottomMargin = 0;
                d6.topMargin = -min;
                g.d(d6, 0);
            }
            h6.setLayoutParams(d6);
        }
        n(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void e(int i6, boolean z6) {
        if (i6 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i6);
            return;
        }
        HashSet hashSet = new HashSet(this.f9235m);
        if (z6 && !hashSet.contains(Integer.valueOf(i6))) {
            if (this.f9232j && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i6));
        } else if (!z6 && hashSet.contains(Integer.valueOf(i6))) {
            if (!this.f9233k || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i6));
            }
        } else {
            return;
        }
        q(hashSet);
    }

    private void g(int i6, boolean z6) {
        Iterator it = this.f9228f.iterator();
        while (it.hasNext()) {
            ((OnButtonCheckedListener) it.next()).a(this, i6, z6);
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (k(i6)) {
                return i6;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if ((getChildAt(i7) instanceof MaterialButton) && k(i7)) {
                i6++;
            }
        }
        return i6;
    }

    private MaterialButton h(int i6) {
        return (MaterialButton) getChildAt(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) == view) {
                return i6;
            }
            if ((getChildAt(i7) instanceof MaterialButton) && k(i7)) {
                i6++;
            }
        }
        return -1;
    }

    private c j(int i6, int i7, int i8) {
        boolean z6;
        c cVar = (c) this.f9226b.get(i6);
        if (i7 == i8) {
            return cVar;
        }
        if (getOrientation() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i6 == i7) {
            if (z6) {
                return c.e(cVar, this);
            }
            return c.f(cVar);
        }
        if (i6 == i8) {
            if (z6) {
                return c.b(cVar, this);
            }
            return c.a(cVar);
        }
        return null;
    }

    private boolean k(int i6) {
        if (getChildAt(i6).getVisibility() != 8) {
            return true;
        }
        return false;
    }

    private void n(int i6) {
        if (getChildCount() != 0 && i6 != -1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) h(i6).getLayoutParams();
            if (getOrientation() == 1) {
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            } else {
                g.c(layoutParams, 0);
                g.d(layoutParams, 0);
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
            }
        }
    }

    private void o(int i6, boolean z6) {
        View findViewById = findViewById(i6);
        if (findViewById instanceof MaterialButton) {
            this.f9231i = true;
            ((MaterialButton) findViewById).setChecked(z6);
            this.f9231i = false;
        }
    }

    private static void p(ShapeAppearanceModel.b bVar, c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.B(cVar.f9239a).t(cVar.f9242d).F(cVar.f9240b).x(cVar.f9241c);
        }
    }

    private void q(Set set) {
        Set set2 = this.f9235m;
        this.f9235m = new HashSet(set);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = h(i6).getId();
            o(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                g(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void r() {
        TreeMap treeMap = new TreeMap(this.f9229g);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            treeMap.put(h(i6), Integer.valueOf(i6));
        }
        this.f9230h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.k());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f9227e);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i6, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        e(materialButton.getId(), materialButton.isChecked());
        ShapeAppearanceModel shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f9226b.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        ViewCompat.p0(materialButton, new b());
    }

    public void b(OnButtonCheckedListener onButtonCheckedListener) {
        this.f9228f.add(onButtonCheckedListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        r();
        super.dispatchDraw(canvas);
    }

    public void f() {
        q(new HashSet());
    }

    @IdRes
    public int getCheckedButtonId() {
        if (this.f9232j && !this.f9235m.isEmpty()) {
            return ((Integer) this.f9235m.iterator().next()).intValue();
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = h(i6).getId();
            if (this.f9235m.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        Integer[] numArr = this.f9230h;
        if (numArr != null && i7 < numArr.length) {
            return numArr[i7].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i7;
    }

    public boolean l() {
        return this.f9232j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(MaterialButton materialButton, boolean z6) {
        if (this.f9231i) {
            return;
        }
        e(materialButton.getId(), z6);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f9234l;
        if (i6 != -1) {
            q(Collections.singleton(Integer.valueOf(i6)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p D0 = p.D0(accessibilityNodeInfo);
        int visibleButtonCount = getVisibleButtonCount();
        if (l()) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        D0.d0(p.b.b(1, visibleButtonCount, false, i6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        s();
        c();
        super.onMeasure(i6, i7);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f9226b.remove(indexOfChild);
        }
        s();
        c();
    }

    void s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i6 = 0; i6 < childCount; i6++) {
            MaterialButton h6 = h(i6);
            if (h6.getVisibility() != 8) {
                ShapeAppearanceModel.b v6 = h6.getShapeAppearanceModel().v();
                p(v6, j(i6, firstVisibleChildIndex, lastVisibleChildIndex));
                h6.setShapeAppearanceModel(v6.m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            h(i6).setEnabled(z6);
        }
    }

    public void setSelectionRequired(boolean z6) {
        this.f9233k = z6;
    }

    public void setSingleSelection(boolean z6) {
        if (this.f9232j != z6) {
            this.f9232j = z6;
            f();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = f9225n;
        this.f9226b = new ArrayList();
        this.f9227e = new d(this, null);
        this.f9228f = new LinkedHashSet();
        this.f9229g = new a();
        this.f9231i = false;
        this.f9235m = new HashSet();
        TypedArray i8 = m.i(getContext(), attributeSet, k.T2, i6, i7, new int[0]);
        setSingleSelection(i8.getBoolean(k.X2, false));
        this.f9234l = i8.getResourceId(k.V2, -1);
        this.f9233k = i8.getBoolean(k.W2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(i8.getBoolean(k.U2, true));
        i8.recycle();
        ViewCompat.z0(this, 1);
    }

    public void setSingleSelection(@BoolRes int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }
}
