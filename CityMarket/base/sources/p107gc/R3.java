package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class R3 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f27952a;

    public R3(String str) {
        super(str);
    }

    public R3(String str, Throwable th) {
        super(str);
        this.f27952a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f27952a;
    }
}
