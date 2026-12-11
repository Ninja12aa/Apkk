package o0;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i extends h {
    @Override // o0.h
    public final Font h(t0.g gVar) {
        Font d4;
        Uri uri = gVar.f11802a;
        String authority = Objects.equals(uri.getScheme(), "systemfont") ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface create = Typeface.create(authority, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create == null || create.equals(create2)) {
                create = null;
            }
            if (create != null && (d4 = c.d(create)) != null) {
                String str = gVar.f11806e;
                if (TextUtils.isEmpty(str)) {
                    return d4;
                }
                try {
                    return new Font.Builder(d4).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
