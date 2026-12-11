package w0;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import mx.kelder.R;
import x0.C1848c;
import x0.C1850e;

/* renamed from: w0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1817b {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f12326c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f12327a;

    /* renamed from: b, reason: collision with root package name */
    public final C1816a f12328b;

    public C1817b() {
        this(f12326c);
    }

    public void a(View view, AccessibilityEvent accessibilityEvent) {
        this.f12327a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void b(View view, C1850e c1850e) {
        this.f12327a.onInitializeAccessibilityNodeInfo(view, c1850e.f12394a);
    }

    public boolean c(View view, int i5, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i6 = 0; i6 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C1848c) list.get(i6)).f12391a).getId() != i5; i6++) {
        }
        boolean performAccessibilityAction = this.f12327a.performAccessibilityAction(view, i5, bundle);
        if (performAccessibilityAction || i5 != R.id.accessibility_action_clickable_span || bundle == null) {
            return performAccessibilityAction;
        }
        int i7 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i7)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i8 = 0; clickableSpanArr != null && i8 < clickableSpanArr.length; i8++) {
                if (clickableSpan.equals(clickableSpanArr[i8])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }

    public C1817b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f12327a = accessibilityDelegate;
        this.f12328b = new C1816a(this);
    }
}
