package H1;

import a5.AbstractC0617a;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.FilterOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class E implements C {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1831a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1832b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1833c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1834d;

    @Override // H1.C
    public void a(String key, String value) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(value, "value");
        c(key, null, null);
        f("%s", value);
        h();
        N1.A a3 = (N1.A) this.f1834d;
        if (a3 != null) {
            a3.a(value, "    ".concat(key));
        }
    }

    public void b(String str, Object... args) {
        kotlin.jvm.internal.l.f(args, "args");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f1833c;
        if (this.f1832b) {
            Locale locale = Locale.US;
            Object[] copyOf = Arrays.copyOf(args, args.length);
            String encode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length)), "UTF-8");
            kotlin.jvm.internal.l.e(encode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
            byte[] bytes = encode.getBytes(AbstractC0617a.f5265a);
            kotlin.jvm.internal.l.e(bytes, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes);
            return;
        }
        if (this.f1831a) {
            Charset charset = AbstractC0617a.f5265a;
            byte[] bytes2 = "--".getBytes(charset);
            kotlin.jvm.internal.l.e(bytes2, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes2);
            byte[] bytes3 = F.j.getBytes(charset);
            kotlin.jvm.internal.l.e(bytes3, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            kotlin.jvm.internal.l.e(bytes4, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes4);
            this.f1831a = false;
        }
        Object[] copyOf2 = Arrays.copyOf(args, args.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(copyOf2, copyOf2.length)).getBytes(AbstractC0617a.f5265a);
        kotlin.jvm.internal.l.e(bytes5, "this as java.lang.String).getBytes(charset)");
        filterOutputStream.write(bytes5);
    }

    public void c(String str, String str2, String str3) {
        if (this.f1832b) {
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(AbstractC0617a.f5265a);
            kotlin.jvm.internal.l.e(bytes, "this as java.lang.String).getBytes(charset)");
            ((FilterOutputStream) this.f1833c).write(bytes);
            return;
        }
        b("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            b("; filename=\"%s\"", str2);
        }
        f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
        if (str3 != null) {
            f("%s: %s", "Content-Type", str3);
        }
        f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
    }

    public void d(String key, Uri contentUri, String str) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(contentUri, "contentUri");
        if (str == null) {
            str = "content/unknown";
        }
        c(key, key, str);
        int i5 = N1.K.i(w.a().getContentResolver().openInputStream(contentUri), (FilterOutputStream) this.f1833c);
        f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
        h();
        ((N1.A) this.f1834d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(i5)}, 1)), "    ".concat(key));
    }

    public void e(String key, ParcelFileDescriptor descriptor, String str) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        if (str == null) {
            str = "content/unknown";
        }
        c(key, key, str);
        int i5 = N1.K.i(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), (FilterOutputStream) this.f1833c);
        f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
        h();
        ((N1.A) this.f1834d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(i5)}, 1)), "    ".concat(key));
    }

    public void f(String str, Object... objArr) {
        b(str, Arrays.copyOf(objArr, objArr.length));
        if (this.f1832b) {
            return;
        }
        b("\r\n", new Object[0]);
    }

    public void g(String key, Object obj, F f6) {
        kotlin.jvm.internal.l.f(key, "key");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f1833c;
        String str = F.j;
        if (W2.u.o(obj)) {
            a(key, W2.u.a(obj));
            return;
        }
        boolean z2 = obj instanceof Bitmap;
        N1.A a3 = (N1.A) this.f1834d;
        if (z2) {
            Bitmap bitmap = (Bitmap) obj;
            kotlin.jvm.internal.l.f(bitmap, "bitmap");
            c(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
            h();
            a3.a("<Image>", "    ".concat(key));
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bytes = (byte[]) obj;
            kotlin.jvm.internal.l.f(bytes, "bytes");
            c(key, key, "content/unknown");
            filterOutputStream.write(bytes);
            f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new Object[0]);
            h();
            a3.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1)), "    ".concat(key));
            return;
        }
        if (obj instanceof Uri) {
            d(key, (Uri) obj, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            e(key, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof D)) {
            throw new IllegalArgumentException("value is not a supported type.");
        }
        D d4 = (D) obj;
        Parcelable parcelable = d4.f1830T;
        boolean z6 = parcelable instanceof ParcelFileDescriptor;
        String str2 = d4.f1829S;
        if (z6) {
            e(key, (ParcelFileDescriptor) parcelable, str2);
        } else {
            if (!(parcelable instanceof Uri)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            d(key, (Uri) parcelable, str2);
        }
    }

    public void h() {
        if (!this.f1832b) {
            f("--%s", F.j);
            return;
        }
        byte[] bytes = "&".getBytes(AbstractC0617a.f5265a);
        kotlin.jvm.internal.l.e(bytes, "this as java.lang.String).getBytes(charset)");
        ((FilterOutputStream) this.f1833c).write(bytes);
    }
}
