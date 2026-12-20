package p107gc;

import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f27683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27684b;

    public E(InputStream inputStream, int i10) {
        this.f27683a = inputStream;
        this.f27684b = i10;
    }

    public int a() {
        return this.f27684b;
    }

    public final void b() {
        InputStream inputStream = this.f27683a;
        if (inputStream instanceof C2838x0) {
            ((C2838x0) inputStream).c(true);
        }
    }
}
