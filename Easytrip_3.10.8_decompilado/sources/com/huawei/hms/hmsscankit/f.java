package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.ml.scan.HmsScanFrame;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.scankit.p.o4;
import com.huawei.hms.scankit.p.s6;
import com.huawei.hms.scankit.p.u6;
import com.huawei.hms.scankit.p.w3;
import com.huawei.hms.scankit.p.w7;
import com.huawei.hms.scankit.p.x3;
import com.huawei.hms.scankit.p.y3;
import com.huawei.hms.scankit.p.y6;
import j$.util.DesugarTimeZone;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.UUID;

/* compiled from: RemoteDecoder.java */
/* loaded from: classes3.dex */
public class f {
    private static volatile x3 a;
    private static volatile IRemoteDecoderDelegate b;
    private static volatile w3 c;
    private static volatile IRemoteFrameDecoderDelegate d;

    /* compiled from: RemoteDecoder.java */
    /* loaded from: classes3.dex */
    class a extends SimpleDateFormat {
        a(String str) {
            super(str);
            setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HmsScan[] a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return a(context, bitmap, hmsScanAnalyzerOptions, hmsScanAnalyzerOptions.mode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HmsScan[] a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions, int i) {
        HmsScan[] hmsScanArr = new HmsScan[0];
        if (b == null) {
            IRemoteCreator c2 = g.c(context);
            if (c2 == null) {
                return hmsScanArr;
            }
            try {
                b = c2.newRemoteDecoderDelegate();
            } catch (RemoteException unused) {
                o4.b("ScankitRemoteDecoder", "RemoteException");
            }
        }
        if (b == null) {
            return hmsScanArr;
        }
        try {
            Bundle bundle = new Bundle();
            if (hmsScanAnalyzerOptions != null) {
                bundle.putInt(DetailRect.FORMAT_FLAG, i);
                bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
            }
            bundle.putInt(DetailRect.TYPE_TRANS, 3);
            bundle.putString(DetailRect.CP_PACKAGE, y3.b(context));
            bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, g.c);
            bundle.putBoolean(DetailRect.USE_APK, g.a);
            bundle.putAll(y3.a(context));
            HmsScan[] decodeWithBitmap = b.decodeWithBitmap(ObjectWrapper.wrap(bitmap), ObjectWrapper.wrap(bundle));
            a(decodeWithBitmap);
            if (g.a()) {
                o4.d("ScankitRemoteDecoder", "iRemoteDecoderDelegate decodeWithBitmap rollback");
                IRemoteCreator c3 = g.c(context);
                if (c3 == null) {
                    return hmsScanArr;
                }
                try {
                    b = c3.newRemoteDecoderDelegate();
                } catch (RemoteException unused2) {
                    o4.b("ScankitRemoteDecoder", "RemoteException");
                }
                decodeWithBitmap = b.decodeWithBitmap(ObjectWrapper.wrap(bitmap), ObjectWrapper.wrap(bundle));
            }
            return decodeWithBitmap != null ? decodeWithBitmap : hmsScanArr;
        } catch (RemoteException unused3) {
            o4.b("ScankitRemoteDecoder", "RemoteException");
            return hmsScanArr;
        }
    }

    public static void a(HmsScan[] hmsScanArr) {
        if (hmsScanArr.length == 1 && a(hmsScanArr[0].getCornerPoints())) {
            g.b = true;
        } else {
            g.b = false;
        }
    }

    public static void a(s6[] s6VarArr) {
        if (s6VarArr.length == 1 && a(s6VarArr[0].j())) {
            g.b = true;
        } else {
            g.b = false;
        }
    }

