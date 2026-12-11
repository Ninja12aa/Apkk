package m;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.C1599f;
import n.C1601g;
import n.C1603h;
import n.T;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1562a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: S, reason: collision with root package name */
    public final float f10737S;

    /* renamed from: T, reason: collision with root package name */
    public final int f10738T;

    /* renamed from: U, reason: collision with root package name */
    public final int f10739U;

    /* renamed from: V, reason: collision with root package name */
    public final View f10740V;

    /* renamed from: W, reason: collision with root package name */
    public T f10741W;

    /* renamed from: X, reason: collision with root package name */
    public T f10742X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10743Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f10744Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int[] f10745a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ int f10746b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ View f10747c0;

    public ViewOnTouchListenerC1562a(View view) {
        this.f10745a0 = new int[2];
        this.f10740V = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f10737S = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f10738T = tapTimeout;
        this.f10739U = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        T t3 = this.f10742X;
        View view = this.f10740V;
        if (t3 != null) {
            view.removeCallbacks(t3);
        }
        T t6 = this.f10741W;
        if (t6 != null) {
            view.removeCallbacks(t6);
        }
    }

    public final AbstractC1572k b() {
        C1599f c1599f;
        switch (this.f10746b0) {
            case 0:
                AbstractC1563b abstractC1563b = ((ActionMenuItemView) this.f10747c0).f5331h0;
                if (abstractC1563b == null || (c1599f = ((C1601g) abstractC1563b).f11135a.f11159k0) == null) {
                    return null;
                }
                return c1599f.a();
            default:
                C1599f c1599f2 = ((C1603h) this.f10747c0).f11136V.f11158j0;
                if (c1599f2 == null) {
                    return null;
                }
                return c1599f2.a();
        }
    }

    public final boolean c() {
        AbstractC1572k b2;
        switch (this.f10746b0) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f10747c0;
                InterfaceC1569h interfaceC1569h = actionMenuItemView.f5329f0;
                return interfaceC1569h != null && interfaceC1569h.a(actionMenuItemView.f5326c0) && (b2 = b()) != null && b2.h();
            default:
                ((C1603h) this.f10747c0).f11136V.k();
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.ViewOnTouchListenerC1562a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f10743Y = false;
        this.f10744Z = -1;
        T t3 = this.f10741W;
        if (t3 != null) {
            this.f10740V.removeCallbacks(t3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1562a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f10746b0 = 0;
        this.f10747c0 = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1562a(C1603h c1603h, C1603h c1603h2) {
        this(c1603h2);
        this.f10746b0 = 1;
        this.f10747c0 = c1603h;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
