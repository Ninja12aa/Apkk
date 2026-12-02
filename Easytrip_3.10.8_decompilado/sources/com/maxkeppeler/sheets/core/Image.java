package com.maxkeppeler.sheets.core;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.request.ImageRequest;
import coil.size.Scale;
import coil.size.SizeResolver;
import coil.transition.Transition;
import com.facebook.share.internal.ShareConstants;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* compiled from: Image.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B2\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\tB2\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\fB2\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\r\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\u000eB2\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\u0011B4\b\u0016\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\u0014B2\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\u0017B2\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u001bJ#\u0010)\u001a\u00020\u00062\u001b\u0010\u0004\u001a\u0017\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`(¢\u0006\u0002\b\bR\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@BX\u0080.¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R)\u0010!\u001a\u0017\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`#¢\u0006\u0002\b\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R#\u0010&\u001a\u0017\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`(¢\u0006\u0002\b\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/maxkeppeler/sheets/core/Image;", "Lcom/maxkeppeler/sheets/core/ImageSource;", ShareConstants.MEDIA_URI, "", "builder", "Lkotlin/Function1;", "", "Lcom/maxkeppeler/sheets/core/ImageBuilder;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "url", "Lokhttp3/HttpUrl;", "(Lokhttp3/HttpUrl;Lkotlin/jvm/functions/Function1;)V", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)V", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "drawableRes", "", "(ILkotlin/jvm/functions/Function1;)V", "drawable", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;)V", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function1;)V", "()V", "<set-?>", "", "any", "getAny$core", "()Ljava/lang/Object;", "coilRequestBuilder", "Lcoil/request/ImageRequest$Builder;", "Lcom/maxkeppeler/sheets/core/CoiImageRequestBuilder;", "getCoilRequestBuilder$core", "()Lkotlin/jvm/functions/Function1;", "imageRequestBuilder", "Lcom/maxkeppeler/sheets/core/ImageRequest;", "Lcom/maxkeppeler/sheets/core/ImageRequestBuilder;", "setupRequest", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class Image extends ImageSource {
    private Object any;
    private Function1<? super ImageRequest, Unit> imageRequestBuilder;

    private Image() {
        this.imageRequestBuilder = new Function1<ImageRequest, Unit>() { // from class: com.maxkeppeler.sheets.core.Image$imageRequestBuilder$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageRequest imageRequest) {
                invoke2(imageRequest);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageRequest receiver) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                receiver.crossfade(true);
            }
        };
    }

    public final Object getAny$core() {
        Object obj = this.any;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("any");
        }
        return obj;
    }

    public final Function1<ImageRequest.Builder, Unit> getCoilRequestBuilder$core() {
        return new Function1<ImageRequest.Builder, Unit>() { // from class: com.maxkeppeler.sheets.core.Image$coilRequestBuilder$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageRequest.Builder builder) {
                invoke2(builder);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageRequest.Builder receiver) {
                Function1 function1;
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                ImageRequest imageRequest = new ImageRequest();
                function1 = Image.this.imageRequestBuilder;
                function1.invoke(imageRequest);
                Scale scale = imageRequest.getScale();
                if (scale != null) {
                    receiver.scale(scale);
                }
                SizeResolver size = imageRequest.getSize();
                if (size != null) {
                    receiver.size(size);
                }
                Integer placeholderResId = imageRequest.getPlaceholderResId();
                if (placeholderResId != null) {
                    receiver.placeholder(placeholderResId.intValue());
                }
                Drawable placeholderDrawable = imageRequest.getPlaceholderDrawable();
                if (placeholderDrawable != null) {
                    receiver.placeholder(placeholderDrawable);
                }
                Integer errorResId = imageRequest.getErrorResId();
                if (errorResId != null) {
                    receiver.error(errorResId.intValue());
                }
                Drawable errorDrawable = imageRequest.getErrorDrawable();
                if (errorDrawable != null) {
                    receiver.error(errorDrawable);
                }
                Integer fallbackResId = imageRequest.getFallbackResId();
                if (fallbackResId != null) {
                    receiver.fallback(fallbackResId.intValue());
                }
                Drawable fallbackDrawable = imageRequest.getFallbackDrawable();
                if (fallbackDrawable != null) {
                    receiver.fallback(fallbackDrawable);
                }
                Transition transition = imageRequest.getTransition();
                if (transition != null) {
                    receiver.transition(transition);
                }
                Bitmap.Config bitmapConfig = imageRequest.getBitmapConfig();
                if (bitmapConfig != null) {
                    receiver.bitmapConfig(bitmapConfig);
                }
            }
        };
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(String uri, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.any = uri;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(HttpUrl url, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(url, "url");
        this.any = url;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(HttpUrl httpUrl, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpUrl, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(Uri uri, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.any = uri;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(Uri uri, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(File file, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(file, "file");
        this.any = file;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(File file, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    public Image(int i, Function1<? super Image, Unit> function1) {
        this();
        this.any = Integer.valueOf(i);
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (Function1<? super Image, Unit>) function1);
        if ((i2 & 2) != 0) {
            function1 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(Drawable drawable, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.any = drawable;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(Drawable drawable, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Image(Bitmap bitmap, Function1<? super Image, Unit> function1) {
        this();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.any = bitmap;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Image(Bitmap bitmap, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, (Function1<? super Image, Unit>) function1);
        if ((i & 2) != 0) {
            function1 = null;
        }
    }

    public final void setupRequest(Function1<? super ImageRequest, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.imageRequestBuilder = builder;
    }
}
