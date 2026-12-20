package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* loaded from: classes.dex */
class n {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f1889a;

    /* renamed from: b, reason: collision with root package name */
    private final d0.a f1890b;

    n(EditText editText) {
        this.f1889a = editText;
        this.f1890b = new d0.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1890b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f1890b.b();
    }

    void d(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f1889a.getContext().obtainStyledAttributes(attributeSet, f.j.f27643i0, i10, 0);
        try {
            boolean z10 = obtainStyledAttributes.hasValue(f.j.f27713w0) ? obtainStyledAttributes.getBoolean(f.j.f27713w0, true) : true;
            obtainStyledAttributes.recycle();
            f(z10);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection e(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1890b.c(inputConnection, editorInfo);
    }

    void f(boolean z10) {
        this.f1890b.d(z10);
    }
}
