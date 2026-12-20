package d0;

import android.text.Editable;
import androidx.emoji2.text.o;

/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f26033a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f26034b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f26035c;

    private b() {
        try {
            f26035c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f26034b == null) {
            synchronized (f26033a) {
                try {
                    if (f26034b == null) {
                        f26034b = new b();
                    }
                } finally {
                }
            }
        }
        return f26034b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f26035c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
