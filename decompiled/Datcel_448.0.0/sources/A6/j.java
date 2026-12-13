package A6;

import B2.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import l0.AbstractActivityC0918A;
import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class j {
    /* JADX WARN: Removed duplicated region for block: B:25:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0129 A[Catch: IOException -> 0x0124, TryCatch #7 {IOException -> 0x0124, blocks: (B:88:0x011a, B:90:0x0120, B:77:0x0129, B:79:0x012e), top: B:87:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012e A[Catch: IOException -> 0x0124, TRY_LEAVE, TryCatch #7 {IOException -> 0x0124, blocks: (B:88:0x011a, B:90:0x0120, B:77:0x0129, B:79:0x012e), top: B:87:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(AbstractActivityC0918A context, Uri uri, boolean z8, ArrayList arrayList) {
        Throwable th;
        InputStream inputStream;
        Exception exc;
        FileOutputStream fileOutputStream;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(uri, "uri");
        String f9 = f(uri, context);
        String str = context.getCacheDir().getAbsolutePath() + "/file_picker/" + System.currentTimeMillis() + "/" + (f9 == null ? "unamed" : f9);
        File file = new File(str);
        FileOutputStream fileOutputStream2 = null;
        r7 = null;
        byte[] bArr = null;
        fileOutputStream2 = null;
        r7 = null;
        r7 = null;
        a aVar = null;
        if (!file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e9) {
                    inputStream = openInputStream;
                    exc = e9;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    inputStream = openInputStream;
                    th = th2;
                    if (fileOutputStream2 != null) {
                    }
                    if (fileOutputStream2 != null) {
                    }
                    if (inputStream == null) {
                    }
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        kotlin.jvm.internal.k.c(openInputStream);
                        int read = openInputStream.read(bArr2);
                        if (read < 0) {
                            break;
                        } else {
                            bufferedOutputStream.write(bArr2, 0, read);
                        }
                    }
                    bufferedOutputStream.flush();
                    try {
                        FileDescriptor fd = fileOutputStream.getFD();
                        if (fd != null) {
                            fd.sync();
                        }
                        fileOutputStream.close();
                        openInputStream.close();
                    } catch (IOException e10) {
                        Log.e("FilePickerUtils", "Failed to close file streams: " + e10.getMessage(), e10);
                    }
                } catch (Exception e11) {
                    inputStream = openInputStream;
                    exc = e11;
                    try {
                        Log.e("FilePickerUtils", "Failed to retrieve and cache file: " + exc.getMessage(), exc);
                        if (fileOutputStream != null) {
                            try {
                                FileDescriptor fd2 = fileOutputStream.getFD();
                                if (fd2 != null) {
                                    fd2.sync();
                                }
                            } catch (IOException e12) {
                                Log.e("FilePickerUtils", "Failed to close file streams: " + e12.getMessage(), e12);
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (aVar == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                FileDescriptor fd3 = fileOutputStream2.getFD();
                                if (fd3 != null) {
                                    fd3.sync();
                                }
                            } catch (IOException e13) {
                                Log.e("FilePickerUtils", "Failed to close file streams: " + e13.getMessage(), e13);
                                throw th;
                            }
                        }
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (inputStream == null) {
                            throw th;
                        }
                        inputStream.close();
                        throw th;
                    }
                } catch (Throwable th4) {
                    inputStream = openInputStream;
                    th = th4;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                    }
                    if (fileOutputStream2 != null) {
                    }
                    if (inputStream == null) {
                    }
                }
            } catch (Exception e14) {
                exc = e14;
                inputStream = null;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
            }
        }
        if (z8) {
            try {
                int length = (int) file.length();
                byte[] bArr3 = new byte[length];
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bufferedInputStream.read(bArr3, 0, length);
                    bufferedInputStream.close();
                } catch (FileNotFoundException e15) {
                    Log.e("FilePickerUtils", "File not found: " + e15.getMessage(), null);
                } catch (IOException e16) {
                    Log.e("FilePickerUtils", "Failed to close file streams: " + e16.getMessage(), null);
                }
                bArr = bArr3;
            } catch (Exception e17) {
                Log.e("FilePickerUtils", "Failed to load bytes into memory with error " + e17 + ". Probably the file is too big to fit device memory. Bytes won't be added to the file this time.");
            }
        }
        aVar = new a(str, f9, uri, file.length(), bArr);
        if (aVar == null) {
            arrayList.add(aVar);
        }
    }

    public static final Uri b(AbstractActivityC0918A abstractActivityC0918A, Uri uri, int i9) {
        if (i9 > 0) {
            Context applicationContext = abstractActivityC0918A.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext(...)");
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(applicationContext.getContentResolver().getType(uri));
            if (extensionFromMimeType != null && (extensionFromMimeType.contentEquals("jpg") || extensionFromMimeType.contentEquals("jpeg") || extensionFromMimeType.contentEquals("png") || extensionFromMimeType.contentEquals("webp") || extensionFromMimeType.contentEquals("heic") || extensionFromMimeType.contentEquals("heif"))) {
                Context applicationContext2 = abstractActivityC0918A.getApplicationContext();
                kotlin.jvm.internal.k.e(applicationContext2, "getApplicationContext(...)");
                try {
                    InputStream openInputStream = applicationContext2.getContentResolver().openInputStream(uri);
                    try {
                        Bitmap.CompressFormat e9 = e(applicationContext2, uri);
                        File d4 = d(applicationContext2, e9);
                        Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream);
                        FileOutputStream fileOutputStream = new FileOutputStream(d4);
                        decodeStream.compress(e9, i9, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Uri fromFile = Uri.fromFile(d4);
                        kotlin.jvm.internal.k.e(fromFile, "fromFile(...)");
                        AbstractC1404c.c(openInputStream, null);
                        return fromFile;
                    } finally {
                    }
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return uri;
    }

    public static final String c(String str) {
        switch (str.hashCode()) {
            case -1349088399:
                if (str.equals("custom")) {
                    return "*/*";
                }
                return null;
            case 96748:
                if (str.equals("any")) {
                    return "*/*";
                }
                return null;
            case 99469:
                if (str.equals("dir")) {
                    return "dir";
                }
                return null;
            case 93166550:
                if (str.equals("audio")) {
                    return "audio/*";
                }
                return null;
            case 100313435:
                if (str.equals("image")) {
                    return "image/*";
                }
                return null;
            case 103772132:
                if (str.equals("media")) {
                    return "image/*,video/*";
                }
                return null;
            case 112202875:
                if (str.equals("video")) {
                    return "video/*";
                }
                return null;
            default:
                return null;
        }
    }

    public static File d(Context context, Bitmap.CompressFormat compressFormat) {
        String k2 = v.k("IMAGE_", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()), "_");
        File cacheDir = context.getCacheDir();
        int i9 = h.f148a[compressFormat.ordinal()];
        File createTempFile = File.createTempFile(k2, ".".concat(i9 != 1 ? i9 != 2 ? "jpeg" : "webp" : "png"), cacheDir);
        kotlin.jvm.internal.k.e(createTempFile, "createTempFile(...)");
        return createTempFile;
    }

    public static Bitmap.CompressFormat e(Context context, Uri uri) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        kotlin.jvm.internal.k.c(extensionFromMimeType);
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.k.e(locale, "getDefault(...)");
        String upperCase = extensionFromMimeType.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "toUpperCase(...)");
        return upperCase.equals("PNG") ? Bitmap.CompressFormat.PNG : upperCase.equals("WEBP") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    public static final String f(Uri uri, Activity context) {
        Exception exc;
        Uri uri2;
        String str;
        kotlin.jvm.internal.k.f(uri, "uri");
        kotlin.jvm.internal.k.f(context, "context");
        String str2 = null;
        try {
            if (kotlin.jvm.internal.k.a(uri.getScheme(), "content")) {
                uri2 = uri;
                Cursor query = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                try {
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                str = query.getString(query.getColumnIndexOrThrow("_display_name"));
                                AbstractC1404c.c(query, null);
                            }
                        } finally {
                        }
                    }
                    AbstractC1404c.c(query, null);
                } catch (Exception e9) {
                    exc = e9;
                    str2 = str;
                    Log.e("FilePickerUtils", "Failed to handle file name: " + exc);
                    return str2;
                }
                str = null;
            } else {
                uri2 = uri;
                str = null;
            }
            if (str != null) {
                return str;
            }
            String path = uri2.getPath();
            if (path != null) {
                return P7.h.Q(path, '/', path);
            }
            return null;
        } catch (Exception e10) {
            exc = e10;
            Log.e("FilePickerUtils", "Failed to handle file name: " + exc);
            return str2;
        }
    }

    public static ArrayList g(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return new ArrayList(AbstractC1198l.m("*/*"));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension((String) arrayList.get(i9));
            if (mimeTypeFromExtension == null) {
                Log.w("FilePickerUtils", "Custom file type '" + arrayList.get(i9) + "' is unsupported and will not be filtered.");
                return new ArrayList(AbstractC1198l.m("*/*"));
            }
            arrayList2.add(mimeTypeFromExtension);
            if (kotlin.jvm.internal.k.a(arrayList.get(i9), "csv")) {
                arrayList2.add("text/csv");
            }
        }
        Log.d("FilePickerUtils", "Custom file types are " + arrayList + ". The mime types were detected as " + arrayList2 + ".");
        return arrayList2;
    }

    public static void h(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.listFiles() != null && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                listFiles = new File[0];
            }
            for (File file2 : listFiles) {
                h(file2);
            }
        }
        file.delete();
    }

    public static void i(c cVar, String str, Boolean bool, Boolean bool2, ArrayList arrayList, Integer num, n nVar) {
        String str2;
        Intent intent;
        if (cVar != null) {
            if (cVar.f129b != null) {
                int i9 = c.f126w;
                nVar.a(null, "already_active", "File picker is already active");
                return;
            }
            cVar.f129b = nVar;
        }
        if (cVar != null) {
            cVar.f132e = str;
        }
        if (bool != null && cVar != null) {
            cVar.f130c = bool.booleanValue();
        }
        if (bool2 != null && cVar != null) {
            cVar.f131d = bool2.booleanValue();
        }
        if (cVar != null) {
            cVar.f134t = arrayList;
        }
        if (num != null && cVar != null) {
            cVar.f133f = num.intValue();
        }
        if (cVar == null || (str2 = cVar.f132e) == null) {
            return;
        }
        if (str2.equals("dir")) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else if (kotlin.jvm.internal.k.a(cVar.f132e, "image/*")) {
            intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator), cVar.f132e);
            intent.setType(cVar.f132e);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f130c);
            intent.putExtra("multi-pick", cVar.f130c);
            String str3 = cVar.f132e;
            if (str3 != null) {
                String str4 = P7.h.E(str3, ",") ? str3 : null;
                if (str4 != null) {
                    List O5 = P7.h.O(str4, new String[]{","}, 0, 6);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : O5) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    cVar.f134t = new ArrayList(arrayList2);
                }
            }
            ArrayList arrayList3 = cVar.f134t;
            if (arrayList3 != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", arrayList3);
            }
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(cVar.f132e);
            ArrayList arrayList4 = cVar.f134t;
            if (arrayList4 == null || arrayList4.isEmpty()) {
                intent.putExtra("android.intent.extra.MIME_TYPES", intent.getType());
            } else {
                ArrayList arrayList5 = cVar.f134t;
                kotlin.jvm.internal.k.c(arrayList5);
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList5.toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f130c);
            intent.putExtra("multi-pick", cVar.f130c);
        }
        AbstractActivityC0918A abstractActivityC0918A = cVar.f128a;
        if (intent.resolveActivity(abstractActivityC0918A.getPackageManager()) != null) {
            abstractActivityC0918A.startActivityForResult(intent, c.f126w);
        } else {
            Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
            cVar.b("invalid_format_type", "Can't handle the provided file type.");
        }
    }
}
