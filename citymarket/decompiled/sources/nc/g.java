package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class g extends IOException {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f31981a;

    g(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f31981a;
    }

    g(String str, Throwable th) {
        super(str);
        this.f31981a = th;
    }
}
