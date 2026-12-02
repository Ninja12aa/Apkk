package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class l {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f1562a;

    /* renamed from: b, reason: collision with root package name */
    private final t.a f1563b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(EditText editText) {
        this.f1562a = editText;
        this.f1563b = new t.a(editText, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyListener a(KeyListener keyListener) {
        if (b(keyListener)) {
            return this.f1563b.a(keyListener);
        }
        return keyListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f1562a.getContext().obtainStyledAttributes(attributeSet, c.j.f5591g0, i6, 0);
        try {
            int i7 = c.j.f5661u0;
            boolean z6 = true;
            if (obtainStyledAttributes.hasValue(i7)) {
                z6 = obtainStyledAttributes.getBoolean(i7, true);
            }
            obtainStyledAttributes.recycle();
            e(z6);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1563b.b(inputConnection, editorInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(boolean z6) {
        this.f1563b.c(z6);
    }
}
