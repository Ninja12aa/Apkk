package c0;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f6319a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f6320b;

    /* renamed from: c, reason: collision with root package name */
    public String f6321c;

    /* renamed from: d, reason: collision with root package name */
    public String f6322d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6323e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6324f;

    /* JADX WARN: Type inference failed for: r5v1, types: [c0.O, java.lang.Object] */
    public static O a(Bundle bundle) {
        IconCompat iconCompat;
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        if (bundle2 != null) {
            iconCompat = IconCompat.a(bundle2);
        } else {
            iconCompat = null;
        }
        String string = bundle.getString("uri");
        String string2 = bundle.getString("key");
        boolean z3 = bundle.getBoolean("isBot");
        boolean z4 = bundle.getBoolean("isImportant");
        ?? obj = new Object();
        obj.f6319a = charSequence;
        obj.f6320b = iconCompat;
        obj.f6321c = string;
        obj.f6322d = string2;
        obj.f6323e = z3;
        obj.f6324f = z4;
        return obj;
    }

    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f6319a);
        IconCompat iconCompat = this.f6320b;
        if (iconCompat != null) {
            bundle = new Bundle();
            switch (iconCompat.f5798a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f5799b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f5799b);
                    break;
                case 2:
                case 4:
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    bundle.putString("obj", (String) iconCompat.f5799b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f5799b);
                    break;
            }
            bundle.putInt("type", iconCompat.f5798a);
            bundle.putInt("int1", iconCompat.f5802e);
            bundle.putInt("int2", iconCompat.f5803f);
            bundle.putString("string1", iconCompat.j);
            ColorStateList colorStateList = iconCompat.f5804g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f5805h;
            if (mode != IconCompat.f5797k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.f6321c);
        bundle2.putString("key", this.f6322d);
        bundle2.putBoolean("isBot", this.f6323e);
        bundle2.putBoolean("isImportant", this.f6324f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof O)) {
            return false;
        }
        O o6 = (O) obj;
        String str = this.f6322d;
        String str2 = o6.f6322d;
        if (str == null && str2 == null) {
            if (!Objects.equals(Objects.toString(this.f6319a), Objects.toString(o6.f6319a)) || !Objects.equals(this.f6321c, o6.f6321c) || !Boolean.valueOf(this.f6323e).equals(Boolean.valueOf(o6.f6323e)) || !Boolean.valueOf(this.f6324f).equals(Boolean.valueOf(o6.f6324f))) {
                return false;
            }
            return true;
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f6322d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f6319a, this.f6321c, Boolean.valueOf(this.f6323e), Boolean.valueOf(this.f6324f));
    }
}
