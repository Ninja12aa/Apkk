package r0;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.y;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements ImageDecoder$OnHeaderDecodedListener {

    /* renamed from: a, reason: collision with root package name */
    private final y f14467a = y.b();

    /* renamed from: b, reason: collision with root package name */
    private final int f14468b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14469c;

    /* renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.load.b f14470d;

    /* renamed from: e, reason: collision with root package name */
    private final l f14471e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14472f;

    /* renamed from: g, reason: collision with root package name */
    private final f f14473g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public c(int i6, int i7, com.bumptech.glide.load.e eVar) {
        boolean z6;
        this.f14468b = i6;
        this.f14469c = i7;
        this.f14470d = (com.bumptech.glide.load.b) eVar.c(Downsampler.f6487f);
        this.f14471e = (l) eVar.c(l.f6563h);
        Option option = Downsampler.f6491j;
        if (eVar.c(option) != null && ((Boolean) eVar.c(option)).booleanValue()) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f14472f = z6;
        this.f14473g = (f) eVar.c(Downsampler.f6488g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ColorSpace.Named named;
        if (this.f14467a.f(this.f14468b, this.f14469c, this.f14472f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f14470d == com.bumptech.glide.load.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int i6 = this.f14468b;
        if (i6 == Integer.MIN_VALUE) {
            i6 = size.getWidth();
        }
        int i7 = this.f14469c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = size.getHeight();
        }
        float b7 = this.f14471e.b(size.getWidth(), size.getHeight(), i6, i7);
        int round = Math.round(size.getWidth() * b7);
        int round2 = Math.round(b7 * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(round, round2);
        f fVar = this.f14473g;
        if (fVar != null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((fVar == f.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i8 >= 26) {
                named = ColorSpace.Named.SRGB;
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            }
        }
    }
}
