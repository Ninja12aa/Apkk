package P7;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements O7.e {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f5356a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5357b;

    /* renamed from: c, reason: collision with root package name */
    public final I7.p f5358c;

    public c(CharSequence input, int i9, I7.p pVar) {
        kotlin.jvm.internal.k.f(input, "input");
        this.f5356a = input;
        this.f5357b = i9;
        this.f5358c = pVar;
    }

    @Override // O7.e
    public final Iterator iterator() {
        return new b(this);
    }
}
