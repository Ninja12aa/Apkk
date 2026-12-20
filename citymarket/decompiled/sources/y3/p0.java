package y3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public abstract class p0 {
    private static Bitmap a(Bitmap bitmap, int i10, int i11, int i12, int i13) {
        if (i12 <= 0 || i13 <= 0) {
            u3.g0.f34465j.b("Crop returning same bitmap since width and height must be greater than zero.");
            return bitmap;
        }
        if (i11 >= bitmap.getHeight() || i10 >= bitmap.getWidth()) {
            throw new IllegalArgumentException("Parameters out of Crop boundaries");
        }
        if (i12 > bitmap.getWidth() - i10) {
            i12 = bitmap.getWidth() - i10;
        }
        if (i13 > bitmap.getHeight() - i11) {
            i13 = bitmap.getHeight() - i11;
        }
        return Bitmap.createBitmap(bitmap, i10, i11, i12, i13);
    }

    private static Bitmap b(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap c(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, -1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap d(Context context, String str) {
        return u3.g0.f34462g.l(context, str);
    }

    private static int e(Bitmap bitmap) {
        return bitmap.getHeight();
    }

    private static long f(Context context, String str) {
        return u3.g0.f34462g.c(context, str).length();
    }

    private static int g(Bitmap bitmap) {
        return bitmap.getWidth();
    }

    private static String h(String str) {
        int lastIndexOf = str.lastIndexOf(".");
        return lastIndexOf != -1 ? str.substring(lastIndexOf) : "";
    }

    public static q.b i(Context context, q.b bVar, String str, List list) {
        Bitmap d10;
        Bitmap bitmap;
        if (("FromURL".equalsIgnoreCase(str) || "FromImage".equalsIgnoreCase(str)) && list.size() == 1) {
            return q.b.G(((q.b) list.get(0)).l());
        }
        if ("IsEmpty".equalsIgnoreCase(str)) {
            return q.b.t(bVar.l().trim().isEmpty());
        }
        if (!"SetEmpty".equalsIgnoreCase(str) && (d10 = d(context, bVar.l())) != null) {
            try {
                if ("Crop".equalsIgnoreCase(str) && list.size() == 4) {
                    bitmap = a(d10, ((q.b) list.get(0)).h(), ((q.b) list.get(1)).h(), ((q.b) list.get(2)).h(), ((q.b) list.get(3)).h());
                } else if ("FlipHorizontally".equalsIgnoreCase(str) && list.size() == 0) {
                    bitmap = b(d10);
                } else if ("FlipVertically".equalsIgnoreCase(str) && list.size() == 0) {
                    bitmap = c(d10);
                } else if ("Resize".equalsIgnoreCase(str) && list.size() == 3) {
                    bitmap = k(d10, ((q.b) list.get(0)).h(), ((q.b) list.get(1)).h(), ((q.b) list.get(2)).b().booleanValue());
                } else if ("Rotate".equalsIgnoreCase(str) && list.size() == 1) {
                    bitmap = l(d10, ((q.b) list.get(0)).h());
                } else {
                    if (!"Scale".equalsIgnoreCase(str) || list.size() != 1) {
                        throw new IllegalArgumentException(String.format("Unknown method (%s/%s).", str, Integer.valueOf(list.size())));
                    }
                    bitmap = m(d10, ((q.b) list.get(0)).h());
                }
            } catch (IllegalArgumentException e10) {
                u3.g0.f34465j.a(String.format("Image manipulation method %s failed. Returning same image", str), e10);
                bitmap = null;
            }
            if (bitmap != null) {
                String m10 = n5.f.m(context, bitmap, h(bVar.l()));
                if (x3.v.d(m10)) {
                    return q.b.G(m10);
                }
            }
            return q.b.G(bVar.l());
        }
        return q.b.G("");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q.b j(Context context, q.b bVar, String str) {
        Long l10;
        long f10;
        int g10;
        if ("ImageURI".equalsIgnoreCase(str)) {
            return q.b.G(bVar.l());
        }
        if ("ImageName".equalsIgnoreCase(str)) {
            return q.b.G(n5.f.g(bVar.l()));
        }
        if ("ImageType".equalsIgnoreCase(str)) {
            return q.b.G(n5.f.f(bVar.l()));
        }
        Bitmap d10 = d(context, bVar.l());
        if (d10 == null) {
            return q.b.E(0L);
        }
        if ("ImageHeight".equalsIgnoreCase(str)) {
            g10 = e(d10);
        } else if ("ImageWidth".equalsIgnoreCase(str)) {
            g10 = g(d10);
        } else {
            if ("FileSize".equalsIgnoreCase(str)) {
                f10 = f(context, bVar.l());
                l10 = Long.valueOf(f10);
                if (l10 != null) {
                    return q.b.E(l10.longValue());
                }
                throw new IllegalArgumentException(String.format("Unknown property ('%s').", str));
            }
            l10 = null;
            if (l10 != null) {
            }
        }
        f10 = g10;
        l10 = Long.valueOf(f10);
        if (l10 != null) {
        }
    }

    private static Bitmap k(Bitmap bitmap, int i10, int i11, boolean z10) {
        if (i10 > 0 && i11 > 0) {
            return z10 ? Bitmap.createScaledBitmap(bitmap, i10, i11, true) : Bitmap.createBitmap(bitmap, 0, 0, i10, i11);
        }
        u3.g0.f34465j.b("Resize returning same bitmap since width and height must be greater than zero.");
        return bitmap;
    }

    private static Bitmap l(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap m(Bitmap bitmap, int i10) {
        return k(bitmap, (bitmap.getWidth() / 100) * i10, (bitmap.getHeight() / 100) * i10, true);
    }
}
