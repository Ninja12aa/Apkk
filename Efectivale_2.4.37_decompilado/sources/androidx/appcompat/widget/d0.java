package androidx.appcompat.widget;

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
import androidx.annotation.DoNotInline;
import androidx.core.os.BuildCompat;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d0 extends ListView {

    /* renamed from: b, reason: collision with root package name */
    private final Rect f1432b;

    /* renamed from: e, reason: collision with root package name */
    private int f1433e;

    /* renamed from: f, reason: collision with root package name */
    private int f1434f;

    /* renamed from: g, reason: collision with root package name */
    private int f1435g;

    /* renamed from: h, reason: collision with root package name */
    private int f1436h;

    /* renamed from: i, reason: collision with root package name */
    private int f1437i;

    /* renamed from: j, reason: collision with root package name */
    private d f1438j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1439k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1440l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1441m;

    /* renamed from: n, reason: collision with root package name */
    private androidx.core.view.u f1442n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.core.widget.f f1443o;

    /* renamed from: p, reason: collision with root package name */
    f f1444p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        static void a(View view, float f6, float f7) {
            view.drawableHotspotChanged(f6, f7);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static Method f1445a;

        /* renamed from: b, reason: collision with root package name */
        private static Method f1446b;

        /* renamed from: c, reason: collision with root package name */
        private static Method f1447c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f1448d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f1445a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f1446b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f1447c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f1448d = true;
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            }
        }

        static boolean a() {
            return f1448d;
        }

        static void b(d0 d0Var, int i6, View view) {
            try {
                f1445a.invoke(d0Var, Integer.valueOf(i6), view, Boolean.FALSE, -1, -1);
                f1446b.invoke(d0Var, Integer.valueOf(i6));
                f1447c.invoke(d0Var, Integer.valueOf(i6));
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
            } catch (InvocationTargetException e7) {
                e7.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        @DoNotInline
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        @DoNotInline
        static void b(AbsListView absListView, boolean z6) {
            absListView.setSelectedChildViewEnabled(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends e.c {

        /* renamed from: e, reason: collision with root package name */
        private boolean f1449e;

        d(Drawable drawable) {
            super(drawable);
            this.f1449e = true;
        }

        void b(boolean z6) {
            this.f1449e = z6;
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1449e) {
                super.draw(canvas);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public void setHotspot(float f6, float f7) {
            if (this.f1449e) {
                super.setHotspot(f6, f7);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i6, int i7, int i8, int i9) {
            if (this.f1449e) {
                super.setHotspotBounds(i6, i7, i8, i9);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1449e) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z6, boolean z7) {
            if (this.f1449e) {
                return super.setVisible(z6, z7);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private static final Field f1450a;

        static {
            Field field = null;
            try {
                field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                e6.printStackTrace();
            }
            f1450a = field;
        }

        static boolean a(AbsListView absListView) {
            Field field = f1450a;
            if (field != null) {
                try {
                    return field.getBoolean(absListView);
                } catch (IllegalAccessException e6) {
                    e6.printStackTrace();
                    return false;
                }
            }
            return false;
        }

        static void b(AbsListView absListView, boolean z6) {
            Field field = f1450a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z6));
                } catch (IllegalAccessException e6) {
                    e6.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        f() {
        }

        public void a() {
            d0 d0Var = d0.this;
            d0Var.f1444p = null;
            d0Var.removeCallbacks(this);
        }

        public void b() {
            d0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            d0 d0Var = d0.this;
            d0Var.f1444p = null;
            d0Var.drawableStateChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(Context context, boolean z6) {
        super(context, null, c.a.f5448y);
        this.f1432b = new Rect();
        this.f1433e = 0;
        this.f1434f = 0;
        this.f1435g = 0;
        this.f1436h = 0;
        this.f1440l = z6;
        setCacheColorHint(0);
    }

    private void a() {
        this.f1441m = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1437i - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        androidx.core.view.u uVar = this.f1442n;
        if (uVar != null) {
            uVar.c();
            this.f1442n = null;
        }
    }

    private void b(View view, int i6) {
        performItemClick(view, i6, getItemIdAtPosition(i6));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (!this.f1432b.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f1432b);
            selector.draw(canvas);
        }
    }

    private void f(int i6, View view) {
        Rect rect = this.f1432b;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1433e;
        rect.top -= this.f1434f;
        rect.right += this.f1435g;
        rect.bottom += this.f1436h;
        boolean k6 = k();
        if (view.isEnabled() != k6) {
            l(!k6);
            if (i6 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i6, View view) {
        boolean z6;
        Drawable selector = getSelector();
        boolean z7 = true;
        if (selector != null && i6 != -1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            selector.setVisible(false, false);
        }
        f(i6, view);
        if (z6) {
            Rect rect = this.f1432b;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z7 = false;
            }
            selector.setVisible(z7, false);
            androidx.core.graphics.drawable.a.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void h(int i6, View view, float f6, float f7) {
        g(i6, view);
        Drawable selector = getSelector();
        if (selector != null && i6 != -1) {
            androidx.core.graphics.drawable.a.k(selector, f6, f7);
        }
    }

    private void i(View view, int i6, float f6, float f7) {
        View childAt;
        this.f1441m = true;
        a.a(this, f6, f7);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i7 = this.f1437i;
        if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1437i = i6;
        a.a(view, f6 - view.getLeft(), f7 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i6, view, f6, f7);
        j(false);
        refreshDrawableState();
    }

    private void j(boolean z6) {
        d dVar = this.f1438j;
        if (dVar != null) {
            dVar.b(z6);
        }
    }

    private boolean k() {
        if (BuildCompat.d()) {
            return c.a(this);
        }
        return e.a(this);
    }

    private void l(boolean z6) {
        if (BuildCompat.d()) {
            c.b(this, z6);
        } else {
            e.b(this, z6);
        }
    }

    private boolean m() {
        return this.f1441m;
    }

    private void n() {
        Drawable selector = getSelector();
        if (selector != null && m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i6, int i7, int i8, int i9, int i10) {
        int makeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i11 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i12 = 0;
        int i13 = 0;
        View view = null;
        for (int i14 = 0; i14 < count; i14++) {
            int itemViewType = adapter.getItemViewType(i14);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i14, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i15 = layoutParams.height;
            if (i15 > 0) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i6, makeMeasureSpec);
            view.forceLayout();
            if (i14 > 0) {
                i11 += dividerHeight;
            }
            i11 += view.getMeasuredHeight();
            if (i11 >= i9) {
                if (i10 >= 0 && i14 > i10 && i13 > 0 && i11 != i9) {
                    return i13;
                }
                return i9;
            }
            if (i10 >= 0 && i14 >= i10) {
                i13 = i11;
            }
        }
        return i11;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1444p != null) {
            return;
        }
        super.drawableStateChanged();
        j(true);
        n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(MotionEvent motionEvent, int i6) {
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z6 = true;
            }
        } else {
            z6 = false;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i6);
        if (findPointerIndex >= 0) {
            int x6 = (int) motionEvent.getX(findPointerIndex);
            int y6 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x6, y6);
            if (pointToPosition == -1) {
                z7 = true;
                if (z6 || z7) {
                    a();
                }
                if (z6) {
                    if (this.f1443o == null) {
                        this.f1443o = new androidx.core.widget.f(this);
                    }
                    this.f1443o.m(true);
                    this.f1443o.onTouch(this, motionEvent);
                    return z6;
                }
                androidx.core.widget.f fVar = this.f1443o;
                if (fVar != null) {
                    fVar.m(false);
                }
                return z6;
            }
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            i(childAt, pointToPosition, x6, y6);
            if (actionMasked == 1) {
                b(childAt, pointToPosition);
            }
            z6 = true;
            z7 = false;
            if (z6) {
            }
            a();
            if (z6) {
            }
        }
        z7 = false;
        z6 = false;
        if (z6) {
        }
        a();
        if (z6) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        if (!this.f1440l && !super.hasFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        if (!this.f1440l && !super.hasWindowFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (!this.f1440l && !super.isFocused()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        if ((this.f1440l && this.f1439k) || super.isInTouchMode()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1444p = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1444p == null) {
            f fVar = new f();
            this.f1444p = fVar;
            fVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i6 >= 30 && b.a()) {
                    b.b(this, pointToPosition, childAt);
                } else {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
            }
            n();
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1437i = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f1444p;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z6) {
        this.f1439k = z6;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar;
        if (drawable != null) {
            dVar = new d(drawable);
        } else {
            dVar = null;
        }
        this.f1438j = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1433e = rect.left;
        this.f1434f = rect.top;
        this.f1435g = rect.right;
        this.f1436h = rect.bottom;
    }
}
