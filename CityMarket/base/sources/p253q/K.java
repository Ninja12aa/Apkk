package p253q;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DropDownListView.java */
/* JADX INFO: loaded from: classes.dex */
public class K extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f34614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f34620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public K0.f f34624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f34625l;

    /* JADX INFO: compiled from: DropDownListView.java */
    public static class a {
        private a() {
        }

        public static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f34626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f34627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f34628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final boolean f34629d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f34626a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f34627b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f34628c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f34629d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    public static class c {
        private c() {
        }

        public static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        public static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    public static class d extends p190m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f34630b;

        public d(Drawable drawable) {
            super(drawable);
            this.f34630b = true;
        }

        @Override // p190m.a, android.graphics.drawable.Drawable
        public final void draw(@NonNull Canvas canvas) {
            if (this.f34630b) {
                super.draw(canvas);
            }
        }

        @Override // p190m.a, android.graphics.drawable.Drawable
        public final void setHotspot(float f10, float f11) {
            if (this.f34630b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p190m.a, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f34630b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p190m.a, android.graphics.drawable.Drawable
        public final boolean setState(int[] iArr) {
            if (this.f34630b) {
                return this.f33153a.setState(iArr);
            }
            return false;
        }

        @Override // p190m.a, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean z10, boolean z11) {
            if (this.f34630b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Field f34631a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f34631a = declaredField;
        }

        private e() {
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            K k10 = K.this;
            k10.f34625l = null;
            k10.drawableStateChanged();
        }
    }

    public K(@NonNull Context context, boolean z10) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f34614a = new Rect();
        this.f34615b = 0;
        this.f34616c = 0;
        this.f34617d = 0;
        this.f34618e = 0;
        this.f34622i = z10;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f34620g;
        if (dVar != null) {
            dVar.f34630b = z10;
        }
    }

    public final int a(int i10, int i11) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = adapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i13, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i10, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i13 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i11) {
                return i11;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x015d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0162  */
    /* JADX WARN: Code duplicated, block: B:87:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:93:0x017f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean zA;
        View childAt;
        View childAt2;
        K0.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || z11) {
                this.f34623j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f34619f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                if (this.f34624k == null) {
                    this.f34624k = new K0.f(this);
                }
                K0.f fVar2 = this.f34624k;
                boolean z12 = fVar2.f4120p;
                fVar2.f4120p = true;
                fVar2.onTouch(this, motionEvent);
            } else {
                fVar = this.f34624k;
                if (fVar != null) {
                    if (fVar.f4120p) {
                        fVar.e();
                    }
                    fVar.f4120p = false;
                }
            }
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x10;
                float f11 = y10;
                this.f34623j = true;
                int i11 = Build.VERSION.SDK_INT;
                a.a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i12 = this.f34619f;
                if (i12 != -1 && (childAt = getChildAt(i12 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f34619f = iPointToPosition;
                a.a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z13 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z13) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f34614a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f34615b;
                rect.top -= this.f34616c;
                rect.right += this.f34617d;
                rect.bottom += this.f34618e;
                if (i11 >= 33) {
                    zA = c.a(this);
                } else {
                    Field field = e.f34631a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z14 = !zA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        c.b(this, z14);
                    } else {
                        Field field2 = e.f34631a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z14));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z13) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    p334v0.a.C0478a.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    p334v0.a.C0478a.e(selector2, f10, f11);
                }
                setSelectorEnabled(false);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            this.f34623j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f34619f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f34623j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f34619f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            if (this.f34624k == null) {
                this.f34624k = new K0.f(this);
            }
            K0.f fVar3 = this.f34624k;
            boolean z15 = fVar3.f4120p;
            fVar3.f4120p = true;
            fVar3.onTouch(this, motionEvent);
        } else {
            fVar = this.f34624k;
            if (fVar != null) {
                if (fVar.f4120p) {
                    fVar.e();
                }
                fVar.f4120p = false;
            }
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f34614a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f34625l != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        Drawable selector = getSelector();
        if (selector != null && this.f34623j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f34622i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f34622i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f34622i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f34622i && this.f34621h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f34625l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f34625l == null) {
            f fVar = new f();
            this.f34625l = fVar;
            K.this.post(fVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i10 < 30 || !b.f34629d) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            b.f34626a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            b.f34627b.invoke(this, Integer.valueOf(iPointToPosition));
                            b.f34628c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                        } catch (InvocationTargetException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f34623j && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f34619f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f34625l;
        if (fVar != null) {
            K k10 = K.this;
            k10.f34625l = null;
            k10.removeCallbacks(fVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f34621h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f34620g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f34615b = rect.left;
        this.f34616c = rect.top;
        this.f34617d = rect.right;
        this.f34618e = rect.bottom;
    }
}
