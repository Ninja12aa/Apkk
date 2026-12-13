package C0;

import android.util.Base64;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements w4.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f994a;

    public /* synthetic */ r(int i9) {
        this.f994a = i9;
    }

    @Override // w4.h
    public final Object get() {
        switch (this.f994a) {
            case 0:
                return new C0018k(new W0.e(), 50000, 50000, PipesIterator.DEFAULT_QUEUE_SIZE, 2000, -1, false, 0);
            case 1:
                byte[] bArr = new byte[12];
                D0.h.f1273i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 2:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e9) {
                    throw new IllegalStateException(e9);
                }
            default:
                throw new IllegalStateException();
        }
    }
}
