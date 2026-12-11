package o0;

import Y2.AbstractC0375b0;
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
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import n0.C1626e;
import n0.C1627f;

/* loaded from: classes.dex */
public class h extends AbstractC0375b0 {
    public static Font f(FontFamily fontFamily, int i5) {
        FontStyle fontStyle = new FontStyle((i5 & 1) != 0 ? Constants.FROZEN_FRAME_TIME : 400, (i5 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int i6 = i(fontStyle, font.getStyle());
        for (int i7 = 1; i7 < fontFamily.getSize(); i7++) {
            Font font2 = fontFamily.getFont(i7);
            int i8 = i(fontStyle, font2.getStyle());
            if (i8 < i6) {
                font = font2;
                i6 = i8;
            }
        }
        return font;
    }

    public static int i(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface a(Context context, C1626e c1626e, Resources resources, int i5) {
        try {
            FontFamily.Builder builder = null;
            for (C1627f c1627f : c1626e.f11248a) {
                try {
                    Font build = new Font.Builder(resources, c1627f.f11254f).setWeight(c1627f.f11250b).setSlant(c1627f.f11251c ? 1 : 0).setTtcIndex(c1627f.f11253e).setFontVariationSettings(c1627f.f11252d).build();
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
            return new Typeface.CustomFallbackBuilder(build2).setStyle(f(build2, i5).getStyle()).build();
        } catch (Exception e6) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e6);
            return null;
        }
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface b(Context context, t0.g[] gVarArr, int i5) {
        try {
            FontFamily g2 = g(gVarArr, context.getContentResolver());
            if (g2 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(g2).setStyle(f(g2, i5).getStyle()).build();
        } catch (Exception e6) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e6);
            return null;
        }
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface c(Context context, List list, int i5) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily g2 = g((t0.g[]) list.get(0), contentResolver);
            if (g2 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(g2);
            for (int i6 = 1; i6 < list.size(); i6++) {
                FontFamily g6 = g((t0.g[]) list.get(i6), contentResolver);
                if (g6 != null) {
                    customFallbackBuilder.addCustomFallback(g6);
                }
            }
            return customFallbackBuilder.setStyle(f(g2, i5).getStyle()).build();
        } catch (Exception e6) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e6);
            return null;
        }
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        try {
            Font build = new Font.Builder(resources, i5).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e6) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e6);
            return null;
        }
    }

    public final FontFamily g(t0.g[] gVarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (t0.g gVar : gVarArr) {
            if (Objects.equals(gVar.f11802a.getScheme(), "systemfont")) {
                font = h(gVar);
            } else {
                try {
                    Uri uri = gVar.f11802a;
                    str = gVar.f11806e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e6) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e6);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(gVar.f11804c).setSlant(gVar.f11805d ? 1 : 0).setTtcIndex(gVar.f11803b);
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

    public Font h(t0.g gVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
