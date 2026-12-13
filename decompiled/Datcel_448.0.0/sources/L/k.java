package L;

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

/* loaded from: classes.dex */
public class k extends t2.c {
    public static Font G(FontFamily fontFamily, int i9) {
        FontStyle fontStyle = new FontStyle((i9 & 1) != 0 ? 700 : 400, (i9 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int J8 = J(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            Font font2 = fontFamily.getFont(i10);
            int J9 = J(fontStyle, font2.getStyle());
            if (J9 < J8) {
                font = font2;
                J8 = J9;
            }
        }
        return font;
    }

    public static int J(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public final FontFamily H(R.i[] iVarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (R.i iVar : iVarArr) {
            if (Objects.equals(iVar.f5652a.getScheme(), "systemfont")) {
                font = I(iVar);
            } else {
                try {
                    Uri uri = iVar.f5652a;
                    str = iVar.f5656e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e9) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(iVar.f5654c).setSlant(iVar.f5655d ? 1 : 0).setTtcIndex(iVar.f5653b);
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

    public Font I(R.i iVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // t2.c
    public final Typeface b(Context context, K.e eVar, Resources resources, int i9) {
        try {
            FontFamily.Builder builder = null;
            for (K.f fVar : eVar.f3996a) {
                try {
                    Font build = new Font.Builder(resources, fVar.f4002f).setWeight(fVar.f3998b).setSlant(fVar.f3999c ? 1 : 0).setTtcIndex(fVar.f4001e).setFontVariationSettings(fVar.f4000d).build();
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
            return new Typeface.CustomFallbackBuilder(build2).setStyle(G(build2, i9).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // t2.c
    public final Typeface c(Context context, R.i[] iVarArr, int i9) {
        try {
            FontFamily H8 = H(iVarArr, context.getContentResolver());
            if (H8 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(H8).setStyle(G(H8, i9).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // t2.c
    public final Typeface d(Context context, List list, int i9) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily H8 = H((R.i[]) list.get(0), contentResolver);
            if (H8 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(H8);
            for (int i10 = 1; i10 < list.size(); i10++) {
                FontFamily H9 = H((R.i[]) list.get(i10), contentResolver);
                if (H9 != null) {
                    customFallbackBuilder.addCustomFallback(H9);
                }
            }
            return customFallbackBuilder.setStyle(G(H8, i9).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // t2.c
    public final Typeface e(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // t2.c
    public final Typeface f(Context context, Resources resources, int i9, String str, int i10) {
        try {
            Font build = new Font.Builder(resources, i9).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // t2.c
    public final R.i j(R.i[] iVarArr, int i9) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
