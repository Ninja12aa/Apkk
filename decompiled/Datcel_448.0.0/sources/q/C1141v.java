package q;

import C0.C0030x;
import U.C0279d;
import U.C0281f;
import U.InterfaceC0278c;
import U.InterfaceC0290o;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.linn.datcel.R;

/* renamed from: q.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1141v extends EditText implements InterfaceC0290o {

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15381a;

    /* renamed from: b, reason: collision with root package name */
    public final V f15382b;

    /* renamed from: c, reason: collision with root package name */
    public final C1094A f15383c;

    /* renamed from: d, reason: collision with root package name */
    public final X.j f15384d;

    /* renamed from: e, reason: collision with root package name */
    public final C1094A f15385e;

    /* renamed from: f, reason: collision with root package name */
    public C1139u f15386f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1141v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        S0.a(context);
        R0.a(this, getContext());
        D2.n nVar = new D2.n(this);
        this.f15381a = nVar;
        nVar.f(attributeSet, R.attr.editTextStyle);
        V v9 = new V(this);
        this.f15382b = v9;
        v9.f(attributeSet, R.attr.editTextStyle);
        v9.b();
        C1094A c1094a = new C1094A();
        c1094a.f15106b = this;
        this.f15383c = c1094a;
        this.f15384d = new X.j();
        C1094A c1094a2 = new C1094A(this);
        this.f15385e = c1094a2;
        c1094a2.b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener a2 = c1094a2.a(keyListener);
        if (a2 == keyListener) {
            return;
        }
        super.setKeyListener(a2);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    private C1139u getSuperCaller() {
        if (this.f15386f == null) {
            this.f15386f = new C1139u(this);
        }
        return this.f15386f;
    }

    @Override // U.InterfaceC0290o
    public final C0281f a(C0281f c0281f) {
        this.f15384d.getClass();
        return X.j.a(this, c0281f);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            nVar.b();
        }
        V v9 = this.f15382b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return D2.e.I(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f15382b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f15382b.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1094A c1094a;
        if (Build.VERSION.SDK_INT >= 28 || (c1094a = this.f15383c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1094a.f15107c;
        return textClassifier == null ? P.a((TextView) c1094a.f15106b) : textClassifier;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r1 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r1 != null) goto L16;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i9;
        String[] g2;
        String[] stringArray;
        InputConnection fVar;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f15382b.getClass();
        V.h(editorInfo, onCreateInputConnection, this);
        D2.e.t(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && (i9 = Build.VERSION.SDK_INT) <= 30 && (g2 = U.L.g(this)) != null) {
            W.d.a(editorInfo, g2);
            C0030x c0030x = new C0030x(this, 21);
            if (i9 >= 25) {
                fVar = new W.e(onCreateInputConnection, c0030x);
            } else {
                String[] strArr = W.d.f7165a;
                if (i9 >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                    }
                    if (strArr.length != 0) {
                        fVar = new W.f(onCreateInputConnection, c0030x);
                    }
                }
            }
            onCreateInputConnection = fVar;
        }
        return this.f15385e.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 30 || i9 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z8 = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && U.L.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z8 = AbstractC1097D.a(dragEvent, this, activity);
            }
        }
        if (z8) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i9) {
        InterfaceC0278c interfaceC0278c;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31 || U.L.g(this) == null || !(i9 == 16908322 || i9 == 16908337)) {
            return super.onTextContextMenuItem(i9);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i10 >= 31) {
                interfaceC0278c = new D0.n(primaryClip, 1);
            } else {
                C0279d c0279d = new C0279d();
                c0279d.f6668b = primaryClip;
                c0279d.f6669c = 1;
                interfaceC0278c = c0279d;
            }
            interfaceC0278c.j(i9 == 16908322 ? 0 : 1);
            U.L.i(this, interfaceC0278c.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15382b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        V v9 = this.f15382b;
        if (v9 != null) {
            v9.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(D2.e.K(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f15385e.d(z8);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f15385e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15381a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        V v9 = this.f15382b;
        v9.l(colorStateList);
        v9.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        V v9 = this.f15382b;
        v9.m(mode);
        v9.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        V v9 = this.f15382b;
        if (v9 != null) {
            v9.g(context, i9);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1094A c1094a;
        if (Build.VERSION.SDK_INT >= 28 || (c1094a = this.f15383c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1094a.f15107c = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
