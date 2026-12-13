package U;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.linn.datcel.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: U.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0277b {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f6664c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f6665a;

    /* renamed from: b, reason: collision with root package name */
    public final C0276a f6666b;

    public C0277b() {
        this(f6664c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f6665a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public D0.n b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f6665a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new D0.n(accessibilityNodeProvider, 19);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f6665a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, V.g gVar) {
        this.f6665a.onInitializeAccessibilityNodeInfo(view, gVar.f6901a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f6665a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f6665a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i9, Bundle bundle) {
        boolean z8;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z9 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= list.size()) {
                break;
            }
            V.e eVar = (V.e) list.get(i10);
            if (eVar.a() == i9) {
                V.q qVar = eVar.f6899d;
                if (qVar != null) {
                    Class cls = eVar.f6898c;
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e9) {
                            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e9);
                        }
                    }
                    z8 = qVar.b(view);
                }
            } else {
                i10++;
            }
        }
        z8 = false;
        if (!z8) {
            z8 = this.f6665a.performAccessibilityAction(view, i9, bundle);
        }
        if (z8 || i9 != R.id.accessibility_action_clickable_span || bundle == null) {
            return z8;
        }
        int i11 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i11)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i12 = 0;
            while (true) {
                if (clickableSpanArr == null || i12 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i12])) {
                    clickableSpan.onClick(view);
                    z9 = true;
                    break;
                }
                i12++;
            }
        }
        return z9;
    }

    public void h(View view, int i9) {
        this.f6665a.sendAccessibilityEvent(view, i9);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f6665a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0277b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f6665a = accessibilityDelegate;
        this.f6666b = new C0276a(this);
    }
}
