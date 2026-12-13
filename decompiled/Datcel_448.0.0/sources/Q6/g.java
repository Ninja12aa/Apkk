package Q6;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class g implements Z6.e {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f5485a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5486b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f5487c = new AtomicBoolean(false);

    public g(FlutterJNI flutterJNI, int i9) {
        this.f5485a = flutterJNI;
        this.f5486b = i9;
    }

    @Override // Z6.e
    public final void a(ByteBuffer byteBuffer) {
        if (this.f5487c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i9 = this.f5486b;
        FlutterJNI flutterJNI = this.f5485a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i9);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i9, byteBuffer, byteBuffer.position());
        }
    }
}
