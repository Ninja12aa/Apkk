package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2830v4 implements InterfaceC2823u3, InterfaceC2802r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f28441a;

    public C2830v4(C2825v c2825v) {
        this.f28441a = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return new C2783n4(this.f28441a.c());
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5(e10.getMessage(), e10);
        }
    }
}
