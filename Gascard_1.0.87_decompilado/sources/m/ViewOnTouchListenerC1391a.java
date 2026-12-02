package m;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.C1421g;
import n.C1423h;
import n.C1425i;
import n.C1427j;
import n.Q;
import n.T;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1391a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: H, reason: collision with root package name */
    public final float f11577H;

    /* renamed from: L, reason: collision with root package name */
    public final int f11578L;

    /* renamed from: M, reason: collision with root package name */
    public final int f11579M;

    /* renamed from: Q, reason: collision with root package name */
    public final View f11580Q;

    /* renamed from: X, reason: collision with root package name */
    public T f11581X;

    /* renamed from: Y, reason: collision with root package name */
    public T f11582Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f11583Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f11584a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int[] f11585b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ int f11586c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ View f11587d0;

    public ViewOnTouchListenerC1391a(View view) {
        this.f11585b0 = new int[2];
        this.f11580Q = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f11577H = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f11578L = tapTimeout;
        this.f11579M = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        T t6 = this.f11582Y;
        View view = this.f11580Q;
        if (t6 != null) {
            view.removeCallbacks(t6);
        }
        T t7 = this.f11581X;
        if (t7 != null) {
            view.removeCallbacks(t7);
        }
    }

    public final j b() {
        C1421g c1421g;
        switch (this.f11586c0) {
            case 0:
                b bVar = ((ActionMenuItemView) this.f11587d0).f5561i0;
                if (bVar != null && (c1421g = ((C1423h) bVar).f11934a.f11959l0) != null) {
                    return c1421g.a();
                }
                return null;
            default:
                C1421g c1421g2 = ((C1425i) this.f11587d0).f11939Q.f11958k0;
                if (c1421g2 == null) {
                    return null;
                }
                return c1421g2.a();
        }
    }

    public final boolean c() {
        j b6;
        switch (this.f11586c0) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f11587d0;
                g gVar = actionMenuItemView.f5560g0;
                if (gVar != null && gVar.a(actionMenuItemView.f5557d0) && (b6 = b()) != null && b6.i()) {
                    return true;
                }
                return false;
            default:
                ((C1425i) this.f11587d0).f11939Q.i();
                return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r14 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        if (r4 != 3) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        Q q6;
        boolean z6;
        boolean z7 = this.f11583Z;
        View view2 = this.f11580Q;
        if (z7) {
            j b6 = b();
            if (b6 != null && b6.i() && (q6 = (Q) b6.d()) != null && q6.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f11585b0;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                q6.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean b7 = q6.b(this.f11584a0, obtainNoHistory);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1 && actionMasked != 3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (b7) {
                }
            }
            switch (this.f11586c0) {
                case 1:
                    C1427j c1427j = ((C1425i) this.f11587d0).f11939Q;
                    if (c1427j.f11960m0 != null) {
                        z4 = false;
                        break;
                    } else {
                        c1427j.d();
                        z4 = true;
                        break;
                    }
                default:
                    j b8 = b();
                    if (b8 != null && b8.i()) {
                        b8.dismiss();
                    }
                    z4 = true;
                    break;
            }
            if (z4) {
                z3 = false;
            }
            z3 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f11584a0);
                            if (findPointerIndex >= 0) {
                                float x6 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                float f2 = this.f11577H;
                                float f6 = -f2;
                                if (x6 < f6 || y2 < f6 || x6 >= (view2.getRight() - view2.getLeft()) + f2 || y2 >= (view2.getBottom() - view2.getTop()) + f2) {
                                    a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (c()) {
                                        z3 = true;
                                        if (z3) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    a();
                } else {
                    this.f11584a0 = motionEvent.getPointerId(0);
                    if (this.f11581X == null) {
                        this.f11581X = new T(this, 0);
                    }
                    view2.postDelayed(this.f11581X, this.f11578L);
                    if (this.f11582Y == null) {
                        this.f11582Y = new T(this, 1);
                    }
                    view2.postDelayed(this.f11582Y, this.f11579M);
                }
            }
            z3 = false;
            if (z3) {
            }
        }
        this.f11583Z = z3;
        if (!z3 && !z7) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f11583Z = false;
        this.f11584a0 = -1;
        T t6 = this.f11581X;
        if (t6 != null) {
            this.f11580Q.removeCallbacks(t6);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1391a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f11586c0 = 0;
        this.f11587d0 = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1391a(C1425i c1425i, C1425i c1425i2) {
        this(c1425i2);
        this.f11586c0 = 1;
        this.f11587d0 = c1425i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
