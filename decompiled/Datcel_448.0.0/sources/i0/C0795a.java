package i0;

import android.text.Editable;
import g0.C0747t;

/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f12418a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0795a f12419b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f12420c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f12420c;
        return cls != null ? new C0747t(cls, charSequence) : super.newEditable(charSequence);
    }
}
