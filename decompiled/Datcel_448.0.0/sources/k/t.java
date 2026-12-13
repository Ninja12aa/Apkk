package k;

import U.L;
import U.P;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import l0.C0938V;
import o.AbstractC1019a;

/* loaded from: classes.dex */
public final class t implements Window.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Window.Callback f13585a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13586b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13587c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f13589e;

    public t(x xVar, Window.Callback callback) {
        this.f13589e = xVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f13585a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f13586b = true;
            callback.onContentChanged();
        } finally {
            this.f13586b = false;
        }
    }

    public final boolean b(int i9, Menu menu) {
        return this.f13585a.onMenuOpened(i9, menu);
    }

    public final void c(int i9, Menu menu) {
        this.f13585a.onPanelClosed(i9, menu);
    }

    public final void d(List list, Menu menu, int i9) {
        o.k.a(this.f13585a, list, menu, i9);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f13585a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z8 = this.f13587c;
        Window.Callback callback = this.f13585a;
        return z8 ? callback.dispatchKeyEvent(keyEvent) : this.f13589e.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r7 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006e A[RETURN] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z8;
        p.l lVar;
        boolean performShortcut;
        if (!this.f13585a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            x xVar = this.f13589e;
            xVar.z();
            C0890J c0890j = xVar.f13612B;
            if (c0890j != null) {
                C0889I c0889i = c0890j.f13503j;
                if (c0889i == null || (lVar = c0889i.f13489d) == null) {
                    performShortcut = false;
                } else {
                    lVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    performShortcut = lVar.performShortcut(keyCode, keyEvent, 0);
                }
            }
            w wVar = xVar.f13635Z;
            if (wVar == null || !xVar.E(wVar, keyEvent.getKeyCode(), keyEvent)) {
                if (xVar.f13635Z == null) {
                    w y8 = xVar.y(0);
                    xVar.F(y8, keyEvent);
                    boolean E8 = xVar.E(y8, keyEvent.getKeyCode(), keyEvent);
                    y8.f13604k = false;
                }
                z8 = false;
                if (z8) {
                    return false;
                }
            } else {
                w wVar2 = xVar.f13635Z;
                if (wVar2 != null) {
                    wVar2.l = true;
                }
            }
            z8 = true;
            if (z8) {
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f13585a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f13585a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f13585a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f13585a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f13585a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f13585a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f13586b) {
            this.f13585a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i9, Menu menu) {
        if (i9 != 0 || (menu instanceof p.l)) {
            return this.f13585a.onCreatePanelMenu(i9, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i9) {
        return this.f13585a.onCreatePanelView(i9);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f13585a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        return this.f13585a.onMenuItemSelected(i9, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i9, Menu menu) {
        b(i9, menu);
        x xVar = this.f13589e;
        if (i9 != 108) {
            xVar.getClass();
            return true;
        }
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j != null && true != c0890j.m) {
            c0890j.m = true;
            ArrayList arrayList = c0890j.f13505n;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i9, Menu menu) {
        if (this.f13588d) {
            this.f13585a.onPanelClosed(i9, menu);
            return;
        }
        c(i9, menu);
        x xVar = this.f13589e;
        if (i9 != 108) {
            if (i9 != 0) {
                xVar.getClass();
                return;
            }
            w y8 = xVar.y(i9);
            if (y8.m) {
                xVar.r(y8, false);
                return;
            }
            return;
        }
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j == null || !c0890j.m) {
            return;
        }
        c0890j.m = false;
        ArrayList arrayList = c0890j.f13505n;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z8) {
        o.l.a(this.f13585a, z8);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i9, View view, Menu menu) {
        p.l lVar = menu instanceof p.l ? (p.l) menu : null;
        if (i9 == 0 && lVar == null) {
            return false;
        }
        if (lVar != null) {
            lVar.f14824K = true;
        }
        boolean onPreparePanel = this.f13585a.onPreparePanel(i9, view, menu);
        if (lVar != null) {
            lVar.f14824K = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i9) {
        p.l lVar = this.f13589e.y(0).f13601h;
        if (lVar != null) {
            d(list, lVar, i9);
        } else {
            d(list, menu, i9);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return o.j.a(this.f13585a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f13585a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z8) {
        this.f13585a.onWindowFocusChanged(z8);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i9) {
        ViewGroup viewGroup;
        boolean z8 = false;
        int i10 = 1;
        x xVar = this.f13589e;
        xVar.getClass();
        if (i9 != 0) {
            return o.j.b(this.f13585a, callback, i9);
        }
        C0938V c0938v = new C0938V(xVar.f13656x, callback);
        AbstractC1019a abstractC1019a = xVar.f13618H;
        if (abstractC1019a != null) {
            abstractC1019a.a();
        }
        b5.m mVar = new b5.m(24, xVar, c0938v, z8);
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j != null) {
            C0889I c0889i = c0890j.f13503j;
            if (c0889i != null) {
                c0889i.a();
            }
            c0890j.f13497d.setHideOnContentScrollEnabled(false);
            c0890j.f13500g.e();
            C0889I c0889i2 = new C0889I(c0890j, c0890j.f13500g.getContext(), mVar);
            p.l lVar = c0889i2.f13489d;
            lVar.w();
            try {
                if (((C0938V) c0889i2.f13490e.f9451b).r(c0889i2, lVar)) {
                    c0890j.f13503j = c0889i2;
                    c0889i2.i();
                    c0890j.f13500g.c(c0889i2);
                    c0890j.H(true);
                } else {
                    c0889i2 = null;
                }
                xVar.f13618H = c0889i2;
            } finally {
                lVar.v();
            }
        }
        if (xVar.f13618H == null) {
            P p9 = xVar.f13622L;
            if (p9 != null) {
                p9.b();
            }
            AbstractC1019a abstractC1019a2 = xVar.f13618H;
            if (abstractC1019a2 != null) {
                abstractC1019a2.a();
            }
            if (xVar.f13619I == null) {
                boolean z9 = xVar.f13631V;
                Context context = xVar.f13656x;
                if (z9) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        o.c cVar = new o.c(context, 0);
                        cVar.getTheme().setTo(newTheme);
                        context = cVar;
                    }
                    xVar.f13619I = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    xVar.f13620J = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    xVar.f13620J.setContentView(xVar.f13619I);
                    xVar.f13620J.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    xVar.f13619I.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    xVar.f13620J.setHeight(-2);
                    xVar.f13621K = new n(xVar, i10);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) xVar.f13624N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        xVar.z();
                        C0890J c0890j2 = xVar.f13612B;
                        Context I8 = c0890j2 != null ? c0890j2.I() : null;
                        if (I8 != null) {
                            context = I8;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        xVar.f13619I = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (xVar.f13619I != null) {
                P p10 = xVar.f13622L;
                if (p10 != null) {
                    p10.b();
                }
                xVar.f13619I.e();
                Context context2 = xVar.f13619I.getContext();
                ActionBarContextView actionBarContextView = xVar.f13619I;
                o.d dVar = new o.d();
                dVar.f14443c = context2;
                dVar.f14444d = actionBarContextView;
                dVar.f14445e = mVar;
                p.l lVar2 = new p.l(actionBarContextView.getContext());
                lVar2.f14836y = 1;
                dVar.f14448u = lVar2;
                lVar2.f14829e = dVar;
                if (((C0938V) mVar.f9451b).r(dVar, lVar2)) {
                    dVar.i();
                    xVar.f13619I.c(dVar);
                    xVar.f13618H = dVar;
                    if (xVar.f13623M && (viewGroup = xVar.f13624N) != null && viewGroup.isLaidOut()) {
                        xVar.f13619I.setAlpha(0.0f);
                        P a2 = L.a(xVar.f13619I);
                        a2.a(1.0f);
                        xVar.f13622L = a2;
                        a2.d(new p(xVar, i10));
                    } else {
                        xVar.f13619I.setAlpha(1.0f);
                        xVar.f13619I.setVisibility(0);
                        if (xVar.f13619I.getParent() instanceof View) {
                            View view = (View) xVar.f13619I.getParent();
                            WeakHashMap weakHashMap = L.f6624a;
                            U.B.c(view);
                        }
                    }
                    if (xVar.f13620J != null) {
                        xVar.f13657y.getDecorView().post(xVar.f13621K);
                    }
                } else {
                    xVar.f13618H = null;
                }
            }
            xVar.H();
            xVar.f13618H = xVar.f13618H;
        }
        xVar.H();
        AbstractC1019a abstractC1019a3 = xVar.f13618H;
        if (abstractC1019a3 != null) {
            return c0938v.j(abstractC1019a3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f13585a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
