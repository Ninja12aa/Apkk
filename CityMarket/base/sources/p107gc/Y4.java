package p107gc;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class Y4 implements V4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2744h1 f28105a;

    public Y4(C2744h1 c2744h1) {
        this.f28105a = c2744h1;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return new R4(this.f28105a.c());
    }

    @Override // p107gc.V4
    public final InputStream b() {
        return this.f28105a;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
