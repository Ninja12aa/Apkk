package N;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.U;
import androidx.camera.core.V;
import androidx.camera.core.h0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    private u() {
    }

    public static Uri a(File file, File file2) throws V {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new V(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    public static Uri b(File file, U.h hVar) throws Throwable {
        Uri uriInsert;
        int i10;
        ContentValues contentValues;
        ContentResolver contentResolver = hVar.f13563b;
        Objects.requireNonNull(contentResolver);
        ContentValues contentValues2 = hVar.f13565d;
        ContentValues contentValues3 = contentValues2 != null ? new ContentValues(contentValues2) : new ContentValues();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            contentValues3.put("is_pending", (Integer) 1);
        }
        try {
            try {
                h0.a("FileUtil", "copyFileToMediaStore: inserting values to MediaStore");
                uriInsert = contentResolver.insert(hVar.f13564c, contentValues3);
                try {
                    h0.a("FileUtil", "copyFileToMediaStore: insert success");
                    if (uriInsert == null) {
                        throw new V(1, "Failed to insert a MediaStore URI.", null);
                    }
                    d(file, uriInsert, contentResolver);
                    if (i11 >= 29) {
                        ContentValues contentValues4 = new ContentValues();
                        if (i11 >= 29) {
                            contentValues4.put("is_pending", (Integer) 0);
                        }
                        contentResolver.update(uriInsert, contentValues4, null, null);
                    }
                    return uriInsert;
                } catch (IOException e10) {
                    e = e10;
                    throw new V(1, "Failed to write to MediaStore URI: " + uriInsert, e);
                } catch (SecurityException e11) {
                    e = e11;
                    throw new V(1, "Failed to write to MediaStore URI: " + uriInsert, e);
                }
            } catch (Throwable th) {
                th = th;
                if (hVar != 0 && (i10 = Build.VERSION.SDK_INT) >= 29) {
                    contentValues = new ContentValues();
                    if (i10 >= 29) {
                        contentValues.put("is_pending", (Integer) 0);
                    }
                    contentResolver.update(hVar, contentValues, null, null);
                }
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            uriInsert = null;
            throw new V(1, "Failed to write to MediaStore URI: " + uriInsert, e);
        } catch (SecurityException e13) {
            e = e13;
            uriInsert = null;
            throw new V(1, "Failed to write to MediaStore URI: " + uriInsert, e);
        } catch (Throwable th2) {
            th = th2;
            hVar = 0;
            if (hVar != 0) {
                contentValues = new ContentValues();
                if (i10 >= 29) {
                    contentValues.put("is_pending", (Integer) 0);
                }
                contentResolver.update(hVar, contentValues, null, null);
            }
            throw th;
        }
    }

    public static void c(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void d(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                c(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static File e(U.h hVar) {
        try {
            File file = hVar.f13562a;
            if (file == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            String parent = file.getParent();
            StringBuilder sb2 = new StringBuilder("CameraX");
            sb2.append(UUID.randomUUID().toString());
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            sb2.append(iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "");
            return new File(parent, sb2.toString());
        } catch (IOException e10) {
            throw new V(1, "Failed to create temp file.", e10);
        }
    }

    public static Uri f(File file, U.h hVar) {
        Uri uriA = null;
        try {
            try {
                if (hVar.f13564c == null || hVar.f13563b == null || hVar.f13565d == null) {
                    OutputStream outputStream = hVar.f13566e;
                    if (outputStream != null) {
                        Objects.requireNonNull(outputStream);
                        c(file, outputStream);
                    } else {
                        File file2 = hVar.f13562a;
                        if (file2 != null) {
                            Objects.requireNonNull(file2);
                            uriA = a(file, file2);
                        }
                    }
                } else {
                    uriA = b(file, hVar);
                }
                file.delete();
                return uriA;
            } catch (IOException unused) {
                throw new V(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }
}
