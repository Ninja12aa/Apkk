package t0;

import a1.k;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final List f14643a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f14644b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Resource {

        /* renamed from: b, reason: collision with root package name */
        private final AnimatedImageDrawable f14645b;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f14645b = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f14645b;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public void b() {
            this.f14645b.stop();
            this.f14645b.clearAnimationCallbacks();
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public int c() {
            return this.f14645b.getIntrinsicWidth() * this.f14645b.getIntrinsicHeight() * k.i(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public Class d() {
            return Drawable.class;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements ResourceDecoder {

        /* renamed from: a, reason: collision with root package name */
        private final c f14646a;

        b(c cVar) {
            this.f14646a = cVar;
        }

        @Override // com.bumptech.glide.load.ResourceDecoder
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Resource b(ByteBuffer byteBuffer, int i6, int i7, com.bumptech.glide.load.e eVar) {
            return this.f14646a.b(ImageDecoder.createSource(byteBuffer), i6, i7, eVar);
        }

        @Override // com.bumptech.glide.load.ResourceDecoder
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ByteBuffer byteBuffer, com.bumptech.glide.load.e eVar) {
            return this.f14646a.d(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: t0.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0169c implements ResourceDecoder {

        /* renamed from: a, reason: collision with root package name */
        private final c f14647a;

        C0169c(c cVar) {
            this.f14647a = cVar;
        }

        @Override // com.bumptech.glide.load.ResourceDecoder
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Resource b(InputStream inputStream, int i6, int i7, com.bumptech.glide.load.e eVar) {
            return this.f14647a.b(ImageDecoder.createSource(a1.a.b(inputStream)), i6, i7, eVar);
        }

        @Override // com.bumptech.glide.load.ResourceDecoder
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(InputStream inputStream, com.bumptech.glide.load.e eVar) {
            return this.f14647a.c(inputStream);
        }
    }

    private c(List list, ArrayPool arrayPool) {
        this.f14643a = list;
        this.f14644b = arrayPool;
    }

    public static ResourceDecoder a(List list, ArrayPool arrayPool) {
        return new b(new c(list, arrayPool));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            if (Build.VERSION.SDK_INT < 31 || imageType != ImageHeaderParser.ImageType.ANIMATED_AVIF) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static ResourceDecoder f(List list, ArrayPool arrayPool) {
        return new C0169c(new c(list, arrayPool));
    }

    Resource b(ImageDecoder.Source source, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(source, new r0.c(i6, i7, eVar));
        if (t0.a.a(decodeDrawable)) {
            return new a(t0.b.a(decodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(ImageHeaderParserUtils.f(this.f14643a, inputStream, this.f14644b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(ImageHeaderParserUtils.g(this.f14643a, byteBuffer));
    }
}
