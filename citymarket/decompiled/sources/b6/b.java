package b6;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import b2.h;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.medallia.digital.mobilesdk.o2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import n5.f;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import u3.g0;
import x3.r;
import y3.a1;
import y3.n0;
import y3.n2;

/* loaded from: classes.dex */
public abstract class b {
    public static String a(Context context, Uri uri, String str, String str2, boolean z10) {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(str2);
        externalStoragePublicDirectory.mkdirs();
        File file = new File(externalStoragePublicDirectory, str);
        if (z10) {
            String path = file.getPath();
            String baseName = FilenameUtils.getBaseName(path);
            String extension = FilenameUtils.getExtension(path);
            int i10 = 1;
            while (file.exists()) {
                i10++;
                file = new File(externalStoragePublicDirectory, baseName + " (" + i10 + ")." + extension);
            }
        }
        try {
            if (FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme())) {
                FileUtils.copyInputStreamToFile(context.getContentResolver().openInputStream(uri), file);
            } else {
                FileUtils.copyFile(new File(uri.getPath()), file);
            }
            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, null, null);
            return file.getAbsolutePath();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(Context context, Uri uri, String str) {
        Uri uri2;
        if (Build.VERSION.SDK_INT < 29) {
            return a(context, uri, str, Environment.DIRECTORY_DCIM, false);
        }
        ContentResolver contentResolver = context.getContentResolver();
        String type = contentResolver.getType(uri);
        if (type == null) {
            type = c(uri.toString());
        }
        if (type != null) {
            if (type.startsWith("video")) {
                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if (type.startsWith("image")) {
                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else if (type.startsWith("audio")) {
                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            }
            if (uri2 != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", type);
                contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
                Uri insert = contentResolver.insert(uri2, contentValues);
                try {
                    OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                    InputStream openInputStream = FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) ? context.getContentResolver().openInputStream(uri) : new FileInputStream(uri.getPath());
                    IOUtils.copy(openInputStream, openOutputStream);
                    openInputStream.close();
                    openOutputStream.close();
                    return uri.getPath();
                } catch (IOException e10) {
                    g0.f34465j.a(String.format("Adding to gallery '%s'", insert.toString()), e10);
                }
            }
            return null;
        }
        uri2 = null;
        if (uri2 != null) {
        }
        return null;
    }

    public static String c(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl == null) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    public static boolean d(int i10) {
        return i10 == c6.a.f5770g.f() || i10 == c6.a.f5771h.f() || i10 == c6.a.f5772i.f() || i10 == c6.a.f5773j.f();
    }

    public static boolean e(int i10) {
        return i10 == c6.a.f5767d.f() || i10 == c6.a.f5768e.f() || i10 == c6.a.f5769f.f();
    }

    public static int f(String str) {
        char c10;
        int hashCode = str.hashCode();
        if (hashCode == 51) {
            if (str.equals("3")) {
                c10 = 0;
            }
            c10 = 65535;
        } else if (hashCode != 53) {
            if (hashCode == 55 && str.equals("7")) {
                c10 = 3;
            }
            c10 = 65535;
        } else {
            if (str.equals("5")) {
                c10 = 2;
            }
            c10 = 65535;
        }
        if (c10 != 0) {
            return c10 != 3 ? 1 : 2;
        }
        return 0;
    }

    public static Object g(Object obj) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (!g0.f34473r.i(str) || !str.startsWith(o2.f23978c) || !new File(str).exists()) {
            return obj;
        }
        return "file://" + obj;
    }

    public static Uri h(Uri uri) {
        if (FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme())) {
            return uri;
        }
        String uri2 = uri.toString();
        if (uri2.startsWith("Resources/")) {
            uri2 = "gx.resource://" + uri2;
        } else if (!n2.k(uri2)) {
            uri2 = g0.f34456a.get().f27247h.i(uri2);
        } else if (!uri2.startsWith("file://")) {
            uri2 = "file://" + uri2;
        }
        return Uri.parse(uri2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public static r i(Context context, Uri uri, String str, String str2, int i10, s3.b bVar, h hVar, String str3, n0 n0Var) {
        File file;
        r c10;
        r b10;
        String e10;
        ?? r02 = 0;
        try {
            try {
                file = f.b(context, uri, new File(context.getCacheDir(), "temp"));
                try {
                    if ("PhotoEditor".equalsIgnoreCase(str2)) {
                        File d10 = a1.d(file, i10);
                        FileUtils.deleteQuietly(file);
                        file = d10;
                    }
                    b10 = bVar.b(file, str3, n0Var);
                } catch (IOException e11) {
                    e = e11;
                    g0.f34465j.a("Error while attempting to save control value.", e);
                    c10 = r.c(e.getMessage(), null);
                    FileUtils.deleteQuietly(file);
                    return c10;
                }
            } catch (Throwable th) {
                th = th;
                r02 = context;
                FileUtils.deleteQuietly(r02);
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            file = null;
        } catch (Throwable th2) {
            th = th2;
            FileUtils.deleteQuietly(r02);
            throw th;
        }
        if (b10.f()) {
            String str4 = (String) b10.d();
            if (str4 != null) {
                hVar.b(str, str4);
                c10 = r.h(null);
                FileUtils.deleteQuietly(file);
                return c10;
            }
            e10 = "Media upload was successful but no token was returned";
        } else {
            e10 = b10.e();
        }
        c10 = r.c(e10, null);
        FileUtils.deleteQuietly(file);
        return c10;
    }
}
