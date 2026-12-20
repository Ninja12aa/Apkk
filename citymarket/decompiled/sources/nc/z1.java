package nc;

import java.io.InputStream;

/* loaded from: classes3.dex */
abstract class z1 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    protected final InputStream f32052a;

    /* renamed from: b, reason: collision with root package name */
    private int f32053b;

    z1(InputStream inputStream, int i10) {
        this.f32052a = inputStream;
        this.f32053b = i10;
    }

    int a() {
        return this.f32053b;
    }

    protected void b(boolean z10) {
        InputStream inputStream = this.f32052a;
        if (inputStream instanceof w1) {
            ((w1) inputStream).d(z10);
        }
    }
}
