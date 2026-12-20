package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class T3 implements InterfaceC2823u3, InterfaceC2802r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f27994a;

    public T3(C2825v c2825v) {
        this.f27994a = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() throws R3 {
        try {
            return new L3(this.f27994a.c());
        } catch (IllegalArgumentException e10) {
            throw new R3(e10.getMessage(), e10);
        }
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new h5("unable to get DER object", e11);
        }
    }
}
