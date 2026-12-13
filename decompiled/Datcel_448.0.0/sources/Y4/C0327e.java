package Y4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.FilterOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.utils.StringUtils;
import p7.C1073K;

/* renamed from: Y4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327e implements q2.x {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7961a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7962b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7963c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7964d;

    @Override // q2.x
    public void a(String key, String value) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        c(key, null, null);
        f("%s", value);
        h();
        J2.B b9 = (J2.B) this.f7964d;
        if (b9 != null) {
            b9.a(value, "    ".concat(key));
        }
    }

    public void b(String str, Object... args) {
        kotlin.jvm.internal.k.f(args, "args");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f7963c;
        if (this.f7962b) {
            Locale locale = Locale.US;
            Object[] copyOf = Arrays.copyOf(args, args.length);
            String encode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length)), "UTF-8");
            kotlin.jvm.internal.k.e(encode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
            byte[] bytes = encode.getBytes(P7.a.f5348a);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes);
            return;
        }
        if (this.f7961a) {
            Charset charset = P7.a.f5348a;
            byte[] bytes2 = "--".getBytes(charset);
            kotlin.jvm.internal.k.e(bytes2, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes2);
            byte[] bytes3 = q2.z.f15587j.getBytes(charset);
            kotlin.jvm.internal.k.e(bytes3, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            kotlin.jvm.internal.k.e(bytes4, "this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes4);
            this.f7961a = false;
        }
        Object[] copyOf2 = Arrays.copyOf(args, args.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(copyOf2, copyOf2.length)).getBytes(P7.a.f5348a);
        kotlin.jvm.internal.k.e(bytes5, "this as java.lang.String).getBytes(charset)");
        filterOutputStream.write(bytes5);
    }

    public void c(String str, String str2, String str3) {
        if (this.f7962b) {
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(P7.a.f5348a);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            ((FilterOutputStream) this.f7963c).write(bytes);
            return;
        }
        b("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            b("; filename=\"%s\"", str2);
        }
        f(StringUtils.EMPTY, new Object[0]);
        if (str3 != null) {
            f("%s: %s", HttpHeaders.CONTENT_TYPE, str3);
        }
        f(StringUtils.EMPTY, new Object[0]);
    }

    public void d(String key, Uri contentUri, String str) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(contentUri, "contentUri");
        if (str == null) {
            str = "content/unknown";
        }
        c(key, key, str);
        int j9 = J2.N.j(q2.s.a().getContentResolver().openInputStream(contentUri), (FilterOutputStream) this.f7963c);
        f(StringUtils.EMPTY, new Object[0]);
        h();
        ((J2.B) this.f7964d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(j9)}, 1)), "    ".concat(key));
    }

    public void e(String key, ParcelFileDescriptor descriptor, String str) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        if (str == null) {
            str = "content/unknown";
        }
        c(key, key, str);
        int j9 = J2.N.j(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), (FilterOutputStream) this.f7963c);
        f(StringUtils.EMPTY, new Object[0]);
        h();
        ((J2.B) this.f7964d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(j9)}, 1)), "    ".concat(key));
    }

    public void f(String str, Object... objArr) {
        b(str, Arrays.copyOf(objArr, objArr.length));
        if (this.f7962b) {
            return;
        }
        b("\r\n", new Object[0]);
    }

    public void g(String key, Object obj, q2.z zVar) {
        kotlin.jvm.internal.k.f(key, "key");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f7963c;
        String str = q2.z.f15587j;
        if (C1073K.t(obj)) {
            a(key, C1073K.i(obj));
            return;
        }
        boolean z8 = obj instanceof Bitmap;
        J2.B b9 = (J2.B) this.f7964d;
        if (z8) {
            Bitmap bitmap = (Bitmap) obj;
            kotlin.jvm.internal.k.f(bitmap, "bitmap");
            c(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            f(StringUtils.EMPTY, new Object[0]);
            h();
            b9.a("<Image>", "    ".concat(key));
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bytes = (byte[]) obj;
            kotlin.jvm.internal.k.f(bytes, "bytes");
            c(key, key, "content/unknown");
            filterOutputStream.write(bytes);
            f(StringUtils.EMPTY, new Object[0]);
            h();
            b9.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1)), "    ".concat(key));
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
        if (!(obj instanceof q2.y)) {
            throw new IllegalArgumentException("value is not a supported type.");
        }
        q2.y yVar = (q2.y) obj;
        Parcelable parcelable = yVar.f15586b;
        boolean z9 = parcelable instanceof ParcelFileDescriptor;
        String str2 = yVar.f15585a;
        if (z9) {
            e(key, (ParcelFileDescriptor) parcelable, str2);
        } else {
            if (!(parcelable instanceof Uri)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            d(key, (Uri) parcelable, str2);
        }
    }

    public void h() {
        if (!this.f7962b) {
            f("--%s", q2.z.f15587j);
            return;
        }
        byte[] bytes = "&".getBytes(P7.a.f5348a);
        kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        ((FilterOutputStream) this.f7963c).write(bytes);
    }
}
