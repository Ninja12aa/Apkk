package p107gc;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: gc.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2822u2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28433b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f28434c;

    public C2822u2(C2825v c2825v) {
        this.f28432a = c2825v;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        V4 v10;
        InputStream inputStream = this.f28434c;
        C2825v c2825v = this.f28432a;
        if (inputStream == null) {
            if (!this.f28433b || (v10 = (V4) c2825v.b()) == null) {
                return -1;
            }
            this.f28433b = false;
            this.f28434c = v10.b();
        }
        while (true) {
            int i10 = this.f28434c.read();
            if (i10 >= 0) {
                return i10;
            }
            V4 v11 = (V4) c2825v.b();
            if (v11 == null) {
                this.f28434c = null;
                return -1;
            }
            this.f28434c = v11.b();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        V4 v10;
        InputStream inputStream = this.f28434c;
        int i12 = 0;
        C2825v c2825v = this.f28432a;
        if (inputStream == null) {
            if (!this.f28433b || (v10 = (V4) c2825v.b()) == null) {
                return -1;
            }
            this.f28433b = false;
            this.f28434c = v10.b();
        }
        while (true) {
            int i13 = this.f28434c.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                V4 v11 = (V4) c2825v.b();
                if (v11 == null) {
                    this.f28434c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f28434c = v11.b();
            }
        }
    }
}
