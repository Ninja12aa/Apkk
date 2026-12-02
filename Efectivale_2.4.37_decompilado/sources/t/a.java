package t;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f14614a;

    /* renamed from: b, reason: collision with root package name */
    private int f14615b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private int f14616c = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: t.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0168a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f14617a;

        /* renamed from: b, reason: collision with root package name */
        private final g f14618b;

        C0168a(EditText editText, boolean z6) {
            this.f14617a = editText;
            g gVar = new g(editText, z6);
            this.f14618b = gVar;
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
            return new c(this.f14617a, inputConnection, editorInfo);
        }

        @Override // t.a.b
        void c(boolean z6) {
            this.f14618b.c(z6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        this.f14614a = new C0168a(editText, z6);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f14614a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f14614a.b(inputConnection, editorInfo);
    }

    public void c(boolean z6) {
        this.f14614a.c(z6);
    }
}
