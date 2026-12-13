package Y7;

import B2.x;
import Q7.u0;
import a.AbstractC0345a;
import a1.C;
import a1.I;
import a1.s;
import a3.InterfaceC0361b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.system.Os;
import android.system.OsConstants;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import b5.C0445b;
import b5.r;
import com.google.android.gms.common.api.internal.InterfaceC0560t;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.gson.internal.k;
import e3.C0680a;
import h.e;
import h3.InterfaceC0781a;
import i4.C0811a;
import j0.C0851d;
import j0.C0852e;
import j0.C0853f;
import j0.C0855h;
import j5.InterfaceC0863a;
import j5.InterfaceC0872j;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import l5.h;
import m5.InterfaceC0992a;
import o5.l;
import o5.q;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;

/* loaded from: classes.dex */
public class b implements a, s, InterfaceC0560t, W4.a, k, com.google.gson.c, InterfaceC0361b, r, InterfaceC0781a, InterfaceC0872j, InterfaceC0863a, InterfaceC0992a {

    /* renamed from: b, reason: collision with root package name */
    public static b f8096b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8097a;

    public /* synthetic */ b(int i9) {
        this.f8097a = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x02cf, code lost:
    
        r8 = j0.C0851d.a(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06db A[Catch: all -> 0x06e4, Exception -> 0x06e9, TryCatch #28 {Exception -> 0x06e9, all -> 0x06e4, blocks: (B:298:0x06d7, B:300:0x06db, B:302:0x06fd, B:315:0x06ec), top: B:297:0x06d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06ec A[Catch: all -> 0x06e4, Exception -> 0x06e9, TryCatch #28 {Exception -> 0x06e9, all -> 0x06e4, blocks: (B:298:0x06d7, B:300:0x06db, B:302:0x06fd, B:315:0x06ec), top: B:297:0x06d7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(C0855h c0855h, C0855h c0855h2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream2;
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream3;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedInputStream bufferedInputStream2;
        boolean z8;
        boolean z9;
        FileInputStream fileInputStream4;
        FileOutputStream fileOutputStream3;
        FileInputStream fileInputStream5;
        FileOutputStream fileOutputStream4;
        FileOutputStream fileOutputStream5;
        boolean z10;
        C0852e c0852e;
        int i9;
        int i10;
        HashMap[] hashMapArr;
        String str;
        C0853f c0853f;
        for (String str2 : Arrays.asList("ImageDescription", "Make", "Model", "Software", "DateTime", "Artist", "Copyright", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "ISOSpeedRatings", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ExifVersion", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "FocalLength", "MakerNote", "UserComment", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "FlashpixVersion", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "Orientation")) {
            if (c0855h.b(str2) != null) {
                String b9 = c0855h.b(str2);
                boolean equals = "ISOSpeedRatings".equals(str2);
                boolean z11 = C0855h.f13352v;
                if (equals) {
                    if (z11) {
                        Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                    }
                    str2 = "PhotographicSensitivity";
                }
                if (b9 != null) {
                    String str3 = "Invalid value for ";
                    if (!C0855h.f13345b0.contains(str2) || b9.contains("/")) {
                        z10 = z11;
                        if (str2.equals("GPSTimeStamp")) {
                            Matcher matcher = C0855h.f13349g0.matcher(b9);
                            if (matcher.find()) {
                                b9 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                            } else {
                                Log.w("ExifInterface", "Invalid value for " + str2 + " : " + b9);
                            }
                        } else if ("DateTime".equals(str2) || "DateTimeOriginal".equals(str2) || "DateTimeDigitized".equals(str2)) {
                            boolean find = C0855h.f13350h0.matcher(b9).find();
                            boolean find2 = C0855h.f13351i0.matcher(b9).find();
                            if (b9.length() != 19 || (!find && !find2)) {
                                Log.w("ExifInterface", "Invalid value for " + str2 + " : " + b9);
                            } else if (find2) {
                                b9 = b9.replaceAll("-", TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                            }
                        }
                    } else {
                        try {
                            double parseDouble = Double.parseDouble(b9);
                            long j9 = 1;
                            if (parseDouble >= 9.223372036854776E18d || parseDouble <= -9.223372036854776E18d) {
                                z10 = z11;
                                c0853f = new C0853f(parseDouble > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
                            } else {
                                double abs = Math.abs(parseDouble);
                                long j10 = 1;
                                double d4 = abs;
                                long j11 = 0;
                                long j12 = 0;
                                while (true) {
                                    double d7 = d4 % 1.0d;
                                    long j13 = (long) (d4 - d7);
                                    z10 = z11;
                                    long j14 = (j13 * j10) + j11;
                                    long j15 = j9 + (j13 * j12);
                                    d4 = 1.0d / d7;
                                    str = str3;
                                    try {
                                        if (Math.abs(abs - (j14 / j15)) <= 1.0E-8d * abs) {
                                            if (parseDouble < 0.0d) {
                                                j14 = -j14;
                                            }
                                            c0853f = new C0853f(j14, j15);
                                        } else {
                                            long j16 = j12;
                                            j12 = j15;
                                            j9 = j16;
                                            str3 = str;
                                            j11 = j10;
                                            j10 = j14;
                                            z11 = z10;
                                        }
                                    } catch (NumberFormatException unused) {
                                        Log.w("ExifInterface", str + str2 + " : " + b9);
                                    }
                                }
                            }
                            b9 = c0853f.toString();
                        } catch (NumberFormatException unused2) {
                            str = "Invalid value for ";
                        }
                    }
                } else {
                    z10 = z11;
                }
                boolean equals2 = "Xmp".equals(str2);
                HashMap[] hashMapArr2 = c0855h2.f13362f;
                int i11 = 12;
                int i12 = 9;
                if (equals2) {
                    boolean z12 = hashMapArr2[0].containsKey("Xmp") || hashMapArr2[5].containsKey("Xmp");
                    int i13 = c0855h2.f13360d;
                    char c3 = i13 != 4 ? (i13 == 9 || i13 == 15 || i13 == 12 || i13 == 13) ? (char) 2 : (char) 1 : (char) 3;
                    if ((c3 == 2 && (c0855h2.f13374t != null || !z12)) || (c3 == 3 && !z12)) {
                        C0851d c0851d = null;
                        c0855h2.f13374t = c0851d;
                    }
                }
                int i14 = 0;
                while (i14 < C0855h.f13341X.length) {
                    if ((i14 != 4 || c0855h2.f13365i) && (c0852e = (C0852e) C0855h.f13344a0[i14].get(str2)) != null) {
                        if (b9 == null) {
                            hashMapArr2[i14].remove(str2);
                        } else {
                            Pair o8 = C0855h.o(b9);
                            int intValue = ((Integer) o8.first).intValue();
                            int i15 = -1;
                            int i16 = c0852e.f13315c;
                            if (i16 != intValue && i16 != ((Integer) o8.second).intValue()) {
                                int i17 = c0852e.f13316d;
                                if (i17 != -1 && (i17 == ((Integer) o8.first).intValue() || i17 == ((Integer) o8.second).intValue())) {
                                    i16 = i17;
                                } else if (i16 != 1 && i16 != 7 && i16 != 2) {
                                    if (z10) {
                                        i9 = i12;
                                        StringBuilder l = e.l("Given tag (", str2, ") value didn't match with one of expected formats: ");
                                        String[] strArr = C0855h.f13337T;
                                        l.append(strArr[i16]);
                                        String str4 = StringUtils.EMPTY;
                                        l.append(i17 == -1 ? StringUtils.EMPTY : ", " + strArr[i17]);
                                        l.append(" (guess: ");
                                        l.append(strArr[((Integer) o8.first).intValue()]);
                                        if (((Integer) o8.second).intValue() != -1) {
                                            str4 = ", " + strArr[((Integer) o8.second).intValue()];
                                        }
                                        l.append(str4);
                                        l.append(")");
                                        Log.d("ExifInterface", l.toString());
                                        i10 = i14;
                                        hashMapArr = hashMapArr2;
                                        i12 = i9;
                                        i14 = i10 + 1;
                                        hashMapArr2 = hashMapArr;
                                        i11 = 12;
                                    }
                                }
                            }
                            int i18 = i11;
                            i9 = i12;
                            int[] iArr = C0855h.f13338U;
                            switch (i16) {
                                case 1:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    hashMapArr[i10].put(str2, C0851d.a(b9));
                                    break;
                                case 2:
                                case 7:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    hashMapArr[i10].put(str2, C0851d.b(b9));
                                    break;
                                case 3:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    String[] split = b9.split(",", -1);
                                    int[] iArr2 = new int[split.length];
                                    for (int i19 = 0; i19 < split.length; i19++) {
                                        iArr2[i19] = Integer.parseInt(split[i19]);
                                    }
                                    hashMapArr[i10].put(str2, C0851d.g(iArr2, c0855h2.f13364h));
                                    break;
                                case 4:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    String[] split2 = b9.split(",", -1);
                                    long[] jArr = new long[split2.length];
                                    for (int i20 = 0; i20 < split2.length; i20++) {
                                        jArr[i20] = Long.parseLong(split2[i20]);
                                    }
                                    hashMapArr[i10].put(str2, C0851d.d(jArr, c0855h2.f13364h));
                                    break;
                                case 5:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    int i21 = -1;
                                    i12 = i9;
                                    String[] split3 = b9.split(",", -1);
                                    C0853f[] c0853fArr = new C0853f[split3.length];
                                    int i22 = 0;
                                    while (i22 < split3.length) {
                                        String[] split4 = split3[i22].split("/", i21);
                                        c0853fArr[i22] = new C0853f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                        i22++;
                                        i21 = -1;
                                    }
                                    hashMapArr[i10].put(str2, C0851d.e(c0853fArr, c0855h2.f13364h));
                                    break;
                                case 6:
                                case 8:
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                default:
                                    if (z10) {
                                        Log.d("ExifInterface", "Data format isn't one of expected formats: " + i16);
                                    }
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    break;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    String[] split5 = b9.split(",", -1);
                                    int length = split5.length;
                                    int[] iArr3 = new int[length];
                                    for (int i23 = 0; i23 < split5.length; i23++) {
                                        iArr3[i23] = Integer.parseInt(split5[i23]);
                                    }
                                    HashMap hashMap = hashMapArr[i10];
                                    ByteOrder byteOrder = c0855h2.f13364h;
                                    ByteBuffer wrap = ByteBuffer.wrap(new byte[iArr[i9] * length]);
                                    wrap.order(byteOrder);
                                    for (int i24 = 0; i24 < length; i24++) {
                                        wrap.putInt(iArr3[i24]);
                                    }
                                    byte[] array = wrap.array();
                                    i12 = i9;
                                    hashMap.put(str2, new C0851d(array, i12, length));
                                    break;
                                case 10:
                                    String[] split6 = b9.split(",", -1);
                                    int length2 = split6.length;
                                    C0853f[] c0853fArr2 = new C0853f[length2];
                                    int i25 = 0;
                                    while (i25 < split6.length) {
                                        String[] split7 = split6[i25].split("/", i15);
                                        c0853fArr2[i25] = new C0853f((long) Double.parseDouble(split7[0]), (long) Double.parseDouble(split7[1]));
                                        i25++;
                                        hashMapArr2 = hashMapArr2;
                                        i14 = i14;
                                        iArr = iArr;
                                        split6 = split6;
                                        i15 = -1;
                                    }
                                    i10 = i14;
                                    int[] iArr4 = iArr;
                                    hashMapArr = hashMapArr2;
                                    HashMap hashMap2 = hashMapArr[i10];
                                    ByteOrder byteOrder2 = c0855h2.f13364h;
                                    ByteBuffer wrap2 = ByteBuffer.wrap(new byte[iArr4[10] * length2]);
                                    wrap2.order(byteOrder2);
                                    for (int i26 = 0; i26 < length2; i26++) {
                                        C0853f c0853f2 = c0853fArr2[i26];
                                        wrap2.putInt((int) c0853f2.f13317a);
                                        wrap2.putInt((int) c0853f2.f13318b);
                                    }
                                    hashMap2.put(str2, new C0851d(wrap2.array(), 10, length2));
                                    i12 = i9;
                                    break;
                                case 12:
                                    String[] split8 = b9.split(",", -1);
                                    int length3 = split8.length;
                                    double[] dArr = new double[length3];
                                    for (int i27 = 0; i27 < split8.length; i27++) {
                                        dArr[i27] = Double.parseDouble(split8[i27]);
                                    }
                                    HashMap hashMap3 = hashMapArr2[i14];
                                    ByteOrder byteOrder3 = c0855h2.f13364h;
                                    ByteBuffer wrap3 = ByteBuffer.wrap(new byte[iArr[i18] * length3]);
                                    wrap3.order(byteOrder3);
                                    for (int i28 = 0; i28 < length3; i28++) {
                                        wrap3.putDouble(dArr[i28]);
                                    }
                                    hashMap3.put(str2, new C0851d(wrap3.array(), i18, length3));
                                    i10 = i14;
                                    hashMapArr = hashMapArr2;
                                    i12 = i9;
                                    break;
                            }
                            i14 = i10 + 1;
                            hashMapArr2 = hashMapArr;
                            i11 = 12;
                        }
                    }
                    i10 = i14;
                    hashMapArr = hashMapArr2;
                    i14 = i10 + 1;
                    hashMapArr2 = hashMapArr;
                    i11 = 12;
                }
            }
        }
        int i29 = c0855h2.f13360d;
        if (i29 != 4 && i29 != 13 && i29 != 14) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (c0855h2.f13358b == null && c0855h2.f13357a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (c0855h2.f13365i && c0855h2.f13366j && !c0855h2.f13367k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i30 = c0855h2.f13369o;
        c0855h2.f13368n = (i30 == 6 || i30 == 7) ? c0855h2.m() : null;
        try {
            File createTempFile = File.createTempFile("temp", "tmp");
            if (c0855h2.f13357a != null) {
                try {
                    fileInputStream2 = new FileInputStream(c0855h2.f13357a);
                } catch (Exception e9) {
                    e = e9;
                    fileOutputStream = null;
                    fileInputStream = null;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th) {
                        th = th;
                        AbstractC0345a.a(fileInputStream);
                        AbstractC0345a.a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    fileInputStream = null;
                    AbstractC0345a.a(fileInputStream);
                    AbstractC0345a.a(fileOutputStream);
                    throw th;
                }
            } else {
                Os.lseek(c0855h2.f13358b, 0L, OsConstants.SEEK_SET);
                fileInputStream2 = new FileInputStream(c0855h2.f13358b);
            }
            FileInputStream fileInputStream6 = fileInputStream2;
            try {
                FileOutputStream fileOutputStream6 = new FileOutputStream(createTempFile);
                try {
                    AbstractC0345a.d(fileInputStream6, fileOutputStream6);
                    AbstractC0345a.a(fileInputStream6);
                    AbstractC0345a.a(fileOutputStream6);
                    try {
                        try {
                            fileInputStream5 = new FileInputStream(createTempFile);
                            try {
                                if (c0855h2.f13357a != null) {
                                    try {
                                        fileOutputStream4 = new FileOutputStream(c0855h2.f13357a);
                                    } catch (Exception e10) {
                                        e = e10;
                                        fileInputStream3 = fileInputStream5;
                                        fileOutputStream2 = null;
                                        bufferedInputStream = null;
                                        bufferedOutputStream = null;
                                        try {
                                            fileInputStream4 = new FileInputStream(createTempFile);
                                            try {
                                                if (c0855h2.f13357a != null) {
                                                }
                                                fileOutputStream2 = fileOutputStream3;
                                                AbstractC0345a.d(fileInputStream4, fileOutputStream2);
                                                try {
                                                    AbstractC0345a.a(fileInputStream4);
                                                    AbstractC0345a.a(fileOutputStream2);
                                                    throw new IOException("Failed to save new file", e);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    bufferedInputStream2 = bufferedInputStream;
                                                    z8 = false;
                                                    bufferedOutputStream2 = bufferedOutputStream;
                                                    AbstractC0345a.a(bufferedInputStream2);
                                                    AbstractC0345a.a(bufferedOutputStream2);
                                                    if (!z8) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                fileInputStream3 = fileInputStream4;
                                                try {
                                                    throw new IOException("Failed to save new file. Original file is stored in " + createTempFile.getAbsolutePath(), e);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    z9 = true;
                                                    try {
                                                        AbstractC0345a.a(fileInputStream3);
                                                        AbstractC0345a.a(fileOutputStream2);
                                                        throw th;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        z8 = z9;
                                                        bufferedInputStream2 = bufferedInputStream;
                                                        bufferedOutputStream2 = bufferedOutputStream;
                                                        AbstractC0345a.a(bufferedInputStream2);
                                                        AbstractC0345a.a(bufferedOutputStream2);
                                                        if (!z8) {
                                                            createTempFile.delete();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                fileInputStream3 = fileInputStream4;
                                                z9 = false;
                                                AbstractC0345a.a(fileInputStream3);
                                                AbstractC0345a.a(fileOutputStream2);
                                                throw th;
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        z8 = false;
                                        bufferedOutputStream2 = null;
                                        bufferedInputStream2 = null;
                                        AbstractC0345a.a(bufferedInputStream2);
                                        AbstractC0345a.a(bufferedOutputStream2);
                                        if (!z8) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    Os.lseek(c0855h2.f13358b, 0L, OsConstants.SEEK_SET);
                                    fileOutputStream4 = new FileOutputStream(c0855h2.f13358b);
                                }
                                fileOutputStream5 = fileOutputStream4;
                                try {
                                    bufferedInputStream = new BufferedInputStream(fileInputStream5);
                                } catch (Exception e13) {
                                    e = e13;
                                    bufferedInputStream = null;
                                    bufferedOutputStream = null;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                fileOutputStream2 = null;
                                bufferedInputStream = null;
                                bufferedOutputStream = null;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            bufferedOutputStream2 = null;
                            bufferedInputStream2 = null;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        fileOutputStream2 = null;
                        bufferedInputStream = null;
                        fileInputStream3 = null;
                        bufferedOutputStream = null;
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(fileOutputStream5);
                        try {
                            int i31 = c0855h2.f13360d;
                            if (i31 == 4) {
                                c0855h2.z(bufferedInputStream, bufferedOutputStream3);
                            } else if (i31 == 13) {
                                c0855h2.A(bufferedInputStream, bufferedOutputStream3);
                            } else if (i31 == 14) {
                                c0855h2.B(bufferedInputStream, bufferedOutputStream3);
                            }
                            AbstractC0345a.a(bufferedInputStream);
                            AbstractC0345a.a(bufferedOutputStream3);
                            createTempFile.delete();
                            c0855h2.f13368n = null;
                        } catch (Exception e16) {
                            e = e16;
                            fileOutputStream2 = fileOutputStream5;
                            bufferedOutputStream = bufferedOutputStream3;
                            fileInputStream3 = fileInputStream5;
                            fileInputStream4 = new FileInputStream(createTempFile);
                            if (c0855h2.f13357a != null) {
                                fileOutputStream3 = new FileOutputStream(c0855h2.f13357a);
                            } else {
                                Os.lseek(c0855h2.f13358b, 0L, OsConstants.SEEK_SET);
                                fileOutputStream3 = new FileOutputStream(c0855h2.f13358b);
                            }
                            fileOutputStream2 = fileOutputStream3;
                            AbstractC0345a.d(fileInputStream4, fileOutputStream2);
                            AbstractC0345a.a(fileInputStream4);
                            AbstractC0345a.a(fileOutputStream2);
                            throw new IOException("Failed to save new file", e);
                        } catch (Throwable th10) {
                            th = th10;
                            bufferedOutputStream2 = bufferedOutputStream3;
                            z8 = false;
                            bufferedInputStream2 = bufferedInputStream;
                            AbstractC0345a.a(bufferedInputStream2);
                            AbstractC0345a.a(bufferedOutputStream2);
                            if (!z8) {
                            }
                            throw th;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        bufferedOutputStream = null;
                        fileInputStream3 = fileInputStream5;
                        fileOutputStream2 = fileOutputStream5;
                        fileInputStream4 = new FileInputStream(createTempFile);
                        if (c0855h2.f13357a != null) {
                        }
                        fileOutputStream2 = fileOutputStream3;
                        AbstractC0345a.d(fileInputStream4, fileOutputStream2);
                        AbstractC0345a.a(fileInputStream4);
                        AbstractC0345a.a(fileOutputStream2);
                        throw new IOException("Failed to save new file", e);
                    } catch (Throwable th11) {
                        th = th11;
                        bufferedOutputStream2 = null;
                        bufferedInputStream2 = bufferedInputStream;
                        z8 = false;
                        AbstractC0345a.a(bufferedInputStream2);
                        AbstractC0345a.a(bufferedOutputStream2);
                        if (!z8) {
                        }
                        throw th;
                    }
                } catch (Exception e18) {
                    e = e18;
                    fileInputStream = fileInputStream6;
                    fileOutputStream = fileOutputStream6;
                    throw new IOException("Failed to copy original file to temp file", e);
                } catch (Throwable th12) {
                    th = th12;
                    fileInputStream = fileInputStream6;
                    fileOutputStream = fileOutputStream6;
                    AbstractC0345a.a(fileInputStream);
                    AbstractC0345a.a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
                fileInputStream = fileInputStream6;
            } catch (Throwable th13) {
                th = th13;
                fileOutputStream = null;
                fileInputStream = fileInputStream6;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th14) {
            th = th14;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    public static b l(Context context, int i9) {
        x.b("Cannot create a CalendarItemStyle with a styleResId of 0", i9 != 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i9, O3.a.m);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        D3.c.E(context, obtainStyledAttributes, 4);
        D3.c.E(context, obtainStyledAttributes, 9);
        D3.c.E(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        i4.k.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new C0811a(0)).a();
        obtainStyledAttributes.recycle();
        b bVar = new b(6);
        x.d(rect.left);
        x.d(rect.top);
        x.d(rect.right);
        x.d(rect.bottom);
        return bVar;
    }

    @Override // m5.InterfaceC0992a
    public q a(l lVar, q qVar, boolean z8) {
        return null;
    }

    @Override // j5.InterfaceC0863a
    public long c() {
        return System.currentTimeMillis();
    }

    @Override // h3.InterfaceC0781a
    public long d() {
        return System.currentTimeMillis();
    }

    @Override // j5.InterfaceC0872j
    public boolean g(Object obj) {
        switch (this.f8097a) {
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return ((Boolean) obj).booleanValue();
            case 21:
                i5.d dVar = (i5.d) ((Map) obj).get(h.f14180i);
                return dVar != null && dVar.f12569e;
            default:
                return ((i5.d) obj).f12569e;
        }
    }

    @Override // w7.a
    public Object get() {
        b bVar = new b(18);
        HashMap hashMap = new HashMap();
        V2.d dVar = V2.d.f7029a;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(dVar, new e3.b(30000L, 86400000L, set));
        V2.d dVar2 = V2.d.f7031c;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(dVar2, new e3.b(1000L, 86400000L, set));
        V2.d dVar3 = V2.d.f7030b;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(e3.d.f11544b)));
        if (unmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(dVar3, new e3.b(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() < V2.d.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C0680a(bVar, hashMap);
    }

    @Override // a1.s
    public void h(C c3) {
        throw new UnsupportedOperationException();
    }

    @Override // a1.s
    public void j() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.gson.internal.k
    public Object k() {
        switch (this.f8097a) {
            case 8:
                return new LinkedHashSet();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new ArrayList();
            case 10:
                return new ConcurrentHashMap();
            default:
                return new LinkedHashMap();
        }
    }

    public String m(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }

    public Signature[] n(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // a1.s
    public I w(int i9, int i10) {
        throw new UnsupportedOperationException();
    }

    public b(u0 u0Var) {
        this.f8097a = 0;
    }

    @Override // b5.r
    public void b(C0445b c0445b) {
    }

    @Override // W4.a
    public void e(U4.a aVar) {
    }

    @Override // b5.r
    public void f(b5.c cVar) {
    }
}
