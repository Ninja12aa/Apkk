package k;

import I.AbstractC0057f;
import U.C0299y;
import U.InterfaceC0284i;
import U.L;
import U.P;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.EnumC0403n;
import androidx.lifecycle.InterfaceC0408t;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import j.AbstractC0847a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import o.AbstractC1019a;
import org.apache.tika.fork.ContentHandlerProxy;
import q.C1096C;
import q.C1098E;
import q.C1111f0;
import q.C1112g;
import q.C1120k;
import q.C1135s;
import q.C1137t;
import q.C1141v;
import q.C1145x;
import q.C1147y;
import q.InterfaceC1115h0;
import q.InterfaceC1117i0;
import q.O;
import q.W0;
import q.b1;
import q.g1;
import q.j1;
import x.C1432j;

/* loaded from: classes.dex */
public final class x extends m implements p.j, LayoutInflater.Factory2 {

    /* renamed from: u0, reason: collision with root package name */
    public static final C1432j f13608u0 = new C1432j(0);

    /* renamed from: v0, reason: collision with root package name */
    public static final int[] f13609v0 = {R.attr.windowBackground};

    /* renamed from: w0, reason: collision with root package name */
    public static final boolean f13610w0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A, reason: collision with root package name */
    public final Object f13611A;

    /* renamed from: B, reason: collision with root package name */
    public C0890J f13612B;

    /* renamed from: C, reason: collision with root package name */
    public o.h f13613C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f13614D;

    /* renamed from: E, reason: collision with root package name */
    public InterfaceC1115h0 f13615E;

    /* renamed from: F, reason: collision with root package name */
    public Y6.f f13616F;

    /* renamed from: G, reason: collision with root package name */
    public o f13617G;

    /* renamed from: H, reason: collision with root package name */
    public AbstractC1019a f13618H;

    /* renamed from: I, reason: collision with root package name */
    public ActionBarContextView f13619I;

    /* renamed from: J, reason: collision with root package name */
    public PopupWindow f13620J;

    /* renamed from: K, reason: collision with root package name */
    public n f13621K;

    /* renamed from: M, reason: collision with root package name */
    public boolean f13623M;

    /* renamed from: N, reason: collision with root package name */
    public ViewGroup f13624N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f13625O;
    public View P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f13626Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f13627R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f13628S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f13629T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f13630U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f13631V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f13632W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f13633X;

    /* renamed from: Y, reason: collision with root package name */
    public w[] f13634Y;

    /* renamed from: Z, reason: collision with root package name */
    public w f13635Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f13636a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f13637b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f13638c0;
    public boolean d0;

    /* renamed from: e0, reason: collision with root package name */
    public Configuration f13639e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f13640f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f13641g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f13642h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f13643i0;

    /* renamed from: j0, reason: collision with root package name */
    public u f13644j0;

    /* renamed from: k0, reason: collision with root package name */
    public u f13645k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f13646l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f13647m0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f13649o0;

    /* renamed from: p0, reason: collision with root package name */
    public Rect f13650p0;

    /* renamed from: q0, reason: collision with root package name */
    public Rect f13651q0;

    /* renamed from: r0, reason: collision with root package name */
    public C0883C f13652r0;

    /* renamed from: s0, reason: collision with root package name */
    public OnBackInvokedDispatcher f13653s0;

    /* renamed from: t0, reason: collision with root package name */
    public OnBackInvokedCallback f13654t0;

    /* renamed from: w, reason: collision with root package name */
    public final Object f13655w;

    /* renamed from: x, reason: collision with root package name */
    public final Context f13656x;

    /* renamed from: y, reason: collision with root package name */
    public Window f13657y;

    /* renamed from: z, reason: collision with root package name */
    public t f13658z;

    /* renamed from: L, reason: collision with root package name */
    public P f13622L = null;

    /* renamed from: n0, reason: collision with root package name */
    public final n f13648n0 = new n(this, 0);

