package K0;

import X2.C2;
import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f2198A;

    /* renamed from: B, reason: collision with root package name */
    public static final byte[] f2199B;

    /* renamed from: C, reason: collision with root package name */
    public static final byte[] f2200C;

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f2201D;

    /* renamed from: E, reason: collision with root package name */
    public static final byte[] f2202E;

    /* renamed from: F, reason: collision with root package name */
    public static final byte[] f2203F;

    /* renamed from: G, reason: collision with root package name */
    public static final byte[] f2204G;

    /* renamed from: H, reason: collision with root package name */
    public static final byte[] f2205H;

    /* renamed from: I, reason: collision with root package name */
    public static final byte[] f2206I;

    /* renamed from: J, reason: collision with root package name */
    public static final byte[] f2207J;

    /* renamed from: K, reason: collision with root package name */
    public static final byte[] f2208K;

    /* renamed from: L, reason: collision with root package name */
    public static final byte[] f2209L;

    /* renamed from: M, reason: collision with root package name */
    public static final byte[] f2210M;

    /* renamed from: N, reason: collision with root package name */
    public static final byte[] f2211N;

    /* renamed from: O, reason: collision with root package name */
    public static final byte[] f2212O;

    /* renamed from: P, reason: collision with root package name */
    public static final byte[] f2213P;

    /* renamed from: Q, reason: collision with root package name */
    public static final byte[] f2214Q;

    /* renamed from: R, reason: collision with root package name */
    public static final SimpleDateFormat f2215R;

    /* renamed from: S, reason: collision with root package name */
    public static final String[] f2216S;

    /* renamed from: T, reason: collision with root package name */
    public static final int[] f2217T;

    /* renamed from: U, reason: collision with root package name */
    public static final byte[] f2218U;

    /* renamed from: V, reason: collision with root package name */
    public static final d f2219V;

    /* renamed from: W, reason: collision with root package name */
    public static final d[][] f2220W;

    /* renamed from: X, reason: collision with root package name */
    public static final d[] f2221X;

    /* renamed from: Y, reason: collision with root package name */
    public static final HashMap[] f2222Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final HashMap[] f2223Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final Set f2224a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final HashMap f2225b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final Charset f2226c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final byte[] f2227d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final byte[] f2228e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final Pattern f2229f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final Pattern f2230g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final Pattern f2231h0;

    /* renamed from: v, reason: collision with root package name */
    public static final boolean f2232v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f2233w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f2234x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f2235y;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f2236z;

    /* renamed from: a, reason: collision with root package name */
    public final String f2237a;

    /* renamed from: b, reason: collision with root package name */
    public final FileDescriptor f2238b;

    /* renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f2239c;

    /* renamed from: d, reason: collision with root package name */
    public int f2240d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2241e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap[] f2242f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f2243g;

    /* renamed from: h, reason: collision with root package name */
    public ByteOrder f2244h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2245i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2246k;

    /* renamed from: l, reason: collision with root package name */
    public int f2247l;

    /* renamed from: m, reason: collision with root package name */
    public int f2248m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f2249n;

    /* renamed from: o, reason: collision with root package name */
    public int f2250o;

    /* renamed from: p, reason: collision with root package name */
    public int f2251p;

    /* renamed from: q, reason: collision with root package name */
    public int f2252q;

    /* renamed from: r, reason: collision with root package name */
    public int f2253r;

    /* renamed from: s, reason: collision with root package name */
    public int f2254s;

    /* renamed from: t, reason: collision with root package name */
    public c f2255t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2256u;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f2233w = new int[]{8, 8, 8};
        f2234x = new int[]{8};
        f2235y = new byte[]{-1, -40, -1};
        f2236z = new byte[]{102, 116, 121, 112};
        f2198A = new byte[]{109, 105, 102, 49};
        f2199B = new byte[]{104, 101, 105, 99};
        f2200C = new byte[]{97, 118, 105, 102};
        f2201D = new byte[]{97, 118, 105, 115};
        f2202E = new byte[]{79, 76, 89, 77, 80, 0};
        f2203F = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f2204G = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f2205H = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f2206I = new byte[]{82, 73, 70, 70};
        f2207J = new byte[]{87, 69, 66, 80};
        f2208K = new byte[]{69, 88, 73, 70};
        f2209L = new byte[]{-99, 1, 42};
        f2210M = "VP8X".getBytes(Charset.defaultCharset());
        f2211N = "VP8L".getBytes(Charset.defaultCharset());
        f2212O = "VP8 ".getBytes(Charset.defaultCharset());
        f2213P = "ANIM".getBytes(Charset.defaultCharset());
        f2214Q = "ANMF".getBytes(Charset.defaultCharset());
        f2216S = new String[]{FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f2217T = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f2218U = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", Constants.MAX_HOST_LENGTH, 4), new d(256, 3, 4, "ImageWidth"), new d(257, 3, 4, "ImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", Constants.FROZEN_FRAME_TIME, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, 4, "PixelXDimension"), new d(40963, 3, 4, "PixelYDimension"), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, 10, "GPSLatitude"), new d("GPSLongitudeRef", 3, 2), new d(4, 5, 10, "GPSLongitude"), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", Constants.MAX_HOST_LENGTH, 4), new d(256, 3, 4, "ThumbnailImageWidth"), new d(257, 3, 4, "ThumbnailImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        f2219V = new d("StripOffsets", 273, 3);
        f2220W = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        f2221X = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f2222Y = new HashMap[10];
        f2223Z = new HashMap[10];
        f2224a0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f2225b0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f2226c0 = forName;
        f2227d0 = "Exif\u0000\u0000".getBytes(forName);
        f2228e0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f2215R = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i5 = 0;
        while (true) {
            d[][] dVarArr6 = f2220W;
            if (i5 >= dVarArr6.length) {
                HashMap hashMap = f2225b0;
                d[] dVarArr7 = f2221X;
                hashMap.put(Integer.valueOf(dVarArr7[0].f2192a), 5);
                hashMap.put(Integer.valueOf(dVarArr7[1].f2192a), 1);
                hashMap.put(Integer.valueOf(dVarArr7[2].f2192a), 2);
                hashMap.put(Integer.valueOf(dVarArr7[3].f2192a), 3);
                hashMap.put(Integer.valueOf(dVarArr7[4].f2192a), 7);
                hashMap.put(Integer.valueOf(dVarArr7[5].f2192a), 8);
                Pattern.compile(".*[1-9].*");
                f2229f0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f2230g0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f2231h0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f2222Y[i5] = new HashMap();
            f2223Z[i5] = new HashMap();
            for (d dVar : dVarArr6[i5]) {
                f2222Y[i5].put(Integer.valueOf(dVar.f2192a), dVar);
                f2223Z[i5].put(dVar.f2193b, dVar);
            }
            i5++;
        }
    }

    public g(String str) {
        FileInputStream fileInputStream;
        boolean z2;
        d[][] dVarArr = f2220W;
        this.f2242f = new HashMap[dVarArr.length];
        this.f2243g = new HashSet(dVarArr.length);
        this.f2244h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f2239c = null;
        this.f2237a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                z2 = true;
            } catch (Exception unused) {
                if (f2232v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                z2 = false;
            }
            if (z2) {
                this.f2238b = fileInputStream.getFD();
            } else {
                this.f2238b = null;
            }
            v(fileInputStream);
            C2.a(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            C2.a(fileInputStream2);
            throw th;
        }
    }

    public static String b(double d4) {
        long j = (long) d4;
        double d6 = d4 - j;
        long j6 = (long) (d6 * 60.0d);
        return j + "/1," + j6 + "/1," + Math.round((d6 - (j6 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    public static double c(String str, String str2) {
        try {
            String[] split = str.split(",", -1);
            String[] split2 = split[0].split("/", -1);
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/", -1);
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/", -1);
            double parseDouble3 = ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d) + (parseDouble2 / 60.0d) + parseDouble;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return parseDouble3;
            }
            return -parseDouble3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public static Pair s(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair s6 = s(split[0]);
            if (((Integer) s6.first).intValue() == 2) {
                return s6;
            }
            for (int i5 = 1; i5 < split.length; i5++) {
                Pair s7 = s(split[i5]);
                int intValue = (((Integer) s7.first).equals(s6.first) || ((Integer) s7.second).equals(s6.first)) ? ((Integer) s6.first).intValue() : -1;
                int intValue2 = (((Integer) s6.second).intValue() == -1 || !(((Integer) s7.first).equals(s6.second) || ((Integer) s7.second).equals(s6.second))) ? -1 : ((Integer) s6.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    s6 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    s6 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return s6;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long parseLong = Long.parseLong(str);
                    return (parseLong < 0 || parseLong > 65535) ? parseLong < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] split2 = str.split("/", -1);
        if (split2.length == 2) {
            try {
                long parseDouble = (long) Double.parseDouble(split2[0]);
                long parseDouble2 = (long) Double.parseDouble(split2[1]);
                if (parseDouble >= 0 && parseDouble2 >= 0) {
                    if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder y(b bVar) {
        short readShort = bVar.readShort();
        boolean z2 = f2232v;
        if (readShort == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(K0.f r27, int r28) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.A(K0.f, int):void");
    }

    public final void B(String str) {
        for (int i5 = 0; i5 < f2220W.length; i5++) {
            this.f2242f[i5].remove(str);
        }
    }

    public final void C(int i5, String str, String str2) {
        HashMap[] hashMapArr = this.f2242f;
        if (hashMapArr[i5].isEmpty() || hashMapArr[i5].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i5];
        hashMap.put(str2, (c) hashMap.get(str));
        hashMapArr[i5].remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #19 {Exception -> 0x0106, all -> 0x0103, blocks: (B:66:0x00f6, B:68:0x00fa, B:70:0x0118, B:74:0x0109), top: B:65:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0109 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #19 {Exception -> 0x0106, all -> 0x0103, blocks: (B:66:0x00f6, B:68:0x00fa, B:70:0x0118, B:74:0x0109), top: B:65:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.D():void");
    }

    public final void E(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        byte readByte;
        if (f2232v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        F.c cVar = new F.c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        cVar.a(-1);
        cVar.a(-31);
        this.f2251p = N(cVar);
        c cVar2 = this.f2255t;
        byte[] bArr = f2228e0;
        if (cVar2 != null) {
            cVar.write(-1);
            cVar.a(-31);
            cVar.i(bArr.length + 2 + this.f2255t.f2191d.length);
            cVar.write(bArr);
            cVar.write(this.f2255t.f2191d);
            this.f2256u = true;
        }
        byte[] bArr2 = new byte[4096];
        while (bVar.readByte() == -1) {
            do {
                readByte = bVar.readByte();
            } while (readByte == -1);
            if (readByte == -39 || readByte == -38) {
                cVar.a(-1);
                cVar.a(readByte);
                C2.d(bVar, cVar);
                return;
            }
            if (readByte != -31) {
                cVar.a(-1);
                cVar.a(readByte);
                int readUnsignedShort = bVar.readUnsignedShort();
                cVar.i(readUnsignedShort);
                int i5 = readUnsignedShort - 2;
                if (i5 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i5 > 0) {
                    int read = bVar.read(bArr2, 0, Math.min(i5, 4096));
                    if (read >= 0) {
                        cVar.write(bArr2, 0, read);
                        i5 -= read;
                    }
                }
            } else {
                int readUnsignedShort2 = bVar.readUnsignedShort();
                int i6 = readUnsignedShort2 - 2;
                if (i6 < 0) {
                    throw new IOException("Invalid length");
                }
                int length = bArr.length;
                byte[] bArr3 = f2227d0;
                byte[] bArr4 = i6 >= length ? new byte[bArr.length] : i6 >= bArr3.length ? new byte[bArr3.length] : null;
                if (bArr4 != null) {
                    bVar.readFully(bArr4);
                    if (C2.e(bArr4, bArr3) || C2.e(bArr4, bArr)) {
                        bVar.a(i6 - bArr4.length);
                    }
                }
                cVar.a(-1);
                cVar.a(readByte);
                cVar.i(readUnsignedShort2);
                if (bArr4 != null) {
                    i6 -= bArr4.length;
                    cVar.write(bArr4);
                }
                while (i6 > 0) {
                    int read2 = bVar.read(bArr2, 0, Math.min(i6, 4096));
                    if (read2 >= 0) {
                        cVar.write(bArr2, 0, read2);
                        i6 -= read2;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0075 -> B:9:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = K0.g.f2232v
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            K0.b r0 = new K0.b
            r0.<init>(r9)
            F.c r9 = new F.c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = K0.g.f2204G
            int r10 = r10.length
            X2.C2.c(r0, r9, r10)
            K0.c r10 = r8.f2255t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.f2256u
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            X2.C2.d(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.c(r3)
            r9.c(r4)
            int r3 = r3 + 4
            X2.C2.c(r0, r9, r3)
            int r3 = r8.f2251p
            if (r3 != 0) goto L6a
            r8.O(r9)
            r1 = r2
        L6a:
            K0.c r3 = r8.f2255t
            if (r3 == 0) goto L41
            boolean r3 = r8.f2256u
            if (r3 != 0) goto L41
            r8.P(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.O(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = K0.g.f2205H
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            K0.c r10 = r8.f2255t
            if (r10 == 0) goto La9
            r8.P(r9)
        La9:
            r0.a(r6)
            goto L75
        Lad:
            r9.c(r3)
            r9.c(r4)
            r9.write(r7)
            X2.C2.c(r0, r9, r6)
            goto L41
        Lba:
            r9.c(r3)
            r9.c(r4)
            int r3 = r3 + 4
            X2.C2.c(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.F(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x027b A[Catch: all -> 0x0243, Exception -> 0x0248, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0248, all -> 0x0243, blocks: (B:22:0x027b, B:119:0x0239, B:124:0x0254), top: B:11:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.G(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.H(java.lang.String, java.lang.String):void");
    }

    public final void I(Location location) {
        if (location == null) {
            return;
        }
        H("GPSProcessingMethod", location.getProvider());
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        if (latitude < -90.0d || latitude > 90.0d || Double.isNaN(latitude)) {
            throw new IllegalArgumentException("Latitude value " + latitude + " is not valid.");
        }
        if (longitude < -180.0d || longitude > 180.0d || Double.isNaN(longitude)) {
            throw new IllegalArgumentException("Longitude value " + longitude + " is not valid.");
        }
        H("GPSLatitudeRef", latitude >= 0.0d ? "N" : "S");
        H("GPSLatitude", b(Math.abs(latitude)));
        H("GPSLongitudeRef", longitude >= 0.0d ? "E" : "W");
        H("GPSLongitude", b(Math.abs(longitude)));
        double altitude = location.getAltitude();
        String str = altitude >= 0.0d ? AppEventsConstants.EVENT_PARAM_VALUE_NO : AppEventsConstants.EVENT_PARAM_VALUE_YES;
        H("GPSAltitude", e.a(Math.abs(altitude)).toString());
        H("GPSAltitudeRef", str);
        H("GPSSpeedRef", "K");
        H("GPSSpeed", e.a((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] split = f2215R.format(new Date(location.getTime())).split("\\s+", -1);
        H("GPSDateStamp", split[0]);
        H("GPSTimeStamp", split[1]);
    }

    public final void J(b bVar) {
        String str;
        c cVar;
        int i5;
        HashMap hashMap = this.f2242f[4];
        c cVar2 = (c) hashMap.get("Compression");
        if (cVar2 == null) {
            this.f2250o = 6;
            t(bVar, hashMap);
            return;
        }
        int i6 = cVar2.i(this.f2244h);
        this.f2250o = i6;
        int i7 = 1;
        if (i6 != 1) {
            if (i6 == 6) {
                t(bVar, hashMap);
                return;
            } else if (i6 != 7) {
                return;
            }
        }
        c cVar3 = (c) hashMap.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.k(this.f2244h);
            int[] iArr2 = f2233w;
            if (Arrays.equals(iArr2, iArr) || (this.f2240d == 3 && (cVar = (c) hashMap.get("PhotometricInterpretation")) != null && (((i5 = cVar.i(this.f2244h)) == 1 && Arrays.equals(iArr, f2234x)) || (i5 == 6 && Arrays.equals(iArr, iArr2))))) {
                c cVar4 = (c) hashMap.get("StripOffsets");
                c cVar5 = (c) hashMap.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] b2 = C2.b(cVar4.k(this.f2244h));
                long[] b4 = C2.b(cVar5.k(this.f2244h));
                if (b2 == null || b2.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (b4 == null || b4.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (b2.length != b4.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j6 : b4) {
                    j += j6;
                }
                int i8 = (int) j;
                byte[] bArr = new byte[i8];
                this.f2246k = true;
                this.j = true;
                this.f2245i = true;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i9 < b2.length) {
                    int i12 = (int) b2[i9];
                    int i13 = (int) b4[i9];
                    if (i9 < b2.length - i7) {
                        str = str2;
                        if (i12 + i13 != b2[i9 + 1]) {
                            this.f2246k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i14 = i12 - i10;
                    if (i14 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i14);
                        int i15 = i10 + i14;
                        byte[] bArr2 = new byte[i13];
                        try {
                            bVar.readFully(bArr2);
                            i10 = i15 + i13;
                            System.arraycopy(bArr2, 0, bArr, i11, i13);
                            i11 += i13;
                            i9++;
                            str2 = str3;
                            i7 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i13 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i14 + " bytes.");
                        return;
                    }
                }
                this.f2249n = bArr;
                if (this.f2246k) {
                    this.f2247l = (int) b2[0];
                    this.f2248m = i8;
                    return;
                }
                return;
            }
        }
        if (f2232v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void K(int i5, int i6) {
        HashMap[] hashMapArr = this.f2242f;
        boolean isEmpty = hashMapArr[i5].isEmpty();
        boolean z2 = f2232v;
        if (isEmpty || hashMapArr[i6].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) hashMapArr[i5].get("ImageLength");
        c cVar2 = (c) hashMapArr[i5].get("ImageWidth");
        c cVar3 = (c) hashMapArr[i6].get("ImageLength");
        c cVar4 = (c) hashMapArr[i6].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i7 = cVar.i(this.f2244h);
        int i8 = cVar2.i(this.f2244h);
        int i9 = cVar3.i(this.f2244h);
        int i10 = cVar4.i(this.f2244h);
        if (i7 >= i9 || i8 >= i10) {
            return;
        }
        HashMap hashMap = hashMapArr[i5];
        hashMapArr[i5] = hashMapArr[i6];
        hashMapArr[i6] = hashMap;
    }

    public final void L(f fVar, int i5) {
        c f6;
        c f7;
        HashMap[] hashMapArr = this.f2242f;
        c cVar = (c) hashMapArr[i5].get("DefaultCropSize");
        c cVar2 = (c) hashMapArr[i5].get("SensorTopBorder");
        c cVar3 = (c) hashMapArr[i5].get("SensorLeftBorder");
        c cVar4 = (c) hashMapArr[i5].get("SensorBottomBorder");
        c cVar5 = (c) hashMapArr[i5].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f2188a == 5) {
                e[] eVarArr = (e[]) cVar.k(this.f2244h);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                } else {
                    f6 = c.e(new e[]{eVarArr[0]}, this.f2244h);
                    f7 = c.e(new e[]{eVarArr[1]}, this.f2244h);
                }
            } else {
                int[] iArr = (int[]) cVar.k(this.f2244h);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                f6 = c.f(iArr[0], this.f2244h);
                f7 = c.f(iArr[1], this.f2244h);
            }
            hashMapArr[i5].put("ImageWidth", f6);
            hashMapArr[i5].put("ImageLength", f7);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int i6 = cVar2.i(this.f2244h);
            int i7 = cVar4.i(this.f2244h);
            int i8 = cVar5.i(this.f2244h);
            int i9 = cVar3.i(this.f2244h);
            if (i7 <= i6 || i8 <= i9) {
                return;
            }
            c f8 = c.f(i7 - i6, this.f2244h);
            c f9 = c.f(i8 - i9, this.f2244h);
            hashMapArr[i5].put("ImageLength", f8);
            hashMapArr[i5].put("ImageWidth", f9);
            return;
        }
        c cVar6 = (c) hashMapArr[i5].get("ImageLength");
        c cVar7 = (c) hashMapArr[i5].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) hashMapArr[i5].get("JPEGInterchangeFormat");
            c cVar9 = (c) hashMapArr[i5].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int i10 = cVar8.i(this.f2244h);
            int i11 = cVar8.i(this.f2244h);
            fVar.c(i10);
            byte[] bArr = new byte[i11];
            fVar.readFully(bArr);
            h(new b(bArr), i10, i5);
        }
    }

    public final void M() {
        K(0, 5);
        K(0, 4);
        K(5, 4);
        HashMap[] hashMapArr = this.f2242f;
        c cVar = (c) hashMapArr[1].get("PixelXDimension");
        c cVar2 = (c) hashMapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            hashMapArr[0].put("ImageWidth", cVar);
            hashMapArr[0].put("ImageLength", cVar2);
        }
        if (hashMapArr[4].isEmpty() && u(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!u(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        C(0, "ThumbnailOrientation", "Orientation");
        C(0, "ThumbnailImageLength", "ImageLength");
        C(0, "ThumbnailImageWidth", "ImageWidth");
        C(5, "ThumbnailOrientation", "Orientation");
        C(5, "ThumbnailImageLength", "ImageLength");
        C(5, "ThumbnailImageWidth", "ImageWidth");
        C(4, "Orientation", "ThumbnailOrientation");
        C(4, "ImageLength", "ThumbnailImageLength");
        C(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final int N(F.c cVar) {
        HashMap[] hashMapArr;
        int i5;
        int i6;
        char c6;
        char c7;
        int[] iArr;
        int i7;
        d[][] dVarArr = f2220W;
        int[] iArr2 = new int[dVarArr.length];
        int[] iArr3 = new int[dVarArr.length];
        d[] dVarArr2 = f2221X;
        for (d dVar : dVarArr2) {
            B(dVar.f2193b);
        }
        if (this.f2245i) {
            if (this.j) {
                B("StripOffsets");
                B("StripByteCounts");
            } else {
                B("JPEGInterchangeFormat");
                B("JPEGInterchangeFormatLength");
            }
        }
        int i8 = 0;
        while (true) {
            int length = dVarArr.length;
            hashMapArr = this.f2242f;
            if (i8 >= length) {
                break;
            }
            Iterator it = hashMapArr[i8].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i8++;
        }
        if (hashMapArr[1].isEmpty()) {
            i5 = 1;
            i6 = 0;
        } else {
            i5 = 1;
            i6 = 0;
            hashMapArr[0].put(dVarArr2[1].f2193b, c.c(0L, this.f2244h));
        }
        if (hashMapArr[2].isEmpty()) {
            c6 = 2;
        } else {
            c6 = 2;
            hashMapArr[i6].put(dVarArr2[2].f2193b, c.c(0L, this.f2244h));
        }
        if (hashMapArr[3].isEmpty()) {
            c7 = 3;
        } else {
            c7 = 3;
            hashMapArr[i5].put(dVarArr2[3].f2193b, c.c(0L, this.f2244h));
        }
        int i9 = 4;
        if (this.f2245i) {
            if (this.j) {
                hashMapArr[4].put("StripOffsets", c.f(i6, this.f2244h));
                hashMapArr[4].put("StripByteCounts", c.f(this.f2248m, this.f2244h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", c.c(0L, this.f2244h));
                hashMapArr[4].put("JPEGInterchangeFormatLength", c.c(this.f2248m, this.f2244h));
            }
        }
        int i10 = 0;
        while (true) {
            int length2 = dVarArr.length;
            iArr = f2217T;
            if (i10 >= length2) {
                break;
            }
            Iterator it2 = hashMapArr[i10].entrySet().iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                c cVar2 = (c) ((Map.Entry) it2.next()).getValue();
                cVar2.getClass();
                int i12 = iArr[cVar2.f2188a] * cVar2.f2189b;
                if (i12 > 4) {
                    i11 += i12;
                }
            }
            iArr3[i10] = iArr3[i10] + i11;
            i10++;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < dVarArr.length; i14++) {
            if (!hashMapArr[i14].isEmpty()) {
                iArr2[i14] = i13;
                i13 = (hashMapArr[i14].size() * 12) + 6 + iArr3[i14] + i13;
            }
        }
        if (this.f2245i) {
            if (this.j) {
                hashMapArr[4].put("StripOffsets", c.f(i13, this.f2244h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", c.c(i13, this.f2244h));
            }
            this.f2247l = i13;
            i13 += this.f2248m;
        }
        if (this.f2240d == 4) {
            i13 += 8;
        }
        if (f2232v) {
            for (int i15 = 0; i15 < dVarArr.length; i15++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i15), Integer.valueOf(iArr2[i15]), Integer.valueOf(hashMapArr[i15].size()), Integer.valueOf(iArr3[i15]), Integer.valueOf(i13)));
            }
        }
        if (!hashMapArr[i5].isEmpty()) {
            hashMapArr[0].put(dVarArr2[i5].f2193b, c.c(iArr2[i5], this.f2244h));
        }
        if (!hashMapArr[c6].isEmpty()) {
            hashMapArr[0].put(dVarArr2[c6].f2193b, c.c(iArr2[c6], this.f2244h));
        }
        if (!hashMapArr[c7].isEmpty()) {
            hashMapArr[i5].put(dVarArr2[c7].f2193b, c.c(iArr2[c7], this.f2244h));
        }
        int i16 = this.f2240d;
        if (i16 == 4) {
            if (i13 > 65535) {
                throw new IllegalStateException(AbstractC1781v.c(i13, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            cVar.i(i13);
            cVar.write(f2227d0);
        } else if (i16 == 13) {
            cVar.c(i13);
            cVar.c(1700284774);
        } else if (i16 == 14) {
            cVar.write(f2208K);
            cVar.c(i13);
        }
        int size = ((DataOutputStream) cVar.f1428U).size();
        cVar.d(this.f2244h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.f1427T = this.f2244h;
        cVar.i(42);
        cVar.f(8L);
        int i17 = 0;
        while (i17 < dVarArr.length) {
            if (hashMapArr[i17].isEmpty()) {
                i7 = i9;
            } else {
                cVar.i(hashMapArr[i17].size());
                int size2 = (hashMapArr[i17].size() * 12) + iArr2[i17] + 2 + i9;
                for (Map.Entry entry : hashMapArr[i17].entrySet()) {
                    int i18 = ((d) f2223Z[i17].get(entry.getKey())).f2192a;
                    c cVar3 = (c) entry.getValue();
                    cVar3.getClass();
                    int i19 = cVar3.f2188a;
                    int i20 = iArr[i19];
                    int i21 = cVar3.f2189b;
                    int i22 = i20 * i21;
                    cVar.i(i18);
                    cVar.i(i19);
                    cVar.c(i21);
                    if (i22 > 4) {
                        cVar.f(size2);
                        size2 += i22;
                    } else {
                        cVar.write(cVar3.f2191d);
                        if (i22 < 4) {
                            while (i22 < 4) {
                                cVar.a(0);
                                i22++;
                            }
                        }
                    }
                    i9 = 4;
                }
                int i23 = i9;
                if (i17 != 0 || hashMapArr[i23].isEmpty()) {
                    cVar.f(0L);
                } else {
                    cVar.f(iArr2[i23]);
                }
                Iterator it3 = hashMapArr[i17].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((c) ((Map.Entry) it3.next()).getValue()).f2191d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
                i7 = 4;
            }
            i17++;
            i9 = i7;
        }
        if (this.f2245i) {
            cVar.write(q());
        }
        if (this.f2240d == 14 && i13 % 2 == i5) {
            cVar.a(0);
        }
        cVar.f1427T = ByteOrder.BIG_ENDIAN;
        return size;
    }

    public final void O(F.c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f2251p = ((DataOutputStream) cVar.f1428U).size() + N(new F.c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.c((int) crc32.getValue());
    }

    public final void P(F.c cVar) {
        cVar.c(this.f2255t.f2191d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.c(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = f2205H;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f2255t.f2191d);
        crc32.update(this.f2255t.f2191d);
        cVar.c((int) crc32.getValue());
        this.f2256u = true;
    }

    public final void a() {
        String d4 = d("DateTimeOriginal");
        HashMap[] hashMapArr = this.f2242f;
        if (d4 != null && d("DateTime") == null) {
            hashMapArr[0].put("DateTime", c.b(d4));
        }
        if (d("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", c.c(0L, this.f2244h));
        }
        if (d("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", c.c(0L, this.f2244h));
        }
        if (d("Orientation") == null) {
            hashMapArr[0].put("Orientation", c.c(0L, this.f2244h));
        }
        if (d("LightSource") == null) {
            hashMapArr[1].put("LightSource", c.c(0L, this.f2244h));
        }
    }

    public final String d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c f6 = f(str);
        if (f6 != null) {
            if (str.equals("GPSTimeStamp")) {
                int i5 = f6.f2188a;
                if (i5 != 5 && i5 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i5);
                    return null;
                }
                e[] eVarArr = (e[]) f6.k(this.f2244h);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer valueOf = Integer.valueOf((int) (eVar.f2196a / eVar.f2197b));
                e eVar2 = eVarArr[1];
                Integer valueOf2 = Integer.valueOf((int) (eVar2.f2196a / eVar2.f2197b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (eVar3.f2196a / eVar3.f2197b)));
            }
            if (!f2224a0.contains(str)) {
                return f6.j(this.f2244h);
            }
            try {
                return Double.toString(f6.h(this.f2244h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int e(int i5, String str) {
        c f6 = f(str);
        if (f6 == null) {
            return i5;
        }
        try {
            return f6.i(this.f2244h);
        } catch (NumberFormatException unused) {
            return i5;
        }
    }

    public final c f(String str) {
        c cVar;
        int i5;
        c cVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f2232v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i5 = this.f2240d) != 4 && ((i5 == 9 || i5 == 15 || i5 == 12 || i5 == 13) && (cVar2 = this.f2255t) != null)) {
            return cVar2;
        }
        for (int i6 = 0; i6 < f2220W.length; i6++) {
            c cVar3 = (c) this.f2242f[i6].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.f2255t) == null) {
            return null;
        }
        return cVar;
    }

    public final void g(f fVar, int i5) {
        String str;
        String str2;
        String str3;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i5 == 15 && i6 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new a(fVar));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str3 = mediaMetadataRetriever.extractMetadata(30);
                    str2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str3 = mediaMetadataRetriever.extractMetadata(19);
                    str2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.f2242f;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", c.f(Integer.parseInt(str), this.f2244h));
                }
                if (str3 != null) {
                    hashMapArr[0].put("ImageLength", c.f(Integer.parseInt(str3), this.f2244h));
                }
                if (str2 != null) {
                    int parseInt = Integer.parseInt(str2);
                    hashMapArr[0].put("Orientation", c.f(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f2244h));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.c(parseInt2);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i7 = parseInt2 + 6;
                    int i8 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f2227d0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    fVar.readFully(bArr2);
                    this.f2251p = i7;
                    z(bArr2, 0);
                }
                String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                if (extractMetadata5 != null && extractMetadata6 != null) {
                    int parseInt4 = Integer.parseInt(extractMetadata5);
                    int parseInt5 = Integer.parseInt(extractMetadata6);
                    long j = parseInt4;
                    fVar.c(j);
                    byte[] bArr3 = new byte[parseInt5];
                    fVar.readFully(bArr3);
                    this.f2255t = new c(j, bArr3, 1, parseInt5);
                    this.f2256u = true;
                }
                if (f2232v) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str3 + ", rotation " + str2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e6) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e6);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0167, code lost:
    
        r22.f2185U = r21.f2244h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(K0.b r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.h(K0.b, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0062, code lost:
    
        if (r9 < 16) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00eb, code lost:
    
        if (r8 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(java.io.BufferedInputStream r18) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.i(java.io.BufferedInputStream):int");
    }

    public final void j(f fVar) {
        int i5;
        int i6;
        m(fVar);
        HashMap[] hashMapArr = this.f2242f;
        c cVar = (c) hashMapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f2191d);
            fVar2.f2185U = this.f2244h;
            byte[] bArr = f2202E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.c(0L);
            byte[] bArr3 = f2203F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.c(12L);
            }
            A(fVar2, 6);
            c cVar2 = (c) hashMapArr[7].get("PreviewImageStart");
            c cVar3 = (c) hashMapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", cVar2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) hashMapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f2244h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i7 = iArr[2];
                int i8 = iArr[0];
                if (i7 <= i8 || (i5 = iArr[3]) <= (i6 = iArr[1])) {
                    return;
                }
                int i9 = (i7 - i8) + 1;
                int i10 = (i5 - i6) + 1;
                if (i9 < i10) {
                    int i11 = i9 + i10;
                    i10 = i11 - i10;
                    i9 = i11 - i10;
                }
                c f6 = c.f(i9, this.f2244h);
                c f7 = c.f(i10, this.f2244h);
                hashMapArr[0].put("ImageWidth", f6);
                hashMapArr[0].put("ImageLength", f7);
            }
        }
    }

    public final void k(b bVar) {
        if (f2232v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f2185U = ByteOrder.BIG_ENDIAN;
        int i5 = bVar.f2184T;
        bVar.a(f2204G.length);
        boolean z2 = false;
        boolean z6 = false;
        while (true) {
            if (z2 && z6) {
                break;
            }
            try {
                int readInt = bVar.readInt();
                int readInt2 = bVar.readInt();
                int i6 = bVar.f2184T;
                int i7 = i6 + readInt + 4;
                int i8 = i6 - i5;
                if (i8 == 16 && readInt2 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (readInt2 == 1229278788) {
                    break;
                }
                if (readInt2 == 1700284774 && !z2) {
                    this.f2251p = i8;
                    byte[] bArr = new byte[readInt];
                    bVar.readFully(bArr);
                    int readInt3 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(readInt2 >>> 24);
                    crc32.update(readInt2 >>> 16);
                    crc32.update(readInt2 >>> 8);
                    crc32.update(readInt2);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != readInt3) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt3 + ", calculated CRC value: " + crc32.getValue());
                    }
                    z(bArr, 0);
                    M();
                    J(new b(bArr));
                    z2 = true;
                } else if (readInt2 == 1767135348 && !z6) {
                    byte[] bArr2 = f2205H;
                    if (readInt >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i9 = bVar.f2184T - i5;
                            int i10 = readInt - length;
                            byte[] bArr4 = new byte[i10];
                            bVar.readFully(bArr4);
                            this.f2255t = new c(i9, bArr4, 1, i10);
                            z6 = true;
                        }
                    }
                }
                bVar.a(i7 - bVar.f2184T);
            } catch (EOFException e6) {
                throw new IOException("Encountered corrupt PNG file.", e6);
            }
        }
        this.f2256u = z6;
    }

    public final void l(b bVar) {
        boolean z2 = f2232v;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i5 = ByteBuffer.wrap(bArr).getInt();
        int i6 = ByteBuffer.wrap(bArr2).getInt();
        int i7 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i6];
        bVar.a(i5 - bVar.f2184T);
        bVar.readFully(bArr4);
        h(new b(bArr4), i5, 5);
        bVar.a(i7 - bVar.f2184T);
        bVar.f2185U = ByteOrder.BIG_ENDIAN;
        int readInt = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i8 = 0; i8 < readInt; i8++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f2219V.f2192a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c f6 = c.f(readShort, this.f2244h);
                c f7 = c.f(readShort2, this.f2244h);
                HashMap[] hashMapArr = this.f2242f;
                hashMapArr[0].put("ImageLength", f6);
                hashMapArr[0].put("ImageWidth", f7);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.a(readUnsignedShort2);
        }
    }

    public final void m(f fVar) {
        w(fVar);
        A(fVar, 0);
        L(fVar, 0);
        L(fVar, 5);
        L(fVar, 4);
        M();
        if (this.f2240d == 8) {
            HashMap[] hashMapArr = this.f2242f;
            c cVar = (c) hashMapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f2191d);
                fVar2.f2185U = this.f2244h;
                fVar2.a(6);
                A(fVar2, 9);
                c cVar2 = (c) hashMapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    hashMapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final int n() {
        switch (e(1, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final void o(f fVar) {
        if (f2232v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        m(fVar);
        HashMap[] hashMapArr = this.f2242f;
        c cVar = (c) hashMapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            h(new b(cVar.f2191d), (int) cVar.f2190c, 5);
        }
        c cVar2 = (c) hashMapArr[0].get("ISO");
        c cVar3 = (c) hashMapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final boolean p(f fVar) {
        byte[] bArr = f2227d0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArr3 = new byte[UserMetadata.MAX_ATTRIBUTE_SIZE];
        int i5 = 0;
        while (true) {
            if (i5 == bArr3.length) {
                bArr3 = Arrays.copyOf(bArr3, bArr3.length * 2);
            }
            int read = fVar.f2183S.read(bArr3, i5, bArr3.length - i5);
            if (read == -1) {
                byte[] copyOf = Arrays.copyOf(bArr3, i5);
                this.f2251p = bArr.length;
                z(copyOf, 0);
                return true;
            }
            i5 += read;
            fVar.f2184T += read;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] q() {
        /*
            r10 = this;
            java.lang.String r0 = "Error closing fd."
            java.lang.String r1 = "ExifInterfaceUtils"
            java.lang.String r2 = "ExifInterface"
            boolean r3 = r10.f2245i
            r4 = 0
            if (r3 != 0) goto Ld
            goto L9e
        Ld:
            byte[] r3 = r10.f2249n
            if (r3 == 0) goto L12
            return r3
        L12:
            android.content.res.AssetManager$AssetInputStream r3 = r10.f2239c     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            if (r3 == 0) goto L34
            boolean r5 = r3.markSupported()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L26
            if (r5 == 0) goto L2b
            r3.reset()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L26
        L1f:
            r5 = r4
            goto L5d
        L21:
            r2 = move-exception
            r5 = r4
        L23:
            r4 = r3
            goto L9f
        L26:
            r5 = move-exception
            r6 = r5
            r5 = r4
            goto L8c
        L2b:
            java.lang.String r5 = "Cannot read thumbnail from inputstream without mark/reset support"
            android.util.Log.d(r2, r5)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L26
            X2.C2.a(r3)
            return r4
        L34:
            java.lang.String r3 = r10.f2237a     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            if (r3 == 0) goto L48
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            java.lang.String r5 = r10.f2237a     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            goto L1f
        L40:
            r2 = move-exception
            r5 = r4
            goto L9f
        L43:
            r5 = move-exception
            r3 = r4
            r6 = r5
            r5 = r3
            goto L8c
        L48:
            java.io.FileDescriptor r3 = r10.f2238b     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            java.io.FileDescriptor r3 = android.system.Os.dup(r3)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            int r5 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L88
            r6 = 0
            android.system.Os.lseek(r3, r6, r5)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L88
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L88
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L88
            r9 = r5
            r5 = r3
            r3 = r9
        L5d:
            K0.b r6 = new K0.b     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r7 = r10.f2247l     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r8 = r10.f2251p     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r7 = r7 + r8
            r6.a(r7)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r7 = r10.f2248m     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r6.readFully(r7)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r10.f2249n = r7     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            X2.C2.a(r3)
            if (r5 == 0) goto L80
            android.system.Os.close(r5)     // Catch: android.system.ErrnoException -> L7c
            return r7
        L7c:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L80:
            return r7
        L81:
            r2 = move-exception
            goto L23
        L83:
            r6 = move-exception
            goto L8c
        L85:
            r2 = move-exception
            r5 = r3
            goto L9f
        L88:
            r5 = move-exception
            r6 = r5
            r5 = r3
            r3 = r4
        L8c:
            java.lang.String r7 = "Encountered exception while getting thumbnail"
            android.util.Log.d(r2, r7, r6)     // Catch: java.lang.Throwable -> L81
            X2.C2.a(r3)
            if (r5 == 0) goto L9e
            android.system.Os.close(r5)     // Catch: android.system.ErrnoException -> L9a
            goto L9e
        L9a:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L9e:
            return r4
        L9f:
            X2.C2.a(r4)
            if (r5 == 0) goto Lac
            android.system.Os.close(r5)     // Catch: android.system.ErrnoException -> La8
            goto Lac
        La8:
            r3 = move-exception
            android.util.Log.e(r1, r0, r3)
        Lac:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.q():byte[]");
    }

    public final void r(b bVar) {
        if (f2232v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f2185U = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f2206I.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = f2207J;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int readInt2 = bVar.readInt();
                int i5 = length + 8;
                if (Arrays.equals(f2208K, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    bVar.readFully(bArr3);
                    byte[] bArr4 = f2227d0;
                    if (C2.e(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.f2251p = i5;
                    z(bArr3, 0);
                    J(new b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i5 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(readInt2);
            } catch (EOFException e6) {
                throw new IOException("Encountered corrupt WebP file.", e6);
            }
        }
    }

    public final void t(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int i5 = cVar.i(this.f2244h);
        int i6 = cVar2.i(this.f2244h);
        if (this.f2240d == 7) {
            i5 += this.f2252q;
        }
        if (i5 > 0 && i6 > 0) {
            this.f2245i = true;
            if (this.f2237a == null && this.f2239c == null && this.f2238b == null) {
                byte[] bArr = new byte[i6];
                bVar.a(i5);
                bVar.readFully(bArr);
                this.f2249n = bArr;
            }
            this.f2247l = i5;
            this.f2248m = i6;
        }
        if (f2232v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i5 + ", length: " + i6);
        }
    }

    public final boolean u(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.i(this.f2244h) <= 512 && cVar2.i(this.f2244h) <= 512;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(java.io.InputStream r9) {
        /*
            r8 = this;
            boolean r0 = K0.g.f2232v
            r1 = 0
            r2 = r1
        L4:
            K0.d[][] r3 = K0.g.f2220W     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r3 = r3.length     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r2 >= r3) goto L1e
            java.util.HashMap[] r3 = r8.f2242f     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4.<init>()     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r3[r2] = r4     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r2 = r2 + 1
            goto L4
        L15:
            r9 = move-exception
            goto Lb4
        L18:
            r9 = move-exception
            goto Laa
        L1b:
            r9 = move-exception
            goto Laa
        L1e:
            boolean r2 = r8.f2241e
            if (r2 != 0) goto L30
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4 = 5000(0x1388, float:7.006E-42)
            r3.<init>(r9, r4)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r9 = r8.i(r3)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r8.f2240d = r9     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r9 = r3
        L30:
            int r3 = r8.f2240d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4 = 14
            r5 = 13
            r6 = 9
            r7 = 4
            if (r3 == r7) goto L83
            if (r3 == r6) goto L83
            if (r3 == r5) goto L83
            if (r3 != r4) goto L42
            goto L83
        L42:
            K0.f r1 = new K0.f     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r2 == 0) goto L58
            boolean r9 = r8.p(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r9 != 0) goto L79
            r8.a()
            if (r0 == 0) goto Lc5
            r8.x()
            return
        L58:
            int r9 = r8.f2240d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2 = 12
            if (r9 == r2) goto L76
            r2 = 15
            if (r9 != r2) goto L63
            goto L76
        L63:
            r2 = 7
            if (r9 != r2) goto L6a
            r8.j(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L6a:
            r2 = 10
            if (r9 != r2) goto L72
            r8.o(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L72:
            r8.m(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L76:
            r8.g(r1, r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        L79:
            int r9 = r8.f2251p     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            long r2 = (long) r9     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1.c(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r8.J(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L83:
            K0.b r2 = new K0.b     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r9 = r8.f2240d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r9 != r7) goto L90
            r8.h(r2, r1, r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L90:
            if (r9 != r5) goto L96
            r8.k(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L96:
            if (r9 != r6) goto L9c
            r8.l(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L9c:
            if (r9 != r4) goto La1
            r8.r(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        La1:
            r8.a()
            if (r0 == 0) goto Lc5
            r8.x()
            return
        Laa:
            if (r0 == 0) goto Lbd
            java.lang.String r1 = "ExifInterface"
            java.lang.String r2 = "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r1, r2, r9)     // Catch: java.lang.Throwable -> L15
            goto Lbd
        Lb4:
            r8.a()
            if (r0 == 0) goto Lbc
            r8.x()
        Lbc:
            throw r9
        Lbd:
            r8.a()
            if (r0 == 0) goto Lc5
            r8.x()
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.g.v(java.io.InputStream):void");
    }

    public final void w(f fVar) {
        ByteOrder y6 = y(fVar);
        this.f2244h = y6;
        fVar.f2185U = y6;
        int readUnsignedShort = fVar.readUnsignedShort();
        int i5 = this.f2240d;
        if (i5 != 7 && i5 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = fVar.readInt();
        if (readInt < 8) {
            throw new IOException(android.support.v4.media.session.a.l(readInt, "Invalid first Ifd offset: "));
        }
        int i6 = readInt - 8;
        if (i6 > 0) {
            fVar.a(i6);
        }
    }

    public final void x() {
        int i5 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f2242f;
            if (i5 >= hashMapArr.length) {
                return;
            }
            StringBuilder g2 = AbstractC1781v.g(i5, "The size of tag group[", "]: ");
            g2.append(hashMapArr[i5].size());
            Log.d("ExifInterface", g2.toString());
            for (Map.Entry entry : hashMapArr[i5].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.j(this.f2244h) + "'");
            }
            i5++;
        }
    }

    public final void z(byte[] bArr, int i5) {
        f fVar = new f(bArr);
        w(fVar);
        A(fVar, i5);
    }

    public g(InputStream inputStream) {
        d[][] dVarArr = f2220W;
        this.f2242f = new HashMap[dVarArr.length];
        this.f2243g = new HashSet(dVarArr.length);
        this.f2244h = ByteOrder.BIG_ENDIAN;
        this.f2237a = null;
        this.f2241e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f2239c = (AssetManager.AssetInputStream) inputStream;
            this.f2238b = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.f2239c = null;
                    this.f2238b = fileInputStream.getFD();
                } catch (Exception unused) {
                    if (f2232v) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                }
            }
            this.f2239c = null;
            this.f2238b = null;
        }
        v(inputStream);
    }
}
