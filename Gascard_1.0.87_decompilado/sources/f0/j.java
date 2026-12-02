package f0;

import O2.D6;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class j extends D6 {
    public static Font g(FontFamily fontFamily, int i6) {
        int i7;
        int i8;
        if ((i6 & 1) != 0) {
            i7 = 700;
        } else {
            i7 = 400;
        }
        if ((i6 & 2) != 0) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        FontStyle fontStyle = new FontStyle(i7, i8);
        Font font = fontFamily.getFont(0);
        int j = j(fontStyle, font.getStyle());
        for (int i9 = 1; i9 < fontFamily.getSize(); i9++) {
            Font font2 = fontFamily.getFont(i9);
            int j6 = j(fontStyle, font2.getStyle());
            if (j6 < j) {
                font = font2;
                j = j6;
            }
        }
        return font;
    }

    public static int j(FontStyle fontStyle, FontStyle fontStyle2) {
        int i6;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i6 = 0;
        } else {
            i6 = 2;
        }
        return abs + i6;
    }

    @Override // O2.D6
    public final Typeface a(Context context, e0.e eVar, Resources resources, int i6) {
        try {
            FontFamily.Builder builder = null;
            for (e0.f fVar : eVar.f7272a) {
                try {
                    Font build = new Font.Builder(resources, fVar.f7278f).setWeight(fVar.f7274b).setSlant(fVar.f7275c ? 1 : 0).setTtcIndex(fVar.f7277e).setFontVariationSettings(fVar.f7276d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(g(build2, i6).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // O2.D6
    public final Typeface b(Context context, k0.g[] gVarArr, int i6) {
        try {
            FontFamily h6 = h(gVarArr, context.getContentResolver());
            if (h6 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(h6).setStyle(g(h6, i6).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // O2.D6
    public final Typeface c(Context context, List list, int i6) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily h6 = h((k0.g[]) list.get(0), contentResolver);
            if (h6 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(h6);
            for (int i7 = 1; i7 < list.size(); i7++) {
                FontFamily h7 = h((k0.g[]) list.get(i7), contentResolver);
                if (h7 != null) {
                    customFallbackBuilder.addCustomFallback(h7);
                }
            }
            return customFallbackBuilder.setStyle(g(h6, i6).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // O2.D6
    public final Typeface d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // O2.D6
    public final Typeface e(Context context, Resources resources, int i6, String str, int i7) {
        try {
            Font build = new Font.Builder(resources, i6).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // O2.D6
    public final k0.g f(k0.g[] gVarArr, int i6) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final FontFamily h(k0.g[] gVarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (k0.g gVar : gVarArr) {
            if (Objects.equals(gVar.f11408a.getScheme(), "systemfont")) {
                font = i(gVar);
            } else {
                try {
                    Uri uri = gVar.f11408a;
                    str = gVar.f11412e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e5) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(gVar.f11410c).setSlant(gVar.f11411d ? 1 : 0).setTtcIndex(gVar.f11409b);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        font = ttcIndex.build();
                        openFileDescriptor.close();
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                        break;
                    }
                }
            }
            if (font != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(font);
                } else {
                    builder.addFont(font);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font i(k0.g gVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
