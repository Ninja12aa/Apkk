package o1;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;
import k1.c;
import k1.u;
import w1.f;
import w1.l;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static final Object f32100d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final Context f32101a;

    /* renamed from: b, reason: collision with root package name */
    private final String f32102b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f32103c;

    public b(Drawable.Callback callback, String str, c cVar, Map map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            str = str + '/';
        }
        this.f32102b = str;
        this.f32103c = map;
        d(cVar);
        this.f32101a = !(callback instanceof View) ? null : ((View) callback).getContext().getApplicationContext();
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f32100d) {
            ((u) this.f32103c.get(str)).f(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        Bitmap l10;
        u uVar = (u) this.f32103c.get(str);
        if (uVar == null) {
            return null;
        }
        Bitmap a10 = uVar.a();
        if (a10 != null) {
            return a10;
        }
        Context context = this.f32101a;
        if (context == null) {
            return null;
        }
        String b10 = uVar.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!b10.startsWith("data:") || b10.indexOf("base64,") <= 0) {
            try {
                if (TextUtils.isEmpty(this.f32102b)) {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f32102b + b10), null, options);
                    if (decodeStream == null) {
                        f.c("Decoded image `" + str + "` is null.");
                        return null;
                    }
                    l10 = l.l(decodeStream, uVar.e(), uVar.c());
                } catch (IllegalArgumentException e10) {
                    f.d("Unable to decode image `" + str + "`.", e10);
                    return null;
                }
            } catch (IOException e11) {
                f.d("Unable to open asset.", e11);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(b10.substring(b10.indexOf(44) + 1), 0);
                l10 = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
            } catch (IllegalArgumentException e12) {
                f.d("data URL did not have correct base64 format.", e12);
                return null;
            }
        }
        return c(str, l10);
    }

    public boolean b(Context context) {
        if (this.f32101a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f32101a;
    }

    public void d(c cVar) {
    }
}
