package n;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.FilterOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import o4.C1501b;
import t1.C1693A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t0 implements t1.y {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12007a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12008b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12009c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12010d;

    @Override // t1.y
    public void a(String str, String str2) {
        G5.i.f("key", str);
        G5.i.f("value", str2);
        c(str, null, null);
        f("%s", str2);
        h();
        M1.H h6 = (M1.H) this.f12010d;
        if (h6 != null) {
            h6.a("    ".concat(str), str2);
        }
    }

    public void b(String str, Object... objArr) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        G5.i.f("args", objArr);
        if (!this.f12008b) {
            if (this.f12007a) {
                Charset charset = O5.a.f3301a;
                byte[] bytes = "--".getBytes(charset);
                G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
                filterOutputStream.write(bytes);
                byte[] bytes2 = C1693A.j.getBytes(charset);
                G5.i.e("this as java.lang.String).getBytes(charset)", bytes2);
                filterOutputStream.write(bytes2);
                byte[] bytes3 = "\r\n".getBytes(charset);
                G5.i.e("this as java.lang.String).getBytes(charset)", bytes3);
                filterOutputStream.write(bytes3);
                this.f12007a = false;
            }
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            byte[] bytes4 = String.format(str, Arrays.copyOf(copyOf, copyOf.length)).getBytes(O5.a.f3301a);
            G5.i.e("this as java.lang.String).getBytes(charset)", bytes4);
            filterOutputStream.write(bytes4);
            return;
        }
        Locale locale = Locale.US;
        Object[] copyOf2 = Arrays.copyOf(objArr, objArr.length);
        String encode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(copyOf2, copyOf2.length)), "UTF-8");
        G5.i.e("encode(String.format(Loc… format, *args), \"UTF-8\")", encode);
        byte[] bytes5 = encode.getBytes(O5.a.f3301a);
        G5.i.e("this as java.lang.String).getBytes(charset)", bytes5);
        filterOutputStream.write(bytes5);
    }

    public void c(String str, String str2, String str3) {
        if (!this.f12008b) {
            b("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                b("; filename=\"%s\"", str2);
            }
            f("", new Object[0]);
            if (str3 != null) {
                f("%s: %s", "Content-Type", str3);
            }
            f("", new Object[0]);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(O5.a.f3301a);
        G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
        filterOutputStream.write(bytes);
    }

    public void d(String str, Uri uri, String str2) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        G5.i.f("key", str);
        G5.i.f("contentUri", uri);
        if (str2 == null) {
            str2 = "content/unknown";
        }
        c(str, str, str2);
        int j = M1.T.j(t1.s.a().getContentResolver().openInputStream(uri), filterOutputStream);
        f("", new Object[0]);
        h();
        ((M1.H) this.f12010d).a("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(j)}, 1)));
    }

    public void e(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        G5.i.f("key", str);
        G5.i.f("descriptor", parcelFileDescriptor);
        if (str2 == null) {
            str2 = "content/unknown";
        }
        c(str, str, str2);
        int j = M1.T.j(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), filterOutputStream);
        f("", new Object[0]);
        h();
        ((M1.H) this.f12010d).a("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(j)}, 1)));
    }

    public void f(String str, Object... objArr) {
        b(str, Arrays.copyOf(objArr, objArr.length));
        if (!this.f12008b) {
            b("\r\n", new Object[0]);
        }
    }

    public void g(String str, Object obj, C1693A c1693a) {
        M1.H h6 = (M1.H) this.f12010d;
        G5.i.f("key", str);
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        String str2 = C1693A.j;
        if (C1501b.r(obj)) {
            a(str, C1501b.d(obj));
            return;
        }
        if (obj instanceof Bitmap) {
            c(str, str, "image/png");
            ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            f("", new Object[0]);
            h();
            h6.a("    ".concat(str), "<Image>");
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            c(str, str, "content/unknown");
            filterOutputStream.write(bArr);
            f("", new Object[0]);
            h();
            h6.a("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1)));
            return;
        }
        if (obj instanceof Uri) {
            d(str, (Uri) obj, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            e(str, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (obj instanceof t1.z) {
            t1.z zVar = (t1.z) obj;
            Parcelable parcelable = zVar.f13018L;
            String str3 = zVar.f13017H;
            if (parcelable instanceof ParcelFileDescriptor) {
                e(str, (ParcelFileDescriptor) parcelable, str3);
                return;
            } else {
                if (parcelable instanceof Uri) {
                    d(str, (Uri) parcelable, str3);
                    return;
                }
                throw new IllegalArgumentException("value is not a supported type.");
            }
        }
        throw new IllegalArgumentException("value is not a supported type.");
    }

    public void h() {
        if (!this.f12008b) {
            f("--%s", C1693A.j);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f12009c;
        byte[] bytes = "&".getBytes(O5.a.f3301a);
        G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
        filterOutputStream.write(bytes);
    }
}
