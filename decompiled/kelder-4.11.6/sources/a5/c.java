package a5;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements Z4.e {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f5272a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5273b;

    /* renamed from: c, reason: collision with root package name */
    public final n f5274c;

    public c(CharSequence input, int i5, n nVar) {
        kotlin.jvm.internal.l.f(input, "input");
        this.f5272a = input;
        this.f5273b = i5;
        this.f5274c = nVar;
    }

    @Override // Z4.e
    public final Iterator iterator() {
        return new b(this);
    }
}
