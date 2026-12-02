package f0;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends j {
    @Override // f0.j
    public final Font i(k0.g gVar) {
        String str;
        Font d6;
        Uri uri = gVar.f11408a;
        boolean equals = Objects.equals(uri.getScheme(), "systemfont");
        String str2 = gVar.f11412e;
        if (equals) {
            str = uri.getAuthority();
        } else {
            str = null;
        }
        if (str != null) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create == null || create.equals(create2)) {
                create = null;
            }
            if (create != null && (d6 = AbstractC0932e.d(create)) != null) {
                if (TextUtils.isEmpty(str2)) {
                    return d6;
                }
                try {
                    return new Font.Builder(d6).setFontVariationSettings(str2).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
