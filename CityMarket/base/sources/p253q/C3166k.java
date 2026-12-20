package p253q;

import B.q;
import E0.C0583d;
import E0.InterfaceC0602x;
import E0.L;
import J0.b;
import K0.h;
import K0.i;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: q.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: classes.dex */
public class C3166k extends EditText implements InterfaceC0602x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3159d f34797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f34799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f34800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final C3167l f34801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f34802f;

    /* JADX INFO: renamed from: q.k$a */
    /* JADX INFO: compiled from: AppCompatEditText.java */
    public class a {
        public a() {
        }
    }

    public C3166k(@NonNull Context context) {
        this(context, null);
    }

    public C3166k(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3166k(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a0.a(context);
        Y.a(this, getContext());
        C3159d c3159d = new C3159d(this);
        this.f34797a = c3159d;
        c3159d.d(attributeSet, i10);
        B b10 = new B(this);
        this.f34798b = b10;
        b10.f(attributeSet, i10);
        b10.b();
        this.f34799c = new A(this);
        this.f34800d = new i();
        C3167l c3167l = new C3167l(this);
        this.f34801e = c3167l;
        c3167l.b(attributeSet, i10);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerA = c3167l.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @NonNull
    private a getSuperCaller() {
        if (this.f34802f == null) {
            this.f34802f = new a();
        }
        return this.f34802f;
    }

    @Override // E0.InterfaceC0602x
    public final C0583d a(@NonNull C0583d c0583d) {
        return this.f34800d.a(this, c0583d);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            c3159d.a();
        }
        B b10 = this.f34798b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34798b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34798b.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        A a10;
        if (Build.VERSION.SDK_INT >= 28 || (a10 = this.f34799c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = a10.f34558b;
        return textClassifier == null ? A.a.a(a10.f34557a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        String[] strArrF;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f34798b.getClass();
        B.h(this, inputConnectionOnCreateInputConnection, editorInfo);
        C3169n.a(this, inputConnectionOnCreateInputConnection, editorInfo);
        if (inputConnectionOnCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (strArrF = L.f(this)) != null) {
            editorInfo.contentMimeTypes = strArrF;
            inputConnectionOnCreateInputConnection = new b(inputConnectionOnCreateInputConnection, false, new q(this, 3));
        }
        return this.f34801e.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && L.f(this) != null) {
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
                zA = C3177w.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i10) {
        if (Build.VERSION.SDK_INT >= 31 || L.f(this) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return super.onTextContextMenuItem(i10);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C0583d.a aVar = new C0583d.a(primaryClip, 1);
            int i11 = i10 == 16908322 ? 0 : 1;
            C0583d.c cVar = aVar.f1568a;
            cVar.d(i11);
            L.j(this, cVar.b());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34798b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f34798b;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(h.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f34801e.d(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f34801e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34797a;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        B b10 = this.f34798b;
        b10.l(colorStateList);
        b10.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        B b10 = this.f34798b;
        b10.m(mode);
        b10.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f34798b;
        if (b10 != null) {
            b10.g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        A a10;
        if (Build.VERSION.SDK_INT >= 28 || (a10 = this.f34799c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            a10.f34558b = textClassifier;
        }
    }
}
