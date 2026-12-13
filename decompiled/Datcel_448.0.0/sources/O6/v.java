package O6;

import Q7.InterfaceC0226g0;
import Q7.Z;
import a7.C0364b;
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
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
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
import b2.C0423b;
import b2.C0424c;
import b2.C0428g;
import b2.C0431j;
import b2.C0432k;
import b2.InterfaceC0429h;
import b7.InterfaceC0450b;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class v extends FrameLayout implements InterfaceC0450b, D {

    /* renamed from: A, reason: collision with root package name */
    public io.flutter.plugin.editing.g f5146A;

    /* renamed from: B, reason: collision with root package name */
    public C0364b f5147B;

    /* renamed from: C, reason: collision with root package name */
    public p2.b f5148C;

    /* renamed from: D, reason: collision with root package name */
    public C0200a f5149D;

    /* renamed from: E, reason: collision with root package name */
    public io.flutter.view.h f5150E;

    /* renamed from: F, reason: collision with root package name */
    public TextServicesManager f5151F;

    /* renamed from: G, reason: collision with root package name */
    public L5.c f5152G;

    /* renamed from: H, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f5153H;

    /* renamed from: I, reason: collision with root package name */
    public final L5.c f5154I;

    /* renamed from: J, reason: collision with root package name */
    public final s f5155J;

    /* renamed from: K, reason: collision with root package name */
    public final t f5156K;

    /* renamed from: L, reason: collision with root package name */
    public final C0201b f5157L;

    /* renamed from: M, reason: collision with root package name */
    public r f5158M;

    /* renamed from: N, reason: collision with root package name */
    public int f5159N;

    /* renamed from: O, reason: collision with root package name */
    public int f5160O;
    public w P;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f5161a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5162b;

    /* renamed from: c, reason: collision with root package name */
    public final o f5163c;

    /* renamed from: d, reason: collision with root package name */
    public final q f5164d;

    /* renamed from: e, reason: collision with root package name */
    public C0212m f5165e;

    /* renamed from: f, reason: collision with root package name */
    public View f5166f;

    /* renamed from: t, reason: collision with root package name */
    public View f5167t;

    /* renamed from: u, reason: collision with root package name */
    public final HashSet f5168u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5169v;

    /* renamed from: w, reason: collision with root package name */
    public P6.b f5170w;

    /* renamed from: x, reason: collision with root package name */
    public final HashSet f5171x;

    /* renamed from: y, reason: collision with root package name */
    public b5.m f5172y;

    /* renamed from: z, reason: collision with root package name */
    public io.flutter.plugin.editing.i f5173z;

    public v(Context context, o oVar) {
        super(context, null);
        this.f5161a = new AtomicBoolean(true);
        this.f5162b = false;
        this.f5168u = new HashSet();
        this.f5171x = new HashSet();
        this.f5153H = new io.flutter.embedding.engine.renderer.i();
        this.f5154I = new L5.c(this);
        this.f5155J = new s(this, new Handler(Looper.getMainLooper()), 0);
        this.f5156K = new t(this);
        this.f5157L = new C0201b(this, 1);
        this.P = new w();
        this.f5163c = oVar;
        this.f5166f = oVar;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void a() {
        SparseArray sparseArray;
        Objects.toString(this.f5170w);
        if (c()) {
            Iterator it = this.f5171x.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f5155J);
            io.flutter.plugin.platform.p pVar = this.f5170w.f5334r;
            int i9 = 0;
            while (true) {
                SparseArray sparseArray2 = pVar.f12821B;
                if (i9 >= sparseArray2.size()) {
                    break;
                }
                pVar.f12833d.removeView((io.flutter.plugin.platform.h) sparseArray2.valueAt(i9));
                i9++;
            }
            int i10 = 0;
            while (true) {
                SparseArray sparseArray3 = pVar.f12842z;
                if (i10 >= sparseArray3.size()) {
                    break;
                }
                pVar.f12833d.removeView((U6.b) sparseArray3.valueAt(i10));
                i10++;
            }
            pVar.c();
            if (pVar.f12833d == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i11 = 0;
                while (true) {
                    sparseArray = pVar.f12820A;
                    if (i11 >= sparseArray.size()) {
                        break;
                    }
                    pVar.f12833d.removeView((View) sparseArray.valueAt(i11));
                    i11++;
                }
                sparseArray.clear();
            }
            pVar.f12833d = null;
            pVar.f12823D = false;
            int i12 = 0;
            while (true) {
                SparseArray sparseArray4 = pVar.f12841y;
                if (i12 >= sparseArray4.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.f) sparseArray4.valueAt(i12)).getClass();
                i12++;
            }
            io.flutter.plugin.platform.o oVar = this.f5170w.f5335s;
            int i13 = 0;
            while (true) {
                SparseArray sparseArray5 = oVar.f12815w;
                if (i13 >= sparseArray5.size()) {
                    break;
                }
                oVar.f12809d.removeView((U6.b) sparseArray5.valueAt(i13));
                i13++;
            }
            Surface surface = oVar.f12803A;
            if (surface != null) {
                surface.release();
                oVar.f12803A = null;
                oVar.f12804B = null;
            }
            oVar.f12809d = null;
            int i14 = 0;
            while (true) {
                SparseArray sparseArray6 = oVar.f12814v;
                if (i14 >= sparseArray6.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.f) sparseArray6.valueAt(i14)).getClass();
                i14++;
            }
            this.f5170w.f5334r.o();
            this.f5170w.f5335s.o();
            io.flutter.view.h hVar = this.f5150E;
            hVar.f12986u = true;
            hVar.f12972e.o();
            hVar.f12984s = null;
            AccessibilityManager accessibilityManager = hVar.f12970c;
            accessibilityManager.removeAccessibilityStateChangeListener(hVar.f12987v);
            accessibilityManager.removeTouchExplorationStateChangeListener(hVar.f12988w);
            hVar.f12973f.unregisterContentObserver(hVar.f12989x);
            s3.k kVar = hVar.f12969b;
            kVar.f16023d = null;
            ((FlutterJNI) kVar.f16022c).setAccessibilityDelegate(null);
            this.f5150E = null;
            this.f5173z.f12749b.restartInput(this);
            this.f5173z.c();
            int size = ((HashSet) this.f5148C.f14913c).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar = this.f5146A;
            if (gVar != null) {
                gVar.f12736a.f8065b = null;
                SpellCheckerSession spellCheckerSession = gVar.f12738c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            b5.m mVar = this.f5172y;
            if (mVar != null) {
                ((L5.c) mVar.f9452c).f4340a = null;
            }
            io.flutter.embedding.engine.renderer.j jVar = this.f5170w.f5320b;
            this.f5169v = false;
            jVar.g(this.f5157L);
            boolean z8 = this.f5162b;
            FlutterJNI flutterJNI = jVar.f12694a;
            if (z8) {
                flutterJNI.removeResizingFlutterUiListener(this.f5156K);
            }
            jVar.j();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.f5167t;
            if (view != null && this.f5166f == this.f5165e) {
                this.f5166f = view;
            }
            this.f5166f.a();
            C0212m c0212m = this.f5165e;
            if (c0212m != null) {
                c0212m.f5118a.close();
                removeView(this.f5165e);
                this.f5165e = null;
            }
            this.f5167t = null;
            this.f5170w = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        J5.B b9;
        J5.B b10;
        CharSequence textValue;
        io.flutter.plugin.editing.i iVar = this.f5173z;
        if (Build.VERSION.SDK_INT < 26) {
            iVar.getClass();
            return;
        }
        Y6.l lVar = iVar.f12753f;
        if (lVar == null || iVar.f12754g == null || (b9 = lVar.f8086j) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            Y6.l lVar2 = (Y6.l) iVar.f12754g.get(sparseArray.keyAt(i9));
            if (lVar2 != null && (b10 = lVar2.f8086j) != null) {
                textValue = f8.a.g(sparseArray.valueAt(i9)).getTextValue();
                String charSequence = textValue.toString();
                Y6.n nVar = new Y6.n(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                String str = (String) b10.f3830b;
                if (str.equals((String) b9.f3830b)) {
                    iVar.f12755h.f(nVar);
                } else {
                    hashMap.put(str, nVar);
                }
            }
        }
        int i10 = iVar.f12752e.f1283c;
        R2.C c3 = iVar.f12751d;
        c3.getClass();
        hashMap.size();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            Y6.n nVar2 = (Y6.n) entry.getValue();
            hashMap2.put((String) entry.getKey(), R2.C.g(nVar2.f8091a, nVar2.f8092b, nVar2.f8093c, -1, -1));
        }
        ((Z6.r) c3.f5717b).a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i10), hashMap2), null);
    }

    public final void b() {
        o oVar = this.f5163c;
        if (oVar != null) {
            addView(oVar);
        } else {
            q qVar = this.f5164d;
            if (qVar != null) {
                addView(qVar);
            } else {
                addView(this.f5165e);
            }
        }
        this.f5162b = B2.x.q(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final boolean c() {
        P6.b bVar = this.f5170w;
        if (bVar != null) {
            return bVar.f5320b == this.f5166f.getAttachedRenderer();
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        P6.b bVar = this.f5170w;
        if (bVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        io.flutter.plugin.platform.p pVar = bVar.f5334r;
        if (view == null) {
            pVar.getClass();
            return false;
        }
        HashMap hashMap = pVar.f12840x;
        if (!hashMap.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) hashMap.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        boolean z8;
        HashMap hashMap;
        String str;
        boolean z9;
        J5.B b9;
        List enabledSpellCheckerInfos;
        boolean z10;
        boolean isSpellCheckerEnabled;
        char c3 = (getResources().getConfiguration().uiMode & 48) == 32 ? (char) 2 : (char) 1;
        TextServicesManager textServicesManager = this.f5151F;
        if (textServicesManager != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                enabledSpellCheckerInfos = textServicesManager.getEnabledSpellCheckerInfos();
                Iterator it = enabledSpellCheckerInfos.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    } else if (((SpellCheckerInfo) it.next()).getPackageName().equals("com.google.android.inputmethod.latin")) {
                        z10 = true;
                        break;
                    }
                }
                isSpellCheckerEnabled = this.f5151F.isSpellCheckerEnabled();
                if (isSpellCheckerEnabled) {
                }
            }
            z8 = true;
            Y6.k kVar = this.f5170w.f5330n;
            kVar.getClass();
            hashMap = new HashMap();
            hashMap.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            hashMap.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z8));
            hashMap.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) != 1));
            hashMap.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
            if (c3 != 1) {
                str = "light";
            } else {
                if (c3 != 2) {
                    throw null;
                }
                str = "dark";
            }
            hashMap.put("platformBrightness", str);
            Objects.toString(hashMap.get("textScaleFactor"));
            Objects.toString(hashMap.get("alwaysUse24HourFormat"));
            Objects.toString(hashMap.get("platformBrightness"));
            z9 = Build.VERSION.SDK_INT >= 34;
            b9 = kVar.f8076b;
            if (z9 || displayMetrics == null) {
                b9.E(hashMap, null);
            }
            Y6.j jVar = new Y6.j(displayMetrics);
            p2.b bVar = kVar.f8075a;
            ((ConcurrentLinkedQueue) bVar.f14912b).add(jVar);
            Y6.j jVar2 = (Y6.j) bVar.f14914d;
            bVar.f14914d = jVar;
            R2.C c9 = jVar2 != null ? new R2.C(19, bVar, jVar2, false) : null;
            hashMap.put("configurationId", Integer.valueOf(jVar.f8073a));
            b9.E(hashMap, c9);
            return;
        }
        z8 = false;
        Y6.k kVar2 = this.f5170w.f5330n;
        kVar2.getClass();
        hashMap = new HashMap();
        hashMap.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
        hashMap.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z8));
        hashMap.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) != 1));
        hashMap.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        if (c3 != 1) {
        }
        hashMap.put("platformBrightness", str);
        Objects.toString(hashMap.get("textScaleFactor"));
        Objects.toString(hashMap.get("alwaysUse24HourFormat"));
        Objects.toString(hashMap.get("platformBrightness"));
        if (Build.VERSION.SDK_INT >= 34) {
        }
        b9 = kVar2.f8076b;
        if (z9) {
        }
        b9.E(hashMap, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (c() && this.f5148C.t(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f9 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.i iVar = this.f5153H;
        iVar.f12674a = f9;
        iVar.f12691t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.j jVar = this.f5170w.f5320b;
        jVar.getClass();
        int i9 = iVar.f12675b;
        if (i9 == 0) {
            int i10 = iVar.f12677d;
            int i11 = iVar.f12678e;
            if (i10 <= 0 && i11 <= 0) {
                return;
            }
        } else {
            int i12 = iVar.f12676c;
            if (i12 == 0) {
                int i13 = iVar.f12679f;
                int i14 = iVar.f12680g;
                if (i13 <= 0 && i14 <= 0) {
                    return;
                }
            } else if (i9 <= 0 || i12 <= 0 || iVar.f12674a <= 0.0f) {
                return;
            }
        }
        ArrayList arrayList = iVar.f12692u;
        arrayList.size();
        ArrayList arrayList2 = iVar.f12693v;
        arrayList2.size();
        int size = arrayList2.size() + arrayList.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList.get(i15);
            int i16 = i15 * 4;
            Rect rect = aVar.f12654a;
            iArr[i16] = rect.left;
            iArr[i16 + 1] = rect.top;
            iArr[i16 + 2] = rect.right;
            iArr[i16 + 3] = rect.bottom;
            iArr2[i15] = B.j.d(aVar.f12655b);
            iArr3[i15] = B.j.d(aVar.f12656c);
        }
        int size2 = arrayList.size() * 4;
        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i17);
            int i18 = (i17 * 4) + size2;
            Rect rect2 = aVar2.f12654a;
            iArr[i18] = rect2.left;
            iArr[i18 + 1] = rect2.top;
            iArr[i18 + 2] = rect2.right;
            iArr[i18 + 3] = rect2.bottom;
            iArr2[arrayList.size() + i17] = B.j.d(aVar2.f12655b);
            iArr3[arrayList.size() + i17] = B.j.d(aVar2.f12656c);
        }
        jVar.f12694a.setViewportMetrics(iVar.f12674a, iVar.f12675b, iVar.f12676c, iVar.f12681h, iVar.f12682i, iVar.f12683j, iVar.f12684k, iVar.l, iVar.m, iVar.f12685n, iVar.f12686o, iVar.f12687p, iVar.f12688q, iVar.f12689r, iVar.f12690s, iVar.f12691t, iArr, iArr2, iArr3, iVar.f12677d, iVar.f12678e, iVar.f12679f, iVar.f12680g);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.h hVar = this.f5150E;
        if (hVar == null || !hVar.f12970c.isEnabled()) {
            return null;
        }
        return this.f5150E;
    }

    public P6.b getAttachedFlutterEngine() {
        return this.f5170w;
    }

    public Z6.f getBinaryMessenger() {
        return this.f5170w.f5321c;
    }

    public C0212m getCurrentImageSurface() {
        return this.f5165e;
    }

    public io.flutter.embedding.engine.renderer.i getViewportMetrics() {
        return this.f5153H;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x01b3, code lost:
    
        r1 = r18.getDisplayCutout();
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        char c3;
        double d4;
        int i9;
        int captionBar;
        List boundingRects;
        Window window;
        DisplayCutout displayCutout;
        List<Rect> boundingRects2;
        int systemBars;
        Insets insets;
        int i10;
        int i11;
        int i12;
        int i13;
        int ime;
        Insets insets2;
        int i14;
        int i15;
        int i16;
        int i17;
        int systemGestures;
        Insets insets3;
        int i18;
        int i19;
        int i20;
        int i21;
        DisplayCutout displayCutout2;
        Insets waterfallInsets;
        int i22;
        int safeInsetTop;
        int i23;
        int safeInsetRight;
        int i24;
        int safeInsetBottom;
        int i25;
        int safeInsetLeft;
        Insets systemGestureInsets;
        int i26;
        int i27;
        int i28;
        int i29;
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i30 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.i iVar = this.f5153H;
        if (i30 == 29) {
            systemGestureInsets = windowInsets.getSystemGestureInsets();
            i26 = systemGestureInsets.top;
            iVar.f12687p = i26;
            i27 = systemGestureInsets.right;
            iVar.f12688q = i27;
            i28 = systemGestureInsets.bottom;
            iVar.f12689r = i28;
            i29 = systemGestureInsets.left;
            iVar.f12690s = i29;
        }
        boolean z8 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z9 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i30 >= 30) {
            systemBars = WindowInsets.Type.systemBars();
            insets = windowInsets.getInsets(systemBars);
            i10 = insets.top;
            iVar.f12681h = i10;
            i11 = insets.right;
            iVar.f12682i = i11;
            i12 = insets.bottom;
            iVar.f12683j = i12;
            i13 = insets.left;
            iVar.f12684k = i13;
            ime = WindowInsets.Type.ime();
            insets2 = windowInsets.getInsets(ime);
            i14 = insets2.top;
            iVar.l = i14;
            i15 = insets2.right;
            iVar.m = i15;
            i16 = insets2.bottom;
            iVar.f12685n = i16;
            i17 = insets2.left;
            iVar.f12686o = i17;
            systemGestures = WindowInsets.Type.systemGestures();
            insets3 = windowInsets.getInsets(systemGestures);
            i18 = insets3.top;
            iVar.f12687p = i18;
            i19 = insets3.right;
            iVar.f12688q = i19;
            i20 = insets3.bottom;
            iVar.f12689r = i20;
            i21 = insets3.left;
            iVar.f12690s = i21;
            displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                waterfallInsets = displayCutout2.getWaterfallInsets();
                int i31 = iVar.f12681h;
                i22 = waterfallInsets.top;
                int max = Math.max(i31, i22);
                safeInsetTop = displayCutout2.getSafeInsetTop();
                iVar.f12681h = Math.max(max, safeInsetTop);
                int i32 = iVar.f12682i;
                i23 = waterfallInsets.right;
                int max2 = Math.max(i32, i23);
                safeInsetRight = displayCutout2.getSafeInsetRight();
                iVar.f12682i = Math.max(max2, safeInsetRight);
                int i33 = iVar.f12683j;
                i24 = waterfallInsets.bottom;
                int max3 = Math.max(i33, i24);
                safeInsetBottom = displayCutout2.getSafeInsetBottom();
                iVar.f12683j = Math.max(max3, safeInsetBottom);
                int i34 = iVar.f12684k;
                i25 = waterfallInsets.left;
                int max4 = Math.max(i34, i25);
                safeInsetLeft = displayCutout2.getSafeInsetLeft();
                iVar.f12684k = Math.max(max4, safeInsetLeft);
            }
        } else {
            if (!z9) {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation == 2) {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        c3 = 3;
                    } else if (rotation == 3) {
                        c3 = 2;
                    } else if (rotation == 0 || rotation == 2) {
                        c3 = 4;
                    }
                    iVar.f12681h = !z8 ? windowInsets.getSystemWindowInsetTop() : 0;
                    iVar.f12682i = (c3 != 3 || c3 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
                    if (z9) {
                        d4 = 0.18d;
                    } else {
                        d4 = 0.18d;
                        if ((((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * 0.18d ? 0 : windowInsets.getSystemWindowInsetBottom()) == 0) {
                            i9 = windowInsets.getSystemWindowInsetBottom();
                            iVar.f12683j = i9;
                            iVar.f12684k = (c3 != 2 || c3 == 4) ? 0 : windowInsets.getSystemWindowInsetLeft();
                            iVar.l = 0;
                            iVar.m = 0;
                            iVar.f12685n = ((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * d4 ? 0 : windowInsets.getSystemWindowInsetBottom();
                            iVar.f12686o = 0;
                        }
                    }
                    i9 = 0;
                    iVar.f12683j = i9;
                    iVar.f12684k = (c3 != 2 || c3 == 4) ? 0 : windowInsets.getSystemWindowInsetLeft();
                    iVar.l = 0;
                    iVar.m = 0;
                    iVar.f12685n = ((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * d4 ? 0 : windowInsets.getSystemWindowInsetBottom();
                    iVar.f12686o = 0;
                }
            }
            c3 = 1;
            iVar.f12681h = !z8 ? windowInsets.getSystemWindowInsetTop() : 0;
            iVar.f12682i = (c3 != 3 || c3 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
            if (z9) {
            }
            i9 = 0;
            iVar.f12683j = i9;
            iVar.f12684k = (c3 != 2 || c3 == 4) ? 0 : windowInsets.getSystemWindowInsetLeft();
            iVar.l = 0;
            iVar.m = 0;
            iVar.f12685n = ((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * d4 ? 0 : windowInsets.getSystemWindowInsetBottom();
            iVar.f12686o = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i30 >= 28 && displayCutout != null) {
            boundingRects2 = displayCutout.getBoundingRects();
            for (Rect rect : boundingRects2) {
                rect.toString();
                arrayList.add(new io.flutter.embedding.engine.renderer.a(rect, 4, 1));
            }
        }
        ArrayList arrayList2 = iVar.f12693v;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (Build.VERSION.SDK_INT >= 35) {
            w wVar = this.P;
            Context context2 = getContext();
            wVar.getClass();
            Activity g2 = AbstractC1198l.g(context2);
            WindowInsets windowInsets2 = null;
            if (g2 != null && (window = g2.getWindow()) != null) {
                windowInsets2 = window.getDecorView().getRootWindowInsets();
            }
            if (windowInsets2 == null) {
                boundingRects = Collections.EMPTY_LIST;
            } else {
                captionBar = WindowInsets.Type.captionBar();
                boundingRects = windowInsets2.getBoundingRects(captionBar);
            }
            int i35 = iVar.f12681h;
            Iterator it = boundingRects.iterator();
            while (it.hasNext()) {
                i35 = Math.max(i35, ((Rect) it.next()).bottom);
            }
            iVar.f12681h = i35;
        }
        e();
        return onApplyWindowInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [T7.d] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        L5.c cVar;
        super.onAttachedToWindow();
        try {
            C0428g c0428g = InterfaceC0429h.l;
            Context context = getContext();
            c0428g.getClass();
            cVar = new L5.c(new R2.C(C0428g.a(context)));
        } catch (NoClassDefFoundError unused) {
            cVar = null;
        }
        this.f5152G = cVar;
        Activity g2 = AbstractC1198l.g(getContext());
        L5.c cVar2 = this.f5152G;
        if (cVar2 == null || g2 == null) {
            return;
        }
        this.f5158M = new r(this, 0);
        Context context2 = getContext();
        Executor executor = Build.VERSION.SDK_INT >= 28 ? J.b.a(context2) : new Q.b(new Handler(context2.getMainLooper()), 0);
        r consumer = this.f5158M;
        R2.C c3 = (R2.C) cVar2.f4340a;
        kotlin.jvm.internal.k.f(executor, "executor");
        kotlin.jvm.internal.k.f(consumer, "consumer");
        C0423b c0423b = (C0423b) c3.f5717b;
        c0423b.getClass();
        C0431j c0431j = new C0431j(c0423b, g2, null);
        z7.l lVar = z7.l.f18074a;
        T7.c cVar3 = new T7.c(c0431j, lVar, -2, S7.a.f6302a);
        X7.e eVar = Q7.M.f5529a;
        R7.e eVar2 = V7.o.f7148a;
        if (eVar2.get(Q7.B.f5504b) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + eVar2).toString());
        }
        T7.c flow = cVar3;
        if (!eVar2.equals(lVar)) {
            flow = U7.k.a(cVar3, eVar2, 0, null, 6);
        }
        R2.C c9 = (R2.C) c3.f5718c;
        c9.getClass();
        kotlin.jvm.internal.k.f(flow, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) c9.f5717b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c9.f5718c;
        try {
            if (linkedHashMap.get(consumer) == null) {
                linkedHashMap.put(consumer, Q7.E.p(Q7.E.b(new Z(executor)), new Z1.a(flow, consumer, null)));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f5170w != null) {
            this.f5147B.b(configuration);
            d();
            AbstractC1198l.a(getContext(), this.f5170w);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if (r2.f8090c != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i9;
        int i10;
        if (!c()) {
            return super.onCreateInputConnection(editorInfo);
        }
        io.flutter.plugin.editing.i iVar = this.f5173z;
        p2.b bVar = this.f5148C;
        D0.j jVar = iVar.f12752e;
        int i11 = jVar.f1282b;
        if (i11 == 1) {
            iVar.f12757j = null;
            return null;
        }
        int i12 = 4;
        if (i11 == 4) {
            return null;
        }
        if (i11 == 3) {
            if (iVar.f12761p) {
                return iVar.f12757j;
            }
            InputConnection onCreateInputConnection = iVar.f12758k.k(jVar.f1283c).onCreateInputConnection(editorInfo);
            iVar.f12757j = onCreateInputConnection;
            return onCreateInputConnection;
        }
        Y6.l lVar = iVar.f12753f;
        Y6.m mVar = lVar.f8083g;
        int i13 = mVar.f8088a;
        if (i13 != 2) {
            if (i13 == 5) {
                i12 = mVar.f8089b ? 4098 : 2;
            } else if (i13 == 6) {
                i12 = 3;
            } else if (i13 == 11) {
                i12 = 0;
            } else {
                int i14 = i13 == 7 ? 131073 : (i13 == 8 || i13 == 13) ? 33 : (i13 == 9 || i13 == 12) ? 17 : i13 == 10 ? 145 : i13 == 3 ? 97 : i13 == 4 ? 113 : 1;
                if (!lVar.f8077a) {
                    if (lVar.f8078b) {
                        i14 |= 32768;
                    }
                    i10 = lVar.f8079c ? 524416 : 524432;
                    i12 = i14;
                    i9 = lVar.f8082f;
                    if (i9 != 1) {
                        i12 |= 4096;
                    } else {
                        if (i9 != 2) {
                            if (i9 == 3) {
                                i12 |= 16384;
                            }
                        }
                        i12 |= 8192;
                    }
                }
                i14 |= i10;
                i12 = i14;
                i9 = lVar.f8082f;
                if (i9 != 1) {
                }
            }
        }
        editorInfo.inputType = i12;
        editorInfo.imeOptions = 33554432;
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 26 && !lVar.f8080d) {
            editorInfo.imeOptions = 50331648;
        }
        int intValue = lVar.f8084h.intValue();
        Y6.l lVar2 = iVar.f12753f;
        String str = lVar2.f8085i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = intValue;
        }
        editorInfo.imeOptions = intValue | editorInfo.imeOptions;
        if (lVar2.m != null) {
            editorInfo.hintLocales = new LocaleList(iVar.f12753f.m);
        }
        String[] strArr = iVar.f12753f.f8087k;
        if (strArr != null) {
            W.d.a(editorInfo, strArr);
        }
        if (i15 >= 34) {
            if (i15 >= 35) {
                W.c.a(editorInfo);
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        io.flutter.plugin.editing.c cVar = new io.flutter.plugin.editing.c(this, iVar.f12752e.f1283c, iVar.f12751d, bVar, iVar.f12755h, editorInfo);
        io.flutter.plugin.editing.f fVar = iVar.f12755h;
        fVar.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(fVar);
        io.flutter.plugin.editing.f fVar2 = iVar.f12755h;
        fVar2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(fVar2);
        iVar.f12757j = cVar;
        return cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        r rVar;
        L5.c cVar = this.f5152G;
        if (cVar != null && (rVar = this.f5158M) != null) {
            R2.C c3 = (R2.C) ((R2.C) cVar.f4340a).f5718c;
            c3.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) c3.f5717b;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) c3.f5718c;
            try {
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) linkedHashMap.get(rVar);
                if (interfaceC0226g0 != null) {
                    interfaceC0226g0.cancel(null);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        this.f5158M = null;
        this.f5152G = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (c()) {
            C0200a c0200a = this.f5149D;
            Context context = getContext();
            c0200a.getClass();
            boolean isFromSource = motionEvent.isFromSource(2);
            boolean z8 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (isFromSource && z8) {
                int b9 = C0200a.b(motionEvent.getActionMasked());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0200a.a(motionEvent, motionEvent.getActionIndex(), b9, 0, C0200a.f5065f, allocateDirect, context);
                if (allocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0200a.f5066a.f12694a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !c() ? super.onHoverEvent(motionEvent) : this.f5150E.f(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        this.f5159N = View.MeasureSpec.getMode(i9);
        this.f5160O = View.MeasureSpec.getMode(i10);
        super.onMeasure(i9, i10);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i9) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i9);
        io.flutter.plugin.editing.i iVar = this.f5173z;
        if (Build.VERSION.SDK_INT < 26) {
            iVar.getClass();
            return;
        }
        if (iVar.f12754g != null) {
            String str = (String) iVar.f12753f.f8086j.f3830b;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i10 = 0; i10 < iVar.f12754g.size(); i10++) {
                int keyAt = iVar.f12754g.keyAt(i10);
                J5.B b9 = ((Y6.l) iVar.f12754g.valueAt(i10)).f8086j;
                if (b9 != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure newChild = viewStructure.newChild(i10);
                    newChild.setAutofillId(autofillId, keyAt);
                    String[] strArr = (String[]) b9.f3831c;
                    if (strArr.length > 0) {
                        newChild.setAutofillHints(strArr);
                    }
                    newChild.setAutofillType(1);
                    newChild.setVisibility(0);
                    String str2 = (String) b9.f3833e;
                    if (str2 != null) {
                        newChild.setHint(str2);
                    }
                    if (str.hashCode() != keyAt || (rect = iVar.m) == null) {
                        newChild.setDimens(0, 0, 0, 0, 1, 1);
                        newChild.setAutofillValue(AutofillValue.forText(((Y6.n) b9.f3832d).f8091a));
                    } else {
                        newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), iVar.m.height());
                        newChild.setAutofillValue(AutofillValue.forText(iVar.f12755h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        io.flutter.embedding.engine.renderer.i iVar = this.f5153H;
        iVar.f12675b = i9;
        iVar.f12676c = i10;
        boolean z8 = this.f5162b;
        if (z8 && this.f5160O == 0) {
            iVar.f12679f = 0;
            iVar.f12680g = 8192;
        } else {
            iVar.f12679f = i10;
            iVar.f12680g = i10;
        }
        if (z8 && this.f5159N == 0) {
            iVar.f12677d = 0;
            iVar.f12678e = 8192;
        } else {
            iVar.f12677d = i9;
            iVar.f12678e = i9;
        }
        if (this.f5161a.compareAndSet(false, true)) {
            return;
        }
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f5149D.d(motionEvent, C0200a.f5065f);
        return true;
    }

    public void setDelegate(w wVar) {
        this.P = wVar;
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        View view = this.f5166f;
        if (view instanceof o) {
            ((o) view).setVisibility(i9);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(C0432k c0432k) {
        ?? r82 = c0432k.f9388a;
        ArrayList arrayList = new ArrayList();
        for (C0424c c0424c : r82) {
            c0424c.f9369a.a().toString();
            Y1.b bVar = c0424c.f9369a;
            int i9 = bVar.f7818c - bVar.f7816a;
            C0423b c0423b = C0423b.f9362d;
            int i10 = 2;
            int i11 = ((i9 == 0 || bVar.f7819d - bVar.f7817b == 0) ? C0423b.f9361c : c0423b) == c0423b ? 3 : 2;
            C0423b c0423b2 = C0423b.f9363e;
            C0423b c0423b3 = c0424c.f9371c;
            if (c0423b3 != c0423b2) {
                i10 = c0423b3 == C0423b.f9364f ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(bVar.a(), i11, i10));
        }
        ArrayList arrayList2 = this.f5153H.f12692u;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    public v(Context context, q qVar) {
        super(context, null);
        this.f5161a = new AtomicBoolean(true);
        this.f5162b = false;
        this.f5168u = new HashSet();
        this.f5171x = new HashSet();
        this.f5153H = new io.flutter.embedding.engine.renderer.i();
        this.f5154I = new L5.c(this);
        this.f5155J = new s(this, new Handler(Looper.getMainLooper()), 0);
        this.f5156K = new t(this);
        this.f5157L = new C0201b(this, 1);
        this.P = new w();
        this.f5164d = qVar;
        this.f5166f = qVar;
        b();
    }
}
