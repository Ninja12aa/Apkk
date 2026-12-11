package J0;

import H0.u;
import android.text.Editable;

/* loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f2135a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f2136b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f2137c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f2137c;
        return cls != null ? new u(cls, charSequence) : super.newEditable(charSequence);
    }
}
