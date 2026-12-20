package p009a9;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.framework.common.BundleUtil;
import com.medallia.digital.mobilesdk.S0;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p174kotlin.text.StringsKt__StringsKt;
import p174kotlin.text.n;
import p174kotlin.text.s;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001a\u0010\u001c\u001a\u00020\n*\u00020\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\n\u0010 \u001a\u00020\n*\u00020\u000bJ[\u0010 \u001a\u00020\n*\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u00132\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00050$j\b\u0012\u0004\u0012\u00020\u0005`%2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010&\u001a\u00020'¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001c\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0014\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J:\u0010-\u001a\u00020\n*\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010&\u001a\u00020'J \u0010/\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J.\u00100\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f01H\u0002J$\u00102\u001a\u0016\u0012\u0004\u0012\u000203\u0018\u00010$j\n\u0012\u0004\u0012\u000203\u0018\u0001`%2\u0006\u00104\u001a\u000205H\u0002J2\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u00050$j\b\u0012\u0004\u0012\u00020\u0005`%2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`%J\u001a\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u00108\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u001a\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020:H\u0002J \u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010?\u001a\u00020@2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010A\u001a\u00020:H\u0002J\u0010\u0010B\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0010\u0010C\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020@2\u0006\u0010F\u001a\u00020GH\u0002J\"\u0010H\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0013H\u0007J\u0010\u0010I\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u001c\u0010J\u001a\u0004\u0018\u00010\u00052\b\u0010K\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0016H\u0002J\u0012\u0010M\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010@H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FileUtils;", "", "<init>", "()V", "TAG", "", "CSV_EXTENSION", "CSV_MIME_TYPE", "DEFAULT_MIME_TYPE", "processFiles", "", "Lcom/mr/flutter/plugin/filepicker/FilePickerDelegate;", "activity", "Landroid/app/Activity;", "data", "Landroid/content/Intent;", "compressionQuality", "", "loadDataToMemory", "", S0.f24292a, "writeBytesData", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "uri", "bytes", "", "handleFileResult", "files", "", "Lcom/mr/flutter/plugin/filepicker/FileInfo;", "startFileExplorer", "isMultipleSelection", "withData", "allowedExtensions", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "(Lcom/mr/flutter/plugin/filepicker/FilePickerDelegate;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/Integer;Lio/flutter/plugin/common/MethodChannel$Result;)V", "getFileExtension", "getMimeTypeForBytes", "fileName", "guessMimeTypeFromBytes", "saveFile", "initialDirectory", "processUri", "addFile", "", "getSelectedItems", "Landroid/os/Parcelable;", "bundle", "Landroid/os/Bundle;", "getMimeTypes", "getFileName", "isImage", "getCompressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "getCompressFormatBasedFileExtension", "format", "compressImage", "originalImageUri", "createImageFile", "Ljava/io/File;", "compressFormat", "isDownloadsDocument", "clearCache", "loadData", Constants.FILE, "fileInfo", "Lcom/mr/flutter/plugin/filepicker/FileInfo$Builder;", "openFileStream", "getPathFromTreeUri", "getFullPathFromTreeUri", "treeUri", "getDocumentPathFromTreeUri", "recursiveDeleteFile", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f10638a = new f();

    /* JADX INFO: compiled from: FileUtils.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10639a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10639a = iArr;
        }
    }

    private f() {
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0116 A[Catch: IOException -> 0x0112, TryCatch #7 {IOException -> 0x0112, blocks: (B:42:0x0108, B:44:0x010e, B:48:0x0116, B:50:0x011b), top: B:95:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011b A[Catch: IOException -> 0x0112, TRY_LEAVE, TryCatch #7 {IOException -> 0x0112, blocks: (B:42:0x0108, B:44:0x010e, B:48:0x0116, B:50:0x011b), top: B:95:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x013d A[Catch: IOException -> 0x0141, TryCatch #6 {IOException -> 0x0141, blocks: (B:54:0x0137, B:56:0x013d, B:60:0x0145, B:62:0x014a), top: B:93:0x0137 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0145 A[Catch: IOException -> 0x0141, TryCatch #6 {IOException -> 0x0141, blocks: (B:54:0x0137, B:56:0x013d, B:60:0x0145, B:62:0x014a), top: B:93:0x0137 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x014a A[Catch: IOException -> 0x0141, TRY_LEAVE, TryCatch #6 {IOException -> 0x0141, blocks: (B:54:0x0137, B:56:0x013d, B:60:0x0145, B:62:0x014a), top: B:93:0x0137 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void a(f fVar, Activity context, Uri uri, boolean z10, ArrayList arrayList) throws Throwable {
        Throwable th;
        InputStream inputStreamOpenInputStream;
        FileOutputStream fileOutputStream;
        FileDescriptor fd2;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        p009a9.a.C0147a c0147a = new p009a9.a.C0147a();
        String strE = e(context, uri);
        String str = context.getCacheDir().getAbsolutePath() + "/file_picker/" + System.currentTimeMillis() + W0.f24417c + (strE == null ? "unamed" : strE);
        File file = new File(str);
        String canonicalPath = new File(j.l(context.getCacheDir().getAbsolutePath(), "/file_picker/")).getCanonicalPath();
        String canonicalPath2 = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
        Intrinsics.c(canonicalPath);
        if (!n.q(canonicalPath2, canonicalPath, false)) {
            throw new SecurityException("Path traversal detected. Escaping the intended cache directory is not allowed.");
        }
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream2 = null;
        aVar = null;
        aVar = null;
        p009a9.a aVar = null;
        if (!file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        try {
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            byte[] bArr = new byte[Segment.SIZE];
                            while (true) {
                                Intrinsics.c(inputStreamOpenInputStream);
                                int i10 = inputStreamOpenInputStream.read(bArr);
                                if (i10 < 0) {
                                    break;
                                } else {
                                    bufferedOutputStream.write(bArr, 0, i10);
                                }
                            }
                            bufferedOutputStream.flush();
                            try {
                                FileDescriptor fd3 = fileOutputStream.getFD();
                                if (fd3 != null) {
                                    fd3.sync();
                                }
                                fileOutputStream.close();
                                inputStreamOpenInputStream.close();
                            } catch (IOException e10) {
                                Log.e("FilePickerUtils", "Failed to close file streams: " + e10.getMessage(), e10);
                            }
                        } catch (Exception e11) {
                            e = e11;
                            Log.e("FilePickerUtils", "Failed to retrieve and cache file: " + e.getMessage(), e);
                            if (fileOutputStream != null) {
                                try {
                                    FileDescriptor fd4 = fileOutputStream.getFD();
                                    if (fd4 != null) {
                                        fd4.sync();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    if (inputStreamOpenInputStream != null) {
                                        inputStreamOpenInputStream.close();
                                    }
                                } catch (IOException e12) {
                                    Log.e("FilePickerUtils", "Failed to close file streams: " + e12.getMessage(), e12);
                                }
                            } else {
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fd2 = fileOutputStream2.getFD();
                                if (fd2 != null) {
                                    fd2.sync();
                                }
                            } catch (IOException e13) {
                                Log.e("FilePickerUtils", "Failed to close file streams: " + e13.getMessage(), e13);
                                throw th;
                            }
                        }
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (inputStreamOpenInputStream != null) {
                            throw th;
                        }
                        inputStreamOpenInputStream.close();
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (fileOutputStream2 != null) {
                        fd2 = fileOutputStream2.getFD();
                        if (fd2 != null) {
                            fd2.sync();
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    if (inputStreamOpenInputStream != null) {
                        throw th;
                    }
                    inputStreamOpenInputStream.close();
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
                inputStreamOpenInputStream = null;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                inputStreamOpenInputStream = null;
            }
        }
        if (z10) {
            f10638a.getClass();
            try {
                int length = (int) file.length();
                byte[] bytes = new byte[length];
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bufferedInputStream.read(bytes, 0, length);
                    bufferedInputStream.close();
                } catch (FileNotFoundException e16) {
                    Log.e("FilePickerUtils", "File not found: " + e16.getMessage(), null);
                } catch (IOException e17) {
                    Log.e("FilePickerUtils", "Failed to close file streams: " + e17.getMessage(), null);
                }
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                c0147a.f10611d = bytes;
            } catch (Exception e18) {
                Log.e("FilePickerUtils", "Failed to load bytes into memory with error " + e18 + ". Probably the file is too big to fit device memory. Bytes won't be added to the file this time.");
            }
        }
        c0147a.f10608a = str;
        c0147a.f10609b = strE;
        c0147a.f10610c = uri;
        aVar = new p009a9.a(c0147a.f10608a, c0147a.f10609b, c0147a.f10610c, file.length(), c0147a.f10611d);
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    public static final Uri b(f fVar, Activity activity, Uri originalImageUri, int i10) {
        fVar.getClass();
        if (i10 > 0) {
            Context context = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(originalImageUri, "uri");
            f10638a.getClass();
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(originalImageUri));
            if (extensionFromMimeType != null && (extensionFromMimeType.contentEquals("jpg") || extensionFromMimeType.contentEquals("jpeg") || extensionFromMimeType.contentEquals("png") || extensionFromMimeType.contentEquals("webp") || extensionFromMimeType.contentEquals("heic") || extensionFromMimeType.contentEquals("heif"))) {
                Context context2 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getApplicationContext(...)");
                Intrinsics.checkNotNullParameter(originalImageUri, "originalImageUri");
                Intrinsics.checkNotNullParameter(context2, "context");
                try {
                    InputStream inputStreamOpenInputStream = context2.getContentResolver().openInputStream(originalImageUri);
                    try {
                        Bitmap.CompressFormat compressFormatD = d(context2, originalImageUri);
                        File fileC = c(context2, compressFormatD);
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                        FileOutputStream fileOutputStream = new FileOutputStream(fileC);
                        bitmapDecodeStream.compress(compressFormatD, i10, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        originalImageUri = Uri.fromFile(fileC);
                        Intrinsics.checkNotNullExpressionValue(originalImageUri, "fromFile(...)");
                        Unit unit = Unit.f31176a;
                        c.a(inputStreamOpenInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.a(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return originalImageUri;
    }

    public static File c(Context context, Bitmap.CompressFormat compressFormat) throws IOException {
        String str;
        String strK = android.support.v4.media.session.c.k("IMAGE_", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()), BundleUtil.UNDERLINE_TAG);
        File cacheDir = context.getCacheDir();
        int i10 = a.f10639a[compressFormat.ordinal()];
        if (i10 != 1) {
            str = i10 != 2 ? "jpeg" : "webp";
        } else {
            str = "png";
        }
        File fileCreateTempFile = File.createTempFile(strK, ".".concat(str), cacheDir);
        Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    public static Bitmap.CompressFormat d(Context context, Uri uri) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        Intrinsics.c(extensionFromMimeType);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = extensionFromMimeType.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.a(upperCase, "PNG")) {
            return Bitmap.CompressFormat.PNG;
        }
        return Intrinsics.a(upperCase, "WEBP") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Nullable
    public static final String e(@NotNull Context context, @NotNull Uri uri) {
        String string;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        String strS = null;
        try {
            if (Intrinsics.a(uri.getScheme(), "content")) {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        } else {
                            string = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                } else {
                    string = null;
                }
                try {
                    Unit unit = Unit.f31176a;
                    try {
                        c.a(cursorQuery, null);
                    } catch (Exception e10) {
                        e = e10;
                        strS = string;
                        Log.e("FilePickerUtils", "Failed to handle file name: " + e);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    strS = string;
                    throw th;
                }
            } else {
                string = null;
            }
            if (string != null) {
                return string;
            }
            String path = uri.getPath();
            if (path != null) {
                strS = StringsKt.S('/', path, path);
            }
            return strS;
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Nullable
    public static final String f(@NotNull Context context, @Nullable Uri uri) {
        String strZ;
        Collection collectionF0;
        String separator;
        Collection collectionF1;
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        f fVar = f10638a;
        if (i10 < 30) {
            fVar.getClass();
            if (Intrinsics.a(uri.getAuthority(), "com.android.providers.downloads.documents")) {
                String documentId = DocumentsContract.getDocumentId(uri);
                String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
                if (Intrinsics.a(documentId, "downloads")) {
                    return path;
                }
                Intrinsics.c(documentId);
                if (new Regex("^ms[df]:.*").c(documentId)) {
                    return Dc.a.l(path, W0.f24417c, e(context, uri));
                }
                if (!n.q(documentId, "raw:", false)) {
                    return null;
                }
                List listD = new Regex(":").d(documentId);
                if (listD.isEmpty()) {
                    collectionF1 = EmptyList.f31207a;
                } else {
                    ListIterator listIterator = listD.listIterator(listD.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            collectionF1 = CollectionsKt.f0(listD, listIterator.nextIndex() + 1);
                        }
                    }
                    collectionF1 = EmptyList.f31207a;
                }
                return ((String[]) collectionF1.toArray(new String[0]))[1];
            }
        }
        fVar.getClass();
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        Intrinsics.c(treeDocumentId);
        List listSplit$default = StringsKt__StringsKt.split$default(treeDocumentId, new String[]{":"}, false, 0, 6, null);
        if (listSplit$default.size() > 1) {
            String str = (String) listSplit$default.get(0);
            String str2 = (String) listSplit$default.get(1);
            if ("primary".equalsIgnoreCase(str)) {
                strZ = Environment.getExternalStorageDirectory() + W0.f24417c + str2;
            } else {
                strZ = j.m("/storage/", str, W0.f24417c, str2);
            }
        } else {
            strZ = Environment.getExternalStorageDirectory() + W0.f24417c + CollectionsKt.P(listSplit$default);
        }
        String separator2 = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator2, "separator");
        if (n.i(strZ, separator2, false)) {
            strZ = s.z(strZ);
        }
        String treeDocumentId2 = DocumentsContract.getTreeDocumentId(uri);
        Intrinsics.c(treeDocumentId2);
        List listD2 = new Regex(":").d(treeDocumentId2);
        if (!listD2.isEmpty()) {
            ListIterator listIterator2 = listD2.listIterator(listD2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    collectionF0 = EmptyList.f31207a;
                    break;
                }
                if (((String) listIterator2.previous()).length() != 0) {
                    collectionF0 = CollectionsKt.f0(listD2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionF0 = EmptyList.f31207a;
            break;
        }
        String[] strArr = (String[]) collectionF0.toArray(new String[0]);
        if (strArr.length >= 2) {
            separator = strArr[1];
        } else {
            separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
        }
        String separator3 = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator3, "separator");
        if (n.i(separator, separator3, false)) {
            separator = s.z(separator);
        }
        if (separator.length() <= 0 || n.i(strZ, separator, false)) {
            return strZ;
        }
        Intrinsics.checkNotNullExpressionValue(separator3, "separator");
        return n.q(separator, separator3, false) ? strZ.concat(separator) : Dc.a.l(strZ, separator3, separator);
    }

    public static String g(String str, byte[] bArr) {
        String strS = str != null ? StringsKt.S('.', str, "") : null;
        if (strS != null && strS.length() != 0) {
            if (strS.equalsIgnoreCase("csv")) {
                return "text/csv";
            }
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strS.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        String strI = i(bArr);
        return (strI == null || strI.equals("text/plain")) ? "*/*" : strI;
    }

    @NotNull
    public static ArrayList h(@Nullable ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return new ArrayList(C2979o.c("*/*"));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension((String) arrayList.get(i10));
            if (mimeTypeFromExtension == null) {
                Log.w("FilePickerUtils", "Custom file type '" + arrayList.get(i10) + "' is unsupported and will not be filtered.");
                return new ArrayList(C2979o.c("*/*"));
            }
            arrayList2.add(mimeTypeFromExtension);
            if (Intrinsics.a(arrayList.get(i10), "csv")) {
                arrayList2.add("text/csv");
            }
        }
        Log.d("FilePickerUtils", "Custom file types are " + arrayList + ". The mime types were detected as " + arrayList2 + ".");
        return arrayList2;
    }

    public static String i(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(byteArrayInputStream);
                c.a(byteArrayInputStream, null);
                return strGuessContentTypeFromStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(byteArrayInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static void j(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.listFiles() != null && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                j(file2);
            }
        }
        file.delete();
    }

    public static void k(@Nullable c cVar, @Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull ArrayList allowedExtensions, @Nullable Integer num, @NotNull h result) {
        Intent intent;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(allowedExtensions, "allowedExtensions");
        Intrinsics.checkNotNullParameter(result, "result");
        if (cVar != null) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (cVar.f10619b != null) {
                c.f10615j.getClass();
                Intrinsics.checkNotNullParameter(result, "result");
                result.error("already_active", "File picker is already active", null);
                return;
            }
            cVar.f10619b = result;
        }
        if (cVar != null) {
            cVar.f10622e = str;
        }
        if (bool != null && cVar != null) {
            cVar.f10620c = bool.booleanValue();
        }
        if (bool2 != null && cVar != null) {
            cVar.f10621d = bool2.booleanValue();
        }
        if (cVar != null) {
            cVar.f10624g = allowedExtensions;
        }
        if (num != null && cVar != null) {
            cVar.f10623f = num.intValue();
        }
        if (cVar != null) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            String str2 = cVar.f10622e;
            if (str2 == null) {
                return;
            }
            if (str2.equals("dir")) {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            } else if (Intrinsics.a(cVar.f10622e, "image/*")) {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setDataAndType(Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator), cVar.f10622e);
                intent.setType(cVar.f10622e);
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f10620c);
                intent.putExtra("multi-pick", cVar.f10620c);
                String str3 = cVar.f10622e;
                if (str3 != null) {
                    String str4 = StringsKt.B(str3, ",", false) ? str3 : null;
                    if (str4 != null && (listSplit$default = StringsKt__StringsKt.split$default(str4, new String[]{","}, false, 0, 6, null)) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listSplit$default) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        cVar.f10624g = new ArrayList<>(arrayList);
                    }
                }
                ArrayList<String> arrayList2 = cVar.f10624g;
                if (arrayList2 != null) {
                    intent.putExtra("android.intent.extra.MIME_TYPES", arrayList2);
                }
            } else if (Intrinsics.a(cVar.f10622e, "audio/*")) {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType(cVar.f10622e);
                intent.addCategory("android.intent.category.OPENABLE");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f10620c);
                intent.putExtra("multi-pick", cVar.f10620c);
                intent.putExtra("android.provider.extra.INITIAL_URI", DocumentsContract.buildRootUri("com.android.providers.media.documents", "audio_root"));
            } else if (Intrinsics.a(cVar.f10622e, "video/*")) {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType(cVar.f10622e);
                intent.addCategory("android.intent.category.OPENABLE");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f10620c);
                intent.putExtra("multi-pick", cVar.f10620c);
            } else if (Intrinsics.a(cVar.f10622e, "media")) {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*", "audio/*"});
                intent.addCategory("android.intent.category.OPENABLE");
                Intrinsics.c(intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f10620c));
            } else {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType(cVar.f10622e);
                ArrayList<String> arrayList3 = cVar.f10624g;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    intent.putExtra("android.intent.extra.MIME_TYPES", intent.getType());
                } else {
                    ArrayList<String> arrayList4 = cVar.f10624g;
                    Intrinsics.c(arrayList4);
                    intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList4.toArray(new String[0]));
                }
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f10620c);
                intent.putExtra("multi-pick", cVar.f10620c);
            }
            Activity activity = cVar.f10618a;
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                c.f10615j.getClass();
                activity.startActivityForResult(intent, c.f10616k);
            } else {
                Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
                cVar.b("invalid_format_type", "Can't handle the provided file type.");
            }
        }
    }
}
