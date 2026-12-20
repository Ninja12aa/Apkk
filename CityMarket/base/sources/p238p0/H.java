package p238p0;

import android.app.Person;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f34205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IconCompat f34206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34210f;

    /* JADX INFO: compiled from: Person.java */
    public static class a {
        private a() {
        }

        public static H a(Person person) {
            IconCompat iconCompatA;
            b bVar = new b();
            bVar.f34211a = person.getName();
            if (person.getIcon() != null) {
                Icon icon = person.getIcon();
                PorterDuff.Mode mode = IconCompat.f14560k;
                iconCompatA = IconCompat.a.a(icon);
            } else {
                iconCompatA = null;
            }
            bVar.f34212b = iconCompatA;
            bVar.f34213c = person.getUri();
            bVar.f34214d = person.getKey();
            bVar.f34215e = person.isBot();
            bVar.f34216f = person.isImportant();
            return new H(bVar);
        }

        public static Person b(H h10) {
            Person.Builder name = new Person.Builder().setName(h10.f34205a);
            Icon iconG = null;
            IconCompat iconCompat = h10.f34206b;
            if (iconCompat != null) {
                iconCompat.getClass();
                iconG = IconCompat.a.g(iconCompat, null);
            }
            return name.setIcon(iconG).setUri(h10.f34207c).setKey(h10.f34208d).setBot(h10.f34209e).setImportant(h10.f34210f).build();
        }
    }

    /* JADX INFO: compiled from: Person.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f34211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public IconCompat f34212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f34213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f34214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f34215e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f34216f;

        public b() {
        }

        public b(H h10) {
            this.f34211a = h10.f34205a;
            this.f34212b = h10.f34206b;
            this.f34213c = h10.f34207c;
            this.f34214d = h10.f34208d;
            this.f34215e = h10.f34209e;
            this.f34216f = h10.f34210f;
        }
    }

    public H(b bVar) {
        this.f34205a = bVar.f34211a;
        this.f34206b = bVar.f34212b;
        this.f34207c = bVar.f34213c;
        this.f34208d = bVar.f34214d;
        this.f34209e = bVar.f34215e;
        this.f34210f = bVar.f34216f;
    }

    @NonNull
    public static H a(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        b bVar = new b();
        bVar.f34211a = bundle.getCharSequence(Constants.NAME);
        bVar.f34212b = bundle2 != null ? IconCompat.b(bundle2) : null;
        bVar.f34213c = bundle.getString("uri");
        bVar.f34214d = bundle.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY);
        bVar.f34215e = bundle.getBoolean("isBot");
        bVar.f34216f = bundle.getBoolean("isImportant");
        return new H(bVar);
    }

    @NonNull
    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence(Constants.NAME, this.f34205a);
        IconCompat iconCompat = this.f34206b;
        if (iconCompat != null) {
            bundle = new Bundle();
            switch (iconCompat.f14561a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f14562b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f14562b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString("obj", (String) iconCompat.f14562b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f14562b);
                    break;
            }
            bundle.putInt(S0.f24292a, iconCompat.f14561a);
            bundle.putInt("int1", iconCompat.f14565e);
            bundle.putInt("int2", iconCompat.f14566f);
            bundle.putString("string1", iconCompat.f14570j);
            ColorStateList colorStateList = iconCompat.f14567g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f14568h;
            if (mode != IconCompat.f14560k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.f34207c);
        bundle2.putString(io.flutter.plugins.firebase.crashlytics.Constants.KEY, this.f34208d);
        bundle2.putBoolean("isBot", this.f34209e);
        bundle2.putBoolean("isImportant", this.f34210f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        String str = this.f34208d;
        String str2 = h10.f34208d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f34205a), Objects.toString(h10.f34205a)) && Objects.equals(this.f34207c, h10.f34207c) && Boolean.valueOf(this.f34209e).equals(Boolean.valueOf(h10.f34209e)) && Boolean.valueOf(this.f34210f).equals(Boolean.valueOf(h10.f34210f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f34208d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f34205a, this.f34207c, Boolean.valueOf(this.f34209e), Boolean.valueOf(this.f34210f));
    }
}
