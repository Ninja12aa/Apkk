package t;

import android.text.Editable;
import androidx.emoji2.text.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f14619a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f14620b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f14621c;

    private b() {
        try {
            f14621c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f14620b == null) {
            synchronized (f14619a) {
                try {
                    if (f14620b == null) {
                        f14620b = new b();
                    }
                } finally {
                }
            }
        }
        return f14620b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f14621c;
        if (cls != null) {
            return k.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