    private static boolean a(Point[] pointArr) {
        if (pointArr == null || pointArr.length == 0) {
            return false;
        }
        for (Point point : pointArr) {
            if (point.x != -2 && point.y != -2) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(u6[] u6VarArr) {
        if (u6VarArr == null || u6VarArr.length == 0) {
            return false;
        }
        for (u6 u6Var : u6VarArr) {
            if (u6Var.b() - (-2.0f) > 1.0E-4d && u6Var.c() - (-2.0f) > 1.0E-4d) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HmsScanResult a(Context context, byte[] bArr, int i, int i2, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        HmsScanResult hmsScanResult = new HmsScanResult(4096, new HmsScan[0]);
        if (b == null) {
            IRemoteCreator c2 = g.c(context);
            if (c2 == null) {
                return hmsScanResult;
            }
            try {
                b = c2.newRemoteDecoderDelegate();
            } catch (RemoteException unused) {
                o4.b("ScankitRemoteDecoder", "RemoteException");
            }
        }
        if (b == null) {
            return hmsScanResult;
        }
        try {
            Bundle bundle = new Bundle();
            if (hmsScanAnalyzerOptions != null) {
                bundle.putInt(DetailRect.FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
                bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
            }
            bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, g.c);
            bundle.putBoolean(DetailRect.USE_APK, g.a);
            bundle.putInt(DetailRect.TYPE_TRANS, 3);
            bundle.putString(DetailRect.CP_PACKAGE, y3.b(context));
            bundle.putAll(y3.a(context));
            HmsScanResult decodeWithBuffer = b.decodeWithBuffer(bArr, i, i2, ObjectWrapper.wrap(bundle));
            if (decodeWithBuffer != null && decodeWithBuffer.getHmsScans() != null) {
                a(decodeWithBuffer.getHmsScans());
                if (g.a()) {
                    o4.d("ScankitRemoteDecoder", "iRemoteDecoderDelegate decodeWithBuffer rollback");
                    IRemoteCreator c3 = g.c(context);
                    if (c3 == null) {
                        return hmsScanResult;
                    }
                    try {
                        b = c3.newRemoteDecoderDelegate();
                    } catch (RemoteException unused2) {
                        o4.b("ScankitRemoteDecoder", "RemoteException");
                    }
                    decodeWithBuffer = b.decodeWithBuffer(bArr, i, i2, ObjectWrapper.wrap(bundle));
                }
            }
            return decodeWithBuffer != null ? decodeWithBuffer : hmsScanResult;
        } catch (RemoteException unused3) {
            o4.b("ScankitRemoteDecoder", "RemoteException");
            return hmsScanResult;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008f A[Catch: RemoteException -> 0x0113, TryCatch #0 {RemoteException -> 0x0113, blocks: (B:10:0x0025, B:14:0x008f, B:15:0x0098, B:17:0x00bd, B:18:0x00e1, B:20:0x00e9, B:21:0x00ee, B:23:0x00f1, B:25:0x00f5, B:27:0x00fb, B:29:0x0107, B:31:0x010d, B:38:0x0081, B:37:0x0087, B:35:0x0060), top: B:9:0x0025, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bd A[Catch: RemoteException -> 0x0113, TryCatch #0 {RemoteException -> 0x0113, blocks: (B:10:0x0025, B:14:0x008f, B:15:0x0098, B:17:0x00bd, B:18:0x00e1, B:20:0x00e9, B:21:0x00ee, B:23:0x00f1, B:25:0x00f5, B:27:0x00fb, B:29:0x0107, B:31:0x010d, B:38:0x0081, B:37:0x0087, B:35:0x0060), top: B:9:0x0025, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e9 A[Catch: RemoteException -> 0x0113, TryCatch #0 {RemoteException -> 0x0113, blocks: (B:10:0x0025, B:14:0x008f, B:15:0x0098, B:17:0x00bd, B:18:0x00e1, B:20:0x00e9, B:21:0x00ee, B:23:0x00f1, B:25:0x00f5, B:27:0x00fb, B:29:0x0107, B:31:0x010d, B:38:0x0081, B:37:0x0087, B:35:0x0060), top: B:9:0x0025, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HmsScanResult a(Context context, HmsScanFrame hmsScanFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        w3.c a2;
        HmsScan[] a3;
        HmsScan hmsScan;
        new HmsScanResult(4096, new HmsScan[0]);
        Log.d("Scankit", "use decodeCompatibility");
        if (d == null) {
            Log.d("ScankitRemoteDecoder", "use remote decoder");
            a(context);
        }
        if (d != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putParcelable("Screen", new Point(hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putParcelable("Rect", new Rect(0, 0, hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, g.c);
                bundle.putBoolean(DetailRect.USE_APK, g.a);
                if (c == null) {
                    try {
                        try {
                            c = new w3(bundle, DetailRect.PHOTO_MODE);
                            c.a("single");
                            a2 = c.a(false, hmsScanFrame.getHeight() * hmsScanFrame.getWidth());
                        } catch (RuntimeException unused) {
                            o4.b("ScankitRemoteDecoder", "RuntimeException");
                        }
                    } catch (Exception unused2) {
                        o4.b("ScankitRemoteDecoder", "Exception");
                    }
                    int b2 = hmsScanAnalyzerOptions == null ? w7.b(hmsScanAnalyzerOptions.mode) : HmsScanBase.ALL_SCAN_TYPE;
                    s6[] decode = d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, b2, ObjectWrapper.wrap(bundle));
                    a(decode);
                    if (g.a()) {
                        o4.b("ScankitRemoteDecoder", "iRemoteFrameDecoderDelegate decode rollback");
                        a(context);
                        decode = d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, b2, ObjectWrapper.wrap(bundle));
                    }
                    a3 = y6.a(decode);
                    if (c != null) {
                        c.a(a3, a2);
                    }
                    if (a3.length == 0 && (hmsScan = a3[0]) != null && hmsScan.getOriginalValue() != null && a3[0].getOriginalValue().length() != 0) {
                        return new HmsScanResult(0, a3);
                    }
                    return new HmsScanResult(4096, a3);
                }
                a2 = null;
                if (hmsScanAnalyzerOptions == null) {
                }
                s6[] decode2 = d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, b2, ObjectWrapper.wrap(bundle));
                a(decode2);
                if (g.a()) {
                }
                a3 = y6.a(decode2);
                if (c != null) {
                }
                if (a3.length == 0) {
                }
                return new HmsScanResult(4096, a3);
            } catch (RemoteException unused3) {
                Log.e("Scankit", "RemoteException");
            }
        }
        return new HmsScanResult(4096, new HmsScan[0]);
    }

    private static void a(Bundle bundle) {
        if (DynamicModuleInitializer.getContext() == null) {
            try {
                g.b(AGConnectInstance.getInstance().getContext());
            } catch (ClassNotFoundException unused) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog ClassNotFoundException");
            } catch (IllegalAccessException unused2) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog IllegalAccessException");
            } catch (Exception unused3) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            } catch (NoClassDefFoundError unused4) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog NoClassDefFoundError");
                return;
            } catch (NoSuchMethodException unused5) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog NoSuchMethodException");
            } catch (InvocationTargetException unused6) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog InvocationTargetException");
            }
        }
        if (a == null) {
            try {
                a = new x3();
                a.c(bundle);
            } catch (RuntimeException unused7) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog RuntimeException");
            } catch (Exception unused8) {
                o4.b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            }
        }
    }

    public static Bundle a(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) {
        Bundle bundle = new Bundle();
        bundle.putInt("contentLength", str == null ? -1 : str.length());
        bundle.putInt("scanType", i);
        bundle.putInt("reqWidth", i2);
        bundle.putInt("reqHeight", i3);
        bundle.putString("buildBitmapOption", hmsBuildBitmapOption == null ? "null" : hmsBuildBitmapOption.toString());
        bundle.putString("apiName", "BuildBitmap");
        bundle.putLong("callTime", System.currentTimeMillis());
        bundle.putString("transId", UUID.randomUUID().toString());
        return bundle;
    }

    public static void a(int i, Bitmap bitmap, Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("result", i);
            bundle.putInt("outputWidth", bitmap == null ? -1 : bitmap.getWidth());
            bundle.putInt("outputHeight", bitmap != null ? bitmap.getHeight() : -1);
            long j = bundle.getLong("callTime");
            bundle.putLong(WiseOpenHianalyticsData.UNION_COSTTIME, System.currentTimeMillis() - j);
            bundle.putString("callTime", new a("yyyyMMddHHmmss.SSS").format(Long.valueOf(j)));
            a(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(Context context) {
        Object obj;
        try {
            try {
                context = g.e(context);
            } catch (NoSuchMethodException | InvocationTargetException unused) {
            }
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
            context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
            obj = loadClass.newInstance();
        } catch (ClassNotFoundException unused2) {
            o4.a("ScankitRemoteDecoder", "ClassNotFoundException");
            obj = null;
            if (obj instanceof IBinder) {
            }
        } catch (IllegalAccessException unused3) {
            o4.a("ScankitRemoteDecoder", "IllegalAccessException");
            obj = null;
            if (obj instanceof IBinder) {
            }
        } catch (InstantiationException unused4) {
            o4.a("ScankitRemoteDecoder", "InstantiationException");
            obj = null;
            if (obj instanceof IBinder) {
            }
        }
        if (obj instanceof IBinder) {
            return;
        }
        try {
            d = IRemoteDecoderCreator.Stub.asInterface((IBinder) obj).newRemoteFrameDecoderDelegate();
        } catch (Exception unused5) {
            o4.a("ScankitRemoteDecoder", "remoteception");
        }
    }
}