    public x(Context context, Window window, InterfaceC0898h interfaceC0898h, Object obj) {
        AbstractActivityC0897g abstractActivityC0897g = null;
        this.f13640f0 = -100;
        this.f13656x = context;
        this.f13611A = interfaceC0898h;
        this.f13655w = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AbstractActivityC0897g)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        abstractActivityC0897g = (AbstractActivityC0897g) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (abstractActivityC0897g != null) {
                this.f13640f0 = ((x) abstractActivityC0897g.r()).f13640f0;
            }
        }
        if (this.f13640f0 == -100) {
            C1432j c1432j = f13608u0;
            Integer num = (Integer) c1432j.get(this.f13655w.getClass().getName());
            if (num != null) {
                this.f13640f0 = num.intValue();
                c1432j.remove(this.f13655w.getClass().getName());
            }
        }
        if (window != null) {
            n(window);
        }
        C1137t.d();
    }

    public static Q.d o(Context context) {
        Q.d dVar;
        Q.d dVar2;
        if (Build.VERSION.SDK_INT >= 33 || (dVar = m.f13573c) == null) {
            return null;
        }
        Q.d b9 = r.b(context.getApplicationContext().getResources().getConfiguration());
        Q.e eVar = dVar.f5373a;
        if (eVar.f5374a.isEmpty()) {
            dVar2 = Q.d.f5372b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i9 = 0;
            while (i9 < b9.f5373a.f5374a.size() + eVar.f5374a.size()) {
                Locale locale = i9 < eVar.f5374a.size() ? eVar.f5374a.get(i9) : b9.f5373a.f5374a.get(i9 - eVar.f5374a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i9++;
            }
            dVar2 = new Q.d(new Q.e(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return dVar2.f5373a.f5374a.isEmpty() ? b9 : dVar2;
    }

    public static Configuration s(Context context, int i9, Q.d dVar, Configuration configuration, boolean z8) {
        int i10 = i9 != 1 ? i9 != 2 ? z8 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i10 | (configuration2.uiMode & (-49));
        if (dVar != null) {
            r.d(configuration2, dVar);
        }
        return configuration2;
    }

    public final void A(int i9) {
        this.f13647m0 = (1 << i9) | this.f13647m0;
        if (this.f13646l0) {
            return;
        }
        View decorView = this.f13657y.getDecorView();
        n nVar = this.f13648n0;
        WeakHashMap weakHashMap = L.f6624a;
        decorView.postOnAnimation(nVar);
        this.f13646l0 = true;
    }

    public final int B(Context context, int i9) {
        if (i9 != -100) {
            if (i9 != -1) {
                if (i9 != 0) {
                    if (i9 != 1 && i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f13645k0 == null) {
                            this.f13645k0 = new u(this, context);
                        }
                        return this.f13645k0.j();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).j();
                }
            }
            return i9;
        }
        return -1;
    }

    public final boolean C() {
        InterfaceC1117i0 interfaceC1117i0;
        W0 w02;
        boolean z8 = this.f13636a0;
        this.f13636a0 = false;
        w y8 = y(0);
        if (!y8.m) {
            AbstractC1019a abstractC1019a = this.f13618H;
            if (abstractC1019a != null) {
                abstractC1019a.a();
                return true;
            }
            z();
            C0890J c0890j = this.f13612B;
            if (c0890j == null || (interfaceC1117i0 = c0890j.f13499f) == null || (w02 = ((b1) interfaceC1117i0).f15245a.f8738b0) == null || w02.f15224b == null) {
                return false;
            }
            W0 w03 = ((b1) interfaceC1117i0).f15245a.f8738b0;
            p.n nVar = w03 == null ? null : w03.f15224b;
            if (nVar != null) {
                nVar.collapseActionView();
            }
        } else if (!z8) {
            r(y8, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0175, code lost:
    
        if (r3.f14806f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0155, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(w wVar, KeyEvent keyEvent) {
        int i9;
        ViewGroup.LayoutParams layoutParams;
        if (wVar.m || this.d0) {
            return;
        }
        int i10 = wVar.f13594a;
        Context context = this.f13656x;
        if (i10 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f13657y.getCallback();
        if (callback != null && !callback.onMenuOpened(i10, wVar.f13601h)) {
            r(wVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !F(wVar, keyEvent)) {
            return;
        }
        v vVar = wVar.f13598e;
        if (vVar == null || wVar.f13605n) {
            if (vVar == null) {
                z();
                C0890J c0890j = this.f13612B;
                Context I8 = c0890j != null ? c0890j.I() : null;
                if (I8 != null) {
                    context = I8;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme newTheme = context.getResources().newTheme();
                newTheme.setTo(context.getTheme());
                newTheme.resolveAttribute(com.linn.datcel.R.attr.actionBarPopupTheme, typedValue, true);
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    newTheme.applyStyle(i11, true);
                }
                newTheme.resolveAttribute(com.linn.datcel.R.attr.panelMenuListTheme, typedValue, true);
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    newTheme.applyStyle(i12, true);
                } else {
                    newTheme.applyStyle(com.linn.datcel.R.style.Theme_AppCompat_CompactMenu, true);
                }
                o.c cVar = new o.c(context, 0);
                cVar.getTheme().setTo(newTheme);
                wVar.f13603j = cVar;
                TypedArray obtainStyledAttributes = cVar.obtainStyledAttributes(AbstractC0847a.f13285j);
                wVar.f13595b = obtainStyledAttributes.getResourceId(86, 0);
                wVar.f13597d = obtainStyledAttributes.getResourceId(1, 0);
                obtainStyledAttributes.recycle();
                wVar.f13598e = new v(this, wVar.f13603j);
                wVar.f13596c = 81;
            } else if (wVar.f13605n && vVar.getChildCount() > 0) {
                wVar.f13598e.removeAllViews();
            }
            View view = wVar.f13600g;
            if (view == null) {
                if (wVar.f13601h != null) {
                    if (this.f13617G == null) {
                        this.f13617G = new o(this);
                    }
                    o oVar = this.f13617G;
                    if (wVar.f13602i == null) {
                        p.h hVar = new p.h(wVar.f13603j);
                        wVar.f13602i = hVar;
                        hVar.f14805e = oVar;
                        p.l lVar = wVar.f13601h;
                        lVar.b(hVar, lVar.f14825a);
                    }
                    p.h hVar2 = wVar.f13602i;
                    v vVar2 = wVar.f13598e;
                    if (hVar2.f14804d == null) {
                        hVar2.f14804d = (ExpandedMenuView) hVar2.f14802b.inflate(com.linn.datcel.R.layout.abc_expanded_menu_layout, (ViewGroup) vVar2, false);
                        if (hVar2.f14806f == null) {
                            hVar2.f14806f = new p.g(hVar2);
                        }
                        hVar2.f14804d.setAdapter((ListAdapter) hVar2.f14806f);
                        hVar2.f14804d.setOnItemClickListener(hVar2);
                    }
                    ExpandedMenuView expandedMenuView = hVar2.f14804d;
                    wVar.f13599f = expandedMenuView;
                }
                wVar.f13605n = true;
                return;
            }
            wVar.f13599f = view;
            if (wVar.f13599f != null) {
                if (wVar.f13600g == null) {
                    p.h hVar3 = wVar.f13602i;
                    if (hVar3.f14806f == null) {
                        hVar3.f14806f = new p.g(hVar3);
                    }
                }
                ViewGroup.LayoutParams layoutParams2 = wVar.f13599f.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                wVar.f13598e.setBackgroundResource(wVar.f13595b);
                ViewParent parent = wVar.f13599f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(wVar.f13599f);
                }
                wVar.f13598e.addView(wVar.f13599f, layoutParams2);
                if (!wVar.f13599f.hasFocus()) {
                    wVar.f13599f.requestFocus();
                }
            }
            wVar.f13605n = true;
            return;
        }
        View view2 = wVar.f13600g;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null && layoutParams.width == -1) {
            i9 = -1;
            wVar.l = false;
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
            layoutParams3.gravity = wVar.f13596c;
            layoutParams3.windowAnimations = wVar.f13597d;
            windowManager.addView(wVar.f13598e, layoutParams3);
            wVar.m = true;
            if (i10 != 0) {
                H();
                return;
            }
            return;
        }
        i9 = -2;
        wVar.l = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
        layoutParams32.gravity = wVar.f13596c;
        layoutParams32.windowAnimations = wVar.f13597d;
        windowManager.addView(wVar.f13598e, layoutParams32);
        wVar.m = true;
        if (i10 != 0) {
        }
    }

    public final boolean E(w wVar, int i9, KeyEvent keyEvent) {
        p.l lVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((wVar.f13604k || F(wVar, keyEvent)) && (lVar = wVar.f13601h) != null) {
            return lVar.performShortcut(i9, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cd, code lost:
    
        if (r13.f13601h == null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(w wVar, KeyEvent keyEvent) {
        InterfaceC1115h0 interfaceC1115h0;
        InterfaceC1115h0 interfaceC1115h02;
        Resources.Theme theme;
        InterfaceC1115h0 interfaceC1115h03;
        InterfaceC1115h0 interfaceC1115h04;
        if (!this.d0) {
            if (wVar.f13604k) {
                return true;
            }
            w wVar2 = this.f13635Z;
            if (wVar2 != null && wVar2 != wVar) {
                r(wVar2, false);
            }
            Window.Callback callback = this.f13657y.getCallback();
            int i9 = wVar.f13594a;
            if (callback != null) {
                wVar.f13600g = callback.onCreatePanelView(i9);
            }
            boolean z8 = i9 == 0 || i9 == 108;
            if (z8 && (interfaceC1115h04 = this.f13615E) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1115h04;
                actionBarOverlayLayout.k();
                ((b1) actionBarOverlayLayout.f8632e).l = true;
            }
            if (wVar.f13600g == null) {
                p.l lVar = wVar.f13601h;
                if (lVar == null || wVar.f13606o) {
                    if (lVar == null) {
                        Context context = this.f13656x;
                        if ((i9 == 0 || i9 == 108) && this.f13615E != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme2 = context.getTheme();
                            theme2.resolveAttribute(com.linn.datcel.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                                theme.applyStyle(typedValue.resourceId, true);
                                theme.resolveAttribute(com.linn.datcel.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme2.resolveAttribute(com.linn.datcel.R.attr.actionBarWidgetTheme, typedValue, true);
                                theme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (theme == null) {
                                    theme = context.getResources().newTheme();
                                    theme.setTo(theme2);
                                }
                                theme.applyStyle(typedValue.resourceId, true);
                            }
                            if (theme != null) {
                                o.c cVar = new o.c(context, 0);
                                cVar.getTheme().setTo(theme);
                                context = cVar;
                            }
                        }
                        p.l lVar2 = new p.l(context);
                        lVar2.f14829e = this;
                        p.l lVar3 = wVar.f13601h;
                        if (lVar2 != lVar3) {
                            if (lVar3 != null) {
                                lVar3.r(wVar.f13602i);
                            }
                            wVar.f13601h = lVar2;
                            p.h hVar = wVar.f13602i;
                            if (hVar != null) {
                                lVar2.b(hVar, lVar2.f14825a);
                            }
                        }
                    }
                    if (z8 && (interfaceC1115h02 = this.f13615E) != null) {
                        if (this.f13616F == null) {
                            this.f13616F = new Y6.f(this, 18);
                        }
                        ((ActionBarOverlayLayout) interfaceC1115h02).l(wVar.f13601h, this.f13616F);
                    }
                    wVar.f13601h.w();
                    if (callback.onCreatePanelMenu(i9, wVar.f13601h)) {
                        wVar.f13606o = false;
                    } else {
                        p.l lVar4 = wVar.f13601h;
                        if (lVar4 != null) {
                            if (lVar4 != null) {
                                lVar4.r(wVar.f13602i);
                            }
                            wVar.f13601h = null;
                        }
                        if (z8 && (interfaceC1115h0 = this.f13615E) != null) {
                            ((ActionBarOverlayLayout) interfaceC1115h0).l(null, this.f13616F);
                        }
                    }
                }
                wVar.f13601h.w();
                Bundle bundle = wVar.f13607p;
                if (bundle != null) {
                    wVar.f13601h.s(bundle);
                    wVar.f13607p = null;
                }
                if (!callback.onPreparePanel(0, wVar.f13600g, wVar.f13601h)) {
                    if (z8 && (interfaceC1115h03 = this.f13615E) != null) {
                        ((ActionBarOverlayLayout) interfaceC1115h03).l(null, this.f13616F);
                    }
                    wVar.f13601h.v();
                    return false;
                }
                wVar.f13601h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                wVar.f13601h.v();
            }
            wVar.f13604k = true;
            wVar.l = false;
            this.f13635Z = wVar;
            return true;
        }
        return false;
    }

    public final void G() {
        if (this.f13623M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z8 = false;
            if (this.f13653s0 != null && (y(0).m || this.f13618H != null)) {
                z8 = true;
            }
            if (z8 && this.f13654t0 == null) {
                this.f13654t0 = s.b(this.f13653s0, this);
            } else {
                if (z8 || (onBackInvokedCallback = this.f13654t0) == null) {
                    return;
                }
                s.c(this.f13653s0, onBackInvokedCallback);
                this.f13654t0 = null;
            }
        }
    }

    @Override // k.m
    public final void a() {
        LayoutInflater from = LayoutInflater.from(this.f13656x);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof x) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // p.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(p.l lVar) {
        ActionMenuView actionMenuView;
        C1120k c1120k;
        C1120k c1120k2;
        C1120k c1120k3;
        InterfaceC1115h0 interfaceC1115h0 = this.f13615E;
        if (interfaceC1115h0 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1115h0;
            actionBarOverlayLayout.k();
            Toolbar toolbar = ((b1) actionBarOverlayLayout.f8632e).f15245a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f8735a) != null && actionMenuView.f8644F) {
                if (ViewConfiguration.get(this.f13656x).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f13615E;
                    actionBarOverlayLayout2.k();
                    ActionMenuView actionMenuView2 = ((b1) actionBarOverlayLayout2.f8632e).f15245a.f8735a;
                    if (actionMenuView2 != null) {
                        C1120k c1120k4 = actionMenuView2.f8645G;
                        if (c1120k4 != null) {
                            if (c1120k4.f15310H == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f13657y.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f13615E;
                actionBarOverlayLayout3.k();
                ActionMenuView actionMenuView3 = ((b1) actionBarOverlayLayout3.f8632e).f15245a.f8735a;
                if ((actionMenuView3 == null || (c1120k3 = actionMenuView3.f8645G) == null || !c1120k3.f()) ? false : true) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f13615E;
                    actionBarOverlayLayout4.k();
                    ActionMenuView actionMenuView4 = ((b1) actionBarOverlayLayout4.f8632e).f15245a.f8735a;
                    if (actionMenuView4 != null && (c1120k2 = actionMenuView4.f8645G) != null) {
                        c1120k2.c();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(108, y(0).f13601h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.f13646l0 && (1 & this.f13647m0) != 0) {
                    View decorView = this.f13657y.getDecorView();
                    n nVar = this.f13648n0;
                    decorView.removeCallbacks(nVar);
                    nVar.run();
                }
                w y8 = y(0);
                p.l lVar2 = y8.f13601h;
                if (lVar2 == null || y8.f13606o || !callback.onPreparePanel(0, y8.f13600g, lVar2)) {
                    return;
                }
                callback.onMenuOpened(108, y8.f13601h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f13615E;
                actionBarOverlayLayout5.k();
                ActionMenuView actionMenuView5 = ((b1) actionBarOverlayLayout5.f8632e).f15245a.f8735a;
                if (actionMenuView5 == null || (c1120k = actionMenuView5.f8645G) == null) {
                    return;
                }
                c1120k.l();
                return;
            }
        }
        w y9 = y(0);
        y9.f13605n = true;
        r(y9, false);
        D(y9, null);
    }

    @Override // k.m
    public final void d() {
        String str;
        this.f13637b0 = true;
        m(false, true);
        w();
        Object obj = this.f13655w;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = AbstractC0057f.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e9) {
                    throw new IllegalArgumentException(e9);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                C0890J c0890j = this.f13612B;
                if (c0890j == null) {
                    this.f13649o0 = true;
                } else {
                    c0890j.K(true);
                }
            }
            synchronized (m.f13578u) {
                m.f(this);
                m.f13577t.add(new WeakReference(this));
            }
        }
        this.f13639e0 = new Configuration(this.f13656x.getResources().getConfiguration());
        this.f13638c0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // k.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        u uVar;
        u uVar2;
        if (this.f13655w instanceof Activity) {
            synchronized (m.f13578u) {
                m.f(this);
            }
        }
        if (this.f13646l0) {
            this.f13657y.getDecorView().removeCallbacks(this.f13648n0);
        }
        this.d0 = true;
        if (this.f13640f0 != -100) {
            Object obj = this.f13655w;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f13608u0.put(this.f13655w.getClass().getName(), Integer.valueOf(this.f13640f0));
                uVar = this.f13644j0;
                if (uVar != null) {
                    uVar.d();
                }
                uVar2 = this.f13645k0;
                if (uVar2 == null) {
                    uVar2.d();
                    return;
                }
                return;
            }
        }
        f13608u0.remove(this.f13655w.getClass().getName());
        uVar = this.f13644j0;
        if (uVar != null) {
        }
        uVar2 = this.f13645k0;
        if (uVar2 == null) {
        }
    }

    @Override // p.j
    public final boolean g(p.l lVar, MenuItem menuItem) {
        w wVar;
        Window.Callback callback = this.f13657y.getCallback();
        if (callback != null && !this.d0) {
            p.l k2 = lVar.k();
            w[] wVarArr = this.f13634Y;
            int length = wVarArr != null ? wVarArr.length : 0;
            int i9 = 0;
            while (true) {
                if (i9 < length) {
                    wVar = wVarArr[i9];
                    if (wVar != null && wVar.f13601h == k2) {
                        break;
                    }
                    i9++;
                } else {
                    wVar = null;
                    break;
                }
            }
            if (wVar != null) {
                return callback.onMenuItemSelected(wVar.f13594a, menuItem);
            }
        }
        return false;
    }

    @Override // k.m
    public final boolean h(int i9) {
        if (i9 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i9 = 108;
        } else if (i9 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i9 = 109;
        }
        if (this.f13632W && i9 == 108) {
            return false;
        }
        if (this.f13628S && i9 == 1) {
            this.f13628S = false;
        }
        if (i9 == 1) {
            G();
            this.f13632W = true;
            return true;
        }
        if (i9 == 2) {
            G();
            this.f13626Q = true;
            return true;
        }
        if (i9 == 5) {
            G();
            this.f13627R = true;
            return true;
        }
        if (i9 == 10) {
            G();
            this.f13630U = true;
            return true;
        }
        if (i9 == 108) {
            G();
            this.f13628S = true;
            return true;
        }
        if (i9 != 109) {
            return this.f13657y.requestFeature(i9);
        }
        G();
        this.f13629T = true;
        return true;
    }

    @Override // k.m
    public final void i(int i9) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f13624N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f13656x).inflate(i9, viewGroup);
        this.f13658z.a(this.f13657y.getCallback());
    }

    @Override // k.m
    public final void j(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f13624N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f13658z.a(this.f13657y.getCallback());
    }

    @Override // k.m
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f13624N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f13658z.a(this.f13657y.getCallback());
    }

    @Override // k.m
    public final void l(CharSequence charSequence) {
        this.f13614D = charSequence;
        InterfaceC1115h0 interfaceC1115h0 = this.f13615E;
        if (interfaceC1115h0 != null) {
            interfaceC1115h0.setWindowTitle(charSequence);
            return;
        }
        C0890J c0890j = this.f13612B;
        if (c0890j == null) {
            TextView textView = this.f13625O;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        b1 b1Var = (b1) c0890j.f13499f;
        if (b1Var.f15251g) {
            return;
        }
        b1Var.f15252h = charSequence;
        if ((b1Var.f15246b & 8) != 0) {
            Toolbar toolbar = b1Var.f15245a;
            toolbar.setTitle(charSequence);
            if (b1Var.f15251g) {
                L.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(boolean z8, boolean z9) {
        int i9;
        Configuration configuration;
        Q.d b9;
        int i10;
        boolean z10;
        Object obj;
        Object obj2;
        Activity activity;
        if (this.d0) {
            return false;
        }
        int i11 = this.f13640f0;
        if (i11 == -100) {
            i11 = m.f13572b;
        }
        int i12 = i11;
        Context context = this.f13656x;
        int B8 = B(context, i12);
        int i13 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        Q.d o8 = i13 < 33 ? o(context) : null;
        if (!z9 && o8 != null) {
            o8 = r.b(context.getResources().getConfiguration());
        }
        Configuration s5 = s(context, B8, o8, null, false);
        boolean z11 = this.f13643i0;
        Object obj3 = this.f13655w;
        boolean z12 = true;
        if (!z11 && (obj3 instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i9 = 0;
                configuration = this.f13639e0;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                int i14 = configuration.uiMode & 48;
                int i15 = s5.uiMode & 48;
                Q.d b10 = r.b(configuration);
                b9 = o8 != null ? null : r.b(s5);
                i10 = i14 == i15 ? 512 : 0;
                if (b9 != null && !b10.equals(b9)) {
                    i10 |= 8196;
                }
                if (((~i9) & i10) != 0 && z8 && this.f13637b0 && ((f13610w0 || this.f13638c0) && (obj3 instanceof Activity))) {
                    activity = (Activity) obj3;
                    if (!activity.isChild()) {
                        int i16 = Build.VERSION.SDK_INT;
                        if (i16 >= 31 && (i10 & 8192) != 0) {
                            activity.getWindow().getDecorView().setLayoutDirection(s5.getLayoutDirection());
                        }
                        if (i16 >= 28) {
                            activity.recreate();
                        } else {
                            new Handler(activity.getMainLooper()).post(new A6.m(activity, 10));
                        }
                        z10 = true;
                        if (!z10 || i10 == 0) {
                            z12 = z10;
                        } else {
                            boolean z13 = (i9 & i10) == i10;
                            Resources resources = context.getResources();
                            Configuration configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i15;
                            if (b9 != null) {
                                r.d(configuration2, b9);
                            }
                            resources.updateConfiguration(configuration2, null);
                            int i17 = Build.VERSION.SDK_INT;
                            if (i17 < 26 && i17 < 28) {
                                if (!t2.c.f16204i) {
                                    try {
                                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                                        t2.c.f16203h = declaredField;
                                        declaredField.setAccessible(true);
                                    } catch (NoSuchFieldException e9) {
                                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e9);
                                    }
                                    t2.c.f16204i = true;
                                }
                                Field field = t2.c.f16203h;
                                if (field != null) {
                                    try {
                                        obj = field.get(resources);
                                    } catch (IllegalAccessException e10) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e10);
                                        obj = null;
                                    }
                                    if (obj != null) {
                                        if (!t2.c.f16198c) {
                                            try {
                                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                                t2.c.f16197b = declaredField2;
                                                declaredField2.setAccessible(true);
                                            } catch (NoSuchFieldException e11) {
                                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e11);
                                            }
                                            t2.c.f16198c = true;
                                        }
                                        Field field2 = t2.c.f16197b;
                                        if (field2 != null) {
                                            try {
                                                obj2 = field2.get(obj);
                                            } catch (IllegalAccessException e12) {
                                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e12);
                                            }
                                            if (obj2 != null) {
                                                if (!t2.c.f16200e) {
                                                    try {
                                                        t2.c.f16199d = Class.forName("android.content.res.ThemedResourceCache");
                                                    } catch (ClassNotFoundException e13) {
                                                        Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e13);
                                                    }
                                                    t2.c.f16200e = true;
                                                }
                                                Class cls = t2.c.f16199d;
                                                if (cls != null) {
                                                    if (!t2.c.f16202g) {
                                                        try {
                                                            Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                                            t2.c.f16201f = declaredField3;
                                                            declaredField3.setAccessible(true);
                                                        } catch (NoSuchFieldException e14) {
                                                            Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e14);
                                                        }
                                                        t2.c.f16202g = true;
                                                    }
                                                    Field field3 = t2.c.f16201f;
                                                    if (field3 != null) {
                                                        try {
                                                            longSparseArray = (LongSparseArray) field3.get(obj2);
                                                        } catch (IllegalAccessException e15) {
                                                            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e15);
                                                        }
                                                        if (longSparseArray != null) {
                                                            longSparseArray.clear();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj2 = null;
                                        if (obj2 != null) {
                                        }
                                    }
                                }
                            }
                            int i18 = this.f13641g0;
                            if (i18 != 0) {
                                context.setTheme(i18);
                                context.getTheme().applyStyle(this.f13641g0, true);
                            }
                            if (z13 && (obj3 instanceof Activity)) {
                                Activity activity2 = (Activity) obj3;
                                if (activity2 instanceof InterfaceC0408t) {
                                    if (((InterfaceC0408t) activity2).k().f9115c.compareTo(EnumC0403n.f9106c) >= 0) {
                                        activity2.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.f13638c0 && !this.d0) {
                                    activity2.onConfigurationChanged(configuration2);
                                }
                            }
                        }
                        if (z12 && (obj3 instanceof AbstractActivityC0897g)) {
                            if ((i10 & 512) != 0) {
                            }
                            if ((i10 & 4) != 0) {
                            }
                        }
                        if (b9 != null) {
                            r.c(r.b(context.getResources().getConfiguration()));
                        }
                        if (i12 == 0) {
                            x(context).q();
                        } else {
                            u uVar = this.f13644j0;
                            if (uVar != null) {
                                uVar.d();
                            }
                        }
                        if (i12 == 3) {
                            if (this.f13645k0 == null) {
                                this.f13645k0 = new u(this, context);
                            }
                            this.f13645k0.q();
                        } else {
                            u uVar2 = this.f13645k0;
                            if (uVar2 != null) {
                                uVar2.d();
                            }
                        }
                        return z12;
                    }
                }
                z10 = false;
                if (z10) {
                }
                z12 = z10;
                if (z12) {
                    if ((i10 & 512) != 0) {
                    }
                    if ((i10 & 4) != 0) {
                    }
                }
                if (b9 != null) {
                }
                if (i12 == 0) {
                }
                if (i12 == 3) {
                }
                return z12;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i13 >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f13642h0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e16) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e16);
                this.f13642h0 = 0;
            }
        }
        this.f13643i0 = true;
        i9 = this.f13642h0;
        configuration = this.f13639e0;
        if (configuration == null) {
        }
        int i142 = configuration.uiMode & 48;
        int i152 = s5.uiMode & 48;
        Q.d b102 = r.b(configuration);
        if (o8 != null) {
        }
        if (i142 == i152) {
        }
        if (b9 != null) {
            i10 |= 8196;
        }
        if (((~i9) & i10) != 0) {
            activity = (Activity) obj3;
            if (!activity.isChild()) {
            }
        }
        z10 = false;
        if (z10) {
        }
        z12 = z10;
        if (z12) {
        }
        if (b9 != null) {
        }
        if (i12 == 0) {
        }
        if (i12 == 3) {
        }
        return z12;
    }

    public final void n(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f13657y != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof t) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        t tVar = new t(this, callback);
        this.f13658z = tVar;
        window.setCallback(tVar);
        int[] iArr = f13609v0;
        Context context = this.f13656x;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            C1137t a2 = C1137t.a();
            synchronized (a2) {
                drawable = a2.f15377a.d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f13657y = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f13653s0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f13654t0) != null) {
            s.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f13654t0 = null;
        }
        Object obj = this.f13655w;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f13653s0 = s.a(activity);
                H();
            }
        }
        this.f13653s0 = null;
        H();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0112, code lost:
    
        if (r13.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c1096c;
        char c3 = 4;
        if (this.f13652r0 == null) {
            int[] iArr = AbstractC0847a.f13285j;
            Context context2 = this.f13656x;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = obtainStyledAttributes.getString(116);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.f13652r0 = new C0883C();
            } else {
                try {
                    this.f13652r0 = (C0883C) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f13652r0 = new C0883C();
                }
            }
        }
        C0883C c0883c = this.f13652r0;
        int i9 = g1.f15295a;
        c0883c.getClass();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13298y, 0, 0);
        int resourceId = obtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes2.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof o.c) && ((o.c) context).f14438a == resourceId)) ? context : new o.c(context, resourceId);
        str.getClass();
        View view2 = null;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                c1096c = new C1096C(cVar, attributeSet);
                break;
            case 1:
                c1096c = new C1135s(cVar, attributeSet);
                break;
            case 2:
                c1096c = new C1147y(cVar, attributeSet);
                break;
            case 3:
                c1096c = c0883c.e(cVar, attributeSet);
                break;
            case 4:
                c1096c = new C1145x(cVar, attributeSet, com.linn.datcel.R.attr.imageButtonStyle);
                break;
            case 5:
                c1096c = new C1098E(cVar, attributeSet);
                break;
            case 6:
                c1096c = new O(cVar, attributeSet);
                break;
            case 7:
                c1096c = c0883c.d(cVar, attributeSet);
                break;
            case '\b':
                c1096c = new C1111f0(cVar, attributeSet);
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                c1096c = new AppCompatImageView(cVar, attributeSet);
                break;
            case '\n':
                c1096c = c0883c.a(cVar, attributeSet);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                c1096c = c0883c.c(cVar, attributeSet);
                break;
            case '\f':
                c1096c = new C1141v(cVar, attributeSet);
                break;
            case '\r':
                c1096c = c0883c.b(cVar, attributeSet);
                break;
            default:
                c1096c = null;
                break;
        }
        if (c1096c == null && context != cVar) {
            Object[] objArr = c0883c.f13478a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = cVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i10 = 0;
                    while (true) {
                        String[] strArr = C0883C.f13476g;
                        if (i10 < 3) {
                            View f9 = c0883c.f(cVar, str, strArr[i10]);
                            if (f9 != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = f9;
                            } else {
                                i10++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View f10 = c0883c.f(cVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = f10;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            c1096c = view2;
        }
        if (c1096c != null) {
            Context context3 = c1096c.getContext();
            if ((context3 instanceof ContextWrapper) && c1096c.hasOnClickListeners()) {
                TypedArray obtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C0883C.f13472c);
                String string2 = obtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c1096c.setOnClickListener(new ViewOnClickListenerC0882B(c1096c, string2));
                }
                obtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes4 = cVar.obtainStyledAttributes(attributeSet, C0883C.f13473d);
                if (obtainStyledAttributes4.hasValue(0)) {
                    boolean z8 = obtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = L.f6624a;
                    new C0299y(com.linn.datcel.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).d(c1096c, Boolean.valueOf(z8));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = cVar.obtainStyledAttributes(attributeSet, C0883C.f13474e);
                if (obtainStyledAttributes5.hasValue(0)) {
                    L.n(c1096c, obtainStyledAttributes5.getString(0));
                }
                obtainStyledAttributes5.recycle();
                TypedArray obtainStyledAttributes6 = cVar.obtainStyledAttributes(attributeSet, C0883C.f13475f);
                if (obtainStyledAttributes6.hasValue(0)) {
                    boolean z9 = obtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = L.f6624a;
                    new C0299y(com.linn.datcel.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).d(c1096c, Boolean.valueOf(z9));
                }
                obtainStyledAttributes6.recycle();
            }
        }
        return c1096c;
    }

    public final void p(int i9, w wVar, p.l lVar) {
        if (lVar == null) {
            if (wVar == null && i9 >= 0) {
                w[] wVarArr = this.f13634Y;
                if (i9 < wVarArr.length) {
                    wVar = wVarArr[i9];
                }
            }
            if (wVar != null) {
                lVar = wVar.f13601h;
            }
        }
        if ((wVar == null || wVar.m) && !this.d0) {
            t tVar = this.f13658z;
            Window.Callback callback = this.f13657y.getCallback();
            tVar.getClass();
            try {
                tVar.f13588d = true;
                callback.onPanelClosed(i9, lVar);
            } finally {
                tVar.f13588d = false;
            }
        }
    }

    public final void q(p.l lVar) {
        C1120k c1120k;
        if (this.f13633X) {
            return;
        }
        this.f13633X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f13615E;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f8632e).f15245a.f8735a;
        if (actionMenuView != null && (c1120k = actionMenuView.f8645G) != null) {
            c1120k.c();
            C1112g c1112g = c1120k.f15309G;
            if (c1112g != null && c1112g.b()) {
                c1112g.f14889i.dismiss();
            }
        }
        Window.Callback callback = this.f13657y.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(108, lVar);
        }
        this.f13633X = false;
    }

    public final void r(w wVar, boolean z8) {
        v vVar;
        InterfaceC1115h0 interfaceC1115h0;
        C1120k c1120k;
        if (z8 && wVar.f13594a == 0 && (interfaceC1115h0 = this.f13615E) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1115h0;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f8632e).f15245a.f8735a;
            if (actionMenuView != null && (c1120k = actionMenuView.f8645G) != null && c1120k.f()) {
                q(wVar.f13601h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f13656x.getSystemService("window");
        if (windowManager != null && wVar.m && (vVar = wVar.f13598e) != null) {
            windowManager.removeView(vVar);
            if (z8) {
                p(wVar.f13594a, wVar, null);
            }
        }
        wVar.f13604k = false;
        wVar.l = false;
        wVar.m = false;
        wVar.f13599f = null;
        wVar.f13605n = true;
        if (this.f13635Z == wVar) {
            this.f13635Z = null;
        }
        if (wVar.f13594a == 0) {
            H();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00dc, code lost:
    
        if (r7.c() != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0102, code lost:
    
        if (r7.l() != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(KeyEvent keyEvent) {
        View decorView;
        boolean z8;
        boolean z9;
        ActionMenuView actionMenuView;
        C1120k c1120k;
        Object obj = this.f13655w;
        if ((!(obj instanceof InterfaceC0284i) && !(obj instanceof z)) || (decorView = this.f13657y.getDecorView()) == null || !D3.c.B(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                t tVar = this.f13658z;
                Window.Callback callback = this.f13657y.getCallback();
                tVar.getClass();
                try {
                    tVar.f13587c = true;
                } finally {
                    tVar.f13587c = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.f13636a0 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        w y8 = y(0);
                        if (!y8.m) {
                            F(y8, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f13618H == null) {
                        w y9 = y(0);
                        InterfaceC1115h0 interfaceC1115h0 = this.f13615E;
                        Context context = this.f13656x;
                        if (interfaceC1115h0 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1115h0;
                            actionBarOverlayLayout.k();
                            Toolbar toolbar = ((b1) actionBarOverlayLayout.f8632e).f15245a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f8735a) != null && actionMenuView.f8644F && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f13615E;
                                actionBarOverlayLayout2.k();
                                ActionMenuView actionMenuView2 = ((b1) actionBarOverlayLayout2.f8632e).f15245a.f8735a;
                                if (actionMenuView2 == null || (c1120k = actionMenuView2.f8645G) == null || !c1120k.f()) {
                                    if (!this.d0 && F(y9, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f13615E;
                                        actionBarOverlayLayout3.k();
                                        ActionMenuView actionMenuView3 = ((b1) actionBarOverlayLayout3.f8632e).f15245a.f8735a;
                                        if (actionMenuView3 != null) {
                                            C1120k c1120k2 = actionMenuView3.f8645G;
                                            if (c1120k2 != null) {
                                            }
                                        }
                                    }
                                    z8 = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f13615E;
                                    actionBarOverlayLayout4.k();
                                    ActionMenuView actionMenuView4 = ((b1) actionBarOverlayLayout4.f8632e).f15245a.f8735a;
                                    if (actionMenuView4 != null) {
                                        C1120k c1120k3 = actionMenuView4.f8645G;
                                        if (c1120k3 != null) {
                                        }
                                    }
                                    z8 = false;
                                }
                                if (z8) {
                                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        boolean z10 = y9.m;
                        if (z10 || y9.l) {
                            r(y9, true);
                            z8 = z10;
                            if (z8) {
                            }
                        } else {
                            if (y9.f13604k) {
                                if (y9.f13606o) {
                                    y9.f13604k = false;
                                    z9 = F(y9, keyEvent);
                                } else {
                                    z9 = true;
                                }
                                if (z9) {
                                    D(y9, keyEvent);
                                    z8 = true;
                                    if (z8) {
                                    }
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                        }
                    }
                }
                return false;
            }
            if (!C()) {
                return false;
            }
        }
        return true;
    }

    public final void u(int i9) {
        w y8 = y(i9);
        if (y8.f13601h != null) {
            Bundle bundle = new Bundle();
            y8.f13601h.t(bundle);
            if (bundle.size() > 0) {
                y8.f13607p = bundle;
            }
            y8.f13601h.w();
            y8.f13601h.clear();
        }
        y8.f13606o = true;
        y8.f13605n = true;
        if ((i9 == 108 || i9 == 0) && this.f13615E != null) {
            w y9 = y(0);
            y9.f13604k = false;
            F(y9, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        if (this.f13623M) {
            return;
        }
        int[] iArr = AbstractC0847a.f13285j;
        Context context = this.f13656x;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.f13631V = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        w();
        this.f13657y.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f13632W) {
            viewGroup = this.f13630U ? (ViewGroup) from.inflate(com.linn.datcel.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.linn.datcel.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f13631V) {
            viewGroup = (ViewGroup) from.inflate(com.linn.datcel.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f13629T = false;
            this.f13628S = false;
        } else if (this.f13628S) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.linn.datcel.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new o.c(context, typedValue.resourceId) : context).inflate(com.linn.datcel.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC1115h0 interfaceC1115h0 = (InterfaceC1115h0) viewGroup.findViewById(com.linn.datcel.R.id.decor_content_parent);
            this.f13615E = interfaceC1115h0;
            interfaceC1115h0.setWindowCallback(this.f13657y.getCallback());
            if (this.f13629T) {
                ((ActionBarOverlayLayout) this.f13615E).j(109);
            }
            if (this.f13626Q) {
                ((ActionBarOverlayLayout) this.f13615E).j(2);
            }
            if (this.f13627R) {
                ((ActionBarOverlayLayout) this.f13615E).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f13628S + ", windowActionBarOverlay: " + this.f13629T + ", android:windowIsFloating: " + this.f13631V + ", windowActionModeOverlay: " + this.f13630U + ", windowNoTitle: " + this.f13632W + " }");
        }
        o oVar = new o(this);
        WeakHashMap weakHashMap = L.f6624a;
        U.D.l(viewGroup, oVar);
        if (this.f13615E == null) {
            this.f13625O = (TextView) viewGroup.findViewById(com.linn.datcel.R.id.title);
        }
        boolean z8 = j1.f15300a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e9) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e9);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.linn.datcel.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f13657y.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f13657y.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new androidx.lifecycle.G(this, 16));
        this.f13624N = viewGroup;
        Object obj = this.f13655w;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f13614D;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC1115h0 interfaceC1115h02 = this.f13615E;
            if (interfaceC1115h02 != null) {
                interfaceC1115h02.setWindowTitle(title);
            } else {
                C0890J c0890j = this.f13612B;
                if (c0890j != null) {
                    b1 b1Var = (b1) c0890j.f13499f;
                    if (!b1Var.f15251g) {
                        b1Var.f15252h = title;
                        if ((b1Var.f15246b & 8) != 0) {
                            Toolbar toolbar = b1Var.f15245a;
                            toolbar.setTitle(title);
                            if (b1Var.f15251g) {
                                L.n(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f13625O;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f13624N.findViewById(R.id.content);
        View decorView = this.f13657y.getDecorView();
        contentFrameLayout2.f8665t.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f13623M = true;
        w y8 = y(0);
        if (this.d0 || y8.f13601h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.f13657y == null) {
            Object obj = this.f13655w;
            if (obj instanceof Activity) {
                n(((Activity) obj).getWindow());
            }
        }
        if (this.f13657y == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final E4.g x(Context context) {
        if (this.f13644j0 == null) {
            if (s3.k.f16019f == null) {
                Context applicationContext = context.getApplicationContext();
                s3.k.f16019f = new s3.k(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f13644j0 = new u(this, s3.k.f16019f);
        }
        return this.f13644j0;
    }

    public final w y(int i9) {
        w[] wVarArr = this.f13634Y;
        if (wVarArr == null || wVarArr.length <= i9) {
            w[] wVarArr2 = new w[i9 + 1];
            if (wVarArr != null) {
                System.arraycopy(wVarArr, 0, wVarArr2, 0, wVarArr.length);
            }
            this.f13634Y = wVarArr2;
            wVarArr = wVarArr2;
        }
        w wVar = wVarArr[i9];
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w();
        wVar2.f13594a = i9;
        wVar2.f13605n = false;
        wVarArr[i9] = wVar2;
        return wVar2;
    }

    public final void z() {
        v();
        if (this.f13628S && this.f13612B == null) {
            Object obj = this.f13655w;
            if (obj instanceof Activity) {
                this.f13612B = new C0890J((Activity) obj, this.f13629T);
            } else if (obj instanceof Dialog) {
                this.f13612B = new C0890J((Dialog) obj);
            }
            C0890J c0890j = this.f13612B;
            if (c0890j != null) {
                c0890j.K(this.f13649o0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
