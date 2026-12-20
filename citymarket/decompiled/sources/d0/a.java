package d0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f26028a;

    /* renamed from: b, reason: collision with root package name */
    private int f26029b = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* renamed from: c, reason: collision with root package name */
    private int f26030c = 0;

    /* renamed from: d0.a$a, reason: collision with other inner class name */
    private static class C0186a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f26031a;

        /* renamed from: b, reason: collision with root package name */
        private final g f26032b;

        C0186a(EditText editText, boolean z10) {
            this.f26031a = editText;
            g gVar = new g(editText, z10);
            this.f26032b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(d0.b.getInstance());
        }

        @Override // d0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // d0.a.b
        boolean b() {
            return this.f26032b.b();
        }

        @Override // d0.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f26031a, inputConnection, editorInfo);
        }

        @Override // d0.a.b
        void d(boolean z10) {
            this.f26032b.d(z10);
        }
    }

    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract boolean b();

        abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void d(boolean z10);
    }

    public a(EditText editText, boolean z10) {
        androidx.core.util.h.h(editText, "editText cannot be null");
        this.f26028a = new C0186a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f26028a.a(keyListener);
    }

    public boolean b() {
        return this.f26028a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f26028a.c(inputConnection, editorInfo);
    }

    public void d(boolean z10) {
        this.f26028a.d(z10);
    }
}
