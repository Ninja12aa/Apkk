package y0;

import android.text.Editable;
import w0.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1913a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f14096a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile C1913a f14097b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f14098c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f14098c;
        if (cls != null) {
            return new r(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
