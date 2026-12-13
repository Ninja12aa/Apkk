package j0;

import a.AbstractC0345a;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;

/* renamed from: j0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0855h {

    /* renamed from: W, reason: collision with root package name */
    public static final C0852e f13340W;

    /* renamed from: X, reason: collision with root package name */
    public static final C0852e[][] f13341X;

    /* renamed from: Y, reason: collision with root package name */
    public static final C0852e[] f13342Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final HashMap[] f13343Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final HashMap[] f13344a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final Set f13345b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final HashMap f13346c0;
    public static final Charset d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final byte[] f13347e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final byte[] f13348f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final Pattern f13349g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final Pattern f13350h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final Pattern f13351i0;

    /* renamed from: a, reason: collision with root package name */
    public final String f13357a;

    /* renamed from: b, reason: collision with root package name */
    public final FileDescriptor f13358b;

    /* renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f13359c;

    /* renamed from: d, reason: collision with root package name */
    public int f13360d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13361e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap[] f13362f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f13363g;

    /* renamed from: h, reason: collision with root package name */
    public ByteOrder f13364h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13365i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13366j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13367k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f13368n;

    /* renamed from: o, reason: collision with root package name */
    public int f13369o;

    /* renamed from: p, reason: collision with root package name */
    public int f13370p;

    /* renamed from: q, reason: collision with root package name */
    public int f13371q;

    /* renamed from: r, reason: collision with root package name */
    public int f13372r;

    /* renamed from: s, reason: collision with root package name */
    public int f13373s;

    /* renamed from: t, reason: collision with root package name */
    public C0851d f13374t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13375u;

    /* renamed from: v, reason: collision with root package name */
    public static final boolean f13352v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    public static final List f13353w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x, reason: collision with root package name */
    public static final List f13354x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f13355y = {8, 8, 8};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f13356z = {8};

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f13319A = {-1, -40, -1};

    /* renamed from: B, reason: collision with root package name */
    public static final byte[] f13320B = {102, 116, 121, 112};

    /* renamed from: C, reason: collision with root package name */
    public static final byte[] f13321C = {109, 105, 102, 49};

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f13322D = {104, 101, 105, 99};

    /* renamed from: E, reason: collision with root package name */
    public static final byte[] f13323E = {97, 118, 105, 102};

    /* renamed from: F, reason: collision with root package name */
    public static final byte[] f13324F = {97, 118, 105, 115};

    /* renamed from: G, reason: collision with root package name */
    public static final byte[] f13325G = {79, 76, 89, 77, 80, 0};

    /* renamed from: H, reason: collision with root package name */
    public static final byte[] f13326H = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: I, reason: collision with root package name */
    public static final byte[] f13327I = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: J, reason: collision with root package name */
    public static final byte[] f13328J = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* renamed from: K, reason: collision with root package name */
    public static final byte[] f13329K = {82, 73, 70, 70};

    /* renamed from: L, reason: collision with root package name */
    public static final byte[] f13330L = {87, 69, 66, 80};

    /* renamed from: M, reason: collision with root package name */
    public static final byte[] f13331M = {69, 88, 73, 70};

    /* renamed from: N, reason: collision with root package name */
    public static final byte[] f13332N = {-99, 1, 42};

    /* renamed from: O, reason: collision with root package name */
    public static final byte[] f13333O = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: Q, reason: collision with root package name */
    public static final byte[] f13334Q = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: R, reason: collision with root package name */
    public static final byte[] f13335R = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: S, reason: collision with root package name */
    public static final byte[] f13336S = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: T, reason: collision with root package name */
    public static final String[] f13337T = {StringUtils.EMPTY, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: U, reason: collision with root package name */
    public static final int[] f13338U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: V, reason: collision with root package name */
    public static final byte[] f13339V = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C0852e[] c0852eArr = {new C0852e("NewSubfileType", 254, 4), new C0852e("SubfileType", 255, 4), new C0852e(256, 3, 4, "ImageWidth"), new C0852e(257, 3, 4, "ImageLength"), new C0852e("BitsPerSample", 258, 3), new C0852e("Compression", 259, 3), new C0852e("PhotometricInterpretation", 262, 3), new C0852e("ImageDescription", 270, 2), new C0852e("Make", 271, 2), new C0852e("Model", 272, 2), new C0852e(273, 3, 4, "StripOffsets"), new C0852e("Orientation", 274, 3), new C0852e("SamplesPerPixel", 277, 3), new C0852e(278, 3, 4, "RowsPerStrip"), new C0852e(279, 3, 4, "StripByteCounts"), new C0852e("XResolution", 282, 5), new C0852e("YResolution", 283, 5), new C0852e("PlanarConfiguration", 284, 3), new C0852e("ResolutionUnit", 296, 3), new C0852e("TransferFunction", 301, 3), new C0852e("Software", 305, 2), new C0852e("DateTime", 306, 2), new C0852e("Artist", 315, 2), new C0852e("WhitePoint", 318, 5), new C0852e("PrimaryChromaticities", 319, 5), new C0852e("SubIFDPointer", 330, 4), new C0852e("JPEGInterchangeFormat", 513, 4), new C0852e("JPEGInterchangeFormatLength", 514, 4), new C0852e("YCbCrCoefficients", 529, 5), new C0852e("YCbCrSubSampling", 530, 3), new C0852e("YCbCrPositioning", 531, 3), new C0852e("ReferenceBlackWhite", 532, 5), new C0852e("Copyright", 33432, 2), new C0852e("ExifIFDPointer", 34665, 4), new C0852e("GPSInfoIFDPointer", 34853, 4), new C0852e("SensorTopBorder", 4, 4), new C0852e("SensorLeftBorder", 5, 4), new C0852e("SensorBottomBorder", 6, 4), new C0852e("SensorRightBorder", 7, 4), new C0852e("ISO", 23, 3), new C0852e("JpgFromRaw", 46, 7), new C0852e("Xmp", 700, 1)};
        C0852e[] c0852eArr2 = {new C0852e("ExposureTime", 33434, 5), new C0852e("FNumber", 33437, 5), new C0852e("ExposureProgram", 34850, 3), new C0852e("SpectralSensitivity", 34852, 2), new C0852e("PhotographicSensitivity", 34855, 3), new C0852e("OECF", 34856, 7), new C0852e("SensitivityType", 34864, 3), new C0852e("StandardOutputSensitivity", 34865, 4), new C0852e("RecommendedExposureIndex", 34866, 4), new C0852e("ISOSpeed", 34867, 4), new C0852e("ISOSpeedLatitudeyyy", 34868, 4), new C0852e("ISOSpeedLatitudezzz", 34869, 4), new C0852e("ExifVersion", 36864, 2), new C0852e("DateTimeOriginal", 36867, 2), new C0852e("DateTimeDigitized", 36868, 2), new C0852e("OffsetTime", 36880, 2), new C0852e("OffsetTimeOriginal", 36881, 2), new C0852e("OffsetTimeDigitized", 36882, 2), new C0852e("ComponentsConfiguration", 37121, 7), new C0852e("CompressedBitsPerPixel", 37122, 5), new C0852e("ShutterSpeedValue", 37377, 10), new C0852e("ApertureValue", 37378, 5), new C0852e("BrightnessValue", 37379, 10), new C0852e("ExposureBiasValue", 37380, 10), new C0852e("MaxApertureValue", 37381, 5), new C0852e("SubjectDistance", 37382, 5), new C0852e("MeteringMode", 37383, 3), new C0852e("LightSource", 37384, 3), new C0852e("Flash", 37385, 3), new C0852e("FocalLength", 37386, 5), new C0852e("SubjectArea", 37396, 3), new C0852e("MakerNote", 37500, 7), new C0852e("UserComment", 37510, 7), new C0852e("SubSecTime", 37520, 2), new C0852e("SubSecTimeOriginal", 37521, 2), new C0852e("SubSecTimeDigitized", 37522, 2), new C0852e("FlashpixVersion", 40960, 7), new C0852e("ColorSpace", 40961, 3), new C0852e(40962, 3, 4, "PixelXDimension"), new C0852e(40963, 3, 4, "PixelYDimension"), new C0852e("RelatedSoundFile", 40964, 2), new C0852e("InteroperabilityIFDPointer", 40965, 4), new C0852e("FlashEnergy", 41483, 5), new C0852e("SpatialFrequencyResponse", 41484, 7), new C0852e("FocalPlaneXResolution", 41486, 5), new C0852e("FocalPlaneYResolution", 41487, 5), new C0852e("FocalPlaneResolutionUnit", 41488, 3), new C0852e("SubjectLocation", 41492, 3), new C0852e("ExposureIndex", 41493, 5), new C0852e("SensingMethod", 41495, 3), new C0852e("FileSource", 41728, 7), new C0852e("SceneType", 41729, 7), new C0852e("CFAPattern", 41730, 7), new C0852e("CustomRendered", 41985, 3), new C0852e("ExposureMode", 41986, 3), new C0852e("WhiteBalance", 41987, 3), new C0852e("DigitalZoomRatio", 41988, 5), new C0852e("FocalLengthIn35mmFilm", 41989, 3), new C0852e("SceneCaptureType", 41990, 3), new C0852e("GainControl", 41991, 3), new C0852e("Contrast", 41992, 3), new C0852e("Saturation", 41993, 3), new C0852e("Sharpness", 41994, 3), new C0852e("DeviceSettingDescription", 41995, 7), new C0852e("SubjectDistanceRange", 41996, 3), new C0852e("ImageUniqueID", 42016, 2), new C0852e("CameraOwnerName", 42032, 2), new C0852e("BodySerialNumber", 42033, 2), new C0852e("LensSpecification", 42034, 5), new C0852e("LensMake", 42035, 2), new C0852e("LensModel", 42036, 2), new C0852e("Gamma", 42240, 5), new C0852e("DNGVersion", 50706, 1), new C0852e(50720, 3, 4, "DefaultCropSize")};
        C0852e[] c0852eArr3 = {new C0852e("GPSVersionID", 0, 1), new C0852e("GPSLatitudeRef", 1, 2), new C0852e(2, 5, 10, "GPSLatitude"), new C0852e("GPSLongitudeRef", 3, 2), new C0852e(4, 5, 10, "GPSLongitude"), new C0852e("GPSAltitudeRef", 5, 1), new C0852e("GPSAltitude", 6, 5), new C0852e("GPSTimeStamp", 7, 5), new C0852e("GPSSatellites", 8, 2), new C0852e("GPSStatus", 9, 2), new C0852e("GPSMeasureMode", 10, 2), new C0852e("GPSDOP", 11, 5), new C0852e("GPSSpeedRef", 12, 2), new C0852e("GPSSpeed", 13, 5), new C0852e("GPSTrackRef", 14, 2), new C0852e("GPSTrack", 15, 5), new C0852e("GPSImgDirectionRef", 16, 2), new C0852e("GPSImgDirection", 17, 5), new C0852e("GPSMapDatum", 18, 2), new C0852e("GPSDestLatitudeRef", 19, 2), new C0852e("GPSDestLatitude", 20, 5), new C0852e("GPSDestLongitudeRef", 21, 2), new C0852e("GPSDestLongitude", 22, 5), new C0852e("GPSDestBearingRef", 23, 2), new C0852e("GPSDestBearing", 24, 5), new C0852e("GPSDestDistanceRef", 25, 2), new C0852e("GPSDestDistance", 26, 5), new C0852e("GPSProcessingMethod", 27, 7), new C0852e("GPSAreaInformation", 28, 7), new C0852e("GPSDateStamp", 29, 2), new C0852e("GPSDifferential", 30, 3), new C0852e("GPSHPositioningError", 31, 5)};
        C0852e[] c0852eArr4 = {new C0852e("InteroperabilityIndex", 1, 2)};
        C0852e[] c0852eArr5 = {new C0852e("NewSubfileType", 254, 4), new C0852e("SubfileType", 255, 4), new C0852e(256, 3, 4, "ThumbnailImageWidth"), new C0852e(257, 3, 4, "ThumbnailImageLength"), new C0852e("BitsPerSample", 258, 3), new C0852e("Compression", 259, 3), new C0852e("PhotometricInterpretation", 262, 3), new C0852e("ImageDescription", 270, 2), new C0852e("Make", 271, 2), new C0852e("Model", 272, 2), new C0852e(273, 3, 4, "StripOffsets"), new C0852e("ThumbnailOrientation", 274, 3), new C0852e("SamplesPerPixel", 277, 3), new C0852e(278, 3, 4, "RowsPerStrip"), new C0852e(279, 3, 4, "StripByteCounts"), new C0852e("XResolution", 282, 5), new C0852e("YResolution", 283, 5), new C0852e("PlanarConfiguration", 284, 3), new C0852e("ResolutionUnit", 296, 3), new C0852e("TransferFunction", 301, 3), new C0852e("Software", 305, 2), new C0852e("DateTime", 306, 2), new C0852e("Artist", 315, 2), new C0852e("WhitePoint", 318, 5), new C0852e("PrimaryChromaticities", 319, 5), new C0852e("SubIFDPointer", 330, 4), new C0852e("JPEGInterchangeFormat", 513, 4), new C0852e("JPEGInterchangeFormatLength", 514, 4), new C0852e("YCbCrCoefficients", 529, 5), new C0852e("YCbCrSubSampling", 530, 3), new C0852e("YCbCrPositioning", 531, 3), new C0852e("ReferenceBlackWhite", 532, 5), new C0852e("Copyright", 33432, 2), new C0852e("ExifIFDPointer", 34665, 4), new C0852e("GPSInfoIFDPointer", 34853, 4), new C0852e("DNGVersion", 50706, 1), new C0852e(50720, 3, 4, "DefaultCropSize")};
        f13340W = new C0852e("StripOffsets", 273, 3);
        f13341X = new C0852e[][]{c0852eArr, c0852eArr2, c0852eArr3, c0852eArr4, c0852eArr5, c0852eArr, new C0852e[]{new C0852e("ThumbnailImage", 256, 7), new C0852e("CameraSettingsIFDPointer", 8224, 4), new C0852e("ImageProcessingIFDPointer", 8256, 4)}, new C0852e[]{new C0852e("PreviewImageStart", 257, 4), new C0852e("PreviewImageLength", 258, 4)}, new C0852e[]{new C0852e("AspectFrame", 4371, 3)}, new C0852e[]{new C0852e("ColorSpace", 55, 3)}};
        f13342Y = new C0852e[]{new C0852e("SubIFDPointer", 330, 4), new C0852e("ExifIFDPointer", 34665, 4), new C0852e("GPSInfoIFDPointer", 34853, 4), new C0852e("InteroperabilityIFDPointer", 40965, 4), new C0852e("CameraSettingsIFDPointer", 8224, 1), new C0852e("ImageProcessingIFDPointer", 8256, 1)};
        f13343Z = new HashMap[10];
        f13344a0 = new HashMap[10];
        f13345b0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f13346c0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        d0 = forName;
        f13347e0 = "Exif\u0000\u0000".getBytes(forName);
        f13348f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i9 = 0;
        while (true) {
            C0852e[][] c0852eArr6 = f13341X;
            if (i9 >= c0852eArr6.length) {
                HashMap hashMap = f13346c0;
                C0852e[] c0852eArr7 = f13342Y;
                hashMap.put(Integer.valueOf(c0852eArr7[0].f13313a), 5);
                hashMap.put(Integer.valueOf(c0852eArr7[1].f13313a), 1);
                hashMap.put(Integer.valueOf(c0852eArr7[2].f13313a), 2);
                hashMap.put(Integer.valueOf(c0852eArr7[3].f13313a), 3);
                hashMap.put(Integer.valueOf(c0852eArr7[4].f13313a), 7);
                hashMap.put(Integer.valueOf(c0852eArr7[5].f13313a), 8);
                Pattern.compile(".*[1-9].*");
                f13349g0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f13350h0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f13351i0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f13343Z[i9] = new HashMap();
            f13344a0[i9] = new HashMap();
            for (C0852e c0852e : c0852eArr6[i9]) {
                f13343Z[i9].put(Integer.valueOf(c0852e.f13313a), c0852e);
                f13344a0[i9].put(c0852e.f13314b, c0852e);
            }
            i9++;
        }
    }

    public C0855h(String str) {
        FileInputStream fileInputStream;
        boolean z8;
        C0852e[][] c0852eArr = f13341X;
        this.f13362f = new HashMap[c0852eArr.length];
        this.f13363g = new HashSet(c0852eArr.length);
        this.f13364h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f13359c = null;
        this.f13357a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                z8 = true;
            } catch (Exception unused) {
                if (f13352v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                z8 = false;
            }
            if (z8) {
                this.f13358b = fileInputStream.getFD();
            } else {
                this.f13358b = null;
            }
            r(fileInputStream);
            AbstractC0345a.a(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            AbstractC0345a.a(fileInputStream2);
            throw th;
        }
    }

    public static Pair o(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair o8 = o(split[0]);
            if (((Integer) o8.first).intValue() == 2) {
                return o8;
            }
            for (int i9 = 1; i9 < split.length; i9++) {
                Pair o9 = o(split[i9]);
                int intValue = (((Integer) o9.first).equals(o8.first) || ((Integer) o9.second).equals(o8.first)) ? ((Integer) o8.first).intValue() : -1;
                int intValue2 = (((Integer) o8.second).intValue() == -1 || !(((Integer) o9.first).equals(o8.second) || ((Integer) o9.second).equals(o8.second))) ? -1 : ((Integer) o8.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    o8 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    o8 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return o8;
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

    public static ByteOrder u(C0849b c0849b) {
        short readShort = c0849b.readShort();
        boolean z8 = f13352v;
        if (readShort == 18761) {
            if (z8) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (z8) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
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
    */
    public final void A(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = j0.C0855h.f13352v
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
            j0.b r0 = new j0.b
            r0.<init>(r9)
            j0.c r9 = new j0.c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = j0.C0855h.f13327I
            int r10 = r10.length
            a.AbstractC0345a.c(r0, r9, r10)
            j0.d r10 = r8.f13374t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.f13375u
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            a.AbstractC0345a.d(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            a.AbstractC0345a.c(r0, r9, r3)
            int r3 = r8.f13370p
            if (r3 != 0) goto L6a
            r8.H(r9)
            r1 = r2
        L6a:
            j0.d r3 = r8.f13374t
            if (r3 == 0) goto L41
            boolean r3 = r8.f13375u
            if (r3 != 0) goto L41
            r8.I(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.H(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = j0.C0855h.f13328J
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            j0.d r10 = r8.f13374t
            if (r10 == 0) goto La9
            r8.I(r9)
        La9:
            r0.a(r6)
            goto L75
        Lad:
            r9.b(r3)
            r9.b(r4)
            r9.write(r7)
            a.AbstractC0345a.c(r0, r9, r6)
            goto L41
        Lba:
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            a.AbstractC0345a.c(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.C0855h.A(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x027b A[Catch: all -> 0x0243, Exception -> 0x0248, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x0248, all -> 0x0243, blocks: (B:22:0x027b, B:119:0x0239, B:124:0x0254), top: B:11:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        ByteArrayOutputStream byteArrayOutputStream2;
        C0850c c0850c;
        int G8;
        byte[] bArr;
        boolean z8;
        if (f13352v) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C0849b c0849b = new C0849b(bufferedInputStream, byteOrder);
        C0850c c0850c2 = new C0850c(bufferedOutputStream, byteOrder);
        byte[] bArr2 = f13329K;
        AbstractC0345a.c(c0849b, c0850c2, bArr2.length);
        int readInt = c0849b.readInt();
        byte[] bArr3 = f13330L;
        c0849b.a(bArr3.length);
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    C0850c c0850c3 = new C0850c(byteArrayOutputStream4, byteOrder);
                    int i15 = this.f13370p;
                    try {
                        try {
                        } catch (Exception e9) {
                            e = e9;
                            throw new IOException("Failed to save WebP file", e);
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream3 = byteArrayOutputStream4;
                            AbstractC0345a.a(byteArrayOutputStream3);
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        throw new IOException("Failed to save WebP file", e);
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream3 = byteArrayOutputStream2;
                        AbstractC0345a.a(byteArrayOutputStream3);
                        throw th;
                    }
                    try {
                        if (i15 != 0) {
                            AbstractC0345a.c(c0849b, c0850c3, (i15 - ((bArr2.length + 4) + bArr3.length)) - 8);
                            c0849b.a(4);
                            int readInt2 = c0849b.readInt();
                            if (readInt2 % 2 != 0) {
                                readInt2++;
                            }
                            c0849b.a(readInt2);
                            G8 = G(c0850c3);
                            c0850c = c0850c2;
                            i10 = readInt;
                            byteArrayOutputStream2 = byteArrayOutputStream4;
                        } else {
                            byte[] bArr4 = new byte[4];
                            c0849b.readFully(bArr4);
                            byte[] bArr5 = f13333O;
                            boolean equals = Arrays.equals(bArr4, bArr5);
                            byte[] bArr6 = f13334Q;
                            byte[] bArr7 = P;
                            if (equals) {
                                int readInt3 = c0849b.readInt();
                                byte[] bArr8 = new byte[readInt3 % 2 == 1 ? readInt3 + 1 : readInt3];
                                c0849b.readFully(bArr8);
                                byte b9 = (byte) (bArr8[0] | 8);
                                bArr8[0] = b9;
                                boolean z9 = ((b9 >> 1) & 1) == 1;
                                c0850c3.write(bArr5);
                                c0850c3.b(readInt3);
                                c0850c3.write(bArr8);
                                if (z9) {
                                    byte[] bArr9 = f13335R;
                                    do {
                                        bArr = new byte[4];
                                        c0849b.readFully(bArr);
                                        int readInt4 = c0849b.readInt();
                                        c0850c3.write(bArr);
                                        c0850c3.b(readInt4);
                                        if (readInt4 % 2 == 1) {
                                            readInt4++;
                                        }
                                        AbstractC0345a.c(c0849b, c0850c3, readInt4);
                                    } while (!Arrays.equals(bArr, bArr9));
                                    while (true) {
                                        byte[] bArr10 = new byte[4];
                                        try {
                                            c0849b.readFully(bArr10);
                                            z8 = !Arrays.equals(bArr10, f13336S);
                                        } catch (EOFException unused) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            break;
                                        }
                                        int readInt5 = c0849b.readInt();
                                        c0850c3.write(bArr10);
                                        c0850c3.b(readInt5);
                                        if (readInt5 % 2 == 1) {
                                            readInt5++;
                                        }
                                        AbstractC0345a.c(c0849b, c0850c3, readInt5);
                                    }
                                    G8 = G(c0850c3);
                                } else {
                                    while (true) {
                                        byte[] bArr11 = new byte[4];
                                        c0849b.readFully(bArr11);
                                        int readInt6 = c0849b.readInt();
                                        c0850c3.write(bArr11);
                                        c0850c3.b(readInt6);
                                        if (readInt6 % 2 == 1) {
                                            readInt6++;
                                        }
                                        AbstractC0345a.c(c0849b, c0850c3, readInt6);
                                        if (Arrays.equals(bArr11, bArr6) || (bArr7 != null && Arrays.equals(bArr11, bArr7))) {
                                            break;
                                        }
                                    }
                                    G8 = G(c0850c3);
                                }
                                c0850c = c0850c2;
                                i10 = readInt;
                                byteArrayOutputStream2 = byteArrayOutputStream4;
                            } else {
                                if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                    int readInt7 = c0849b.readInt();
                                    int i16 = readInt7 % 2 == 1 ? readInt7 + 1 : readInt7;
                                    boolean z10 = true;
                                    byte[] bArr12 = new byte[3];
                                    boolean equals2 = Arrays.equals(bArr4, bArr6);
                                    i9 = -1;
                                    byte[] bArr13 = f13332N;
                                    if (equals2) {
                                        c0849b.readFully(bArr12);
                                        byte[] bArr14 = new byte[3];
                                        c0849b.readFully(bArr14);
                                        if (!Arrays.equals(bArr13, bArr14)) {
                                            throw new IOException("Error checking VP8 signature");
                                        }
                                        i12 = c0849b.readInt();
                                        i10 = readInt;
                                        i16 -= 10;
                                        i13 = (i12 >> 16) & 16383;
                                        i11 = i12 & 16383;
                                        z10 = false;
                                    } else {
                                        i10 = readInt;
                                        if (!Arrays.equals(bArr4, bArr7)) {
                                            i11 = 0;
                                            i12 = 0;
                                            z10 = false;
                                            i13 = 0;
                                        } else {
                                            if (c0849b.readByte() != 47) {
                                                throw new IOException("Error checking VP8L signature");
                                            }
                                            i12 = c0849b.readInt();
                                            i11 = (i12 & 16383) + 1;
                                            i13 = ((i12 & 268419072) >>> 14) + 1;
                                            if ((i12 & 268435456) == 0) {
                                                z10 = false;
                                            }
                                            i16 -= 5;
                                        }
                                    }
                                    c0850c3.write(bArr5);
                                    c0850c3.b(10);
                                    byte[] bArr15 = new byte[10];
                                    if (z10) {
                                        i14 = i11;
                                        bArr15[0] = (byte) (bArr15[0] | 16);
                                    } else {
                                        i14 = i11;
                                    }
                                    bArr15[0] = (byte) (bArr15[0] | 8);
                                    int i17 = i14 - 1;
                                    byteArrayOutputStream2 = byteArrayOutputStream4;
                                    int i18 = i13 - 1;
                                    c0850c = c0850c2;
                                    try {
                                        bArr15[4] = (byte) i17;
                                        bArr15[5] = (byte) (i17 >> 8);
                                        bArr15[6] = (byte) (i17 >> 16);
                                        bArr15[7] = (byte) i18;
                                        bArr15[8] = (byte) (i18 >> 8);
                                        bArr15[9] = (byte) (i18 >> 16);
                                        c0850c3.write(bArr15);
                                        c0850c3.write(bArr4);
                                        c0850c3.b(readInt7);
                                        if (Arrays.equals(bArr4, bArr6)) {
                                            c0850c3.write(bArr12);
                                            c0850c3.write(bArr13);
                                            c0850c3.b(i12);
                                        } else if (Arrays.equals(bArr4, bArr7)) {
                                            c0850c3.write(47);
                                            c0850c3.b(i12);
                                        }
                                        AbstractC0345a.c(c0849b, c0850c3, i16);
                                        G8 = G(c0850c3);
                                        AbstractC0345a.c(c0849b, c0850c3, (i10 + 8) - c0849b.f13303b);
                                        C0850c c0850c4 = c0850c;
                                        c0850c4.b(byteArrayOutputStream2.size() + bArr3.length);
                                        c0850c4.write(bArr3);
                                        if (G8 != i9) {
                                            this.f13370p = c0850c4.f13307a.size() + G8;
                                        }
                                        byteArrayOutputStream = byteArrayOutputStream2;
                                        byteArrayOutputStream.writeTo(c0850c4);
                                        AbstractC0345a.d(c0849b, c0850c4);
                                        AbstractC0345a.a(byteArrayOutputStream);
                                        return;
                                    } catch (Exception e11) {
                                        e = e11;
                                        byteArrayOutputStream = byteArrayOutputStream2;
                                        throw new IOException("Failed to save WebP file", e);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        byteArrayOutputStream = byteArrayOutputStream2;
                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                        AbstractC0345a.a(byteArrayOutputStream3);
                                        throw th;
                                    }
                                }
                                c0850c = c0850c2;
                                i10 = readInt;
                                byteArrayOutputStream2 = byteArrayOutputStream4;
                                G8 = -1;
                            }
                        }
                        byteArrayOutputStream.writeTo(c0850c4);
                        AbstractC0345a.d(c0849b, c0850c4);
                        AbstractC0345a.a(byteArrayOutputStream);
                        return;
                    } catch (Exception e12) {
                        e = e12;
                        throw new IOException("Failed to save WebP file", e);
                    } catch (Throwable th4) {
                        th = th4;
                        byteArrayOutputStream3 = byteArrayOutputStream;
                        AbstractC0345a.a(byteArrayOutputStream3);
                        throw th;
                    }
                    i9 = -1;
                    AbstractC0345a.c(c0849b, c0850c3, (i10 + 8) - c0849b.f13303b);
                    C0850c c0850c42 = c0850c;
                    c0850c42.b(byteArrayOutputStream2.size() + bArr3.length);
                    c0850c42.write(bArr3);
                    if (G8 != i9) {
                    }
                    byteArrayOutputStream = byteArrayOutputStream2;
                } catch (Exception e13) {
                    e = e13;
                    byteArrayOutputStream = byteArrayOutputStream4;
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = byteArrayOutputStream4;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Exception e14) {
            e = e14;
        }
    }

    public final void C(C0849b c0849b) {
        String str;
        C0851d c0851d;
        int i9;
        HashMap hashMap = this.f13362f[4];
        C0851d c0851d2 = (C0851d) hashMap.get("Compression");
        if (c0851d2 == null) {
            this.f13369o = 6;
            p(c0849b, hashMap);
            return;
        }
        int i10 = c0851d2.i(this.f13364h);
        this.f13369o = i10;
        int i11 = 1;
        if (i10 != 1) {
            if (i10 == 6) {
                p(c0849b, hashMap);
                return;
            } else if (i10 != 7) {
                return;
            }
        }
        C0851d c0851d3 = (C0851d) hashMap.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (c0851d3 != null) {
            int[] iArr = (int[]) c0851d3.k(this.f13364h);
            int[] iArr2 = f13355y;
            if (Arrays.equals(iArr2, iArr) || (this.f13360d == 3 && (c0851d = (C0851d) hashMap.get("PhotometricInterpretation")) != null && (((i9 = c0851d.i(this.f13364h)) == 1 && Arrays.equals(iArr, f13356z)) || (i9 == 6 && Arrays.equals(iArr, iArr2))))) {
                C0851d c0851d4 = (C0851d) hashMap.get("StripOffsets");
                C0851d c0851d5 = (C0851d) hashMap.get("StripByteCounts");
                if (c0851d4 == null || c0851d5 == null) {
                    return;
                }
                long[] b9 = AbstractC0345a.b(c0851d4.k(this.f13364h));
                long[] b10 = AbstractC0345a.b(c0851d5.k(this.f13364h));
                if (b9 == null || b9.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (b10 == null || b10.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (b9.length != b10.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j9 = 0;
                for (long j10 : b10) {
                    j9 += j10;
                }
                int i12 = (int) j9;
                byte[] bArr = new byte[i12];
                this.f13367k = true;
                this.f13366j = true;
                this.f13365i = true;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < b9.length) {
                    int i16 = (int) b9[i13];
                    int i17 = (int) b10[i13];
                    if (i13 < b9.length - i11) {
                        str = str2;
                        if (i16 + i17 != b9[i13 + 1]) {
                            this.f13367k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i18 = i16 - i14;
                    if (i18 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        c0849b.a(i18);
                        int i19 = i14 + i18;
                        byte[] bArr2 = new byte[i17];
                        try {
                            c0849b.readFully(bArr2);
                            i14 = i19 + i17;
                            System.arraycopy(bArr2, 0, bArr, i15, i17);
                            i15 += i17;
                            i13++;
                            str2 = str3;
                            i11 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i17 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i18 + " bytes.");
                        return;
                    }
                }
                this.f13368n = bArr;
                if (this.f13367k) {
                    this.l = (int) b9[0];
                    this.m = i12;
                    return;
                }
                return;
            }
        }
        if (f13352v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void D(int i9, int i10) {
        HashMap[] hashMapArr = this.f13362f;
        boolean isEmpty = hashMapArr[i9].isEmpty();
        boolean z8 = f13352v;
        if (isEmpty || hashMapArr[i10].isEmpty()) {
            if (z8) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        C0851d c0851d = (C0851d) hashMapArr[i9].get("ImageLength");
        C0851d c0851d2 = (C0851d) hashMapArr[i9].get("ImageWidth");
        C0851d c0851d3 = (C0851d) hashMapArr[i10].get("ImageLength");
        C0851d c0851d4 = (C0851d) hashMapArr[i10].get("ImageWidth");
        if (c0851d == null || c0851d2 == null) {
            if (z8) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (c0851d3 == null || c0851d4 == null) {
            if (z8) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i11 = c0851d.i(this.f13364h);
        int i12 = c0851d2.i(this.f13364h);
        int i13 = c0851d3.i(this.f13364h);
        int i14 = c0851d4.i(this.f13364h);
        if (i11 >= i13 || i12 >= i14) {
            return;
        }
        HashMap hashMap = hashMapArr[i9];
        hashMapArr[i9] = hashMapArr[i10];
        hashMapArr[i10] = hashMap;
    }

    public final void E(C0854g c0854g, int i9) {
        C0851d f9;
        C0851d f10;
        HashMap[] hashMapArr = this.f13362f;
        C0851d c0851d = (C0851d) hashMapArr[i9].get("DefaultCropSize");
        C0851d c0851d2 = (C0851d) hashMapArr[i9].get("SensorTopBorder");
        C0851d c0851d3 = (C0851d) hashMapArr[i9].get("SensorLeftBorder");
        C0851d c0851d4 = (C0851d) hashMapArr[i9].get("SensorBottomBorder");
        C0851d c0851d5 = (C0851d) hashMapArr[i9].get("SensorRightBorder");
        if (c0851d != null) {
            if (c0851d.f13309a == 5) {
                C0853f[] c0853fArr = (C0853f[]) c0851d.k(this.f13364h);
                if (c0853fArr == null || c0853fArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c0853fArr));
                    return;
                } else {
                    f9 = C0851d.e(new C0853f[]{c0853fArr[0]}, this.f13364h);
                    f10 = C0851d.e(new C0853f[]{c0853fArr[1]}, this.f13364h);
                }
            } else {
                int[] iArr = (int[]) c0851d.k(this.f13364h);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                f9 = C0851d.f(iArr[0], this.f13364h);
                f10 = C0851d.f(iArr[1], this.f13364h);
            }
            hashMapArr[i9].put("ImageWidth", f9);
            hashMapArr[i9].put("ImageLength", f10);
            return;
        }
        if (c0851d2 != null && c0851d3 != null && c0851d4 != null && c0851d5 != null) {
            int i10 = c0851d2.i(this.f13364h);
            int i11 = c0851d4.i(this.f13364h);
            int i12 = c0851d5.i(this.f13364h);
            int i13 = c0851d3.i(this.f13364h);
            if (i11 <= i10 || i12 <= i13) {
                return;
            }
            C0851d f11 = C0851d.f(i11 - i10, this.f13364h);
            C0851d f12 = C0851d.f(i12 - i13, this.f13364h);
            hashMapArr[i9].put("ImageLength", f11);
            hashMapArr[i9].put("ImageWidth", f12);
            return;
        }
        C0851d c0851d6 = (C0851d) hashMapArr[i9].get("ImageLength");
        C0851d c0851d7 = (C0851d) hashMapArr[i9].get("ImageWidth");
        if (c0851d6 == null || c0851d7 == null) {
            C0851d c0851d8 = (C0851d) hashMapArr[i9].get("JPEGInterchangeFormat");
            C0851d c0851d9 = (C0851d) hashMapArr[i9].get("JPEGInterchangeFormatLength");
            if (c0851d8 == null || c0851d9 == null) {
                return;
            }
            int i14 = c0851d8.i(this.f13364h);
            int i15 = c0851d8.i(this.f13364h);
            c0854g.b(i14);
            byte[] bArr = new byte[i15];
            c0854g.readFully(bArr);
            e(new C0849b(bArr), i14, i9);
        }
    }

    public final void F() {
        D(0, 5);
        D(0, 4);
        D(5, 4);
        HashMap[] hashMapArr = this.f13362f;
        C0851d c0851d = (C0851d) hashMapArr[1].get("PixelXDimension");
        C0851d c0851d2 = (C0851d) hashMapArr[1].get("PixelYDimension");
        if (c0851d != null && c0851d2 != null) {
            hashMapArr[0].put("ImageWidth", c0851d);
            hashMapArr[0].put("ImageLength", c0851d2);
        }
        if (hashMapArr[4].isEmpty() && q(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!q(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        y("ThumbnailOrientation", 0, "Orientation");
        y("ThumbnailImageLength", 0, "ImageLength");
        y("ThumbnailImageWidth", 0, "ImageWidth");
        y("ThumbnailOrientation", 5, "Orientation");
        y("ThumbnailImageLength", 5, "ImageLength");
        y("ThumbnailImageWidth", 5, "ImageWidth");
        y("Orientation", 4, "ThumbnailOrientation");
        y("ImageLength", 4, "ThumbnailImageLength");
        y("ImageWidth", 4, "ThumbnailImageWidth");
    }

    public final int G(C0850c c0850c) {
        HashMap[] hashMapArr;
        int i9;
        int i10;
        char c3;
        char c9;
        int[] iArr;
        int i11;
        C0852e[][] c0852eArr = f13341X;
        int[] iArr2 = new int[c0852eArr.length];
        int[] iArr3 = new int[c0852eArr.length];
        C0852e[] c0852eArr2 = f13342Y;
        for (C0852e c0852e : c0852eArr2) {
            x(c0852e.f13314b);
        }
        if (this.f13365i) {
            if (this.f13366j) {
                x("StripOffsets");
                x("StripByteCounts");
            } else {
                x("JPEGInterchangeFormat");
                x("JPEGInterchangeFormatLength");
            }
        }
        int i12 = 0;
        while (true) {
            int length = c0852eArr.length;
            hashMapArr = this.f13362f;
            if (i12 >= length) {
                break;
            }
            Iterator it = hashMapArr[i12].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i12++;
        }
        if (hashMapArr[1].isEmpty()) {
            i9 = 1;
            i10 = 0;
        } else {
            i9 = 1;
            i10 = 0;
            hashMapArr[0].put(c0852eArr2[1].f13314b, C0851d.c(0L, this.f13364h));
        }
        if (hashMapArr[2].isEmpty()) {
            c3 = 2;
        } else {
            c3 = 2;
            hashMapArr[i10].put(c0852eArr2[2].f13314b, C0851d.c(0L, this.f13364h));
        }
        if (hashMapArr[3].isEmpty()) {
            c9 = 3;
        } else {
            c9 = 3;
            hashMapArr[i9].put(c0852eArr2[3].f13314b, C0851d.c(0L, this.f13364h));
        }
        int i13 = 4;
        if (this.f13365i) {
            if (this.f13366j) {
                hashMapArr[4].put("StripOffsets", C0851d.f(i10, this.f13364h));
                hashMapArr[4].put("StripByteCounts", C0851d.f(this.m, this.f13364h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C0851d.c(0L, this.f13364h));
                hashMapArr[4].put("JPEGInterchangeFormatLength", C0851d.c(this.m, this.f13364h));
            }
        }
        int i14 = 0;
        while (true) {
            int length2 = c0852eArr.length;
            iArr = f13338U;
            if (i14 >= length2) {
                break;
            }
            Iterator it2 = hashMapArr[i14].entrySet().iterator();
            int i15 = 0;
            while (it2.hasNext()) {
                C0851d c0851d = (C0851d) ((Map.Entry) it2.next()).getValue();
                c0851d.getClass();
                int i16 = iArr[c0851d.f13309a] * c0851d.f13310b;
                if (i16 > 4) {
                    i15 += i16;
                }
            }
            iArr3[i14] = iArr3[i14] + i15;
            i14++;
        }
        int i17 = 8;
        for (int i18 = 0; i18 < c0852eArr.length; i18++) {
            if (!hashMapArr[i18].isEmpty()) {
                iArr2[i18] = i17;
                i17 = (hashMapArr[i18].size() * 12) + 6 + iArr3[i18] + i17;
            }
        }
        if (this.f13365i) {
            if (this.f13366j) {
                hashMapArr[4].put("StripOffsets", C0851d.f(i17, this.f13364h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C0851d.c(i17, this.f13364h));
            }
            this.l = i17;
            i17 += this.m;
        }
        if (this.f13360d == 4) {
            i17 += 8;
        }
        if (f13352v) {
            for (int i19 = 0; i19 < c0852eArr.length; i19++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i19), Integer.valueOf(iArr2[i19]), Integer.valueOf(hashMapArr[i19].size()), Integer.valueOf(iArr3[i19]), Integer.valueOf(i17)));
            }
        }
        if (!hashMapArr[i9].isEmpty()) {
            hashMapArr[0].put(c0852eArr2[i9].f13314b, C0851d.c(iArr2[i9], this.f13364h));
        }
        if (!hashMapArr[c3].isEmpty()) {
            hashMapArr[0].put(c0852eArr2[c3].f13314b, C0851d.c(iArr2[c3], this.f13364h));
        }
        if (!hashMapArr[c9].isEmpty()) {
            hashMapArr[i9].put(c0852eArr2[c9].f13314b, C0851d.c(iArr2[c9], this.f13364h));
        }
        int i20 = this.f13360d;
        if (i20 == 4) {
            if (i17 > 65535) {
                throw new IllegalStateException(U4.e.g("Size of exif data (", i17, " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            c0850c.e(i17);
            c0850c.write(f13347e0);
        } else if (i20 == 13) {
            c0850c.b(i17);
            c0850c.b(1700284774);
        } else if (i20 == 14) {
            c0850c.write(f13331M);
            c0850c.b(i17);
        }
        int size = c0850c.f13307a.size();
        c0850c.c(this.f13364h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c0850c.f13308b = this.f13364h;
        c0850c.e(42);
        c0850c.d(8L);
        int i21 = 0;
        while (i21 < c0852eArr.length) {
            if (hashMapArr[i21].isEmpty()) {
                i11 = i13;
            } else {
                c0850c.e(hashMapArr[i21].size());
                int size2 = (hashMapArr[i21].size() * 12) + iArr2[i21] + 2 + i13;
                for (Map.Entry entry : hashMapArr[i21].entrySet()) {
                    int i22 = ((C0852e) f13344a0[i21].get(entry.getKey())).f13313a;
                    C0851d c0851d2 = (C0851d) entry.getValue();
                    c0851d2.getClass();
                    int i23 = c0851d2.f13309a;
                    int i24 = iArr[i23];
                    int i25 = c0851d2.f13310b;
                    int i26 = i24 * i25;
                    c0850c.e(i22);
                    c0850c.e(i23);
                    c0850c.b(i25);
                    if (i26 > 4) {
                        c0850c.d(size2);
                        size2 += i26;
                    } else {
                        c0850c.write(c0851d2.f13312d);
                        if (i26 < 4) {
                            while (i26 < 4) {
                                c0850c.a(0);
                                i26++;
                            }
                        }
                    }
                    i13 = 4;
                }
                int i27 = i13;
                if (i21 != 0 || hashMapArr[i27].isEmpty()) {
                    c0850c.d(0L);
                } else {
                    c0850c.d(iArr2[i27]);
                }
                Iterator it3 = hashMapArr[i21].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((C0851d) ((Map.Entry) it3.next()).getValue()).f13312d;
                    if (bArr.length > 4) {
                        c0850c.write(bArr, 0, bArr.length);
                    }
                }
                i11 = 4;
            }
            i21++;
            i13 = i11;
        }
        if (this.f13365i) {
            c0850c.write(m());
        }
        if (this.f13360d == 14 && i17 % 2 == i9) {
            c0850c.a(0);
        }
        c0850c.f13308b = ByteOrder.BIG_ENDIAN;
        return size;
    }

    public final void H(C0850c c0850c) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f13370p = c0850c.f13307a.size() + G(new C0850c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        c0850c.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        c0850c.b((int) crc32.getValue());
    }

    public final void I(C0850c c0850c) {
        c0850c.b(this.f13374t.f13312d.length + 22);
        CRC32 crc32 = new CRC32();
        c0850c.b(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = f13328J;
        c0850c.write(bArr);
        crc32.update(bArr);
        c0850c.write(this.f13374t.f13312d);
        crc32.update(this.f13374t.f13312d);
        c0850c.b((int) crc32.getValue());
        this.f13375u = true;
    }

    public final void a() {
        String b9 = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f13362f;
        if (b9 != null && b("DateTime") == null) {
            hashMapArr[0].put("DateTime", C0851d.b(b9));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C0851d.c(0L, this.f13364h));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C0851d.c(0L, this.f13364h));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", C0851d.c(0L, this.f13364h));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", C0851d.c(0L, this.f13364h));
        }
    }

    public final String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C0851d c3 = c(str);
        if (c3 != null) {
            if (str.equals("GPSTimeStamp")) {
                int i9 = c3.f13309a;
                if (i9 != 5 && i9 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i9);
                    return null;
                }
                C0853f[] c0853fArr = (C0853f[]) c3.k(this.f13364h);
                if (c0853fArr == null || c0853fArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c0853fArr));
                    return null;
                }
                C0853f c0853f = c0853fArr[0];
                Integer valueOf = Integer.valueOf((int) (c0853f.f13317a / c0853f.f13318b));
                C0853f c0853f2 = c0853fArr[1];
                Integer valueOf2 = Integer.valueOf((int) (c0853f2.f13317a / c0853f2.f13318b));
                C0853f c0853f3 = c0853fArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (c0853f3.f13317a / c0853f3.f13318b)));
            }
            if (!f13345b0.contains(str)) {
                return c3.j(this.f13364h);
            }
            try {
                return Double.toString(c3.h(this.f13364h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final C0851d c(String str) {
        C0851d c0851d;
        int i9;
        C0851d c0851d2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f13352v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i9 = this.f13360d) != 4 && ((i9 == 9 || i9 == 15 || i9 == 12 || i9 == 13) && (c0851d2 = this.f13374t) != null)) {
            return c0851d2;
        }
        for (int i10 = 0; i10 < f13341X.length; i10++) {
            C0851d c0851d3 = (C0851d) this.f13362f[i10].get(str);
            if (c0851d3 != null) {
                return c0851d3;
            }
        }
        if (!"Xmp".equals(str) || (c0851d = this.f13374t) == null) {
            return null;
        }
        return c0851d;
    }

    public final void d(C0854g c0854g, int i9) {
        String str;
        String str2;
        String str3;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i9 == 15 && i10 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new C0848a(c0854g));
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
                HashMap[] hashMapArr = this.f13362f;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", C0851d.f(Integer.parseInt(str), this.f13364h));
                }
                if (str3 != null) {
                    hashMapArr[0].put("ImageLength", C0851d.f(Integer.parseInt(str3), this.f13364h));
                }
                if (str2 != null) {
                    int parseInt = Integer.parseInt(str2);
                    hashMapArr[0].put("Orientation", C0851d.f(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f13364h));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c0854g.b(parseInt2);
                    byte[] bArr = new byte[6];
                    c0854g.readFully(bArr);
                    int i11 = parseInt2 + 6;
                    int i12 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f13347e0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i12];
                    c0854g.readFully(bArr2);
                    this.f13370p = i11;
                    v(bArr2, 0);
                }
                String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                if (extractMetadata5 != null && extractMetadata6 != null) {
                    int parseInt4 = Integer.parseInt(extractMetadata5);
                    int parseInt5 = Integer.parseInt(extractMetadata6);
                    long j9 = parseInt4;
                    c0854g.b(j9);
                    byte[] bArr3 = new byte[parseInt5];
                    c0854g.readFully(bArr3);
                    this.f13374t = new C0851d(j9, bArr3, 1, parseInt5);
                    this.f13375u = true;
                }
                if (f13352v) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str3 + ", rotation " + str2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e9) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e9);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0160, code lost:
    
        r22.f13304c = r21.f13364h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0164, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a3. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014d A[LOOP:0: B:9:0x0033->B:32:0x014d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(C0849b c0849b, int i9, int i10) {
        int i11;
        boolean z8 = f13352v;
        if (z8) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c0849b);
        }
        c0849b.f13304c = ByteOrder.BIG_ENDIAN;
        byte readByte = c0849b.readByte();
        byte b9 = -1;
        if (readByte != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & ForkServer.ERROR));
        }
        if (c0849b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & ForkServer.ERROR));
        }
        int i12 = 2;
        while (true) {
            byte readByte2 = c0849b.readByte();
            if (readByte2 != b9) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & ForkServer.ERROR));
            }
            byte readByte3 = c0849b.readByte();
            if (z8) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & ForkServer.ERROR));
            }
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c0849b.readUnsignedShort();
                int i13 = readUnsignedShort - 2;
                int i14 = i12 + 4;
                if (z8) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & ForkServer.ERROR) + " (length: " + readUnsignedShort + ")");
                }
                if (i13 < 0) {
                    throw new IOException("Invalid length");
                }
                if (readByte3 != -31) {
                    HashMap[] hashMapArr = this.f13362f;
                    if (readByte3 != -2) {
                        switch (readByte3) {
                            default:
                                switch (readByte3) {
                                    default:
                                        switch (readByte3) {
                                            default:
                                                switch (readByte3) {
                                                }
                                            case -55:
                                            case -54:
                                            case -53:
                                                c0849b.a(1);
                                                hashMapArr[i10].put(i10 != 4 ? "ImageLength" : "ThumbnailImageLength", C0851d.c(c0849b.readUnsignedShort(), this.f13364h));
                                                hashMapArr[i10].put(i10 != 4 ? "ImageWidth" : "ThumbnailImageWidth", C0851d.c(c0849b.readUnsignedShort(), this.f13364h));
                                                i13 = readUnsignedShort - 7;
                                                break;
                                        }
                                    case -59:
                                    case -58:
                                    case -57:
                                        break;
                                }
                            case -64:
                            case -63:
                            case -62:
                            case -61:
                                break;
                        }
                        if (i13 >= 0) {
                            throw new IOException("Invalid length");
                        }
                        c0849b.a(i13);
                        i12 = i14 + i13;
                        b9 = -1;
                    } else {
                        byte[] bArr = new byte[i13];
                        c0849b.readFully(bArr);
                        if (b("UserComment") == null) {
                            hashMapArr[1].put("UserComment", C0851d.b(new String(bArr, d0)));
                        }
                    }
                } else {
                    byte[] bArr2 = new byte[i13];
                    c0849b.readFully(bArr2);
                    int i15 = i14 + i13;
                    byte[] bArr3 = f13347e0;
                    if (AbstractC0345a.s(bArr2, bArr3)) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i13);
                        this.f13370p = i9 + i14 + bArr3.length;
                        v(copyOfRange, i10);
                        C(new C0849b(copyOfRange));
                    } else {
                        byte[] bArr4 = f13348f0;
                        if (AbstractC0345a.s(bArr2, bArr4)) {
                            int length = i14 + bArr4.length;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i13);
                            i11 = i15;
                            this.f13374t = new C0851d(length, copyOfRange2, 1, copyOfRange2.length);
                            this.f13375u = true;
                            i14 = i11;
                        }
                    }
                    i11 = i15;
                    i14 = i11;
                }
                i13 = 0;
                if (i13 >= 0) {
                }
            }
        }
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
    */
    public final int f(BufferedInputStream bufferedInputStream) {
        int i9;
        C0849b c0849b;
        int i10;
        C0849b c0849b2;
        int i11;
        int i12;
        int i13;
        int i14;
        long readInt;
        byte[] bArr;
        long j9;
        bufferedInputStream.mark(5000);
        byte[] bArr2 = new byte[5000];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i15 = 0;
        while (true) {
            byte[] bArr3 = f13319A;
            if (i15 >= bArr3.length) {
                return 4;
            }
            if (bArr2[i15] != bArr3[i15]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i16 = 0; i16 < bytes.length; i16++) {
                    if (bArr2[i16] != bytes[i16]) {
                        C0849b c0849b3 = null;
                        try {
                            c0849b = new C0849b(bArr2);
                            try {
                                try {
                                    readInt = c0849b.readInt();
                                    bArr = new byte[4];
                                    c0849b.readFully(bArr);
                                } catch (Exception e9) {
                                    e = e9;
                                    i9 = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                c0849b3 = c0849b;
                                if (c0849b3 != null) {
                                    c0849b3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            i9 = 0;
                            c0849b = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (Arrays.equals(bArr, f13320B)) {
                            if (readInt == 1) {
                                readInt = c0849b.readLong();
                                j9 = 16;
                            } else {
                                j9 = 8;
                            }
                            i9 = 0;
                            long j10 = 5000;
                            if (readInt > j10) {
                                readInt = j10;
                            }
                            long j11 = readInt - j9;
                            if (j11 >= 8) {
                                try {
                                    byte[] bArr4 = new byte[4];
                                    boolean z8 = false;
                                    boolean z9 = false;
                                    boolean z10 = false;
                                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                                        try {
                                            c0849b.readFully(bArr4);
                                            if (j12 != 1) {
                                                if (Arrays.equals(bArr4, f13321C)) {
                                                    z8 = true;
                                                } else if (Arrays.equals(bArr4, f13322D)) {
                                                    z9 = true;
                                                } else if (Arrays.equals(bArr4, f13323E) || Arrays.equals(bArr4, f13324F)) {
                                                    z10 = true;
                                                }
                                                if (z8) {
                                                    if (z9) {
                                                        c0849b.close();
                                                        i10 = 12;
                                                        break;
                                                    }
                                                    if (z10) {
                                                        c0849b.close();
                                                        i10 = 15;
                                                        break;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        } catch (EOFException unused) {
                                        }
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    if (f13352v) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                }
                            }
                            c0849b.close();
                            i10 = i9;
                            if (i10 == 0) {
                                return i10;
                            }
                            try {
                                c0849b2 = new C0849b(bArr2);
                            } catch (Exception unused2) {
                                c0849b2 = null;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                ByteOrder u6 = u(c0849b2);
                                this.f13364h = u6;
                                c0849b2.f13304c = u6;
                                short readShort = c0849b2.readShort();
                                i11 = (readShort == 20306 || readShort == 21330) ? 1 : i9;
                                c0849b2.close();
                            } catch (Exception unused3) {
                                if (c0849b2 != null) {
                                    c0849b2.close();
                                }
                                i11 = i9;
                                if (i11 == 0) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c0849b3 = c0849b2;
                                if (c0849b3 != null) {
                                    c0849b3.close();
                                }
                                throw th;
                            }
                            if (i11 == 0) {
                                return 7;
                            }
                            try {
                                C0849b c0849b4 = new C0849b(bArr2);
                                try {
                                    ByteOrder u9 = u(c0849b4);
                                    this.f13364h = u9;
                                    c0849b4.f13304c = u9;
                                    i12 = c0849b4.readShort() == 85 ? 1 : i9;
                                    c0849b4.close();
                                } catch (Exception unused4) {
                                    c0849b3 = c0849b4;
                                    if (c0849b3 != null) {
                                        c0849b3.close();
                                    }
                                    i12 = i9;
                                    if (i12 == 0) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    c0849b3 = c0849b4;
                                    if (c0849b3 != null) {
                                        c0849b3.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused5) {
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            if (i12 == 0) {
                                return 10;
                            }
                            int i17 = i9;
                            while (true) {
                                byte[] bArr5 = f13327I;
                                if (i17 >= bArr5.length) {
                                    i13 = 1;
                                    break;
                                }
                                if (bArr2[i17] != bArr5[i17]) {
                                    i13 = i9;
                                    break;
                                }
                                i17++;
                            }
                            if (i13 != 0) {
                                return 13;
                            }
                            int i18 = i9;
                            while (true) {
                                byte[] bArr6 = f13329K;
                                if (i18 >= bArr6.length) {
                                    int i19 = i9;
                                    while (true) {
                                        byte[] bArr7 = f13330L;
                                        if (i19 >= bArr7.length) {
                                            i14 = 1;
                                            break;
                                        }
                                        if (bArr2[bArr6.length + i19 + 4] != bArr7[i19]) {
                                            break;
                                        }
                                        i19++;
                                    }
                                } else {
                                    if (bArr2[i18] != bArr6[i18]) {
                                        break;
                                    }
                                    i18++;
                                }
                            }
                            if (i14 != 0) {
                                return 14;
                            }
                            return i9;
                        }
                        c0849b.close();
                        i9 = 0;
                        i10 = 0;
                        if (i10 == 0) {
                        }
                    }
                }
                return 9;
            }
            i15++;
        }
    }

    public final void g(C0854g c0854g) {
        int i9;
        int i10;
        j(c0854g);
        HashMap[] hashMapArr = this.f13362f;
        C0851d c0851d = (C0851d) hashMapArr[1].get("MakerNote");
        if (c0851d != null) {
            C0854g c0854g2 = new C0854g(c0851d.f13312d);
            c0854g2.f13304c = this.f13364h;
            byte[] bArr = f13325G;
            byte[] bArr2 = new byte[bArr.length];
            c0854g2.readFully(bArr2);
            c0854g2.b(0L);
            byte[] bArr3 = f13326H;
            byte[] bArr4 = new byte[bArr3.length];
            c0854g2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c0854g2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c0854g2.b(12L);
            }
            w(c0854g2, 6);
            C0851d c0851d2 = (C0851d) hashMapArr[7].get("PreviewImageStart");
            C0851d c0851d3 = (C0851d) hashMapArr[7].get("PreviewImageLength");
            if (c0851d2 != null && c0851d3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c0851d2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c0851d3);
            }
            C0851d c0851d4 = (C0851d) hashMapArr[8].get("AspectFrame");
            if (c0851d4 != null) {
                int[] iArr = (int[]) c0851d4.k(this.f13364h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i11 = iArr[2];
                int i12 = iArr[0];
                if (i11 <= i12 || (i9 = iArr[3]) <= (i10 = iArr[1])) {
                    return;
                }
                int i13 = (i11 - i12) + 1;
                int i14 = (i9 - i10) + 1;
                if (i13 < i14) {
                    int i15 = i13 + i14;
                    i14 = i15 - i14;
                    i13 = i15 - i14;
                }
                C0851d f9 = C0851d.f(i13, this.f13364h);
                C0851d f10 = C0851d.f(i14, this.f13364h);
                hashMapArr[0].put("ImageWidth", f9);
                hashMapArr[0].put("ImageLength", f10);
            }
        }
    }

    public final void h(C0849b c0849b) {
        if (f13352v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c0849b);
        }
        c0849b.f13304c = ByteOrder.BIG_ENDIAN;
        int i9 = c0849b.f13303b;
        c0849b.a(f13327I.length);
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            if (z8 && z9) {
                break;
            }
            try {
                int readInt = c0849b.readInt();
                int readInt2 = c0849b.readInt();
                int i10 = c0849b.f13303b;
                int i11 = i10 + readInt + 4;
                int i12 = i10 - i9;
                if (i12 == 16 && readInt2 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (readInt2 == 1229278788) {
                    break;
                }
                if (readInt2 == 1700284774 && !z8) {
                    this.f13370p = i12;
                    byte[] bArr = new byte[readInt];
                    c0849b.readFully(bArr);
                    int readInt3 = c0849b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(readInt2 >>> 24);
                    crc32.update(readInt2 >>> 16);
                    crc32.update(readInt2 >>> 8);
                    crc32.update(readInt2);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != readInt3) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt3 + ", calculated CRC value: " + crc32.getValue());
                    }
                    v(bArr, 0);
                    F();
                    C(new C0849b(bArr));
                    z8 = true;
                } else if (readInt2 == 1767135348 && !z9) {
                    byte[] bArr2 = f13328J;
                    if (readInt >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        c0849b.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i13 = c0849b.f13303b - i9;
                            int i14 = readInt - length;
                            byte[] bArr4 = new byte[i14];
                            c0849b.readFully(bArr4);
                            this.f13374t = new C0851d(i13, bArr4, 1, i14);
                            z9 = true;
                        }
                    }
                }
                c0849b.a(i11 - c0849b.f13303b);
            } catch (EOFException e9) {
                throw new IOException("Encountered corrupt PNG file.", e9);
            }
        }
        this.f13375u = z9;
    }

    public final void i(C0849b c0849b) {
        boolean z8 = f13352v;
        if (z8) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c0849b);
        }
        c0849b.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c0849b.readFully(bArr);
        c0849b.readFully(bArr2);
        c0849b.readFully(bArr3);
        int i9 = ByteBuffer.wrap(bArr).getInt();
        int i10 = ByteBuffer.wrap(bArr2).getInt();
        int i11 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i10];
        c0849b.a(i9 - c0849b.f13303b);
        c0849b.readFully(bArr4);
        e(new C0849b(bArr4), i9, 5);
        c0849b.a(i11 - c0849b.f13303b);
        c0849b.f13304c = ByteOrder.BIG_ENDIAN;
        int readInt = c0849b.readInt();
        if (z8) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i12 = 0; i12 < readInt; i12++) {
            int readUnsignedShort = c0849b.readUnsignedShort();
            int readUnsignedShort2 = c0849b.readUnsignedShort();
            if (readUnsignedShort == f13340W.f13313a) {
                short readShort = c0849b.readShort();
                short readShort2 = c0849b.readShort();
                C0851d f9 = C0851d.f(readShort, this.f13364h);
                C0851d f10 = C0851d.f(readShort2, this.f13364h);
                HashMap[] hashMapArr = this.f13362f;
                hashMapArr[0].put("ImageLength", f9);
                hashMapArr[0].put("ImageWidth", f10);
                if (z8) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            c0849b.a(readUnsignedShort2);
        }
    }

    public final void j(C0854g c0854g) {
        s(c0854g);
        w(c0854g, 0);
        E(c0854g, 0);
        E(c0854g, 5);
        E(c0854g, 4);
        F();
        if (this.f13360d == 8) {
            HashMap[] hashMapArr = this.f13362f;
            C0851d c0851d = (C0851d) hashMapArr[1].get("MakerNote");
            if (c0851d != null) {
                C0854g c0854g2 = new C0854g(c0851d.f13312d);
                c0854g2.f13304c = this.f13364h;
                c0854g2.a(6);
                w(c0854g2, 9);
                C0851d c0851d2 = (C0851d) hashMapArr[9].get("ColorSpace");
                if (c0851d2 != null) {
                    hashMapArr[1].put("ColorSpace", c0851d2);
                }
            }
        }
    }

    public final void k(C0854g c0854g) {
        if (f13352v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c0854g);
        }
        j(c0854g);
        HashMap[] hashMapArr = this.f13362f;
        C0851d c0851d = (C0851d) hashMapArr[0].get("JpgFromRaw");
        if (c0851d != null) {
            e(new C0849b(c0851d.f13312d), (int) c0851d.f13311c, 5);
        }
        C0851d c0851d2 = (C0851d) hashMapArr[0].get("ISO");
        C0851d c0851d3 = (C0851d) hashMapArr[1].get("PhotographicSensitivity");
        if (c0851d2 == null || c0851d3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", c0851d2);
    }

    public final boolean l(C0854g c0854g) {
        byte[] bArr = f13347e0;
        byte[] bArr2 = new byte[bArr.length];
        c0854g.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArr3 = new byte[1024];
        int i9 = 0;
        while (true) {
            if (i9 == bArr3.length) {
                bArr3 = Arrays.copyOf(bArr3, bArr3.length * 2);
            }
            int read = c0854g.f13302a.read(bArr3, i9, bArr3.length - i9);
            if (read == -1) {
                byte[] copyOf = Arrays.copyOf(bArr3, i9);
                this.f13370p = bArr.length;
                v(copyOf, 0);
                return true;
            }
            i9 += read;
            c0854g.f13303b += read;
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
    */
    public final byte[] m() {
        FileDescriptor fileDescriptor;
        Exception e9;
        FileDescriptor fileDescriptor2;
        FileInputStream fileInputStream;
        Closeable closeable = null;
        if (this.f13365i) {
            ?? r32 = this.f13368n;
            try {
                if (r32 != 0) {
                    return r32;
                }
                try {
                    r32 = this.f13359c;
                    try {
                        if (r32 != 0) {
                            try {
                                if (!r32.markSupported()) {
                                    Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                                    AbstractC0345a.a(r32);
                                    return null;
                                }
                                r32.reset();
                                fileInputStream = r32;
                            } catch (Exception e10) {
                                e9 = e10;
                                fileDescriptor2 = null;
                                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e9);
                                AbstractC0345a.a(r32);
                                if (fileDescriptor2 != null) {
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                fileDescriptor = null;
                                closeable = r32;
                                AbstractC0345a.a(closeable);
                                if (fileDescriptor != null) {
                                    try {
                                        Os.close(fileDescriptor);
                                    } catch (ErrnoException e11) {
                                        Log.e("ExifInterfaceUtils", "Error closing fd.", e11);
                                    }
                                }
                                throw th;
                            }
                        } else {
                            if (this.f13357a == null) {
                                FileDescriptor dup = Os.dup(this.f13358b);
                                try {
                                    Os.lseek(dup, 0L, OsConstants.SEEK_SET);
                                    fileDescriptor2 = dup;
                                    r32 = new FileInputStream(dup);
                                    C0849b c0849b = new C0849b((InputStream) r32);
                                    c0849b.a(this.l + this.f13370p);
                                    byte[] bArr = new byte[this.m];
                                    c0849b.readFully(bArr);
                                    this.f13368n = bArr;
                                    AbstractC0345a.a(r32);
                                    if (fileDescriptor2 != null) {
                                        try {
                                            Os.close(fileDescriptor2);
                                            return bArr;
                                        } catch (ErrnoException e12) {
                                            Log.e("ExifInterfaceUtils", "Error closing fd.", e12);
                                        }
                                    }
                                    return bArr;
                                } catch (Exception e13) {
                                    e9 = e13;
                                    fileDescriptor2 = dup;
                                    r32 = 0;
                                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e9);
                                    AbstractC0345a.a(r32);
                                    if (fileDescriptor2 != null) {
                                    }
                                    return null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileDescriptor = dup;
                                    AbstractC0345a.a(closeable);
                                    if (fileDescriptor != null) {
                                    }
                                    throw th;
                                }
                            }
                            fileInputStream = new FileInputStream(this.f13357a);
                        }
                        C0849b c0849b2 = new C0849b((InputStream) r32);
                        c0849b2.a(this.l + this.f13370p);
                        byte[] bArr2 = new byte[this.m];
                        c0849b2.readFully(bArr2);
                        this.f13368n = bArr2;
                        AbstractC0345a.a(r32);
                        if (fileDescriptor2 != null) {
                        }
                        return bArr2;
                    } catch (Exception e14) {
                        e9 = e14;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e9);
                        AbstractC0345a.a(r32);
                        if (fileDescriptor2 != null) {
                            try {
                                Os.close(fileDescriptor2);
                            } catch (ErrnoException e15) {
                                Log.e("ExifInterfaceUtils", "Error closing fd.", e15);
                            }
                        }
                        return null;
                    }
                    fileDescriptor2 = null;
                    r32 = fileInputStream;
                } catch (Exception e16) {
                    r32 = 0;
                    e9 = e16;
                    fileDescriptor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return null;
    }

    public final void n(C0849b c0849b) {
        if (f13352v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c0849b);
        }
        c0849b.f13304c = ByteOrder.LITTLE_ENDIAN;
        c0849b.a(f13329K.length);
        int readInt = c0849b.readInt() + 8;
        byte[] bArr = f13330L;
        c0849b.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c0849b.readFully(bArr2);
                int readInt2 = c0849b.readInt();
                int i9 = length + 8;
                if (Arrays.equals(f13331M, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    c0849b.readFully(bArr3);
                    byte[] bArr4 = f13347e0;
                    if (AbstractC0345a.s(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.f13370p = i9;
                    v(bArr3, 0);
                    C(new C0849b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i9 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c0849b.a(readInt2);
            } catch (EOFException e9) {
                throw new IOException("Encountered corrupt WebP file.", e9);
            }
        }
    }

    public final void p(C0849b c0849b, HashMap hashMap) {
        C0851d c0851d = (C0851d) hashMap.get("JPEGInterchangeFormat");
        C0851d c0851d2 = (C0851d) hashMap.get("JPEGInterchangeFormatLength");
        if (c0851d == null || c0851d2 == null) {
            return;
        }
        int i9 = c0851d.i(this.f13364h);
        int i10 = c0851d2.i(this.f13364h);
        if (this.f13360d == 7) {
            i9 += this.f13371q;
        }
        if (i9 > 0 && i10 > 0) {
            this.f13365i = true;
            if (this.f13357a == null && this.f13359c == null && this.f13358b == null) {
                byte[] bArr = new byte[i10];
                c0849b.a(i9);
                c0849b.readFully(bArr);
                this.f13368n = bArr;
            }
            this.l = i9;
            this.m = i10;
        }
        if (f13352v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i9 + ", length: " + i10);
        }
    }

    public final boolean q(HashMap hashMap) {
        C0851d c0851d = (C0851d) hashMap.get("ImageLength");
        C0851d c0851d2 = (C0851d) hashMap.get("ImageWidth");
        if (c0851d == null || c0851d2 == null) {
            return false;
        }
        return c0851d.i(this.f13364h) <= 512 && c0851d2.i(this.f13364h) <= 512;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(InputStream inputStream) {
        boolean z8 = f13352v;
        for (int i9 = 0; i9 < f13341X.length; i9++) {
            try {
                try {
                    this.f13362f[i9] = new HashMap();
                } finally {
                    a();
                    if (z8) {
                        t();
                    }
                }
            } catch (IOException | UnsupportedOperationException e9) {
                if (z8) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e9);
                }
                a();
                if (z8) {
                    t();
                    return;
                }
                return;
            }
        }
        boolean z9 = this.f13361e;
        if (!z9) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f13360d = f(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i10 = this.f13360d;
        if (i10 != 4 && i10 != 9 && i10 != 13 && i10 != 14) {
            C0854g c0854g = new C0854g(inputStream);
            if (!z9) {
                int i11 = this.f13360d;
                if (i11 != 12 && i11 != 15) {
                    if (i11 == 7) {
                        g(c0854g);
                    } else if (i11 == 10) {
                        k(c0854g);
                    } else {
                        j(c0854g);
                    }
                }
                d(c0854g, i11);
            } else if (!l(c0854g)) {
                if (z8) {
                    return;
                } else {
                    return;
                }
            }
            c0854g.b(this.f13370p);
            C(c0854g);
            a();
            if (z8) {
                return;
            }
            t();
            return;
        }
        C0849b c0849b = new C0849b(inputStream);
        int i12 = this.f13360d;
        if (i12 == 4) {
            e(c0849b, 0, 0);
        } else if (i12 == 13) {
            h(c0849b);
        } else if (i12 == 9) {
            i(c0849b);
        } else if (i12 == 14) {
            n(c0849b);
        }
        a();
        if (z8) {
        }
    }

    public final void s(C0854g c0854g) {
        ByteOrder u6 = u(c0854g);
        this.f13364h = u6;
        c0854g.f13304c = u6;
        int readUnsignedShort = c0854g.readUnsignedShort();
        int i9 = this.f13360d;
        if (i9 != 7 && i9 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c0854g.readInt();
        if (readInt < 8) {
            throw new IOException(h.e.i(readInt, "Invalid first Ifd offset: "));
        }
        int i10 = readInt - 8;
        if (i10 > 0) {
            c0854g.a(i10);
        }
    }

    public final void t() {
        int i9 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f13362f;
            if (i9 >= hashMapArr.length) {
                return;
            }
            StringBuilder k2 = U4.e.k("The size of tag group[", i9, "]: ");
            k2.append(hashMapArr[i9].size());
            Log.d("ExifInterface", k2.toString());
            for (Map.Entry entry : hashMapArr[i9].entrySet()) {
                C0851d c0851d = (C0851d) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c0851d.toString() + ", tagValue: '" + c0851d.j(this.f13364h) + "'");
            }
            i9++;
        }
    }

    public final void v(byte[] bArr, int i9) {
        C0854g c0854g = new C0854g(bArr);
        s(c0854g);
        w(c0854g, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(C0854g c0854g, int i9) {
        HashMap[] hashMapArr;
        short s5;
        boolean z8;
        short s9;
        HashMap[] hashMapArr2;
        HashSet hashSet;
        long j9;
        boolean z9;
        int i10;
        HashSet hashSet2;
        int i11;
        int i12;
        int readUnsignedShort;
        long j10;
        int i13 = i9;
        Integer valueOf = Integer.valueOf(c0854g.f13303b);
        HashSet hashSet3 = this.f13363g;
        hashSet3.add(valueOf);
        short readShort = c0854g.readShort();
        boolean z10 = f13352v;
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (readShort <= 0) {
            return;
        }
        short s10 = 0;
        while (true) {
            hashMapArr = this.f13362f;
            if (s10 >= readShort) {
                break;
            }
            int readUnsignedShort2 = c0854g.readUnsignedShort();
            int readUnsignedShort3 = c0854g.readUnsignedShort();
            int readInt = c0854g.readInt();
            long j11 = c0854g.f13303b + 4;
            C0852e c0852e = (C0852e) f13343Z[i13].get(Integer.valueOf(readUnsignedShort2));
            if (z10) {
                s5 = readShort;
                z8 = z10;
                s9 = s10;
                hashMapArr2 = hashMapArr;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i13), Integer.valueOf(readUnsignedShort2), c0852e != null ? c0852e.f13314b : null, Integer.valueOf(readUnsignedShort3), Integer.valueOf(readInt)));
            } else {
                s5 = readShort;
                z8 = z10;
                s9 = s10;
                hashMapArr2 = hashMapArr;
            }
            if (c0852e != null) {
                if (readUnsignedShort3 > 0) {
                    if (readUnsignedShort3 < f13338U.length) {
                        int i14 = c0852e.f13315c;
                        if (i14 == 7 || readUnsignedShort3 == 7 || i14 == readUnsignedShort3 || (i10 = c0852e.f13316d) == readUnsignedShort3 || (((i14 == 4 || i10 == 4) && readUnsignedShort3 == 3) || (((i14 == 9 || i10 == 9) && readUnsignedShort3 == 8) || ((i14 == 12 || i10 == 12) && readUnsignedShort3 == 11)))) {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = i14;
                            }
                            hashSet = hashSet3;
                            j9 = readInt * r5[readUnsignedShort3];
                            if (j9 < 0 || j9 > 2147483647L) {
                                if (z8) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + readInt);
                                }
                                z9 = false;
                                if (z9) {
                                    c0854g.b(j11);
                                } else {
                                    if (j9 > 4) {
                                        int readInt2 = c0854g.readInt();
                                        if (z8) {
                                            hashSet2 = hashSet;
                                            Log.d("ExifInterface", "seek to data offset: " + readInt2);
                                        } else {
                                            hashSet2 = hashSet;
                                        }
                                        if (this.f13360d == 7) {
                                            if ("MakerNote".equals(c0852e.f13314b)) {
                                                this.f13371q = readInt2;
                                            } else if (i13 == 6 && "ThumbnailImage".equals(c0852e.f13314b)) {
                                                this.f13372r = readInt2;
                                                this.f13373s = readInt;
                                                C0851d f9 = C0851d.f(6, this.f13364h);
                                                i11 = readUnsignedShort2;
                                                C0851d c3 = C0851d.c(this.f13372r, this.f13364h);
                                                i12 = readInt;
                                                C0851d c9 = C0851d.c(this.f13373s, this.f13364h);
                                                hashMapArr2[4].put("Compression", f9);
                                                hashMapArr2[4].put("JPEGInterchangeFormat", c3);
                                                hashMapArr2[4].put("JPEGInterchangeFormatLength", c9);
                                                c0854g.b(readInt2);
                                            }
                                        }
                                        i11 = readUnsignedShort2;
                                        i12 = readInt;
                                        c0854g.b(readInt2);
                                    } else {
                                        hashSet2 = hashSet;
                                        i11 = readUnsignedShort2;
                                        i12 = readInt;
                                    }
                                    Integer num = (Integer) f13346c0.get(Integer.valueOf(i11));
                                    if (z8) {
                                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j9);
                                    }
                                    if (num != null) {
                                        if (readUnsignedShort3 != 3) {
                                            if (readUnsignedShort3 == 4) {
                                                j10 = c0854g.readInt() & 4294967295L;
                                            } else if (readUnsignedShort3 == 8) {
                                                readUnsignedShort = c0854g.readShort();
                                            } else if (readUnsignedShort3 == 9 || readUnsignedShort3 == 13) {
                                                readUnsignedShort = c0854g.readInt();
                                            } else {
                                                j10 = -1;
                                            }
                                            if (z8) {
                                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j10), c0852e.f13314b));
                                            }
                                            int i15 = c0854g.f13306e;
                                            if (j10 > 0 || (i15 != -1 && j10 >= i15)) {
                                                hashSet = hashSet2;
                                                if (z8) {
                                                    String str = "Skip jump into the IFD since its offset is invalid: " + j10;
                                                    if (i15 != -1) {
                                                        str = str + " (total length: " + i15 + ")";
                                                    }
                                                    Log.d("ExifInterface", str);
                                                }
                                            } else {
                                                hashSet = hashSet2;
                                                if (!hashSet.contains(Integer.valueOf((int) j10))) {
                                                    c0854g.b(j10);
                                                    w(c0854g, num.intValue());
                                                } else if (z8) {
                                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j10 + ")");
                                                }
                                            }
                                            c0854g.b(j11);
                                        } else {
                                            readUnsignedShort = c0854g.readUnsignedShort();
                                        }
                                        j10 = readUnsignedShort;
                                        if (z8) {
                                        }
                                        int i152 = c0854g.f13306e;
                                        if (j10 > 0) {
                                        }
                                        hashSet = hashSet2;
                                        if (z8) {
                                        }
                                        c0854g.b(j11);
                                    } else {
                                        hashSet = hashSet2;
                                        int i16 = c0854g.f13303b + this.f13370p;
                                        byte[] bArr = new byte[(int) j9];
                                        c0854g.readFully(bArr);
                                        C0851d c0851d = new C0851d(i16, bArr, readUnsignedShort3, i12);
                                        hashMapArr2[i9].put(c0852e.f13314b, c0851d);
                                        String str2 = c0852e.f13314b;
                                        if ("DNGVersion".equals(str2)) {
                                            this.f13360d = 3;
                                        }
                                        if ((("Make".equals(str2) || "Model".equals(str2)) && c0851d.j(this.f13364h).contains("PENTAX")) || ("Compression".equals(str2) && c0851d.i(this.f13364h) == 65535)) {
                                            this.f13360d = 8;
                                        }
                                        if (c0854g.f13303b != j11) {
                                            c0854g.b(j11);
                                        }
                                    }
                                }
                                s10 = (short) (s9 + 1);
                                i13 = i9;
                                hashSet3 = hashSet;
                                readShort = s5;
                                z10 = z8;
                            } else {
                                z9 = true;
                                if (z9) {
                                }
                                s10 = (short) (s9 + 1);
                                i13 = i9;
                                hashSet3 = hashSet;
                                readShort = s5;
                                z10 = z8;
                            }
                        } else if (z8) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f13337T[readUnsignedShort3] + ") is unexpected for tag: " + c0852e.f13314b);
                        }
                    }
                }
                hashSet = hashSet3;
                if (z8) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                }
                j9 = 0;
                z9 = false;
                if (z9) {
                }
                s10 = (short) (s9 + 1);
                i13 = i9;
                hashSet3 = hashSet;
                readShort = s5;
                z10 = z8;
            } else if (z8) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + readUnsignedShort2);
            }
            hashSet = hashSet3;
            j9 = 0;
            z9 = false;
            if (z9) {
            }
            s10 = (short) (s9 + 1);
            i13 = i9;
            hashSet3 = hashSet;
            readShort = s5;
            z10 = z8;
        }
        HashSet hashSet4 = hashSet3;
        boolean z11 = z10;
        int readInt3 = c0854g.readInt();
        if (z11) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
        }
        long j12 = readInt3;
        if (j12 <= 0) {
            if (z11) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + readInt3);
                return;
            }
            return;
        }
        if (hashSet4.contains(Integer.valueOf(readInt3))) {
            if (z11) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + readInt3);
                return;
            }
            return;
        }
        c0854g.b(j12);
        if (hashMapArr[4].isEmpty()) {
            w(c0854g, 4);
        } else if (hashMapArr[5].isEmpty()) {
            w(c0854g, 5);
        }
    }

    public final void x(String str) {
        for (int i9 = 0; i9 < f13341X.length; i9++) {
            this.f13362f[i9].remove(str);
        }
    }

    public final void y(String str, int i9, String str2) {
        HashMap[] hashMapArr = this.f13362f;
        if (hashMapArr[i9].isEmpty() || hashMapArr[i9].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i9];
        hashMap.put(str2, (C0851d) hashMap.get(str));
        hashMapArr[i9].remove(str);
    }

    public final void z(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        if (f13352v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        C0849b c0849b = new C0849b(bufferedInputStream);
        C0850c c0850c = new C0850c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (c0849b.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c0850c.a(-1);
        if (c0849b.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c0850c.a(-40);
        c0850c.a(-1);
        c0850c.a(-31);
        this.f13370p = G(c0850c);
        C0851d c0851d = this.f13374t;
        byte[] bArr = f13348f0;
        if (c0851d != null) {
            c0850c.write(-1);
            c0850c.a(-31);
            c0850c.e(bArr.length + 2 + this.f13374t.f13312d.length);
            c0850c.write(bArr);
            c0850c.write(this.f13374t.f13312d);
            this.f13375u = true;
        }
        byte[] bArr2 = new byte[4096];
        while (c0849b.readByte() == -1) {
            byte readByte = c0849b.readByte();
            if (readByte == -39 || readByte == -38) {
                c0850c.a(-1);
                c0850c.a(readByte);
                AbstractC0345a.d(c0849b, c0850c);
                return;
            }
            if (readByte != -31) {
                c0850c.a(-1);
                c0850c.a(readByte);
                int readUnsignedShort = c0849b.readUnsignedShort();
                c0850c.e(readUnsignedShort);
                int i9 = readUnsignedShort - 2;
                if (i9 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i9 > 0) {
                    int read = c0849b.read(bArr2, 0, Math.min(i9, 4096));
                    if (read >= 0) {
                        c0850c.write(bArr2, 0, read);
                        i9 -= read;
                    }
                }
            } else {
                int readUnsignedShort2 = c0849b.readUnsignedShort();
                int i10 = readUnsignedShort2 - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                int length = bArr.length;
                byte[] bArr3 = f13347e0;
                byte[] bArr4 = i10 >= length ? new byte[bArr.length] : i10 >= bArr3.length ? new byte[bArr3.length] : null;
                if (bArr4 != null) {
                    c0849b.readFully(bArr4);
                    if (AbstractC0345a.s(bArr4, bArr3) || AbstractC0345a.s(bArr4, bArr)) {
                        c0849b.a(i10 - bArr4.length);
                    }
                }
                c0850c.a(-1);
                c0850c.a(readByte);
                c0850c.e(readUnsignedShort2);
                if (bArr4 != null) {
                    i10 -= bArr4.length;
                    c0850c.write(bArr4);
                }
                while (i10 > 0) {
                    int read2 = c0849b.read(bArr2, 0, Math.min(i10, 4096));
                    if (read2 >= 0) {
                        c0850c.write(bArr2, 0, read2);
                        i10 -= read2;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public C0855h(ByteArrayInputStream byteArrayInputStream) {
        C0852e[][] c0852eArr = f13341X;
        this.f13362f = new HashMap[c0852eArr.length];
        this.f13363g = new HashSet(c0852eArr.length);
        this.f13364h = ByteOrder.BIG_ENDIAN;
        this.f13357a = null;
        this.f13361e = false;
        this.f13359c = null;
        this.f13358b = null;
        r(byteArrayInputStream);
    }
}
