package T0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.util.Range;
import androidx.lifecycle.P;
import androidx.lifecycle.b0;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.s;
import java.math.BigInteger;
import kotlin.jvm.functions.Function0;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4221H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4222L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i6, Object obj) {
        super(0);
        this.f4221H = i6;
        this.f4222L = obj;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4221H) {
            case 0:
                k kVar = (k) this.f4222L;
                return BigInteger.valueOf(kVar.f4224H).shiftLeft(32).or(BigInteger.valueOf(kVar.f4225L)).shiftLeft(32).or(BigInteger.valueOf(kVar.f4226M));
            case 1:
                return P.e((b0) this.f4222L);
            case 2:
                ((s) this.f4222L).f9635X.set(true);
                return C1686n.f12852a;
            case 3:
                Matrix matrix = new Matrix();
                io.sentry.android.replay.screenshot.d dVar = (io.sentry.android.replay.screenshot.d) this.f4222L;
                matrix.preScale(dVar.f9643d.getScaleFactorX(), dVar.f9643d.getScaleFactorY());
                return matrix;
            case 4:
                return new Canvas((Bitmap) ((io.sentry.android.replay.util.g) this.f4222L).f9728H.getValue());
            default:
                io.sentry.android.replay.video.d dVar2 = (io.sentry.android.replay.video.d) this.f4222L;
                io.sentry.android.replay.video.a aVar = dVar2.f9749b;
                SentryOptions sentryOptions = dVar2.f9748a;
                String str = aVar.f9740f;
                int i6 = aVar.f9739e;
                try {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = dVar2.f9751d.getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
                    if (videoCapabilities != null && !videoCapabilities.getBitrateRange().contains((Range<Integer>) Integer.valueOf(i6))) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Encoder doesn't support the provided bitRate: " + i6 + ", the value will be clamped to the closest one", new Object[0]);
                        Integer clamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6));
                        G5.i.e("clamp(...)", clamp);
                        i6 = clamp.intValue();
                    }
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, "Could not retrieve MediaCodec info", th);
                }
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, aVar.f9736b, aVar.f9737c);
                G5.i.e("createVideoFormat(...)", createVideoFormat);
                createVideoFormat.setInteger("color-format", 2130708361);
                createVideoFormat.setInteger("bitrate", i6);
                createVideoFormat.setFloat("frame-rate", aVar.f9738d);
                createVideoFormat.setInteger("i-frame-interval", 6);
                return createVideoFormat;
        }
    }
}
