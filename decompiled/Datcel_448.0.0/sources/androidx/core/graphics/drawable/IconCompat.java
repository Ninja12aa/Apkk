package androidx.core.graphics.drawable;

import M.a;
import M.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f8819k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f8820a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8821b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8822c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f8823d;

    /* renamed from: e, reason: collision with root package name */
    public int f8824e;

    /* renamed from: f, reason: collision with root package name */
    public int f8825f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f8826g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f8827h;

    /* renamed from: i, reason: collision with root package name */
    public String f8828i;

    /* renamed from: j, reason: collision with root package name */
    public String f8829j;

    public IconCompat() {
        this.f8820a = -1;
        this.f8822c = null;
        this.f8823d = null;
        this.f8824e = 0;
        this.f8825f = 0;
        this.f8826g = null;
        this.f8827h = f8819k;
        this.f8828i = null;
    }

    public static IconCompat c(Bundle bundle) {
        int i9 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i9);
        iconCompat.f8824e = bundle.getInt("int1");
        iconCompat.f8825f = bundle.getInt("int2");
        iconCompat.f8829j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f8826g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f8827h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i9) {
            case -1:
            case 1:
            case 5:
                iconCompat.f8821b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i9);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f8821b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f8821b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat d(Icon icon) {
        icon.getClass();
        int t5 = b.t(icon);
        if (t5 == 2) {
            return g(null, b.s(icon), b.r(icon));
        }
        if (t5 == 4) {
            Uri u6 = b.u(icon);
            u6.getClass();
            String uri = u6.toString();
            uri.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f8821b = uri;
            return iconCompat;
        }
        if (t5 != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.f8821b = icon;
            return iconCompat2;
        }
        Uri u9 = b.u(icon);
        u9.getClass();
        String uri2 = u9.toString();
        uri2.getClass();
        IconCompat iconCompat3 = new IconCompat(6);
        iconCompat3.f8821b = uri2;
        return iconCompat3;
    }

    public static Bitmap e(Bitmap bitmap, boolean z8) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f9 = min;
        float f10 = 0.5f * f9;
        float f11 = 0.9166667f * f10;
        if (z8) {
            float f12 = 0.010416667f * f9;
            paint.setColor(0);
            paint.setShadowLayer(f12, 0.0f, f9 * 0.020833334f, 1023410176);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.setShadowLayer(f12, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f10, f10, f11, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat f(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f8821b = bitmap;
        return iconCompat;
    }

    public static IconCompat g(Resources resources, String str, int i9) {
        str.getClass();
        if (i9 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f8824e = i9;
        if (resources != null) {
            try {
                iconCompat.f8821b = resources.getResourceName(i9);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f8821b = str;
        }
        iconCompat.f8829j = str;
        return iconCompat;
    }

    public final int h() {
        int i9 = this.f8820a;
        if (i9 == -1) {
            return b.r(this.f8821b);
        }
        if (i9 == 2) {
            return this.f8824e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri i() {
        int i9 = this.f8820a;
        if (i9 == -1) {
            return b.u(this.f8821b);
        }
        if (i9 == 4 || i9 == 6) {
            return Uri.parse((String) this.f8821b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Icon j(Context context) {
        Icon createWithBitmap;
        String str;
        InputStream openInputStream;
        int i9 = Build.VERSION.SDK_INT;
        switch (this.f8820a) {
            case -1:
                return (Icon) this.f8821b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.f8821b);
                break;
            case 2:
                int i10 = this.f8820a;
                if (i10 == -1) {
                    str = b.s(this.f8821b);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str2 = this.f8829j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) this.f8821b).split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, -1)[0] : this.f8829j;
                }
                createWithBitmap = Icon.createWithResource(str, this.f8824e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.f8821b, this.f8824e, this.f8825f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.f8821b);
                break;
            case 5:
                if (i9 < 26) {
                    createWithBitmap = Icon.createWithBitmap(e((Bitmap) this.f8821b, false));
                    break;
                } else {
                    createWithBitmap = a.a((Bitmap) this.f8821b);
                    break;
                }
            case 6:
                if (i9 >= 30) {
                    createWithBitmap = c.a(i());
                    break;
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + i());
                    }
                    Uri i11 = i();
                    String scheme = i11.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(i11);
                        } catch (Exception e9) {
                            Log.w("IconCompat", "Unable to load image from URI: " + i11, e9);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    } else {
                        try {
                            openInputStream = new FileInputStream(new File((String) this.f8821b));
                        } catch (FileNotFoundException e10) {
                            Log.w("IconCompat", "Unable to load image from path: " + i11, e10);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    }
                    if (openInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + i());
                    }
                    if (i9 < 26) {
                        createWithBitmap = Icon.createWithBitmap(e(BitmapFactory.decodeStream(openInputStream), false));
                        break;
                    } else {
                        createWithBitmap = a.a(BitmapFactory.decodeStream(openInputStream));
                        break;
                    }
                }
                break;
        }
        ColorStateList colorStateList = this.f8826g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f8827h;
        if (mode != f8819k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f8820a == -1) {
            return String.valueOf(this.f8821b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f8820a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f8820a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f8821b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f8821b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f8829j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(h())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f8824e);
                if (this.f8825f != 0) {
                    sb.append(" off=");
                    sb.append(this.f8825f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f8821b);
                break;
        }
        if (this.f8826g != null) {
            sb.append(" tint=");
            sb.append(this.f8826g);
        }
        if (this.f8827h != f8819k) {
            sb.append(" mode=");
            sb.append(this.f8827h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i9) {
        this.f8822c = null;
        this.f8823d = null;
        this.f8824e = 0;
        this.f8825f = 0;
        this.f8826g = null;
        this.f8827h = f8819k;
        this.f8828i = null;
        this.f8820a = i9;
    }
}
