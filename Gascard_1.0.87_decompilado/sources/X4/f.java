package X4;

import g5.InterfaceC1011e;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements InterfaceC1011e {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f5190a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5191b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f5192c = new AtomicBoolean(false);

    public f(FlutterJNI flutterJNI, int i6) {
        this.f5190a = flutterJNI;
        this.f5191b = i6;
    }

    @Override // g5.InterfaceC1011e
    public final void a(ByteBuffer byteBuffer) {
        if (!this.f5192c.getAndSet(true)) {
            int i6 = this.f5191b;
            FlutterJNI flutterJNI = this.f5190a;
            if (byteBuffer == null) {
                flutterJNI.invokePlatformMessageEmptyResponseCallback(i6);
                return;
            } else {
                flutterJNI.invokePlatformMessageResponseCallback(i6, byteBuffer, byteBuffer.position());
                return;
            }
        }
        throw new IllegalStateException("Reply already submitted");
    }
}
