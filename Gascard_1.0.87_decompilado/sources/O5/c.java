package O5;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements N5.e {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f3309a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3310b;

    /* renamed from: c, reason: collision with root package name */
    public final q f3311c;

    public c(CharSequence charSequence, int i6, q qVar) {
        G5.i.f("input", charSequence);
        this.f3309a = charSequence;
        this.f3310b = i6;
        this.f3311c = qVar;
    }

    @Override // N5.e
    public final Iterator iterator() {
        return new b(this);
    }
}
