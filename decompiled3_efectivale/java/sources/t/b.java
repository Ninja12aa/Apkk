package t;

import android.text.Editable;
import androidx.emoji2.text.k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f14617a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f14618b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f14619c;

    private b() {
        try {
            f14619c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f14618b == null) {
            synchronized (f14617a) {
                try {
                    if (f14618b == null) {
                        f14618b = new b();
                    }
                } finally {
                }
            }
        }
        return f14618b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f14619c;
        if (cls != null) {
            return k.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
