package q;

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
import com.linn.datcel.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* renamed from: q.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1136s0 extends ListView {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f15363a;

    /* renamed from: b, reason: collision with root package name */
    public int f15364b;

    /* renamed from: c, reason: collision with root package name */
    public int f15365c;

    /* renamed from: d, reason: collision with root package name */
    public int f15366d;

    /* renamed from: e, reason: collision with root package name */
    public int f15367e;

    /* renamed from: f, reason: collision with root package name */
    public int f15368f;

    /* renamed from: t, reason: collision with root package name */
    public C1133q0 f15369t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f15370u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f15371v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15372w;

    /* renamed from: x, reason: collision with root package name */
    public X.d f15373x;

    /* renamed from: y, reason: collision with root package name */
    public C6.c f15374y;

    public C1136s0(Context context, boolean z8) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f15363a = new Rect();
        this.f15364b = 0;
        this.f15365c = 0;
        this.f15366d = 0;
        this.f15367e = 0;
        this.f15371v = z8;
        setCacheColorHint(0);
    }

    public final int a(int i9, int i10) {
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
            view.measure(i9, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i13 > 0) {
                i11 += dividerHeight;
            }
            i11 += view.getMeasuredHeight();
            if (i11 >= i10) {
                return i10;
            }
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x014a A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent, int i9) {
        boolean z8;
        boolean z9;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z10 = false;
        if (actionMasked == 1) {
            z8 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z8 = true;
                    if (z8 || z10) {
                        this.f15372w = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f15368f - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (z8) {
                        X.d dVar = this.f15373x;
                        if (dVar != null) {
                            if (dVar.f7308C) {
                                dVar.d();
                            }
                            dVar.f7308C = false;
                        }
                    } else {
                        if (this.f15373x == null) {
                            this.f15373x = new X.d(this);
                        }
                        X.d dVar2 = this.f15373x;
                        boolean z11 = dVar2.f7308C;
                        dVar2.f7308C = true;
                        dVar2.onTouch(this, motionEvent);
                    }
                    return z8;
                }
                z8 = false;
                if (z8) {
                }
                this.f15372w = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f15368f - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (z8) {
                }
                return z8;
            }
            z8 = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i9);
        if (findPointerIndex >= 0) {
            int x8 = (int) motionEvent.getX(findPointerIndex);
            int y8 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x8, y8);
            if (pointToPosition == -1) {
                z10 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f9 = x8;
                float f10 = y8;
                this.f15372w = true;
                int i10 = Build.VERSION.SDK_INT;
                AbstractC1127n0.a(this, f9, f10);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i11 = this.f15368f;
                if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f15368f = pointToPosition;
                AbstractC1127n0.a(childAt3, f9 - childAt3.getLeft(), f10 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z12 = (selector == null || pointToPosition == -1) ? false : true;
                if (z12) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f15363a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f15364b;
                rect.top -= this.f15365c;
                rect.right += this.f15366d;
                rect.bottom += this.f15367e;
                if (i10 >= 33) {
                    z9 = AbstractC1131p0.a(this);
                } else {
                    Field field = AbstractC1134r0.f15358a;
                    if (field != null) {
                        try {
                            z9 = field.getBoolean(this);
                        } catch (IllegalAccessException e9) {
                            e9.printStackTrace();
                        }
                    }
                    z9 = false;
                }
                if (childAt3.isEnabled() != z9) {
                    boolean z13 = !z9;
                    if (Build.VERSION.SDK_INT >= 33) {
                        AbstractC1131p0.b(this, z13);
                    } else {
                        Field field2 = AbstractC1134r0.f15358a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z13));
                            } catch (IllegalAccessException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z12) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    selector2.setHotspot(f9, f10);
                }
                C1133q0 c1133q0 = this.f15369t;
                if (c1133q0 != null) {
                    c1133q0.f15353b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z8 = true;
                z10 = false;
            }
            if (z8) {
            }
            this.f15372w = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f15368f - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (z8) {
            }
            return z8;
        }
        z8 = false;
        if (z8) {
        }
        this.f15372w = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f15368f - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (z8) {
        }
        return z8;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f15363a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f15374y != null) {
            return;
        }
        super.drawableStateChanged();
        C1133q0 c1133q0 = this.f15369t;
        if (c1133q0 != null) {
            c1133q0.f15353b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f15372w && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f15371v || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f15371v || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f15371v || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f15371v && this.f15370u) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f15374y = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f15374y == null) {
            C6.c cVar = new C6.c(this, 26);
            this.f15374y = cVar;
            post(cVar);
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
                if (i9 < 30 || !AbstractC1129o0.f15344d) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC1129o0.f15341a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC1129o0.f15342b.invoke(this, Integer.valueOf(pointToPosition));
                        AbstractC1129o0.f15343c.invoke(this, Integer.valueOf(pointToPosition));
                    } catch (IllegalAccessException e9) {
                        e9.printStackTrace();
                    } catch (InvocationTargetException e10) {
                        e10.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f15372w && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f15368f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        C6.c cVar = this.f15374y;
        if (cVar != null) {
            C1136s0 c1136s0 = (C1136s0) cVar.f1149b;
            c1136s0.f15374y = null;
            c1136s0.removeCallbacks(cVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z8) {
        this.f15370u = z8;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C1133q0 c1133q0 = null;
        if (drawable != null) {
            C1133q0 c1133q02 = new C1133q0();
            Drawable drawable2 = c1133q02.f15352a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c1133q02.f15352a = drawable;
            drawable.setCallback(c1133q02);
            c1133q02.f15353b = true;
            c1133q0 = c1133q02;
        }
        this.f15369t = c1133q0;
        super.setSelector(c1133q0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f15364b = rect.left;
        this.f15365c = rect.top;
        this.f15366d = rect.right;
        this.f15367e = rect.bottom;
    }
}
