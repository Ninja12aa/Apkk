package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.ml.scan.HmsScanFrame;
import com.huawei.hms.ml.scan.HmsScanFrameOptions;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.scankit.p.c5;
import com.huawei.hms.scankit.p.o4;
import com.huawei.hms.scankit.p.w7;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ScanUtil {
    public static final int CAMERA_INIT_ERROR = -1000;
    static final String CONTEXT_METHOD = "initializeModule";
    static final String CONTEXT_PATH = "com.huawei.hms.feature.DynamicModuleInitializer";
    static final String CREATOR_PATH = "com.huawei.hms.scankit.Creator";
    public static final int ERROR_ABNORMAL_RESTART = 3;
    public static final int ERROR_INVALID_PARAM = 4;
    public static final int ERROR_NO_CAMERA_PERMISSION = 1;
    public static final int ERROR_NO_READ_PERMISSION = 2;
    private static final int LITE_VERSION = 10320300;
    private static final int MAX_BITMAP_SIZE = 52428800;
    static final String MODULE_SCANKIT = "huawei_module_scankit";
    static final String MODULE_SCANKIT_LOCAL = "huawei_module_scankit_local";
    private static final int NEW_VERSION = 21002300;
    public static final String RESULT = "SCAN_RESULT";
    public static final String RESULT_CODE = "SCAN_RESULT_CODE";
    public static final int SCAN_NO_DETECTED = 4096;
    public static final int SUCCESS = 0;
    private static final int WR_VERSION = 201000300;

    public static Bitmap buildBitmap(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        return new c5().a(str, i, i2, i3, hmsBuildBitmapOption);
    }

    private static HmsScanResult checkHmsScan(HmsScan[] hmsScanArr, HmsScanFrameOptions hmsScanFrameOptions) {
        if (hmsScanArr.length == 0) {
            return new HmsScanResult(4096, null);
        }
        if (hmsScanArr[0].getOriginalValue() == "" && hmsScanArr[0].getZoomValue() > 1.0d) {
            return new HmsScanResult(4098, hmsScanArr);
        }
        if (hmsScanArr[0].getOriginalValue() != "") {
            return new HmsScanResult(0, hmsScanArr);
        }
        return new HmsScanResult(4096, hmsScanArr);
    }

    private static boolean checkVersion(int i, int i2) {
        if (i == LITE_VERSION && (i2 < NEW_VERSION || i2 == WR_VERSION)) {
            return true;
        }
        if (i != LITE_VERSION) {
            return i < NEW_VERSION || i2 == WR_VERSION || i2 < NEW_VERSION;
        }
        return false;
    }

    public static Bitmap compressBitmap(Context context, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        dealBitmapFactoryOption(context, options);
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x008d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:42:0x008d */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: Exception -> 0x0076, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0076, blocks: (B:25:0x005a, B:23:0x0066, B:14:0x0072), top: B:3:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap compressBitmapForAndroid29(Context context, String str) {
        Cursor cursor;
        Cursor cursor2;
        Uri withAppendedPath;
        Uri uri = null;
        uri = null;
        uri = null;
        uri = null;
        uri = null;
        uri = null;
        Cursor cursor3 = null;
        try {
        } catch (Throwable th) {
            th = th;
            cursor3 = cursor;
        }
        try {
            try {
                cursor2 = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=?", new String[]{str}, null);
            } catch (Exception unused) {
                o4.b("exception", "Exception");
            }
        } catch (NullPointerException unused2) {
            cursor2 = null;
        } catch (Exception unused3) {
            cursor2 = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
                try {
                    cursor3.close();
                } catch (Exception unused4) {
                    o4.b("exception", "Exception");
                }
            }
            throw th;
        }
        if (cursor2 != null) {
            try {
            } catch (NullPointerException unused5) {
                o4.b("exception", "NullPointerException");
                if (cursor2 != null) {
                    cursor2.close();
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                getBitmapFromUri(context, uri, options);
                dealBitmapFactoryOption(context, options);
                return getBitmapFromUri(context, uri, options);
            } catch (Exception unused6) {
                o4.b("exception", "Exception");
                if (cursor2 != null) {
                    cursor2.close();
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                getBitmapFromUri(context, uri, options2);
                dealBitmapFactoryOption(context, options2);
                return getBitmapFromUri(context, uri, options2);
            }
            if (cursor2.moveToFirst()) {
                withAppendedPath = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(cursor2.getInt(cursor2.getColumnIndex("_id"))));
                uri = withAppendedPath;
                if (cursor2 != null) {
                    cursor2.close();
                }
                BitmapFactory.Options options22 = new BitmapFactory.Options();
                options22.inJustDecodeBounds = true;
                getBitmapFromUri(context, uri, options22);
                dealBitmapFactoryOption(context, options22);
                return getBitmapFromUri(context, uri, options22);
            }
        }
        if (new File(str).exists()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", str);
            withAppendedPath = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            uri = withAppendedPath;
        }
        if (cursor2 != null) {
        }
        BitmapFactory.Options options222 = new BitmapFactory.Options();
        options222.inJustDecodeBounds = true;
        getBitmapFromUri(context, uri, options222);
        dealBitmapFactoryOption(context, options222);
        return getBitmapFromUri(context, uri, options222);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void dealBitmapFactoryOption(Context context, BitmapFactory.Options options) {
        boolean z;
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i == 0 || i2 == 0) {
            return;
        }
        if (i > i2) {
            i = i2;
        }
        try {
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
        } catch (NullPointerException unused) {
            o4.b("exception", "NullPointerException");
        } catch (Exception unused2) {
            o4.b("exception", "Exception");
        }
        if (r4.totalMem / Math.pow(1024.0d, 3.0d) >= 5.5d) {
            z = false;
            int i3 = !z ? 1200 : 3000;
            options.inSampleSize = i <= i3 ? Math.round(i / i3) : 1;
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inPurgeable = true;
            options.inInputShareable = true;
        }
        z = true;
        if (!z) {
        }
        options.inSampleSize = i <= i3 ? Math.round(i / i3) : 1;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
    }

    public static HmsScanResult decode(Context context, HmsScanFrame hmsScanFrame, HmsScanFrameOptions hmsScanFrameOptions) {
        HmsScanAnalyzerOptions create;
        if (hmsScanFrame != null && (hmsScanFrame.getYuvImage() != null || hmsScanFrame.getBitmap() != null)) {
            o4.d("Scankit", "frame height " + hmsScanFrame.getHeight() + " width " + hmsScanFrame.getWidth());
            if (hmsScanFrame.getHeight() * hmsScanFrame.getHeight() <= 52428800 && hmsScanFrame.getHeight() * hmsScanFrame.getHeight() != 0) {
                try {
                    if (g.d == Integer.MIN_VALUE) {
                        g.d = g.a(context);
                    }
                    if (g.e == Integer.MIN_VALUE) {
                        g.e = DynamicModule.getRemoteVersion(context.getApplicationContext(), MODULE_SCANKIT);
                    }
                } catch (Exception unused) {
                    o4.b("Scankit", "get remote version failed");
                }
                if (hmsScanFrameOptions != null && hmsScanFrameOptions.isMultiMode()) {
                    HmsScan[] a = b.a(context, hmsScanFrame, new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create());
                    if (a.length == 0) {
                        return new HmsScanResult(4096, a);
                    }
                    if (a.length == 1 && a[0].getZoomValue() > 1.0d && TextUtils.isEmpty(a[0].getOriginalValue())) {
                        return new HmsScanResult(4098, a);
                    }
                    if (a.length >= 1 && !TextUtils.isEmpty(a[0].getOriginalValue())) {
                        return new HmsScanResult(0, a);
                    }
                    return new HmsScanResult(4096, a);
                }
                if (hmsScanFrameOptions == null) {
                    create = new HmsScanAnalyzerOptions.Creator().create();
                } else {
                    create = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create();
                }
                if (hmsScanFrame.getBitmap() != null) {
                    return checkHmsScan(f.a(context, hmsScanFrame.getBitmap(), create), hmsScanFrameOptions);
                }
                if (hmsScanFrame.getYuvImage() != null) {
                    Log.i("scankit", "local version " + g.d + " remote version" + g.e);
                    if (checkVersion(g.d, g.e)) {
                        return f.a(context, hmsScanFrame, create);
                    }
                    return f.a(context, hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getYuvImage().getWidth(), hmsScanFrame.getYuvImage().getHeight(), create);
                }
                return new HmsScanResult(4, new HmsScan[0]);
            }
            o4.e("ScanUtil", "input image is invalid:" + hmsScanFrame.getWidth() + " " + hmsScanFrame.getHeight());
            return new HmsScanResult(4, new HmsScan[0]);
        }
        return new HmsScanResult(4, new HmsScan[0]);
    }

    public static HmsScan[] decodeWithBitmap(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        if (bitmap != null && bitmap.getWidth() * bitmap.getHeight() <= 52428800) {
            return f.a(context, bitmap, hmsScanAnalyzerOptions);
        }
        if (bitmap != null) {
            o4.e("ScanUtil", "input image is too large:" + bitmap.getWidth());
        }
        return new HmsScan[0];
    }

    public static HmsScan[] detectForHmsDector(Context context, MLFrame mLFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return b.a(context, mLFrame, hmsScanAnalyzerOptions);
    }

    private static Bitmap getBitmapFromUri(Context context, Uri uri, BitmapFactory.Options options) {
        if (uri == null) {
            o4.a("ScanBitmap", "uri == null");
            return null;
        }
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, JWKParameterNames.RSA_OTHER_PRIMES__PRIME_FACTOR);
            Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor(), null, options);
            openFileDescriptor.close();
            return decodeFileDescriptor;
        } catch (FileNotFoundException unused) {
            o4.b("exception", "FileNotFoundException");
            return null;
        } catch (IOException unused2) {
            o4.b("exception", "IOException");
            return null;
        } catch (Exception unused3) {
            o4.b("exception", "Exception");
            return null;
        }
    }

    public static boolean isScanAvailable(Context context) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int startScan(Activity activity, int i, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        int i2;
        o4.d("ScanUtil", "startScan before");
        try {
            i2 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 16384).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
            o4.b("exception", "NameNotFoundException");
            i2 = 28;
            boolean selfPermissionGranted = selfPermissionGranted(activity, i2, "android.permission.CAMERA");
            if (!w7.c) {
            }
        } catch (RuntimeException unused2) {
            o4.b("exception", "RuntimeException");
            i2 = 28;
            boolean selfPermissionGranted2 = selfPermissionGranted(activity, i2, "android.permission.CAMERA");
            if (!w7.c) {
            }
        }
        boolean selfPermissionGranted22 = selfPermissionGranted(activity, i2, "android.permission.CAMERA");
        if (!w7.c) {
            o4.d("ScanUtil", "startScan failed");
            return 3;
        }
        if (!selfPermissionGranted22 && (hmsScanAnalyzerOptions == null || !hmsScanAnalyzerOptions.showGuide)) {
            return 1;
        }
        Intent intent = new Intent(activity, (Class<?>) ScanKitActivity.class);
        if (hmsScanAnalyzerOptions != null) {
            intent.putExtra(HmsScanBase.SCAN_FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
            intent.putExtra(HmsScanBase.SCAN_VIEW_FLAG, hmsScanAnalyzerOptions.viewType);
            intent.putExtra(HmsScanBase.SCAN_ERROR_CHECK_FLAG, hmsScanAnalyzerOptions.errorCheck);
            intent.putExtra(HmsScanBase.SCAN_GUIDE_FLAG, hmsScanAnalyzerOptions.showGuide);
        }
        o4.d("ScanUtil", "startScan success");
        w7.c = false;
        activity.startActivityForResult(intent, i);
        return 0;
    }

    public static boolean selfPermissionGranted(Context context, int i, String str) {
        if (i >= 23) {
            if (w7.a(str) == null || context.checkSelfPermission(str) == 0) {
                return true;
            }
        } else if (w7.a(context, str) == 0) {
            return true;
        }
        return false;
    }
}
