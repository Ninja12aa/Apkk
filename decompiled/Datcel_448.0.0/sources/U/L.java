package U;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.linn.datcel.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import q.C1141v;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f6624a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Field f6625b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f6626c = false;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6627d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: e, reason: collision with root package name */
    public static final C0298x f6628e = new C0298x();

    /* renamed from: f, reason: collision with root package name */
    public static final ViewTreeObserverOnGlobalLayoutListenerC0300z f6629f = new ViewTreeObserverOnGlobalLayoutListenerC0300z();

    public static P a(View view) {
        if (f6624a == null) {
            f6624a = new WeakHashMap();
        }
        P p9 = (P) f6624a.get(view);
        if (p9 != null) {
            return p9;
        }
        P p10 = new P(view);
        f6624a.put(view, p10);
        return p10;
    }

    public static void b(View view, q0 q0Var) {
        int i9 = Build.VERSION.SDK_INT;
        WindowInsets f9 = q0Var.f();
        if (f9 != null) {
            WindowInsets a2 = i9 >= 30 ? I.a(view, f9) : B.a(view, f9);
            if (a2.equals(f9)) {
                return;
            }
            q0.g(view, a2);
        }
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = K.f6620d;
        K k2 = (K) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (k2 == null) {
            k2 = new K();
            k2.f6621a = null;
            k2.f6622b = null;
            k2.f6623c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, k2);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = k2.f6621a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = K.f6620d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (k2.f6621a == null) {
                            k2.f6621a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = K.f6620d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                k2.f6621a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    k2.f6621a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a2 = k2.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (k2.f6622b == null) {
                    k2.f6622b = new SparseArray();
                }
                k2.f6622b.put(keyCode, new WeakReference(a2));
            }
        }
        return a2 != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return H.a(view);
        }
        if (f6626c) {
            return null;
        }
        if (f6625b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f6625b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f6626c = true;
                return null;
            }
        }
        try {
            Object obj = f6625b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f6626c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = G.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(C1141v c1141v) {
        return Build.VERSION.SDK_INT >= 31 ? J.a(c1141v) : (String[]) c1141v.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void h(View view, int i9) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z8 = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z8) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z8 ? 32 : 2048);
                obtain.setContentChangeTypes(i9);
                if (z8) {
                    obtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i9 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i9);
                        return;
                    } catch (AbstractMethodError e9) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e9);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i9);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0281f i(View view, C0281f c0281f) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0281f + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return J.b(view, c0281f);
        }
        X.j jVar = (X.j) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC0290o interfaceC0290o = f6628e;
        if (jVar == null) {
            if (view instanceof InterfaceC0290o) {
                interfaceC0290o = (InterfaceC0290o) view;
            }
            return interfaceC0290o.a(c0281f);
        }
        C0281f a2 = X.j.a(view, c0281f);
        if (a2 == null) {
            return null;
        }
        if (view instanceof InterfaceC0290o) {
            interfaceC0290o = (InterfaceC0290o) view;
        }
        return interfaceC0290o.a(a2);
    }

    public static void j(View view, int i9) {
        ArrayList f9 = f(view);
        for (int i10 = 0; i10 < f9.size(); i10++) {
            if (((V.e) f9.get(i10)).a() == i9) {
                f9.remove(i10);
                return;
            }
        }
    }

    public static void k(View view, V.e eVar, V.q qVar) {
        V.e eVar2 = new V.e(null, eVar.f6897b, null, qVar, eVar.f6898c);
        View.AccessibilityDelegate d4 = d(view);
        C0277b c0277b = d4 == null ? null : d4 instanceof C0276a ? ((C0276a) d4).f6662a : new C0277b(d4);
        if (c0277b == null) {
            c0277b = new C0277b();
        }
        m(view, c0277b);
        j(view, eVar2.a());
        f(view).add(eVar2);
        h(view, 0);
    }

    public static void l(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            H.b(view, context, iArr, attributeSet, typedArray, i9, 0);
        }
    }

    public static void m(View view, C0277b c0277b) {
        if (c0277b == null && (d(view) instanceof C0276a)) {
            c0277b = new C0277b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0277b == null ? null : c0277b.f6666b);
    }

    public static void n(View view, CharSequence charSequence) {
        new C0299y(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).d(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC0300z viewTreeObserverOnGlobalLayoutListenerC0300z = f6629f;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC0300z.f6724a.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC0300z);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0300z);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC0300z.f6724a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC0300z);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0300z);
            }
        }
    }
}
