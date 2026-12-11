package n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.InvocationTargetException;
import mx.kelder.R;

/* loaded from: classes.dex */
public abstract class Q extends ListView {

    /* renamed from: S, reason: collision with root package name */
    public final Rect f11073S;

    /* renamed from: T, reason: collision with root package name */
    public int f11074T;

    /* renamed from: U, reason: collision with root package name */
    public int f11075U;

    /* renamed from: V, reason: collision with root package name */
    public int f11076V;

    /* renamed from: W, reason: collision with root package name */
    public int f11077W;

    /* renamed from: a0, reason: collision with root package name */
    public int f11078a0;

    /* renamed from: b0, reason: collision with root package name */
    public O f11079b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11080c0;

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f11081d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f11082e0;

    /* renamed from: f0, reason: collision with root package name */
    public z0.c f11083f0;

    /* renamed from: g0, reason: collision with root package name */
    public A3.a f11084g0;

    public Q(Context context, boolean z2) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f11073S = new Rect();
        this.f11074T = 0;
        this.f11075U = 0;
        this.f11076V = 0;
        this.f11077W = 0;
        this.f11081d0 = z2;
        setCacheColorHint(0);
    }

    public final int a(int i5, int i6) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i7 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i8 = 0;
        View view = null;
        for (int i9 = 0; i9 < count; i9++) {
            int itemViewType = adapter.getItemViewType(i9);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = adapter.getView(i9, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i10 = layoutParams.height;
            view.measure(i5, i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i9 > 0) {
                i7 += dividerHeight;
            }
            i7 += view.getMeasuredHeight();
            if (i7 >= i6) {
                return i6;
            }
        }
        return i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x014a A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(android.view.MotionEvent r18, int r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.Q.b(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f11073S;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f11084g0 != null) {
            return;
        }
        super.drawableStateChanged();
        O o6 = this.f11079b0;
        if (o6 != null) {
            o6.f11071T = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f11082e0 && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f11081d0 || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f11081d0 || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f11081d0 || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f11081d0 && this.f11080c0) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f11084g0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f11084g0 == null) {
            A3.a aVar = new A3.a(24, this);
            this.f11084g0 = aVar;
            post(aVar);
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
                if (i5 < 30 || !M.f11069d) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        M.f11066a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                        M.f11067b.invoke(this, Integer.valueOf(pointToPosition));
                        M.f11068c.invoke(this, Integer.valueOf(pointToPosition));
                    } catch (IllegalAccessException e6) {
                        e6.printStackTrace();
                    } catch (InvocationTargetException e7) {
                        e7.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f11082e0 && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f11078a0 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        A3.a aVar = this.f11084g0;
        if (aVar != null) {
            Q q2 = (Q) aVar.f31T;
            q2.f11084g0 = null;
            q2.removeCallbacks(aVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.f11080c0 = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        O o6 = null;
        if (drawable != null) {
            O o7 = new O();
            Drawable drawable2 = o7.f11070S;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            o7.f11070S = drawable;
            drawable.setCallback(o7);
            o7.f11071T = true;
            o6 = o7;
        }
        this.f11079b0 = o6;
        super.setSelector(o6);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f11074T = rect.left;
        this.f11075U = rect.top;
        this.f11076V = rect.right;
        this.f11077W = rect.bottom;
    }
}
