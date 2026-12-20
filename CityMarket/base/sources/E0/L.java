package E0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p253q.C3166k;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, V> f1469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f1470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f1471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1472d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G f1473e = new G();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f1474f = new a();

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakHashMap<View, Boolean> f1475a = new WeakHashMap<>();

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f1475a.entrySet()) {
                    View key = entry.getKey();
                    boolean zBooleanValue = entry.getValue().booleanValue();
                    boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
                    if (zBooleanValue != z10) {
                        L.h(z10 ? 16 : 32, key);
                        entry.setValue(Boolean.valueOf(z10));
                    }
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f1477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1479d;

        public b(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        public b(int i10, Class<T> cls, int i11, int i12) {
            this.f1476a = i10;
            this.f1477b = cls;
            this.f1479d = i11;
            this.f1478c = i12;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t10);

        public final T c(View view) {
            if (Build.VERSION.SDK_INT >= this.f1478c) {
                return a(view);
            }
            T t10 = (T) view.getTag(this.f1476a);
            if (this.f1477b.isInstance(t10)) {
                return t10;
            }
            return null;
        }

        public final void d(View view, T t10) {
            C0580a c0580a;
            if (Build.VERSION.SDK_INT >= this.f1478c) {
                b(view, t10);
                return;
            }
            if (e(c(view), t10)) {
                View.AccessibilityDelegate accessibilityDelegateC = L.c(view);
                if (accessibilityDelegateC == null) {
                    c0580a = null;
                } else {
                    c0580a = accessibilityDelegateC instanceof C0580a.C0021a ? ((C0580a.C0021a) accessibilityDelegateC).f1526a : new C0580a(accessibilityDelegateC);
                }
                if (c0580a == null) {
                    c0580a = new C0580a();
                }
                L.n(view, c0580a);
                view.setTag(this.f1476a, t10);
                L.h(this.f1479d, view);
            }
        }

        public boolean e(T t10, T t11) {
            return !t11.equals(t10);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class c {
        private c() {
        }

        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class d {

        /* JADX INFO: compiled from: ViewCompat.java */
        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a0 f1480a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f1481b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC0600v f1482c;

            public a(View view, InterfaceC0600v interfaceC0600v) {
                this.f1481b = view;
                this.f1482c = interfaceC0600v;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                a0 a0VarG = a0.g(view, windowInsets);
                int i10 = Build.VERSION.SDK_INT;
                InterfaceC0600v interfaceC0600v = this.f1482c;
                if (i10 < 30) {
                    d.a(windowInsets, this.f1481b);
                    if (a0VarG.equals(this.f1480a)) {
                        return interfaceC0600v.onApplyWindowInsets(view, a0VarG).f();
                    }
                }
                this.f1480a = a0VarG;
                a0 a0VarOnApplyWindowInsets = interfaceC0600v.onApplyWindowInsets(view, a0VarG);
                if (i10 >= 30) {
                    return a0VarOnApplyWindowInsets.f();
                }
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                c.c(view);
                return a0VarOnApplyWindowInsets.f();
            }
        }

        private d() {
        }

        public static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static a0 b(@NonNull View view, @NonNull a0 a0Var, @NonNull Rect rect) {
            WindowInsets windowInsetsF = a0Var.f();
            if (windowInsetsF != null) {
                return a0.g(view, view.computeSystemWindowInsets(windowInsetsF, rect));
            }
            rect.setEmpty();
            return a0Var;
        }

        public static boolean c(@NonNull View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        public static boolean d(@NonNull View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        public static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        public static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        public static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        public static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        public static float i(View view) {
            return view.getElevation();
        }

        public static a0 j(@NonNull View view) {
            if (!a0.a.f1532d || !view.isAttachedToWindow()) {
                return null;
            }
            try {
                Object obj = a0.a.f1529a.get(view.getRootView());
                if (obj == null) {
                    return null;
                }
                Rect rect = (Rect) a0.a.f1530b.get(obj);
                Rect rect2 = (Rect) a0.a.f1531c.get(obj);
                if (rect == null || rect2 == null) {
                    return null;
                }
                a0.f fVar = new a0.b().f1533a;
                p318u0.b bVar = p318u0.b.f36475e;
                fVar.e(p318u0.b.b(rect.left, rect.top, rect.right, rect.bottom));
                fVar.g(p318u0.b.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                a0 a0VarB = fVar.b();
                a0VarB.f1528a.s(a0VarB);
                a0VarB.f1528a.d(view.getRootView());
                return a0VarB;
            } catch (IllegalAccessException e10) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                return null;
            }
        }

        public static String k(View view) {
            return view.getTransitionName();
        }

        public static float l(View view) {
            return view.getTranslationZ();
        }

        public static float m(@NonNull View view) {
            return view.getZ();
        }

        public static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        public static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        public static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        public static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void s(View view, float f10) {
            view.setElevation(f10);
        }

        public static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        public static void u(@NonNull View view, InterfaceC0600v interfaceC0600v) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, interfaceC0600v);
            }
            if (interfaceC0600v == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, interfaceC0600v));
            }
        }

        public static void v(View view, String str) {
            view.setTransitionName(str);
        }

        public static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        public static void x(@NonNull View view, float f10) {
            view.setZ(f10);
        }

        public static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        public static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class e {
        private e() {
        }

        public static a0 a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            a0 a0VarG = a0.g(null, rootWindowInsets);
            a0.l lVar = a0VarG.f1528a;
            lVar.s(a0VarG);
            lVar.d(view.getRootView());
            return a0VarG;
        }

        public static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        public static void c(@NonNull View view, int i10) {
            view.setScrollIndicators(i10);
        }

        public static void d(@NonNull View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class f {
        private f() {
        }

        public static void a(@NonNull View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        public static AutofillId b(View view) {
            return view.getAutofillId();
        }

        public static int c(View view) {
            return view.getImportantForAutofill();
        }

        public static int d(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        public static boolean e(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        public static boolean f(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        public static boolean g(View view) {
            return view.isImportantForAutofill();
        }

        public static boolean h(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        public static View i(@NonNull View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        public static boolean j(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        public static void k(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        public static void l(@NonNull View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        public static void m(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        public static void n(@NonNull View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        public static void o(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        public static void p(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class g {
        private g() {
        }

        public static void a(@NonNull View view, @NonNull final l lVar) {
            p080f0.h hVar = (p080f0.h) view.getTag(R.id.tag_unhandled_key_listeners);
            if (hVar == null) {
                hVar = new p080f0.h();
                view.setTag(R.id.tag_unhandled_key_listeners, hVar);
            }
            Objects.requireNonNull(lVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: E0.M
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return lVar.a();
                }
            };
            hVar.put(lVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        public static void e(@NonNull View view, @NonNull l lVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            p080f0.h hVar = (p080f0.h) view.getTag(R.id.tag_unhandled_key_listeners);
            if (hVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) hVar.get(lVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static <T> T f(View view, int i10) {
            return (T) view.requireViewById(i10);
        }

        public static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        public static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, H0.a aVar) {
            view.setAutofillId(aVar == null ? null : aVar.f2735a);
        }

        public static void j(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class h {
        private h() {
        }

        public static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        public static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        public static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        public static void d(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        public static void e(View view, I0.a aVar) {
            view.setContentCaptureSession(aVar == null ? null : (ContentCaptureSession) aVar.f2911a);
        }

        public static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class i {
        private i() {
        }

        public static int a(View view) {
            return view.getImportantForContentCapture();
        }

        public static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static c0 c(@NonNull View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return c0.a(windowInsetsController);
            }
            return null;
        }

        public static boolean d(View view) {
            return view.isImportantForContentCapture();
        }

        public static void e(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }

        public static void f(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static final class j {
        private j() {
        }

        public static String[] a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C0583d b(@NonNull View view, @NonNull C0583d c0583d) {
            ContentInfo contentInfoX = c0583d.f1567a.x();
            Objects.requireNonNull(contentInfoX);
            ContentInfo contentInfoJ = C0582c.j(contentInfoX);
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoJ);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoJ ? c0583d : new C0583d(new C0583d.e(contentInfoPerformReceiveContent));
        }

        public static void c(@NonNull View view, String[] strArr, InterfaceC0601w interfaceC0601w) {
            if (interfaceC0601w == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new k(interfaceC0601w));
            }
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static final class k implements OnReceiveContentListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InterfaceC0601w f1483a;

        public k(@NonNull InterfaceC0601w interfaceC0601w) {
            this.f1483a = interfaceC0601w;
        }

        public final ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            C0583d c0583d = new C0583d(new C0583d.e(contentInfo));
            C0583d c0583dA = this.f1483a.a(view, c0583d);
            if (c0583dA == null) {
                return null;
            }
            if (c0583dA == c0583d) {
                return contentInfo;
            }
            ContentInfo contentInfoX = c0583dA.f1567a.x();
            Objects.requireNonNull(contentInfoX);
            return C0582c.j(contentInfoX);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public interface l {
        boolean a();
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public static class m {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f1484d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f1485a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f1486b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f1487c = null;

        public static boolean b(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((l) arrayList.get(size)).a()) {
                    return true;
                }
            }
            return false;
        }

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f1485a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }
    }

    @Deprecated
    public L() {
    }

    @NonNull
    @Deprecated
    public static V a(@NonNull View view) {
        if (f1469a == null) {
            f1469a = new WeakHashMap<>();
        }
        V v10 = f1469a.get(view);
        if (v10 != null) {
            return v10;
        }
        V v11 = new V(view);
        f1469a.put(view, v11);
        return v11;
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = m.f1484d;
        m mVar = (m) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (mVar == null) {
            mVar = new m();
            view.setTag(R.id.tag_unhandled_key_event_manager, mVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = mVar.f1485a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = m.f1484d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (mVar.f1485a == null) {
                            mVar.f1485a = new WeakHashMap<>();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList<WeakReference<View>> arrayList3 = m.f1484d;
                            View view2 = arrayList3.get(size).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                mVar.f1485a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    mVar.f1485a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = mVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (mVar.f1486b == null) {
                    mVar.f1486b = new SparseArray<>();
                }
                mVar.f1486b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate c(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return h.a(view);
        }
        if (f1471c) {
            return null;
        }
        if (f1470b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1470b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1471c = true;
                return null;
            }
        }
        try {
            Object obj = f1470b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f1471c = true;
            return null;
        }
    }

    public static CharSequence d(@NonNull View view) {
        return new I(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).c(view);
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] f(@NonNull C3166k c3166k) {
        return Build.VERSION.SDK_INT >= 31 ? j.a(c3166k) : (String[]) c3166k.getTag(R.id.tag_on_receive_content_mime_types);
    }

    @Deprecated
    public static c0 g(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return i.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new c0(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void h(int i10, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(d(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    @NonNull
    public static a0 i(@NonNull View view, @NonNull a0 a0Var) {
        WindowInsets windowInsetsF = a0Var.f();
        if (windowInsetsF != null) {
            WindowInsets windowInsetsB = c.b(view, windowInsetsF);
            if (!windowInsetsB.equals(windowInsetsF)) {
                return a0.g(view, windowInsetsB);
            }
        }
        return a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0583d j(@NonNull View view, @NonNull C0583d c0583d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0583d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return j.b(view, c0583d);
        }
        InterfaceC0601w interfaceC0601w = (InterfaceC0601w) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC0602x interfaceC0602x = f1473e;
        if (interfaceC0601w == null) {
            if (view instanceof InterfaceC0602x) {
                interfaceC0602x = (InterfaceC0602x) view;
            }
            return interfaceC0602x.a(c0583d);
        }
        C0583d c0583dA = interfaceC0601w.a(view, c0583d);
        if (c0583dA == null) {
            return null;
        }
        if (view instanceof InterfaceC0602x) {
            interfaceC0602x = (InterfaceC0602x) view;
        }
        return interfaceC0602x.a(c0583dA);
    }

    public static void k(int i10, View view) {
        ArrayList arrayListE = e(view);
        for (int i11 = 0; i11 < arrayListE.size(); i11++) {
            if (((F0.h.a) arrayListE.get(i11)).a() == i10) {
                arrayListE.remove(i11);
                return;
            }
        }
    }

    public static void l(@NonNull View view, @NonNull F0.h.a aVar, F0.j jVar) {
        C0580a c0580a;
        F0.h.a aVar2 = new F0.h.a(null, aVar.f1954b, null, jVar, aVar.f1955c);
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        if (accessibilityDelegateC == null) {
            c0580a = null;
        } else {
            c0580a = accessibilityDelegateC instanceof C0580a.C0021a ? ((C0580a.C0021a) accessibilityDelegateC).f1526a : new C0580a(accessibilityDelegateC);
        }
        if (c0580a == null) {
            c0580a = new C0580a();
        }
        n(view, c0580a);
        k(aVar2.a(), view);
        e(view).add(aVar2);
        h(0, view);
    }

    public static void m(@NonNull View view, @NonNull @SuppressLint({"ContextFirst"}) Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            h.d(view, context, iArr, attributeSet, typedArray, i10, 0);
        }
    }

    public static void n(@NonNull View view, C0580a c0580a) {
        if (c0580a == null && (c(view) instanceof C0580a.C0021a)) {
            c0580a = new C0580a();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0580a == null ? null : c0580a.f1525b);
    }

    public static void o(@NonNull View view, CharSequence charSequence) {
        new I(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).d(view, charSequence);
        a aVar = f1474f;
        if (charSequence == null) {
            aVar.f1475a.remove(view);
            view.removeOnAttachStateChangeListener(aVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        } else {
            aVar.f1475a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(aVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
            }
        }
    }
}
