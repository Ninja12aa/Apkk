package n0;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Field;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static Field f12105a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f12106b = false;

    /* renamed from: c, reason: collision with root package name */
    public static final ViewTreeObserverOnGlobalLayoutListenerC1469p f12107c = new ViewTreeObserverOnGlobalLayoutListenerC1469p();

    public static void a(View view, T t6) {
        WindowInsets a6;
        int i6 = Build.VERSION.SDK_INT;
        WindowInsets b6 = t6.b();
        if (b6 != null) {
            if (i6 >= 30) {
                a6 = AbstractC1476x.a(view, b6);
            } else {
                a6 = r.a(view, b6);
            }
            if (!a6.equals(b6)) {
                T.c(view, a6);
            }
        }
    }

    public static View.AccessibilityDelegate b(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC1475w.a(view);
        }
        if (!f12106b) {
            if (f12105a == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    f12105a = declaredField;
                    declaredField.setAccessible(true);
                } catch (Throwable unused) {
                    f12106b = true;
                    return null;
                }
            }
            try {
                Object obj = f12105a.get(view);
                if (obj instanceof View.AccessibilityDelegate) {
                    return (View.AccessibilityDelegate) obj;
                }
                return null;
            } catch (Throwable unused2) {
                f12106b = true;
                return null;
            }
        }
        return null;
    }

    public static void c(View view, int i6) {
        Object tag;
        boolean z3;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i7 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            if (i7 >= 28) {
                tag = AbstractC1474v.a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            if (((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i8 = 32;
            if (view.getAccessibilityLiveRegion() == 0 && !z3) {
                if (i6 == 32) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    view.onInitializeAccessibilityEvent(obtain);
                    obtain.setEventType(32);
                    obtain.setContentChangeTypes(i6);
                    obtain.setSource(view);
                    view.onPopulateAccessibilityEvent(obtain);
                    List<CharSequence> text = obtain.getText();
                    if (i7 >= 28) {
                        charSequence = AbstractC1474v.a(view);
                    } else {
                        Object tag2 = view.getTag(R.id.tag_accessibility_pane_title);
                        if (CharSequence.class.isInstance(tag2)) {
                            charSequence = tag2;
                        }
                    }
                    text.add(charSequence);
                    accessibilityManager.sendAccessibilityEvent(obtain);
                    return;
                }
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                        return;
                    } catch (AbstractMethodError e5) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e5);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            if (!z3) {
                i8 = RecognitionOptions.PDF417;
            }
            obtain2.setEventType(i8);
            obtain2.setContentChangeTypes(i6);
            if (z3) {
                List<CharSequence> text2 = obtain2.getText();
                if (i7 >= 28) {
                    charSequence = AbstractC1474v.a(view);
                } else {
                    Object tag3 = view.getTag(R.id.tag_accessibility_pane_title);
                    if (CharSequence.class.isInstance(tag3)) {
                        charSequence = tag3;
                    }
                }
                text2.add(charSequence);
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
            }
            view.sendAccessibilityEventUnchecked(obtain2);
        }
    }

    public static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1475w.b(view, context, iArr, attributeSet, typedArray, i6, 0);
        }
    }

    public static void e(View view, C1455b c1455b) {
        C1454a c1454a;
        if (c1455b == null && (b(view) instanceof C1454a)) {
            c1455b = new C1455b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (c1455b == null) {
            c1454a = null;
        } else {
            c1454a = c1455b.f12069b;
        }
        view.setAccessibilityDelegate(c1454a);
    }

    public static void f(View view, CharSequence charSequence) {
        boolean z3;
        new C1468o(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).f(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC1469p viewTreeObserverOnGlobalLayoutListenerC1469p = f12107c;
        if (charSequence != null) {
            WeakHashMap weakHashMap = viewTreeObserverOnGlobalLayoutListenerC1469p.f12096H;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z3));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1469p);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1469p);
                return;
            }
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC1469p.f12096H.remove(view);
        view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1469p);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1469p);
    }
}
