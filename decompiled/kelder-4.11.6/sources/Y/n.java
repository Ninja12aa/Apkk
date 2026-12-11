package Y;

import X2.AbstractC0339v3;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class n implements f {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4114a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f4115b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final int f4116c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4117d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f4118e;

    /* renamed from: f, reason: collision with root package name */
    public long f4119f;

    public n(i iVar) {
        this.f4116c = iVar.a();
        this.f4117d = iVar.f4092b;
    }

    public final void a() {
        v0.e.g(!this.f4115b.get(), "AudioStream has been released.");
    }

    @Override // Y.f
    public final j read(ByteBuffer byteBuffer) {
        a();
        v0.e.g(this.f4114a.get(), "AudioStream has not been started.");
        long remaining = byteBuffer.remaining();
        int i5 = this.f4116c;
        long b2 = AbstractC0339v3.b(i5, remaining);
        long j = i5;
        v0.e.b(j > 0, "bytesPerFrame must be greater than 0.");
        int i6 = (int) (j * b2);
        if (i6 <= 0) {
            return new j(0, this.f4119f);
        }
        long a3 = this.f4119f + AbstractC0339v3.a(this.f4117d, b2);
        long nanoTime = a3 - System.nanoTime();
        if (nanoTime > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(nanoTime));
            } catch (InterruptedException e6) {
                B5.a.i("SilentAudioStream", "Ignore interruption", e6);
            }
        }
        v0.e.g(i6 <= byteBuffer.remaining(), null);
        byte[] bArr = this.f4118e;
        if (bArr == null || bArr.length < i6) {
            this.f4118e = new byte[i6];
        }
        int position = byteBuffer.position();
        byteBuffer.put(this.f4118e, 0, i6).limit(position + i6).position(position);
        j jVar = new j(i6, this.f4119f);
        this.f4119f = a3;
        return jVar;
    }
}
