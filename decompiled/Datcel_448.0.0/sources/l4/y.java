package l4;

import U.C0277b;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import org.apache.tika.utils.StringUtils;
import q.Z;

/* loaded from: classes.dex */
public final class y extends C0277b {

    /* renamed from: d, reason: collision with root package name */
    public final TextInputLayout f14160d;

    public y(TextInputLayout textInputLayout) {
        this.f14160d = textInputLayout;
    }

    @Override // U.C0277b
    public final void d(View view, V.g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f14160d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(text);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z8 = textInputLayout.f10507G0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        boolean z9 = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String charSequence = !isEmpty2 ? hint.toString() : StringUtils.EMPTY;
        w wVar = textInputLayout.f10532b;
        Z z10 = wVar.f14150b;
        if (z10.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(z10);
            accessibilityNodeInfo.setTraversalAfter(z10);
        } else {
            accessibilityNodeInfo.setTraversalAfter(wVar.f14152d);
        }
        if (!isEmpty) {
            gVar.k(text);
        } else if (!TextUtils.isEmpty(charSequence)) {
            gVar.k(charSequence);
            if (!z8 && placeholderText != null) {
                gVar.k(charSequence + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            gVar.k(placeholderText);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 26) {
                gVar.j(charSequence);
            } else {
                if (!isEmpty) {
                    charSequence = ((Object) text) + ", " + charSequence;
                }
                gVar.k(charSequence);
            }
            if (i9 >= 26) {
                accessibilityNodeInfo.setShowingHintText(isEmpty);
            } else {
                gVar.h(4, isEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z9) {
            if (isEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        Z z11 = textInputLayout.f10560w.f14131y;
        if (z11 != null) {
            accessibilityNodeInfo.setLabelFor(z11);
        }
        textInputLayout.f10534c.b().n(gVar);
    }

    @Override // U.C0277b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.f14160d.f10534c.b().o(accessibilityEvent);
    }
}
