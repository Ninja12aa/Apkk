package t;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f14612a;

    /* renamed from: b, reason: collision with root package name */
    private int f14613b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private int f14614c = 0;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: t.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0168a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f14615a;

        /* renamed from: b, reason: collision with root package name */
        private final g f14616b;

        C0168a(EditText editText, boolean z6) {
            this.f14615a = editText;
            g gVar = new g(editText, z6);
            this.f14616b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(t.b.getInstance());
        }

        @Override // t.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new e(keyListener);
        }

        @Override // t.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            if (inputConnection instanceof c) {
                return inputConnection;
            }
            return new c(this.f14615a, inputConnection, editorInfo);
        }

        @Override // t.a.b
        void c(boolean z6) {
            this.f14616b.c(z6);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z6);
    }

    public a(EditText editText, boolean z6) {
        androidx.core.util.f.g(editText, "editText cannot be null");
        this.f14612a = new C0168a(editText, z6);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f14612a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f14612a.b(inputConnection, editorInfo);
    }

    public void c(boolean z6) {
        this.f14612a.c(z6);
    }
}
