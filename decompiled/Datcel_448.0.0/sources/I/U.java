package I;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f2917a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f2918b;

    /* renamed from: c, reason: collision with root package name */
    public String f2919c;

    /* renamed from: d, reason: collision with root package name */
    public String f2920d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2921e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2922f;

    public static U a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat c3 = bundle2 != null ? IconCompat.c(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
        boolean z8 = bundle.getBoolean("isBot");
        boolean z9 = bundle.getBoolean("isImportant");
        U u6 = new U();
        u6.f2917a = charSequence;
        u6.f2918b = c3;
        u6.f2919c = string;
        u6.f2920d = string2;
        u6.f2921e = z8;
        u6.f2922f = z9;
        return u6;
    }

    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f2917a);
        IconCompat iconCompat = this.f2918b;
        if (iconCompat != null) {
            bundle = new Bundle();
            switch (iconCompat.f8820a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f8821b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f8821b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString("obj", (String) iconCompat.f8821b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f8821b);
                    break;
            }
            bundle.putInt("type", iconCompat.f8820a);
            bundle.putInt("int1", iconCompat.f8824e);
            bundle.putInt("int2", iconCompat.f8825f);
            bundle.putString("string1", iconCompat.f8829j);
            ColorStateList colorStateList = iconCompat.f8826g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f8827h;
            if (mode != IconCompat.f8819k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.f2919c);
        bundle2.putString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, this.f2920d);
        bundle2.putBoolean("isBot", this.f2921e);
        bundle2.putBoolean("isImportant", this.f2922f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof U)) {
            return false;
        }
        U u6 = (U) obj;
        String str = this.f2920d;
        String str2 = u6.f2920d;
        return (str == null && str2 == null) ? Objects.equals(Objects.toString(this.f2917a), Objects.toString(u6.f2917a)) && Objects.equals(this.f2919c, u6.f2919c) && Boolean.valueOf(this.f2921e).equals(Boolean.valueOf(u6.f2921e)) && Boolean.valueOf(this.f2922f).equals(Boolean.valueOf(u6.f2922f)) : Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f2920d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f2917a, this.f2919c, Boolean.valueOf(this.f2921e), Boolean.valueOf(this.f2922f));
    }
}
