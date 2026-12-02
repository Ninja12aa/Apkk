package n;

import B0.RunnableC0053p;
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
import com.github.dart_lang.jni.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Q extends ListView {

    /* renamed from: H, reason: collision with root package name */
    public final Rect f11872H;

    /* renamed from: L, reason: collision with root package name */
    public int f11873L;

    /* renamed from: M, reason: collision with root package name */
    public int f11874M;

    /* renamed from: Q, reason: collision with root package name */
    public int f11875Q;

    /* renamed from: a0, reason: collision with root package name */
    public int f11876a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f11877b0;

    /* renamed from: c0, reason: collision with root package name */
    public O f11878c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f11879d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f11880e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f11881f0;

    /* renamed from: g0, reason: collision with root package name */
    public q0.d f11882g0;
    public RunnableC0053p h0;

    public Q(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f11872H = new Rect();
        this.f11873L = 0;
        this.f11874M = 0;
        this.f11875Q = 0;
        this.f11876a0 = 0;
        this.f11880e0 = z3;
        setCacheColorHint(0);
    }

    public final int a(int i6, int i7) {
        int makeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i8 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i9 = 0;
        View view = null;
        for (int i10 = 0; i10 < count; i10++) {
            int itemViewType = adapter.getItemViewType(i10);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = adapter.getView(i10, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i11 = layoutParams.height;
            if (i11 > 0) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i6, makeMeasureSpec);
            view.forceLayout();
            if (i10 > 0) {
                i8 += dividerHeight;
            }
            i8 += view.getMeasuredHeight();
            if (i8 >= i7) {
                return i7;
            }
        }
        return i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x014d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int i6, MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = false;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z3 = true;
                    if (z3 || z8) {
                        this.f11881f0 = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f11877b0 - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (!z3) {
                        if (this.f11882g0 == null) {
                            this.f11882g0 = new q0.d(this);
                        }
                        q0.d dVar = this.f11882g0;
                        boolean z9 = dVar.f12400i0;
                        dVar.f12400i0 = true;
                        dVar.onTouch(this, motionEvent);
                    } else {
                        q0.d dVar2 = this.f11882g0;
                        if (dVar2 != null) {
                            if (dVar2.f12400i0) {
                                dVar2.d();
                            }
                            dVar2.f12400i0 = false;
                        }
                    }
                    return z3;
                }
                z3 = false;
                if (z3) {
                }
                this.f11881f0 = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f11877b0 - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (!z3) {
                }
                return z3;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i6);
        if (findPointerIndex >= 0) {
            int x6 = (int) motionEvent.getX(findPointerIndex);
            int y2 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x6, y2);
            if (pointToPosition == -1) {
                z8 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f2 = x6;
                float f6 = y2;
                this.f11881f0 = true;
                int i7 = Build.VERSION.SDK_INT;
                L.a(this, f2, f6);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i8 = this.f11877b0;
                if (i8 != -1 && (childAt = getChildAt(i8 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f11877b0 = pointToPosition;
                L.a(childAt3, f2 - childAt3.getLeft(), f6 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                if (selector != null && pointToPosition != -1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f11872H;
                rect.set(left, top, right, bottom);
                rect.left -= this.f11873L;
                rect.top -= this.f11874M;
                rect.right += this.f11875Q;
                rect.bottom += this.f11876a0;
                if (i7 >= 33) {
                    z6 = N.a(this);
                } else {
                    Field field = P.f11871a;
                    if (field != null) {
                        try {
                            z6 = field.getBoolean(this);
                        } catch (IllegalAccessException e5) {
                            e5.printStackTrace();
                        }
                    }
                    z6 = false;
                }
                if (childAt3.isEnabled() != z6) {
                    boolean z10 = !z6;
                    if (Build.VERSION.SDK_INT >= 33) {
                        N.b(this, z10);
                    } else {
                        Field field2 = P.f11871a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z10));
                            } catch (IllegalAccessException e6) {
                                e6.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    if (getVisibility() == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    selector.setVisible(z7, false);
                    selector.setHotspot(exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    selector2.setHotspot(f2, f6);
                }
                O o6 = this.f11878c0;
                if (o6 != null) {
                    o6.f11870L = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z8 = false;
                z3 = true;
            }
            if (z3) {
            }
            this.f11881f0 = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f11877b0 - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (!z3) {
            }
            return z3;
        }
        z3 = false;
        if (z3) {
        }
        this.f11881f0 = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f11877b0 - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (!z3) {
        }
        return z3;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f11872H;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.h0 == null) {
            super.drawableStateChanged();
            O o6 = this.f11878c0;
            if (o6 != null) {
                o6.f11870L = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f11881f0 && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        if (!this.f11880e0 && !super.hasFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        if (!this.f11880e0 && !super.hasWindowFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        if (!this.f11880e0 && !super.isFocused()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        if ((this.f11880e0 && this.f11879d0) || super.isInTouchMode()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.h0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.h0 == null) {
            RunnableC0053p runnableC0053p = new RunnableC0053p(28, this);
            this.h0 = runnableC0053p;
            post(runnableC0053p);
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
                if (i6 >= 30 && M.f11868d) {
                    try {
                        M.f11865a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                        M.f11866b.invoke(this, Integer.valueOf(pointToPosition));
                        M.f11867c.invoke(this, Integer.valueOf(pointToPosition));
                    } catch (IllegalAccessException e5) {
                        e5.printStackTrace();
                    } catch (InvocationTargetException e6) {
                        e6.printStackTrace();
                    }
                } else {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f11881f0 && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f11877b0 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0053p runnableC0053p = this.h0;
        if (runnableC0053p != null) {
            Q q6 = (Q) runnableC0053p.f610L;
            q6.h0 = null;
            q6.removeCallbacks(runnableC0053p);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f11879d0 = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.graphics.drawable.Drawable$Callback, android.graphics.drawable.Drawable, n.O] */
    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        O o6 = null;
        if (drawable != 0) {
            ?? drawable2 = new Drawable();
            Drawable drawable3 = drawable2.f11869H;
            if (drawable3 != null) {
                drawable3.setCallback(null);
            }
            drawable2.f11869H = drawable;
            drawable.setCallback(drawable2);
            drawable2.f11870L = true;
            o6 = drawable2;
        }
        this.f11878c0 = o6;
        super.setSelector(o6);
        Rect rect = new Rect();
        if (drawable != 0) {
            drawable.getPadding(rect);
        }
        this.f11873L = rect.left;
        this.f11874M = rect.top;
        this.f11875Q = rect.right;
        this.f11876a0 = rect.bottom;
    }
}
