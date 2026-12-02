package n0;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.github.dart_lang.jni.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import o0.C1493c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1455b {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f12067c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f12068a;

    /* renamed from: b, reason: collision with root package name */
    public final C1454a f12069b;

    public C1455b() {
        this(f12067c);
    }

    public void a(View view, AccessibilityEvent accessibilityEvent) {
        this.f12068a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void b(View view, o0.d dVar) {
        this.f12068a.onInitializeAccessibilityNodeInfo(view, dVar.f12179a);
    }

    public boolean c(View view, int i6, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        ClickableSpan[] clickableSpanArr;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i7 = 0; i7 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C1493c) list.get(i7)).f12176a).getId() != i6; i7++) {
        }
        boolean performAccessibilityAction = this.f12068a.performAccessibilityAction(view, i6, bundle);
        if (!performAccessibilityAction && i6 == R.id.accessibility_action_clickable_span && bundle != null) {
            int i8 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
            if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i8)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
                CharSequence text = view.createAccessibilityNodeInfo().getText();
                if (text instanceof Spanned) {
                    clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                } else {
                    clickableSpanArr = null;
                }
                for (int i9 = 0; clickableSpanArr != null && i9 < clickableSpanArr.length; i9++) {
                    if (clickableSpan.equals(clickableSpanArr[i9])) {
                        clickableSpan.onClick(view);
                        return true;
                    }
                }
            }
            return false;
        }
        return performAccessibilityAction;
    }

    public C1455b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f12068a = accessibilityDelegate;
        this.f12069b = new C1454a(this);
    }
}
