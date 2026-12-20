package W0;

import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0117a f8720a;

    /* JADX INFO: renamed from: W0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    public static class C0117a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EditText f8721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f8722b;

        public C0117a(@NonNull EditText editText, boolean z10) {
            this.f8721a = editText;
            g gVar = new g(editText, z10);
            this.f8722b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(W0.b.getInstance());
        }
    }

    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    public static class b {
    }

    public a(@NonNull EditText editText) {
        this(editText, true);
    }

    public a(@NonNull EditText editText, boolean z10) {
        D0.f.f(editText, "editText cannot be null");
        this.f8720a = new C0117a(editText, z10);
    }
}
