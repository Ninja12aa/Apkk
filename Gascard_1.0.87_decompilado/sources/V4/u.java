package V4;

import O2.AbstractC0381w7;
import O2.L5;
import P5.AbstractC0603x;
import P5.C0598s;
import P5.S;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.provider.Settings;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d0.AbstractC0903b;
import f5.C0968I;
import f5.C0970K;
import f5.C0973N;
import f5.C0974O;
import f5.C0976Q;
import f5.C0987j;
import f5.EnumC0969J;
import f5.EnumC0975P;
import f5.EnumC0977S;
import g5.InterfaceC1012f;
import h5.C1039a;
import io.flutter.embedding.engine.FlutterJNI;
import j0.ExecutorC1354b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import p0.AbstractC1535a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u extends FrameLayout implements i5.a, F {

    /* renamed from: H, reason: collision with root package name */
    public boolean f4749H;

    /* renamed from: L, reason: collision with root package name */
    public final C0640n f4750L;

    /* renamed from: M, reason: collision with root package name */
    public final p f4751M;

    /* renamed from: Q, reason: collision with root package name */
    public C0638l f4752Q;

    /* renamed from: a0, reason: collision with root package name */
    public View f4753a0;

    /* renamed from: b0, reason: collision with root package name */
    public View f4754b0;

    /* renamed from: c0, reason: collision with root package name */
    public final HashSet f4755c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f4756d0;

    /* renamed from: e0, reason: collision with root package name */
    public W4.c f4757e0;

    /* renamed from: f0, reason: collision with root package name */
    public final HashSet f4758f0;

    /* renamed from: g0, reason: collision with root package name */
    public V0.a f4759g0;
    public io.flutter.plugin.editing.l h0;

    /* renamed from: i0, reason: collision with root package name */
    public io.flutter.plugin.editing.i f4760i0;

    /* renamed from: j0, reason: collision with root package name */
    public C1039a f4761j0;

    /* renamed from: k0, reason: collision with root package name */
    public C1567k f4762k0;

    /* renamed from: l0, reason: collision with root package name */
    public C0627a f4763l0;

    /* renamed from: m0, reason: collision with root package name */
    public io.flutter.view.k f4764m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextServicesManager f4765n0;

    /* renamed from: o0, reason: collision with root package name */
    public Q3.c f4766o0;

    /* renamed from: p0, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.k f4767p0;

    /* renamed from: q0, reason: collision with root package name */
    public final Q3.c f4768q0;

    /* renamed from: r0, reason: collision with root package name */
    public final q f4769r0;

    /* renamed from: s0, reason: collision with root package name */
    public final r f4770s0;
    public final C0631e t0;

    /* renamed from: u0, reason: collision with root package name */
    public G.c f4771u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f4772v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f4773w0;

    /* renamed from: x0, reason: collision with root package name */
    public v f4774x0;

    /* JADX WARN: Type inference failed for: r3v9, types: [V4.v, java.lang.Object] */
    public u(AbstractActivityC0630d abstractActivityC0630d, C0640n c0640n) {
        super(abstractActivityC0630d, null);
        this.f4749H = false;
        this.f4755c0 = new HashSet();
        this.f4758f0 = new HashSet();
        this.f4767p0 = new io.flutter.embedding.engine.renderer.k();
        this.f4768q0 = new Q3.c(20, this);
        this.f4769r0 = new q(this, new Handler(Looper.getMainLooper()));
        this.f4770s0 = new r(this);
        this.t0 = new C0631e(1, this);
        this.f4774x0 = new Object();
        this.f4750L = c0640n;
        this.f4753a0 = c0640n;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View, io.flutter.embedding.engine.renderer.o] */
    public final void a() {
        Objects.toString(this.f4757e0);
        if (!c()) {
            return;
        }
        Iterator it = this.f4758f0.iterator();
        if (!it.hasNext()) {
            getContext().getContentResolver().unregisterContentObserver(this.f4769r0);
            io.flutter.plugin.platform.u uVar = this.f4757e0.f4944s;
            SparseArray sparseArray = uVar.f7974e0;
            SparseArray sparseArray2 = uVar.f7975f0;
            SparseArray sparseArray3 = uVar.h0;
            for (int i6 = 0; i6 < sparseArray3.size(); i6++) {
                uVar.f7966Q.removeView((io.flutter.plugin.platform.l) sparseArray3.valueAt(i6));
            }
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                uVar.f7966Q.removeView((b5.b) sparseArray2.valueAt(i7));
            }
            uVar.d();
            SparseArray sparseArray4 = uVar.f7976g0;
            if (uVar.f7966Q == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                for (int i8 = 0; i8 < sparseArray4.size(); i8++) {
                    uVar.f7966Q.removeView((View) sparseArray4.valueAt(i8));
                }
                sparseArray4.clear();
            }
            uVar.f7966Q = null;
            uVar.f7978j0 = false;
            for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                ((io.flutter.plugin.platform.j) sparseArray.valueAt(i9)).getClass();
            }
            io.flutter.plugin.platform.t tVar = this.f4757e0.f4945t;
            SparseArray sparseArray5 = tVar.f7954b0;
            SparseArray sparseArray6 = tVar.f7955c0;
            for (int i10 = 0; i10 < sparseArray6.size(); i10++) {
                tVar.f7949Q.removeView((b5.b) sparseArray6.valueAt(i10));
            }
            Surface surface = tVar.f7959g0;
            if (surface != null) {
                surface.release();
                tVar.f7959g0 = null;
                tVar.h0 = null;
            }
            tVar.f7949Q = null;
            for (int i11 = 0; i11 < sparseArray5.size(); i11++) {
                ((io.flutter.plugin.platform.j) sparseArray5.valueAt(i11)).getClass();
            }
            this.f4757e0.f4944s.y();
            this.f4757e0.f4945t.y();
            io.flutter.view.k kVar = this.f4764m0;
            kVar.f8447u = true;
            kVar.f8432e.y();
            kVar.f8445s = null;
            AccessibilityManager accessibilityManager = kVar.f8430c;
            accessibilityManager.removeAccessibilityStateChangeListener(kVar.f8448v);
            accessibilityManager.removeTouchExplorationStateChangeListener(kVar.f8449w);
            kVar.f8433f.unregisterContentObserver(kVar.f8450x);
            e3.m mVar = kVar.f8429b;
            mVar.f7336L = null;
            ((FlutterJNI) mVar.f7338Q).setAccessibilityDelegate(null);
            this.f4764m0 = null;
            this.h0.f7866b.restartInput(this);
            this.h0.e();
            int size = ((HashSet) this.f4762k0.f12439M).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.i iVar = this.f4760i0;
            if (iVar != null) {
                iVar.f7853a.f35L = null;
                SpellCheckerSession spellCheckerSession = iVar.f7855c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            V0.a aVar = this.f4759g0;
            if (aVar != null) {
                ((C0987j) aVar.f4559M).f7547a = null;
            }
            io.flutter.embedding.engine.renderer.l lVar = this.f4757e0.f4928b;
            this.f4756d0 = false;
            lVar.g(this.t0);
            FlutterJNI flutterJNI = lVar.f7794a;
            if (this.f4749H) {
                flutterJNI.removeResizingFlutterUiListener(this.f4770s0);
            }
            lVar.j();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.f4754b0;
            if (view != null && this.f4753a0 == this.f4752Q) {
                this.f4753a0 = view;
            }
            this.f4753a0.a();
            C0638l c0638l = this.f4752Q;
            if (c0638l != null) {
                c0638l.f4724H.close();
                removeView(this.f4752Q);
                this.f4752Q = null;
            }
            this.f4754b0 = null;
            this.f4757e0 = null;
            return;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        io.flutter.plugin.editing.l lVar = this.h0;
        if (lVar != null) {
            lVar.c(sparseArray);
        }
    }

    public final void b() {
        C0640n c0640n = this.f4750L;
        if (c0640n != null) {
            addView(c0640n);
        } else {
            p pVar = this.f4751M;
            if (pVar != null) {
                addView(pVar);
            } else {
                addView(this.f4752Q);
            }
        }
        this.f4749H = L5.a(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.o] */
    public final boolean c() {
        W4.c cVar = this.f4757e0;
        if (cVar != null && cVar.f4928b == this.f4753a0.getAttachedRenderer()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        W4.c cVar = this.f4757e0;
        if (cVar != null) {
            HashMap hashMap = cVar.f4944s.f7973d0;
            if (view == null || !hashMap.containsKey(view.getContext())) {
                return false;
            }
            View view2 = (View) hashMap.get(view.getContext());
            if (view2 == view) {
                return true;
            }
            return view2.checkInputConnectionProxy(view);
        }
        return super.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        EnumC0969J enumC0969J;
        boolean z3;
        O3.y yVar;
        HashMap hashMap;
        boolean z4;
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            enumC0969J = EnumC0969J.dark;
        } else {
            enumC0969J = EnumC0969J.light;
        }
        TextServicesManager textServicesManager = this.f4765n0;
        boolean z6 = false;
        if (textServicesManager != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                Iterator<SpellCheckerInfo> it = textServicesManager.getEnabledSpellCheckerInfos().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().getPackageName().equals("com.google.android.inputmethod.latin")) {
                            z4 = true;
                            break;
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                }
                if (this.f4765n0.isSpellCheckerEnabled()) {
                }
            }
            z3 = true;
            C0970K c0970k = this.f4757e0.f4940o;
            c0970k.getClass();
            yVar = c0970k.f7514b;
            hashMap = new HashMap();
            hashMap.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            hashMap.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z3));
            if (Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1) {
                z6 = true;
            }
            hashMap.put("brieflyShowPassword", Boolean.valueOf(z6));
            hashMap.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
            hashMap.put("platformBrightness", enumC0969J.name);
            Objects.toString(hashMap.get("textScaleFactor"));
            Objects.toString(hashMap.get("alwaysUse24HourFormat"));
            Objects.toString(hashMap.get("platformBrightness"));
            V0.a aVar = null;
            if (Build.VERSION.SDK_INT < 34 && displayMetrics != null) {
                C0968I c0968i = new C0968I(displayMetrics);
                e3.m mVar = c0970k.f7513a;
                ((ConcurrentLinkedQueue) mVar.f7337M).add(c0968i);
                C0968I c0968i2 = (C0968I) mVar.f7336L;
                mVar.f7336L = c0968i;
                if (c0968i2 != null) {
                    aVar = new V0.a(mVar, c0968i2, 14, false);
                }
                hashMap.put("configurationId", Integer.valueOf(c0968i.f7511a));
                yVar.H(hashMap, aVar);
                return;
            }
            yVar.H(hashMap, null);
        }
        z3 = false;
        C0970K c0970k2 = this.f4757e0.f4940o;
        c0970k2.getClass();
        yVar = c0970k2.f7514b;
        hashMap = new HashMap();
        hashMap.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
        hashMap.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z3));
        if (Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1) {
        }
        hashMap.put("brieflyShowPassword", Boolean.valueOf(z6));
        hashMap.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        hashMap.put("platformBrightness", enumC0969J.name);
        Objects.toString(hashMap.get("textScaleFactor"));
        Objects.toString(hashMap.get("alwaysUse24HourFormat"));
        Objects.toString(hashMap.get("platformBrightness"));
        V0.a aVar2 = null;
        if (Build.VERSION.SDK_INT < 34) {
        }
        yVar.H(hashMap, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        if ((c() && this.f4762k0.z(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.k kVar = this.f4767p0;
        kVar.f7769a = f2;
        kVar.f7787t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.l lVar = this.f4757e0.f4928b;
        lVar.getClass();
        int i6 = kVar.f7770b;
        ArrayList arrayList = kVar.f7793z;
        ArrayList arrayList2 = kVar.f7792y;
        if (i6 == 0) {
            int i7 = kVar.f7772d;
            int i8 = kVar.f7773e;
            if (i7 <= 0 && i8 <= 0) {
                return;
            }
        } else {
            int i9 = kVar.f7771c;
            if (i9 == 0) {
                int i10 = kVar.f7774f;
                int i11 = kVar.f7775g;
                if (i10 <= 0 && i11 <= 0) {
                    return;
                }
            } else if (i6 <= 0 || i9 <= 0 || kVar.f7769a <= 0.0f) {
                return;
            }
        }
        arrayList2.size();
        arrayList.size();
        int size = arrayList.size() + arrayList2.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i12);
            int i13 = i12 * 4;
            Rect rect = aVar.f7749a;
            iArr[i13] = rect.left;
            iArr[i13 + 1] = rect.top;
            iArr[i13 + 2] = rect.right;
            iArr[i13 + 3] = rect.bottom;
            iArr2[i12] = aVar.f7750b.encodedValue;
            iArr3[i12] = aVar.f7751c.encodedValue;
        }
        int size2 = arrayList2.size() * 4;
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList.get(i14);
            int i15 = (i14 * 4) + size2;
            Rect rect2 = aVar2.f7749a;
            iArr[i15] = rect2.left;
            iArr[i15 + 1] = rect2.top;
            iArr[i15 + 2] = rect2.right;
            iArr[i15 + 3] = rect2.bottom;
            iArr2[arrayList2.size() + i14] = aVar2.f7750b.encodedValue;
            iArr3[arrayList2.size() + i14] = aVar2.f7751c.encodedValue;
        }
        lVar.f7794a.setViewportMetrics(kVar.f7769a, kVar.f7770b, kVar.f7771c, kVar.f7776h, kVar.f7777i, kVar.j, kVar.f7778k, kVar.f7779l, kVar.f7780m, kVar.f7781n, kVar.f7782o, kVar.f7783p, kVar.f7784q, kVar.f7785r, kVar.f7786s, kVar.f7787t, iArr, iArr2, iArr3, kVar.f7772d, kVar.f7773e, kVar.f7774f, kVar.f7775g, kVar.f7788u, kVar.f7789v, kVar.f7790w, kVar.f7791x);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.k kVar = this.f4764m0;
        if (kVar != null && kVar.f8430c.isEnabled()) {
            return this.f4764m0;
        }
        return null;
    }

    public W4.c getAttachedFlutterEngine() {
        return this.f4757e0;
    }

    public InterfaceC1012f getBinaryMessenger() {
        return this.f4757e0.f4929c;
    }

    public C0638l getCurrentImageSurface() {
        return this.f4752Q;
    }

    public io.flutter.embedding.engine.renderer.k getViewportMetrics() {
        return this.f4767p0;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        double d6;
        int i8;
        int i9;
        int systemWindowInsetBottom;
        int systemWindowInsetBottom2;
        int i10;
        int i11;
        int i12;
        DisplayCutout displayCutout;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i33 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.k kVar = this.f4767p0;
        if (i33 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            i29 = systemGestureInsets.top;
            kVar.f7783p = i29;
            i30 = systemGestureInsets.right;
            kVar.f7784q = i30;
            i31 = systemGestureInsets.bottom;
            kVar.f7785r = i31;
            i32 = systemGestureInsets.left;
            kVar.f7786s = i32;
        }
        int i34 = 0;
        if ((getWindowSystemUiVisibility() & 4) == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((getWindowSystemUiVisibility() & 2) == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (i33 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            i13 = insets.top;
            kVar.f7776h = i13;
            i14 = insets.right;
            kVar.f7777i = i14;
            i15 = insets.bottom;
            kVar.j = i15;
            i16 = insets.left;
            kVar.f7778k = i16;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            i17 = insets2.top;
            kVar.f7779l = i17;
            i18 = insets2.right;
            kVar.f7780m = i18;
            i19 = insets2.bottom;
            kVar.f7781n = i19;
            i20 = insets2.left;
            kVar.f7782o = i20;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            i21 = insets3.top;
            kVar.f7783p = i21;
            i22 = insets3.right;
            kVar.f7784q = i22;
            i23 = insets3.bottom;
            kVar.f7785r = i23;
            i24 = insets3.left;
            kVar.f7786s = i24;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                Insets waterfallInsets = displayCutout2.getWaterfallInsets();
                int i35 = kVar.f7776h;
                i25 = waterfallInsets.top;
                kVar.f7776h = Math.max(Math.max(i35, i25), displayCutout2.getSafeInsetTop());
                int i36 = kVar.f7777i;
                i26 = waterfallInsets.right;
                kVar.f7777i = Math.max(Math.max(i36, i26), displayCutout2.getSafeInsetRight());
                int i37 = kVar.j;
                i27 = waterfallInsets.bottom;
                kVar.j = Math.max(Math.max(i37, i27), displayCutout2.getSafeInsetBottom());
                int i38 = kVar.f7778k;
                i28 = waterfallInsets.left;
                kVar.f7778k = Math.max(Math.max(i38, i28), displayCutout2.getSafeInsetLeft());
            }
        } else {
            t tVar = t.NONE;
            if (!z4) {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation == 2) {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        tVar = t.RIGHT;
                    } else if (rotation == 3) {
                        tVar = t.LEFT;
                    } else if (rotation == 0 || rotation == 2) {
                        tVar = t.BOTH;
                    }
                }
            }
            if (z3) {
                i6 = windowInsets.getSystemWindowInsetTop();
            } else {
                i6 = 0;
            }
            kVar.f7776h = i6;
            if (tVar != t.RIGHT && tVar != t.BOTH) {
                i7 = windowInsets.getSystemWindowInsetRight();
            } else {
                i7 = 0;
            }
            kVar.f7777i = i7;
            if (z4) {
                d6 = 0.18d;
                if (windowInsets.getSystemWindowInsetBottom() < getRootView().getHeight() * 0.18d) {
                    systemWindowInsetBottom2 = 0;
                } else {
                    systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
                }
                if (systemWindowInsetBottom2 == 0) {
                    i8 = windowInsets.getSystemWindowInsetBottom();
                    kVar.j = i8;
                    if (tVar == t.LEFT && tVar != t.BOTH) {
                        i9 = windowInsets.getSystemWindowInsetLeft();
                    } else {
                        i9 = 0;
                    }
                    kVar.f7778k = i9;
                    kVar.f7779l = 0;
                    kVar.f7780m = 0;
                    if (windowInsets.getSystemWindowInsetBottom() >= getRootView().getHeight() * d6) {
                        systemWindowInsetBottom = 0;
                    } else {
                        systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    }
                    kVar.f7781n = systemWindowInsetBottom;
                    kVar.f7782o = 0;
                }
            } else {
                d6 = 0.18d;
            }
            i8 = 0;
            kVar.j = i8;
            if (tVar == t.LEFT) {
            }
            i9 = 0;
            kVar.f7778k = i9;
            kVar.f7779l = 0;
            kVar.f7780m = 0;
            if (windowInsets.getSystemWindowInsetBottom() >= getRootView().getHeight() * d6) {
            }
            kVar.f7781n = systemWindowInsetBottom;
            kVar.f7782o = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i33 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                rect.toString();
                arrayList.add(new io.flutter.embedding.engine.renderer.a(rect, io.flutter.embedding.engine.renderer.c.CUTOUT, io.flutter.embedding.engine.renderer.b.UNKNOWN));
            }
        }
        ArrayList arrayList2 = kVar.f7793z;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        int i39 = Build.VERSION.SDK_INT;
        if (i39 >= 35) {
            v vVar = this.f4774x0;
            Context context2 = getContext();
            vVar.getClass();
            v.a(context2, kVar);
        }
        if (i39 >= 31) {
            RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
            RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(1);
            RoundedCorner roundedCorner3 = windowInsets.getRoundedCorner(2);
            RoundedCorner roundedCorner4 = windowInsets.getRoundedCorner(3);
            if (roundedCorner != null) {
                i10 = roundedCorner.getRadius();
            } else {
                i10 = 0;
            }
            kVar.f7788u = i10;
            if (roundedCorner2 != null) {
                i11 = roundedCorner2.getRadius();
            } else {
                i11 = 0;
            }
            kVar.f7789v = i11;
            if (roundedCorner3 != null) {
                i12 = roundedCorner3.getRadius();
            } else {
                i12 = 0;
            }
            kVar.f7790w = i12;
            if (roundedCorner4 != null) {
                i34 = roundedCorner4.getRadius();
            }
            kVar.f7791x = i34;
        }
        e();
        return onApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Q3.c cVar;
        Executor executorC1354b;
        super.onAttachedToWindow();
        v5.e eVar = null;
        try {
            W0.g gVar = W0.h.f4806R;
            Context context = getContext();
            gVar.getClass();
            cVar = new Q3.c(21, new V0.a(W0.g.a(context)));
        } catch (NoClassDefFoundError unused) {
            cVar = null;
        }
        this.f4766o0 = cVar;
        Activity b6 = AbstractC0381w7.b(getContext());
        Q3.c cVar2 = this.f4766o0;
        if (cVar2 != null && b6 != null) {
            int i6 = 3;
            this.f4771u0 = new G.c(3, this);
            Context context2 = getContext();
            if (Build.VERSION.SDK_INT >= 28) {
                executorC1354b = AbstractC0903b.a(context2);
            } else {
                executorC1354b = new ExecutorC1354b(new Handler(context2.getMainLooper()), 0);
            }
            G.c cVar3 = this.f4771u0;
            V0.a aVar = (V0.a) cVar2.f3867L;
            G5.i.f("executor", executorC1354b);
            G5.i.f("consumer", cVar3);
            io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) aVar.f4559M;
            W0.b bVar2 = (W0.b) aVar.f4558L;
            bVar2.getClass();
            T5.c cVar4 = new T5.c(bVar2, b6, eVar, 1);
            R5.a aVar2 = R5.a.SUSPEND;
            v5.k kVar = v5.k.f13850H;
            S5.c cVar5 = new S5.c(cVar4, kVar, -2, aVar2);
            W5.f fVar = P5.E.f3751a;
            Q5.c cVar6 = U5.o.f4526a;
            if (cVar6.c(C0598s.f3816L) == null) {
                Object obj = cVar5;
                if (!cVar6.equals(kVar)) {
                    obj = T5.j.a(cVar5, cVar6, 0, null, 6);
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f9934M;
                ReentrantLock reentrantLock = (ReentrantLock) bVar.f9933L;
                reentrantLock.lock();
                try {
                    if (linkedHashMap.get(cVar3) == null) {
                        linkedHashMap.put(cVar3, AbstractC0603x.h(AbstractC0603x.a(new P5.M(executorC1354b)), new T5.d(obj, cVar3, eVar, i6)));
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            }
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + cVar6).toString());
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f4757e0 != null) {
            this.f4761j0.c(configuration);
            d();
            AbstractC0381w7.a(getContext(), this.f4757e0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i6;
        int i7;
        int i8;
        if (!c()) {
            return super.onCreateInputConnection(editorInfo);
        }
        io.flutter.plugin.editing.l lVar = this.h0;
        C1567k c1567k = this.f4762k0;
        D3.b bVar = lVar.f7869e;
        io.flutter.plugin.editing.k kVar = (io.flutter.plugin.editing.k) bVar.f748b;
        if (kVar == io.flutter.plugin.editing.k.NO_TARGET) {
            lVar.j = null;
            return null;
        }
        if (kVar == io.flutter.plugin.editing.k.PHYSICAL_DISPLAY_PLATFORM_VIEW) {
            return null;
        }
        if (kVar == io.flutter.plugin.editing.k.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
            if (lVar.f7879p) {
                return lVar.j;
            }
            InputConnection onCreateInputConnection = lVar.f7874k.s(bVar.f747a).onCreateInputConnection(editorInfo);
            lVar.j = onCreateInputConnection;
            return onCreateInputConnection;
        }
        C0973N c0973n = lVar.f7870f;
        C0974O c0974o = c0973n.f7523g;
        boolean z3 = c0973n.f7517a;
        boolean z4 = c0973n.f7518b;
        boolean z6 = c0973n.f7519c;
        boolean z7 = c0973n.f7520d;
        EnumC0975P enumC0975P = c0973n.f7522f;
        EnumC0977S enumC0977S = c0974o.f7529a;
        if (enumC0977S == EnumC0977S.DATETIME) {
            i6 = 4;
        } else if (enumC0977S == EnumC0977S.NUMBER) {
            if (c0974o.f7530b) {
                i8 = 4098;
            } else {
                i8 = 2;
            }
            if (c0974o.f7531c) {
                i6 = i8 | 8192;
            } else {
                i6 = i8;
            }
        } else if (enumC0977S == EnumC0977S.PHONE) {
            i6 = 3;
        } else if (enumC0977S == EnumC0977S.NONE) {
            i6 = 0;
        } else {
            if (enumC0977S == EnumC0977S.MULTILINE) {
                i6 = 131073;
            } else if (enumC0977S != EnumC0977S.EMAIL_ADDRESS && enumC0977S != EnumC0977S.TWITTER) {
                if (enumC0977S != EnumC0977S.URL && enumC0977S != EnumC0977S.WEB_SEARCH) {
                    if (enumC0977S == EnumC0977S.VISIBLE_PASSWORD) {
                        i6 = 145;
                    } else if (enumC0977S == EnumC0977S.NAME) {
                        i6 = 97;
                    } else if (enumC0977S == EnumC0977S.POSTAL_ADDRESS) {
                        i6 = 113;
                    } else {
                        i6 = 1;
                    }
                } else {
                    i6 = 17;
                }
            } else {
                i6 = 33;
            }
            if (z3) {
                i7 = 524416;
            } else {
                if (z4) {
                    i6 |= RecognitionOptions.TEZ_CODE;
                }
                if (!z6) {
                    i7 = 524432;
                }
                if (enumC0975P != EnumC0975P.CHARACTERS) {
                    i6 |= RecognitionOptions.AZTEC;
                } else if (enumC0975P == EnumC0975P.WORDS) {
                    i6 |= 8192;
                } else if (enumC0975P == EnumC0975P.SENTENCES) {
                    i6 |= 16384;
                }
            }
            i6 |= i7;
            if (enumC0975P != EnumC0975P.CHARACTERS) {
            }
        }
        editorInfo.inputType = i6;
        editorInfo.imeOptions = 33554432;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && !z7) {
            editorInfo.imeOptions = 50331648;
        }
        int intValue = c0973n.f7524h.intValue();
        C0973N c0973n2 = lVar.f7870f;
        String str = c0973n2.f7525i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = intValue;
        }
        editorInfo.imeOptions = intValue | editorInfo.imeOptions;
        if (c0973n2.f7528m != null) {
            editorInfo.hintLocales = new LocaleList(lVar.f7870f.f7528m);
        }
        String[] strArr = lVar.f7870f.f7526k;
        if (strArr != null) {
            p0.b.a(editorInfo, strArr);
        }
        if (i9 >= 34) {
            if (i9 >= 35) {
                AbstractC1535a.b(editorInfo);
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        io.flutter.plugin.editing.d dVar = new io.flutter.plugin.editing.d(this, lVar.f7869e.f747a, lVar.f7868d, c1567k, lVar.f7872h, editorInfo);
        io.flutter.plugin.editing.g gVar = lVar.f7872h;
        gVar.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(gVar);
        io.flutter.plugin.editing.g gVar2 = lVar.f7872h;
        gVar2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(gVar2);
        lVar.j = dVar;
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        G.c cVar;
        Q3.c cVar2 = this.f4766o0;
        if (cVar2 != null && (cVar = this.f4771u0) != null) {
            io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) ((V0.a) cVar2.f3867L).f4559M;
            LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f9934M;
            ReentrantLock reentrantLock = (ReentrantLock) bVar.f9933L;
            reentrantLock.lock();
            try {
                S s6 = (S) linkedHashMap.get(cVar);
                if (s6 != null) {
                    s6.b(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f4771u0 = null;
        this.f4766o0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z3;
        if (c()) {
            C0627a c0627a = this.f4763l0;
            Context context = getContext();
            c0627a.getClass();
            boolean isFromSource = motionEvent.isFromSource(2);
            if (motionEvent.getActionMasked() != 7 && motionEvent.getActionMasked() != 8) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (isFromSource && z3) {
                int b6 = C0627a.b(motionEvent.getActionMasked());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0627a.a(motionEvent, motionEvent.getActionIndex(), b6, 0, C0627a.f4693f, allocateDirect, context);
                if (allocateDirect.position() % 288 == 0) {
                    c0627a.f4694a.f7794a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
                    return true;
                }
                throw new AssertionError("Packet position is not on field boundary.");
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onHoverEvent(motionEvent);
        }
        return this.f4764m0.f(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        this.f4772v0 = View.MeasureSpec.getMode(i6);
        this.f4773w0 = View.MeasureSpec.getMode(i7);
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i6) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i6);
        io.flutter.plugin.editing.l lVar = this.h0;
        if (lVar != null && Build.VERSION.SDK_INT >= 26 && lVar.f7871g != null) {
            String str = (String) lVar.f7870f.j.f3284H;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i7 = 0; i7 < lVar.f7871g.size(); i7++) {
                int keyAt = lVar.f7871g.keyAt(i7);
                O3.y yVar = ((C0973N) lVar.f7871g.valueAt(i7)).j;
                if (yVar != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure newChild = viewStructure.newChild(i7);
                    newChild.setAutofillId(autofillId, keyAt);
                    String[] strArr = (String[]) yVar.f3285L;
                    if (strArr.length > 0) {
                        newChild.setAutofillHints(strArr);
                    }
                    newChild.setAutofillType(1);
                    newChild.setVisibility(0);
                    String str2 = (String) yVar.f3287Q;
                    if (str2 != null) {
                        newChild.setHint(str2);
                    }
                    if (str.hashCode() == keyAt && (rect = lVar.f7876m) != null) {
                        newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), lVar.f7876m.height());
                        newChild.setAutofillValue(AutofillValue.forText(lVar.f7872h));
                    } else {
                        newChild.setDimens(0, 0, 0, 0, 1, 1);
                        newChild.setAutofillValue(AutofillValue.forText(((C0976Q) yVar.f3286M).f7532a));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        io.flutter.embedding.engine.renderer.k kVar = this.f4767p0;
        kVar.f7770b = i6;
        kVar.f7771c = i7;
        boolean z3 = this.f4749H;
        if (z3 && this.f4773w0 == 0) {
            kVar.f7774f = 0;
            kVar.f7775g = 8192;
        } else {
            kVar.f7774f = i7;
            kVar.f7775g = i7;
        }
        if (z3 && this.f4772v0 == 0) {
            kVar.f7772d = 0;
            kVar.f7773e = 8192;
        } else {
            kVar.f7772d = i6;
            kVar.f7773e = i6;
        }
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f4763l0.d(motionEvent, C0627a.f4693f);
        return true;
    }

    public void setDelegate(v vVar) {
        this.f4774x0 = vVar;
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        View view = this.f4753a0;
        if (view instanceof C0640n) {
            ((C0640n) view).setVisibility(i6);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.lang.Object] */
    public void setWindowInfoListenerDisplayFeatures(W0.j jVar) {
        W0.b bVar;
        io.flutter.embedding.engine.renderer.c cVar;
        io.flutter.embedding.engine.renderer.b bVar2;
        W0.b bVar3 = W0.b.f4787Q;
        ?? r7 = jVar.f4809a;
        ArrayList arrayList = new ArrayList();
        for (W0.c cVar2 : r7) {
            cVar2.f4794a.a().toString();
            T0.b bVar4 = cVar2.f4794a;
            if (bVar4.f4206c - bVar4.f4204a != 0 && bVar4.f4207d - bVar4.f4205b != 0) {
                bVar = bVar3;
            } else {
                bVar = W0.b.f4786M;
            }
            if (bVar == bVar3) {
                cVar = io.flutter.embedding.engine.renderer.c.HINGE;
            } else {
                cVar = io.flutter.embedding.engine.renderer.c.FOLD;
            }
            W0.b bVar5 = cVar2.f4796c;
            if (bVar5 == W0.b.f4788X) {
                bVar2 = io.flutter.embedding.engine.renderer.b.POSTURE_FLAT;
            } else if (bVar5 == W0.b.f4789Y) {
                bVar2 = io.flutter.embedding.engine.renderer.b.POSTURE_HALF_OPENED;
            } else {
                bVar2 = io.flutter.embedding.engine.renderer.b.UNKNOWN;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(bVar4.a(), cVar, bVar2));
        }
        ArrayList arrayList2 = this.f4767p0.f7792y;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [V4.v, java.lang.Object] */
    public u(AbstractActivityC0630d abstractActivityC0630d, p pVar) {
        super(abstractActivityC0630d, null);
        this.f4749H = false;
        this.f4755c0 = new HashSet();
        this.f4758f0 = new HashSet();
        this.f4767p0 = new io.flutter.embedding.engine.renderer.k();
        this.f4768q0 = new Q3.c(20, this);
        this.f4769r0 = new q(this, new Handler(Looper.getMainLooper()));
        this.f4770s0 = new r(this);
        this.t0 = new C0631e(1, this);
        this.f4774x0 = new Object();
        this.f4751M = pVar;
        this.f4753a0 = pVar;
        b();
    }
}
