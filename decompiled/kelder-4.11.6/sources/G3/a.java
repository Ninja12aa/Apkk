package G3;

import F2.C;

/* loaded from: classes.dex */
public final class a extends Exception {

    /* renamed from: S, reason: collision with root package name */
    public final int f1712S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, int i5) {
        super(str);
        C.f(str, "Provided message must not be empty.");
        this.f1712S = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Exception exc) {
        super(str, exc);
        C.f(str, "Provided message must not be empty.");
        this.f1712S = 13;
    }
}
