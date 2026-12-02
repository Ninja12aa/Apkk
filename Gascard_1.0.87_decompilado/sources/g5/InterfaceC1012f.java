package g5;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1012f {
    void a(String str, InterfaceC1010d interfaceC1010d);

    F3.f d(C1017k c1017k);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [g5.k, java.lang.Object] */
    default F3.f e() {
        return d(new Object());
    }

    void f(String str, ByteBuffer byteBuffer);

    void h(String str, InterfaceC1010d interfaceC1010d, F3.f fVar);

    void j(String str, ByteBuffer byteBuffer, InterfaceC1011e interfaceC1011e);
}
