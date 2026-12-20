package W0;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8723a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f8724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f8725c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f8725c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f8724b == null) {
            synchronized (f8723a) {
                try {
                    if (f8724b == null) {
                        f8724b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8724b;
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f8725c;
        return cls != null ? new U0.h(cls, charSequence) : super.newEditable(charSequence);
    }
}
