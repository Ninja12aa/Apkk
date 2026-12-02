package z0;

import B.AbstractC0025m0;
import P2.r;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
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
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1938g {

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f14165A;

    /* renamed from: B, reason: collision with root package name */
    public static final byte[] f14166B;

    /* renamed from: C, reason: collision with root package name */
    public static final byte[] f14167C;

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f14168D;

    /* renamed from: E, reason: collision with root package name */
    public static final String[] f14169E;

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f14170F;

    /* renamed from: G, reason: collision with root package name */
    public static final byte[] f14171G;

    /* renamed from: H, reason: collision with root package name */
    public static final C1935d f14172H;

    /* renamed from: I, reason: collision with root package name */
    public static final C1935d[][] f14173I;

    /* renamed from: J, reason: collision with root package name */
    public static final C1935d[] f14174J;

    /* renamed from: K, reason: collision with root package name */
    public static final HashMap[] f14175K;

    /* renamed from: L, reason: collision with root package name */
    public static final HashMap[] f14176L;

    /* renamed from: M, reason: collision with root package name */
    public static final Set f14177M;

    /* renamed from: N, reason: collision with root package name */
    public static final HashMap f14178N;

    /* renamed from: O, reason: collision with root package name */
    public static final Charset f14179O;

    /* renamed from: P, reason: collision with root package name */
    public static final byte[] f14180P;

    /* renamed from: Q, reason: collision with root package name */
    public static final byte[] f14181Q;

    /* renamed from: o, reason: collision with root package name */
    public static final boolean f14182o = Log.isLoggable("ExifInterface", 3);

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f14183p;

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f14184q;

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f14185r;

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f14186s;

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f14187t;

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f14188u;

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f14189v;

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f14190w;

    /* renamed from: x, reason: collision with root package name */
    public static final byte[] f14191x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f14192y;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f14193z;

    /* renamed from: a, reason: collision with root package name */
    public final String f14194a;

    /* renamed from: b, reason: collision with root package name */
    public final FileDescriptor f14195b;

    /* renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f14196c;

    /* renamed from: d, reason: collision with root package name */
    public int f14197d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14198e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap[] f14199f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f14200g;

    /* renamed from: h, reason: collision with root package name */
    public ByteOrder f14201h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f14202i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f14203k;

    /* renamed from: l, reason: collision with root package name */
    public int f14204l;

    /* renamed from: m, reason: collision with root package name */
    public int f14205m;

    /* renamed from: n, reason: collision with root package name */
    public C1934c f14206n;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f14183p = new int[]{8, 8, 8};
        f14184q = new int[]{8};
        f14185r = new byte[]{-1, -40, -1};
        f14186s = new byte[]{102, 116, 121, 112};
        f14187t = new byte[]{109, 105, 102, 49};
        f14188u = new byte[]{104, 101, 105, 99};
        f14189v = new byte[]{97, 118, 105, 102};
        f14190w = new byte[]{97, 118, 105, 115};
        f14191x = new byte[]{79, 76, 89, 77, 80, 0};
        f14192y = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f14193z = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f14165A = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f14166B = new byte[]{82, 73, 70, 70};
        f14167C = new byte[]{87, 69, 66, 80};
        f14168D = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f14169E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f14170F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f14171G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C1935d[] c1935dArr = {new C1935d("NewSubfileType", 254, 4), new C1935d("SubfileType", 255, 4), new C1935d("ImageWidth", RecognitionOptions.QR_CODE, 3, 4), new C1935d("ImageLength", 257, 3, 4), new C1935d("BitsPerSample", 258, 3), new C1935d("Compression", 259, 3), new C1935d("PhotometricInterpretation", 262, 3), new C1935d("ImageDescription", 270, 2), new C1935d("Make", 271, 2), new C1935d("Model", 272, 2), new C1935d("StripOffsets", 273, 3, 4), new C1935d("Orientation", 274, 3), new C1935d("SamplesPerPixel", 277, 3), new C1935d("RowsPerStrip", 278, 3, 4), new C1935d("StripByteCounts", 279, 3, 4), new C1935d("XResolution", 282, 5), new C1935d("YResolution", 283, 5), new C1935d("PlanarConfiguration", 284, 3), new C1935d("ResolutionUnit", 296, 3), new C1935d("TransferFunction", 301, 3), new C1935d("Software", 305, 2), new C1935d("DateTime", 306, 2), new C1935d("Artist", 315, 2), new C1935d("WhitePoint", 318, 5), new C1935d("PrimaryChromaticities", 319, 5), new C1935d("SubIFDPointer", 330, 4), new C1935d("JPEGInterchangeFormat", 513, 4), new C1935d("JPEGInterchangeFormatLength", 514, 4), new C1935d("YCbCrCoefficients", 529, 5), new C1935d("YCbCrSubSampling", 530, 3), new C1935d("YCbCrPositioning", 531, 3), new C1935d("ReferenceBlackWhite", 532, 5), new C1935d("Copyright", 33432, 2), new C1935d("ExifIFDPointer", 34665, 4), new C1935d("GPSInfoIFDPointer", 34853, 4), new C1935d("SensorTopBorder", 4, 4), new C1935d("SensorLeftBorder", 5, 4), new C1935d("SensorBottomBorder", 6, 4), new C1935d("SensorRightBorder", 7, 4), new C1935d("ISO", 23, 3), new C1935d("JpgFromRaw", 46, 7), new C1935d("Xmp", 700, 1)};
        C1935d[] c1935dArr2 = {new C1935d("ExposureTime", 33434, 5), new C1935d("FNumber", 33437, 5), new C1935d("ExposureProgram", 34850, 3), new C1935d("SpectralSensitivity", 34852, 2), new C1935d("PhotographicSensitivity", 34855, 3), new C1935d("OECF", 34856, 7), new C1935d("SensitivityType", 34864, 3), new C1935d("StandardOutputSensitivity", 34865, 4), new C1935d("RecommendedExposureIndex", 34866, 4), new C1935d("ISOSpeed", 34867, 4), new C1935d("ISOSpeedLatitudeyyy", 34868, 4), new C1935d("ISOSpeedLatitudezzz", 34869, 4), new C1935d("ExifVersion", 36864, 2), new C1935d("DateTimeOriginal", 36867, 2), new C1935d("DateTimeDigitized", 36868, 2), new C1935d("OffsetTime", 36880, 2), new C1935d("OffsetTimeOriginal", 36881, 2), new C1935d("OffsetTimeDigitized", 36882, 2), new C1935d("ComponentsConfiguration", 37121, 7), new C1935d("CompressedBitsPerPixel", 37122, 5), new C1935d("ShutterSpeedValue", 37377, 10), new C1935d("ApertureValue", 37378, 5), new C1935d("BrightnessValue", 37379, 10), new C1935d("ExposureBiasValue", 37380, 10), new C1935d("MaxApertureValue", 37381, 5), new C1935d("SubjectDistance", 37382, 5), new C1935d("MeteringMode", 37383, 3), new C1935d("LightSource", 37384, 3), new C1935d("Flash", 37385, 3), new C1935d("FocalLength", 37386, 5), new C1935d("SubjectArea", 37396, 3), new C1935d("MakerNote", 37500, 7), new C1935d("UserComment", 37510, 7), new C1935d("SubSecTime", 37520, 2), new C1935d("SubSecTimeOriginal", 37521, 2), new C1935d("SubSecTimeDigitized", 37522, 2), new C1935d("FlashpixVersion", 40960, 7), new C1935d("ColorSpace", 40961, 3), new C1935d("PixelXDimension", 40962, 3, 4), new C1935d("PixelYDimension", 40963, 3, 4), new C1935d("RelatedSoundFile", 40964, 2), new C1935d("InteroperabilityIFDPointer", 40965, 4), new C1935d("FlashEnergy", 41483, 5), new C1935d("SpatialFrequencyResponse", 41484, 7), new C1935d("FocalPlaneXResolution", 41486, 5), new C1935d("FocalPlaneYResolution", 41487, 5), new C1935d("FocalPlaneResolutionUnit", 41488, 3), new C1935d("SubjectLocation", 41492, 3), new C1935d("ExposureIndex", 41493, 5), new C1935d("SensingMethod", 41495, 3), new C1935d("FileSource", 41728, 7), new C1935d("SceneType", 41729, 7), new C1935d("CFAPattern", 41730, 7), new C1935d("CustomRendered", 41985, 3), new C1935d("ExposureMode", 41986, 3), new C1935d("WhiteBalance", 41987, 3), new C1935d("DigitalZoomRatio", 41988, 5), new C1935d("FocalLengthIn35mmFilm", 41989, 3), new C1935d("SceneCaptureType", 41990, 3), new C1935d("GainControl", 41991, 3), new C1935d("Contrast", 41992, 3), new C1935d("Saturation", 41993, 3), new C1935d("Sharpness", 41994, 3), new C1935d("DeviceSettingDescription", 41995, 7), new C1935d("SubjectDistanceRange", 41996, 3), new C1935d("ImageUniqueID", 42016, 2), new C1935d("CameraOwnerName", 42032, 2), new C1935d("BodySerialNumber", 42033, 2), new C1935d("LensSpecification", 42034, 5), new C1935d("LensMake", 42035, 2), new C1935d("LensModel", 42036, 2), new C1935d("Gamma", 42240, 5), new C1935d("DNGVersion", 50706, 1), new C1935d("DefaultCropSize", 50720, 3, 4)};
        C1935d[] c1935dArr3 = {new C1935d("GPSVersionID", 0, 1), new C1935d("GPSLatitudeRef", 1, 2), new C1935d("GPSLatitude", 2, 5, 10), new C1935d("GPSLongitudeRef", 3, 2), new C1935d("GPSLongitude", 4, 5, 10), new C1935d("GPSAltitudeRef", 5, 1), new C1935d("GPSAltitude", 6, 5), new C1935d("GPSTimeStamp", 7, 5), new C1935d("GPSSatellites", 8, 2), new C1935d("GPSStatus", 9, 2), new C1935d("GPSMeasureMode", 10, 2), new C1935d("GPSDOP", 11, 5), new C1935d("GPSSpeedRef", 12, 2), new C1935d("GPSSpeed", 13, 5), new C1935d("GPSTrackRef", 14, 2), new C1935d("GPSTrack", 15, 5), new C1935d("GPSImgDirectionRef", 16, 2), new C1935d("GPSImgDirection", 17, 5), new C1935d("GPSMapDatum", 18, 2), new C1935d("GPSDestLatitudeRef", 19, 2), new C1935d("GPSDestLatitude", 20, 5), new C1935d("GPSDestLongitudeRef", 21, 2), new C1935d("GPSDestLongitude", 22, 5), new C1935d("GPSDestBearingRef", 23, 2), new C1935d("GPSDestBearing", 24, 5), new C1935d("GPSDestDistanceRef", 25, 2), new C1935d("GPSDestDistance", 26, 5), new C1935d("GPSProcessingMethod", 27, 7), new C1935d("GPSAreaInformation", 28, 7), new C1935d("GPSDateStamp", 29, 2), new C1935d("GPSDifferential", 30, 3), new C1935d("GPSHPositioningError", 31, 5)};
        C1935d[] c1935dArr4 = {new C1935d("InteroperabilityIndex", 1, 2)};
        C1935d[] c1935dArr5 = {new C1935d("NewSubfileType", 254, 4), new C1935d("SubfileType", 255, 4), new C1935d("ThumbnailImageWidth", RecognitionOptions.QR_CODE, 3, 4), new C1935d("ThumbnailImageLength", 257, 3, 4), new C1935d("BitsPerSample", 258, 3), new C1935d("Compression", 259, 3), new C1935d("PhotometricInterpretation", 262, 3), new C1935d("ImageDescription", 270, 2), new C1935d("Make", 271, 2), new C1935d("Model", 272, 2), new C1935d("StripOffsets", 273, 3, 4), new C1935d("ThumbnailOrientation", 274, 3), new C1935d("SamplesPerPixel", 277, 3), new C1935d("RowsPerStrip", 278, 3, 4), new C1935d("StripByteCounts", 279, 3, 4), new C1935d("XResolution", 282, 5), new C1935d("YResolution", 283, 5), new C1935d("PlanarConfiguration", 284, 3), new C1935d("ResolutionUnit", 296, 3), new C1935d("TransferFunction", 301, 3), new C1935d("Software", 305, 2), new C1935d("DateTime", 306, 2), new C1935d("Artist", 315, 2), new C1935d("WhitePoint", 318, 5), new C1935d("PrimaryChromaticities", 319, 5), new C1935d("SubIFDPointer", 330, 4), new C1935d("JPEGInterchangeFormat", 513, 4), new C1935d("JPEGInterchangeFormatLength", 514, 4), new C1935d("YCbCrCoefficients", 529, 5), new C1935d("YCbCrSubSampling", 530, 3), new C1935d("YCbCrPositioning", 531, 3), new C1935d("ReferenceBlackWhite", 532, 5), new C1935d("Copyright", 33432, 2), new C1935d("ExifIFDPointer", 34665, 4), new C1935d("GPSInfoIFDPointer", 34853, 4), new C1935d("DNGVersion", 50706, 1), new C1935d("DefaultCropSize", 50720, 3, 4)};
        f14172H = new C1935d("StripOffsets", 273, 3);
        f14173I = new C1935d[][]{c1935dArr, c1935dArr2, c1935dArr3, c1935dArr4, c1935dArr5, c1935dArr, new C1935d[]{new C1935d("ThumbnailImage", RecognitionOptions.QR_CODE, 7), new C1935d("CameraSettingsIFDPointer", 8224, 4), new C1935d("ImageProcessingIFDPointer", 8256, 4)}, new C1935d[]{new C1935d("PreviewImageStart", 257, 4), new C1935d("PreviewImageLength", 258, 4)}, new C1935d[]{new C1935d("AspectFrame", 4371, 3)}, new C1935d[]{new C1935d("ColorSpace", 55, 3)}};
        f14174J = new C1935d[]{new C1935d("SubIFDPointer", 330, 4), new C1935d("ExifIFDPointer", 34665, 4), new C1935d("GPSInfoIFDPointer", 34853, 4), new C1935d("InteroperabilityIFDPointer", 40965, 4), new C1935d("CameraSettingsIFDPointer", 8224, 1), new C1935d("ImageProcessingIFDPointer", 8256, 1)};
        f14175K = new HashMap[10];
        f14176L = new HashMap[10];
        f14177M = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f14178N = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f14179O = forName;
        f14180P = "Exif\u0000\u0000".getBytes(forName);
        f14181Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            C1935d[][] c1935dArr6 = f14173I;
            if (i6 < c1935dArr6.length) {
                f14175K[i6] = new HashMap();
                f14176L[i6] = new HashMap();
                for (C1935d c1935d : c1935dArr6[i6]) {
                    f14175K[i6].put(Integer.valueOf(c1935d.f14159a), c1935d);
                    f14176L[i6].put(c1935d.f14160b, c1935d);
                }
                i6++;
            } else {
                HashMap hashMap = f14178N;
                C1935d[] c1935dArr7 = f14174J;
                hashMap.put(Integer.valueOf(c1935dArr7[0].f14159a), 5);
                hashMap.put(Integer.valueOf(c1935dArr7[1].f14159a), 1);
                hashMap.put(Integer.valueOf(c1935dArr7[2].f14159a), 2);
                hashMap.put(Integer.valueOf(c1935dArr7[3].f14159a), 3);
                hashMap.put(Integer.valueOf(c1935dArr7[4].f14159a), 7);
                hashMap.put(Integer.valueOf(c1935dArr7[5].f14159a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc A[Catch: all -> 0x0069, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0069, blocks: (B:6:0x0058, B:8:0x005d, B:11:0x0074, B:12:0x0082, B:18:0x0094, B:20:0x009b, B:28:0x00cc, B:32:0x00ab, B:39:0x00b9, B:42:0x00c1, B:43:0x00c5, B:44:0x00c9, B:45:0x00d6, B:47:0x00df, B:49:0x00e5, B:51:0x00eb, B:53:0x00f1, B:63:0x00fc), top: B:5:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1938g(InputStream inputStream) {
        C1935d[][] c1935dArr = f14173I;
        this.f14199f = new HashMap[c1935dArr.length];
        this.f14200g = new HashSet(c1935dArr.length);
        this.f14201h = ByteOrder.BIG_ENDIAN;
        this.f14194a = null;
        this.f14198e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f14196c = (AssetManager.AssetInputStream) inputStream;
            this.f14195b = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.f14196c = null;
                    this.f14195b = fileInputStream.getFD();
                } catch (Exception unused) {
                    if (f14182o) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                }
            }
            this.f14196c = null;
            this.f14195b = null;
        }
        boolean z3 = this.f14198e;
        boolean z4 = f14182o;
        for (int i6 = 0; i6 < f14173I.length; i6++) {
            try {
                try {
                    this.f14199f[i6] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z4) {
                        r();
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z4) {
                    return;
                }
                r();
            } catch (UnsupportedOperationException e6) {
                e = e6;
                if (z4) {
                }
                a();
                if (!z4) {
                }
                r();
            }
        }
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f14197d = g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i7 = this.f14197d;
        if (i7 != 4 && i7 != 9 && i7 != 13 && i7 != 14) {
            C1937f c1937f = new C1937f(inputStream);
            if (z3) {
                if (!m(c1937f)) {
                    a();
                    if (!z4) {
                        return;
                    }
                    r();
                }
            } else {
                int i8 = this.f14197d;
                if (i8 != 12 && i8 != 15) {
                    if (i8 == 7) {
                        h(c1937f);
                    } else if (i8 == 10) {
                        l(c1937f);
                    } else {
                        k(c1937f);
                    }
                }
                e(c1937f, i8);
            }
            c1937f.b(this.j);
            w(c1937f);
            a();
            if (!z4) {
                return;
            }
            r();
        }
        C1933b c1933b = new C1933b(inputStream);
        int i9 = this.f14197d;
        if (i9 == 4) {
            f(c1933b, 0, 0);
        } else if (i9 == 13) {
            i(c1933b);
        } else if (i9 == 9) {
            j(c1933b);
        } else if (i9 == 14) {
            n(c1933b);
        }
        a();
        if (!z4) {
        }
        r();
    }

    public static ByteOrder s(C1933b c1933b) {
        short readShort = c1933b.readShort();
        boolean z3 = f14182o;
        if (readShort != 18761) {
            if (readShort == 19789) {
                if (z3) {
                    Log.d("ExifInterface", "readExifSegment: Byte Align MM");
                }
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
        if (z3) {
            Log.d("ExifInterface", "readExifSegment: Byte Align II");
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void a() {
        String b6 = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f14199f;
        if (b6 != null && b("DateTime") == null) {
            hashMapArr[0].put("DateTime", C1934c.a(b6));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C1934c.b(0L, this.f14201h));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C1934c.b(0L, this.f14201h));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", C1934c.b(0L, this.f14201h));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", C1934c.b(0L, this.f14201h));
        }
    }

    public final String b(String str) {
        if (str != null) {
            C1934c d6 = d(str);
            if (d6 != null) {
                int i6 = d6.f14155a;
                if (str.equals("GPSTimeStamp")) {
                    if (i6 != 5 && i6 != 10) {
                        Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i6);
                        return null;
                    }
                    C1936e[] c1936eArr = (C1936e[]) d6.h(this.f14201h);
                    if (c1936eArr != null && c1936eArr.length == 3) {
                        C1936e c1936e = c1936eArr[0];
                        Integer valueOf = Integer.valueOf((int) (((float) c1936e.f14163a) / ((float) c1936e.f14164b)));
                        C1936e c1936e2 = c1936eArr[1];
                        Integer valueOf2 = Integer.valueOf((int) (((float) c1936e2.f14163a) / ((float) c1936e2.f14164b)));
                        C1936e c1936e3 = c1936eArr[2];
                        return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) c1936e3.f14163a) / ((float) c1936e3.f14164b))));
                    }
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c1936eArr));
                    return null;
                }
                if (f14177M.contains(str)) {
                    try {
                        return Double.toString(d6.e(this.f14201h));
                    } catch (NumberFormatException unused) {
                    }
                } else {
                    return d6.g(this.f14201h);
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public final int c(int i6, String str) {
        C1934c d6 = d(str);
        if (d6 != null) {
            try {
            } catch (NumberFormatException unused) {
                return i6;
            }
        }
        return d6.f(this.f14201h);
    }

    public final C1934c d(String str) {
        C1934c c1934c;
        int i6;
        C1934c c1934c2;
        if (str != null) {
            if ("ISOSpeedRatings".equals(str)) {
                if (f14182o) {
                    Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str = "PhotographicSensitivity";
            }
            if ("Xmp".equals(str) && (i6 = this.f14197d) != 4 && ((i6 == 9 || i6 == 15 || i6 == 12 || i6 == 13) && (c1934c2 = this.f14206n) != null)) {
                return c1934c2;
            }
            for (int i7 = 0; i7 < f14173I.length; i7++) {
                C1934c c1934c3 = (C1934c) this.f14199f[i7].get(str);
                if (c1934c3 != null) {
                    return c1934c3;
                }
            }
            if ("Xmp".equals(str) && (c1934c = this.f14206n) != null) {
                return c1934c;
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public final void e(C1937f c1937f, int i6) {
        String str;
        String str2;
        String str3;
        int i7;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            if (i6 == 15 && i8 < 31) {
                throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(new C1932a(c1937f));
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
                    HashMap[] hashMapArr = this.f14199f;
                    if (str != null) {
                        hashMapArr[0].put("ImageWidth", C1934c.d(Integer.parseInt(str), this.f14201h));
                    }
                    if (str3 != null) {
                        hashMapArr[0].put("ImageLength", C1934c.d(Integer.parseInt(str3), this.f14201h));
                    }
                    if (str2 != null) {
                        int parseInt = Integer.parseInt(str2);
                        if (parseInt != 90) {
                            if (parseInt != 180) {
                                if (parseInt != 270) {
                                    i7 = 1;
                                } else {
                                    i7 = 8;
                                }
                            } else {
                                i7 = 3;
                            }
                        } else {
                            i7 = 6;
                        }
                        hashMapArr[0].put("Orientation", C1934c.d(i7, this.f14201h));
                    }
                    if (extractMetadata != null && extractMetadata2 != null) {
                        int parseInt2 = Integer.parseInt(extractMetadata);
                        int parseInt3 = Integer.parseInt(extractMetadata2);
                        if (parseInt3 > 6) {
                            c1937f.b(parseInt2);
                            byte[] bArr = new byte[6];
                            c1937f.readFully(bArr);
                            int i9 = parseInt2 + 6;
                            int i10 = parseInt3 - 6;
                            if (Arrays.equals(bArr, f14180P)) {
                                byte[] bArr2 = new byte[i10];
                                c1937f.readFully(bArr2);
                                this.j = i9;
                                t(bArr2, 0);
                            } else {
                                throw new IOException("Invalid identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                    String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                    if (extractMetadata5 != null && extractMetadata6 != null) {
                        int parseInt4 = Integer.parseInt(extractMetadata5);
                        int parseInt5 = Integer.parseInt(extractMetadata6);
                        long j = parseInt4;
                        c1937f.b(j);
                        byte[] bArr3 = new byte[parseInt5];
                        c1937f.readFully(bArr3);
                        this.f14206n = new C1934c(j, bArr3, 1, parseInt5);
                    }
                    if (f14182o) {
                        Log.d("ExifInterface", "Heif meta: " + str + "x" + str3 + ", rotation " + str2);
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused) {
                    }
                } catch (RuntimeException e5) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e5);
                }
            } finally {
            }
        } else {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x015d, code lost:
    
        r21.f14152M = r20.f14201h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0161, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a3. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014a A[LOOP:0: B:9:0x0033->B:32:0x014a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(C1933b c1933b, int i6, int i7) {
        int i8;
        String str;
        String str2;
        boolean z3 = f14182o;
        if (z3) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c1933b);
        }
        c1933b.f14152M = ByteOrder.BIG_ENDIAN;
        byte readByte = c1933b.readByte();
        byte b6 = -1;
        if (readByte == -1) {
            if (c1933b.readByte() == -40) {
                int i9 = 2;
                while (true) {
                    byte readByte2 = c1933b.readByte();
                    if (readByte2 == b6) {
                        byte readByte3 = c1933b.readByte();
                        if (z3) {
                            Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & 255));
                        }
                        if (readByte3 != -39 && readByte3 != -38) {
                            int readUnsignedShort = c1933b.readUnsignedShort();
                            int i10 = readUnsignedShort - 2;
                            int i11 = i9 + 4;
                            if (z3) {
                                Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & 255) + " (length: " + readUnsignedShort + ")");
                            }
                            if (i10 >= 0) {
                                if (readByte3 != -31) {
                                    HashMap[] hashMapArr = this.f14199f;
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
                                                                c1933b.a(1);
                                                                HashMap hashMap = hashMapArr[i7];
                                                                if (i7 != 4) {
                                                                    str = "ImageLength";
                                                                } else {
                                                                    str = "ThumbnailImageLength";
                                                                }
                                                                hashMap.put(str, C1934c.b(c1933b.readUnsignedShort(), this.f14201h));
                                                                HashMap hashMap2 = hashMapArr[i7];
                                                                if (i7 != 4) {
                                                                    str2 = "ImageWidth";
                                                                } else {
                                                                    str2 = "ThumbnailImageWidth";
                                                                }
                                                                hashMap2.put(str2, C1934c.b(c1933b.readUnsignedShort(), this.f14201h));
                                                                i10 = readUnsignedShort - 7;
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
                                        if (i10 < 0) {
                                            c1933b.a(i10);
                                            i9 = i11 + i10;
                                            b6 = -1;
                                        } else {
                                            throw new IOException("Invalid length");
                                        }
                                    } else {
                                        byte[] bArr = new byte[i10];
                                        c1933b.readFully(bArr);
                                        if (b("UserComment") == null) {
                                            hashMapArr[1].put("UserComment", C1934c.a(new String(bArr, f14179O)));
                                        }
                                    }
                                } else {
                                    byte[] bArr2 = new byte[i10];
                                    c1933b.readFully(bArr2);
                                    int i12 = i11 + i10;
                                    byte[] bArr3 = f14180P;
                                    if (r.b(bArr2, bArr3)) {
                                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i10);
                                        this.j = i6 + i11 + bArr3.length;
                                        t(copyOfRange, i7);
                                        w(new C1933b(copyOfRange));
                                    } else {
                                        byte[] bArr4 = f14181Q;
                                        if (r.b(bArr2, bArr4)) {
                                            int length = i11 + bArr4.length;
                                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i10);
                                            i8 = i12;
                                            this.f14206n = new C1934c(length, copyOfRange2, 1, copyOfRange2.length);
                                            i11 = i8;
                                        }
                                    }
                                    i8 = i12;
                                    i11 = i8;
                                }
                                i10 = 0;
                                if (i10 < 0) {
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
                    }
                }
            } else {
                throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
            }
        } else {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0062, code lost:
    
        if (r9 < 16) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00ec, code lost:
    
        if (r8 != null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(BufferedInputStream bufferedInputStream) {
        C1933b c1933b;
        int i6;
        C1933b c1933b2;
        int i7;
        C1933b c1933b3;
        C1933b c1933b4;
        int i8;
        C1933b c1933b5;
        C1933b c1933b6;
        int i9;
        int i10;
        long readInt;
        byte[] bArr;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr2 = new byte[5000];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i11 = 0;
        while (true) {
            byte[] bArr3 = f14185r;
            if (i11 >= bArr3.length) {
                return 4;
            }
            if (bArr2[i11] != bArr3[i11]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i12 = 0; i12 < bytes.length; i12++) {
                    if (bArr2[i12] != bytes[i12]) {
                        int i13 = 1;
                        try {
                            c1933b2 = new C1933b(bArr2);
                            try {
                                try {
                                    readInt = c1933b2.readInt();
                                    bArr = new byte[4];
                                    c1933b2.readFully(bArr);
                                } catch (Exception e5) {
                                    e = e5;
                                    i6 = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                c1933b = c1933b2;
                                if (c1933b != null) {
                                    c1933b.close();
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            i6 = 0;
                            c1933b2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            c1933b = null;
                        }
                        if (Arrays.equals(bArr, f14186s)) {
                            if (readInt == 1) {
                                readInt = c1933b2.readLong();
                                j = 16;
                            } else {
                                j = 8;
                            }
                            i6 = 0;
                            long j6 = 5000;
                            if (readInt > j6) {
                                readInt = j6;
                            }
                            long j7 = readInt - j;
                            if (j7 >= 8) {
                                try {
                                    byte[] bArr4 = new byte[4];
                                    boolean z3 = false;
                                    boolean z4 = false;
                                    boolean z6 = false;
                                    for (long j8 = 0; j8 < j7 / 4; j8++) {
                                        try {
                                            c1933b2.readFully(bArr4);
                                            if (j8 != 1) {
                                                if (Arrays.equals(bArr4, f14187t)) {
                                                    z3 = true;
                                                } else if (Arrays.equals(bArr4, f14188u)) {
                                                    z4 = true;
                                                } else if (Arrays.equals(bArr4, f14189v) || Arrays.equals(bArr4, f14190w)) {
                                                    z6 = true;
                                                }
                                                if (z3) {
                                                    if (z4) {
                                                        c1933b2.close();
                                                        i7 = 12;
                                                        break;
                                                    }
                                                    if (z6) {
                                                        c1933b2.close();
                                                        i7 = 15;
                                                        break;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        } catch (EOFException unused) {
                                        }
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    if (f14182o) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                }
                            }
                            c1933b2.close();
                            i7 = i6;
                            if (i7 == 0) {
                                return i7;
                            }
                            try {
                                c1933b4 = new C1933b(bArr2);
                                try {
                                    ByteOrder s6 = s(c1933b4);
                                    this.f14201h = s6;
                                    c1933b4.f14152M = s6;
                                    short readShort = c1933b4.readShort();
                                    if (readShort != 20306 && readShort != 21330) {
                                        i8 = i6;
                                    } else {
                                        i8 = 1;
                                    }
                                    c1933b4.close();
                                } catch (Exception unused2) {
                                    if (c1933b4 != null) {
                                        c1933b4.close();
                                    }
                                    i8 = i6;
                                    if (i8 == 0) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c1933b3 = c1933b4;
                                    if (c1933b3 != null) {
                                        c1933b3.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused3) {
                                c1933b4 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                c1933b3 = null;
                            }
                            if (i8 == 0) {
                                return 7;
                            }
                            try {
                                C1933b c1933b7 = new C1933b(bArr2);
                                try {
                                    ByteOrder s7 = s(c1933b7);
                                    this.f14201h = s7;
                                    c1933b7.f14152M = s7;
                                    if (c1933b7.readShort() == 85) {
                                        i9 = 1;
                                    } else {
                                        i9 = i6;
                                    }
                                    c1933b7.close();
                                } catch (Exception unused4) {
                                    c1933b6 = c1933b7;
                                    if (c1933b6 != null) {
                                        c1933b6.close();
                                    }
                                    i9 = i6;
                                    if (i9 == 0) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    c1933b5 = c1933b7;
                                    if (c1933b5 != null) {
                                        c1933b5.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused5) {
                                c1933b6 = null;
                            } catch (Throwable th6) {
                                th = th6;
                                c1933b5 = null;
                            }
                            if (i9 == 0) {
                                return 10;
                            }
                            int i14 = i6;
                            while (true) {
                                byte[] bArr5 = f14193z;
                                if (i14 < bArr5.length) {
                                    if (bArr2[i14] != bArr5[i14]) {
                                        i10 = i6;
                                        break;
                                    }
                                    i14++;
                                } else {
                                    i10 = 1;
                                    break;
                                }
                            }
                            if (i10 != 0) {
                                return 13;
                            }
                            int i15 = i6;
                            while (true) {
                                byte[] bArr6 = f14166B;
                                if (i15 < bArr6.length) {
                                    if (bArr2[i15] != bArr6[i15]) {
                                        break;
                                    }
                                    i15++;
                                } else {
                                    int i16 = i6;
                                    while (true) {
                                        byte[] bArr7 = f14167C;
                                        if (i16 >= bArr7.length) {
                                            break;
                                        }
                                        if (bArr2[bArr6.length + i16 + 4] != bArr7[i16]) {
                                            break;
                                        }
                                        i16++;
                                    }
                                }
                            }
                            i13 = i6;
                            if (i13 != 0) {
                                return 14;
                            }
                            return i6;
                        }
                        c1933b2.close();
                        i6 = 0;
                        i7 = 0;
                        if (i7 == 0) {
                        }
                    }
                }
                return 9;
            }
            i11++;
        }
    }

    public final void h(C1937f c1937f) {
        int i6;
        int i7;
        k(c1937f);
        HashMap[] hashMapArr = this.f14199f;
        C1934c c1934c = (C1934c) hashMapArr[1].get("MakerNote");
        if (c1934c != null) {
            C1937f c1937f2 = new C1937f(c1934c.f14158d);
            c1937f2.f14152M = this.f14201h;
            byte[] bArr = f14191x;
            byte[] bArr2 = new byte[bArr.length];
            c1937f2.readFully(bArr2);
            c1937f2.b(0L);
            byte[] bArr3 = f14192y;
            byte[] bArr4 = new byte[bArr3.length];
            c1937f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c1937f2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c1937f2.b(12L);
            }
            u(c1937f2, 6);
            C1934c c1934c2 = (C1934c) hashMapArr[7].get("PreviewImageStart");
            C1934c c1934c3 = (C1934c) hashMapArr[7].get("PreviewImageLength");
            if (c1934c2 != null && c1934c3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c1934c2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c1934c3);
            }
            C1934c c1934c4 = (C1934c) hashMapArr[8].get("AspectFrame");
            if (c1934c4 != null) {
                int[] iArr = (int[]) c1934c4.h(this.f14201h);
                if (iArr != null && iArr.length == 4) {
                    int i8 = iArr[2];
                    int i9 = iArr[0];
                    if (i8 > i9 && (i6 = iArr[3]) > (i7 = iArr[1])) {
                        int i10 = (i8 - i9) + 1;
                        int i11 = (i6 - i7) + 1;
                        if (i10 < i11) {
                            int i12 = i10 + i11;
                            i11 = i12 - i11;
                            i10 = i12 - i11;
                        }
                        C1934c d6 = C1934c.d(i10, this.f14201h);
                        C1934c d7 = C1934c.d(i11, this.f14201h);
                        hashMapArr[0].put("ImageWidth", d6);
                        hashMapArr[0].put("ImageLength", d7);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    public final void i(C1933b c1933b) {
        if (f14182o) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1933b);
        }
        c1933b.f14152M = ByteOrder.BIG_ENDIAN;
        int i6 = c1933b.f14151L;
        c1933b.a(f14193z.length);
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (!z3 || !z4) {
                try {
                    int readInt = c1933b.readInt();
                    int readInt2 = c1933b.readInt();
                    int i7 = c1933b.f14151L;
                    int i8 = i7 + readInt + 4;
                    int i9 = i7 - i6;
                    if (i9 == 16 && readInt2 != 1229472850) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                    }
                    if (readInt2 == 1229278788) {
                        return;
                    }
                    if (readInt2 == 1700284774 && !z3) {
                        this.j = i9;
                        byte[] bArr = new byte[readInt];
                        c1933b.readFully(bArr);
                        int readInt3 = c1933b.readInt();
                        CRC32 crc32 = new CRC32();
                        crc32.update(readInt2 >>> 24);
                        crc32.update(readInt2 >>> 16);
                        crc32.update(readInt2 >>> 8);
                        crc32.update(readInt2);
                        crc32.update(bArr);
                        if (((int) crc32.getValue()) == readInt3) {
                            t(bArr, 0);
                            z();
                            w(new C1933b(bArr));
                            z3 = true;
                        } else {
                            throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt3 + ", calculated CRC value: " + crc32.getValue());
                        }
                    } else if (readInt2 == 1767135348 && !z4) {
                        byte[] bArr2 = f14165A;
                        if (readInt >= bArr2.length) {
                            int length = bArr2.length;
                            byte[] bArr3 = new byte[length];
                            c1933b.readFully(bArr3);
                            if (Arrays.equals(bArr3, bArr2)) {
                                int i10 = c1933b.f14151L - i6;
                                int i11 = readInt - length;
                                byte[] bArr4 = new byte[i11];
                                c1933b.readFully(bArr4);
                                this.f14206n = new C1934c(i10, bArr4, 1, i11);
                                z4 = true;
                            }
                        }
                    }
                    c1933b.a(i8 - c1933b.f14151L);
                } catch (EOFException e5) {
                    throw new IOException("Encountered corrupt PNG file.", e5);
                }
            } else {
                return;
            }
        }
    }

    public final void j(C1933b c1933b) {
        boolean z3 = f14182o;
        if (z3) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c1933b);
        }
        c1933b.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c1933b.readFully(bArr);
        c1933b.readFully(bArr2);
        c1933b.readFully(bArr3);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i7 = ByteBuffer.wrap(bArr2).getInt();
        int i8 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i7];
        c1933b.a(i6 - c1933b.f14151L);
        c1933b.readFully(bArr4);
        f(new C1933b(bArr4), i6, 5);
        c1933b.a(i8 - c1933b.f14151L);
        c1933b.f14152M = ByteOrder.BIG_ENDIAN;
        int readInt = c1933b.readInt();
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i9 = 0; i9 < readInt; i9++) {
            int readUnsignedShort = c1933b.readUnsignedShort();
            int readUnsignedShort2 = c1933b.readUnsignedShort();
            if (readUnsignedShort == f14172H.f14159a) {
                short readShort = c1933b.readShort();
                short readShort2 = c1933b.readShort();
                C1934c d6 = C1934c.d(readShort, this.f14201h);
                C1934c d7 = C1934c.d(readShort2, this.f14201h);
                HashMap[] hashMapArr = this.f14199f;
                hashMapArr[0].put("ImageLength", d6);
                hashMapArr[0].put("ImageWidth", d7);
                if (z3) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            c1933b.a(readUnsignedShort2);
        }
    }

    public final void k(C1937f c1937f) {
        q(c1937f);
        u(c1937f, 0);
        y(c1937f, 0);
        y(c1937f, 5);
        y(c1937f, 4);
        z();
        if (this.f14197d == 8) {
            HashMap[] hashMapArr = this.f14199f;
            C1934c c1934c = (C1934c) hashMapArr[1].get("MakerNote");
            if (c1934c != null) {
                C1937f c1937f2 = new C1937f(c1934c.f14158d);
                c1937f2.f14152M = this.f14201h;
                c1937f2.a(6);
                u(c1937f2, 9);
                C1934c c1934c2 = (C1934c) hashMapArr[9].get("ColorSpace");
                if (c1934c2 != null) {
                    hashMapArr[1].put("ColorSpace", c1934c2);
                }
            }
        }
    }

    public final void l(C1937f c1937f) {
        if (f14182o) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c1937f);
        }
        k(c1937f);
        HashMap[] hashMapArr = this.f14199f;
        C1934c c1934c = (C1934c) hashMapArr[0].get("JpgFromRaw");
        if (c1934c != null) {
            f(new C1933b(c1934c.f14158d), (int) c1934c.f14157c, 5);
        }
        C1934c c1934c2 = (C1934c) hashMapArr[0].get("ISO");
        C1934c c1934c3 = (C1934c) hashMapArr[1].get("PhotographicSensitivity");
        if (c1934c2 != null && c1934c3 == null) {
            hashMapArr[1].put("PhotographicSensitivity", c1934c2);
        }
    }

    public final boolean m(C1937f c1937f) {
        byte[] bArr = f14180P;
        byte[] bArr2 = new byte[bArr.length];
        c1937f.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArr3 = new byte[RecognitionOptions.UPC_E];
        int i6 = 0;
        while (true) {
            if (i6 == bArr3.length) {
                bArr3 = Arrays.copyOf(bArr3, bArr3.length * 2);
            }
            int read = c1937f.f14150H.read(bArr3, i6, bArr3.length - i6);
            if (read != -1) {
                i6 += read;
                c1937f.f14151L += read;
            } else {
                byte[] copyOf = Arrays.copyOf(bArr3, i6);
                this.j = bArr.length;
                t(copyOf, 0);
                return true;
            }
        }
    }

    public final void n(C1933b c1933b) {
        if (f14182o) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1933b);
        }
        c1933b.f14152M = ByteOrder.LITTLE_ENDIAN;
        c1933b.a(f14166B.length);
        int readInt = c1933b.readInt() + 8;
        byte[] bArr = f14167C;
        c1933b.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c1933b.readFully(bArr2);
                int readInt2 = c1933b.readInt();
                int i6 = length + 8;
                if (Arrays.equals(f14168D, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    c1933b.readFully(bArr3);
                    byte[] bArr4 = f14180P;
                    if (r.b(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.j = i6;
                    t(bArr3, 0);
                    w(new C1933b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i6 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length <= readInt) {
                    c1933b.a(readInt2);
                } else {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
            } catch (EOFException e5) {
                throw new IOException("Encountered corrupt WebP file.", e5);
            }
        }
    }

    public final void o(C1933b c1933b, HashMap hashMap) {
        C1934c c1934c = (C1934c) hashMap.get("JPEGInterchangeFormat");
        C1934c c1934c2 = (C1934c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1934c != null && c1934c2 != null) {
            int f2 = c1934c.f(this.f14201h);
            int f6 = c1934c2.f(this.f14201h);
            if (this.f14197d == 7) {
                f2 += this.f14203k;
            }
            if (f2 > 0 && f6 > 0 && this.f14194a == null && this.f14196c == null && this.f14195b == null) {
                c1933b.a(f2);
                c1933b.readFully(new byte[f6]);
            }
            if (f14182o) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + f2 + ", length: " + f6);
            }
        }
    }

    public final boolean p(HashMap hashMap) {
        C1934c c1934c = (C1934c) hashMap.get("ImageLength");
        C1934c c1934c2 = (C1934c) hashMap.get("ImageWidth");
        if (c1934c != null && c1934c2 != null) {
            int f2 = c1934c.f(this.f14201h);
            int f6 = c1934c2.f(this.f14201h);
            if (f2 <= 512 && f6 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q(C1937f c1937f) {
        ByteOrder s6 = s(c1937f);
        this.f14201h = s6;
        c1937f.f14152M = s6;
        int readUnsignedShort = c1937f.readUnsignedShort();
        int i6 = this.f14197d;
        if (i6 != 7 && i6 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1937f.readInt();
        if (readInt >= 8) {
            int i7 = readInt - 8;
            if (i7 > 0) {
                c1937f.a(i7);
                return;
            }
            return;
        }
        throw new IOException(AbstractC0025m0.i(readInt, "Invalid first Ifd offset: "));
    }

    public final void r() {
        int i6 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f14199f;
            if (i6 < hashMapArr.length) {
                StringBuilder p6 = AbstractC0025m0.p("The size of tag group[", i6, "]: ");
                p6.append(hashMapArr[i6].size());
                Log.d("ExifInterface", p6.toString());
                for (Map.Entry entry : hashMapArr[i6].entrySet()) {
                    C1934c c1934c = (C1934c) entry.getValue();
                    Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c1934c.toString() + ", tagValue: '" + c1934c.g(this.f14201h) + "'");
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void t(byte[] bArr, int i6) {
        C1937f c1937f = new C1937f(bArr);
        q(c1937f);
        u(c1937f, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(C1937f c1937f, int i6) {
        HashMap[] hashMapArr;
        HashSet hashSet;
        boolean z3;
        short s6;
        HashMap[] hashMapArr2;
        long j;
        long j6;
        boolean z4;
        int i7;
        long j7;
        int i8;
        C1935d c1935d;
        HashSet hashSet2;
        int readUnsignedShort;
        long j8;
        String str;
        int i9 = i6;
        int i10 = c1937f.f14151L;
        int i11 = c1937f.f14154X;
        Integer valueOf = Integer.valueOf(i10);
        HashSet hashSet3 = this.f14200g;
        hashSet3.add(valueOf);
        short readShort = c1937f.readShort();
        boolean z6 = f14182o;
        if (z6) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (readShort > 0) {
            short s7 = 0;
            while (true) {
                hashMapArr = this.f14199f;
                if (s7 >= readShort) {
                    break;
                }
                int readUnsignedShort2 = c1937f.readUnsignedShort();
                int readUnsignedShort3 = c1937f.readUnsignedShort();
                int readInt = c1937f.readInt();
                long j9 = c1937f.f14151L + 4;
                short s8 = readShort;
                C1935d c1935d2 = (C1935d) f14175K[i9].get(Integer.valueOf(readUnsignedShort2));
                if (z6) {
                    Integer valueOf2 = Integer.valueOf(i9);
                    z3 = z6;
                    Integer valueOf3 = Integer.valueOf(readUnsignedShort2);
                    s6 = s7;
                    if (c1935d2 != null) {
                        str = c1935d2.f14160b;
                    } else {
                        str = null;
                    }
                    hashMapArr2 = hashMapArr;
                    hashSet = hashSet3;
                    Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", valueOf2, valueOf3, str, Integer.valueOf(readUnsignedShort3), Integer.valueOf(readInt)));
                } else {
                    hashSet = hashSet3;
                    z3 = z6;
                    s6 = s7;
                    hashMapArr2 = hashMapArr;
                }
                if (c1935d2 == null) {
                    if (z3) {
                        Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + readUnsignedShort2);
                    }
                } else {
                    if (readUnsignedShort3 > 0) {
                        if (readUnsignedShort3 < f14170F.length) {
                            int i12 = c1935d2.f14161c;
                            if (i12 != 7 && readUnsignedShort3 != 7 && i12 != readUnsignedShort3 && (i7 = c1935d2.f14162d) != readUnsignedShort3 && (((i12 != 4 && i7 != 4) || readUnsignedShort3 != 3) && (((i12 != 9 && i7 != 9) || readUnsignedShort3 != 8) && ((i12 != 12 && i7 != 12) || readUnsignedShort3 != 11)))) {
                                if (z3) {
                                    Log.d("ExifInterface", "Skip the tag entry since data format (" + f14169E[readUnsignedShort3] + ") is unexpected for tag: " + c1935d2.f14160b);
                                }
                            } else {
                                if (readUnsignedShort3 == 7) {
                                    readUnsignedShort3 = i12;
                                }
                                j = j9;
                                j6 = readInt * r7[readUnsignedShort3];
                                if (j6 >= 0 && j6 <= 2147483647L) {
                                    z4 = true;
                                    if (z4) {
                                    }
                                    s7 = (short) (s6 + 1);
                                    i9 = i6;
                                    hashSet3 = hashSet2;
                                    readShort = s8;
                                    z6 = z3;
                                } else {
                                    if (z3) {
                                        Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + readInt);
                                    }
                                    z4 = false;
                                    if (z4) {
                                        c1937f.b(j);
                                        hashSet2 = hashSet;
                                    } else {
                                        long j10 = j;
                                        if (j6 > 4) {
                                            int readInt2 = c1937f.readInt();
                                            if (z3) {
                                                i8 = readUnsignedShort2;
                                                Log.d("ExifInterface", "seek to data offset: " + readInt2);
                                            } else {
                                                i8 = readUnsignedShort2;
                                            }
                                            if (this.f14197d == 7) {
                                                if ("MakerNote".equals(c1935d2.f14160b)) {
                                                    this.f14203k = readInt2;
                                                } else if (i9 == 6 && "ThumbnailImage".equals(c1935d2.f14160b)) {
                                                    this.f14204l = readInt2;
                                                    this.f14205m = readInt;
                                                    C1934c d6 = C1934c.d(6, this.f14201h);
                                                    j7 = j10;
                                                    C1934c b6 = C1934c.b(this.f14204l, this.f14201h);
                                                    c1935d = c1935d2;
                                                    C1934c b7 = C1934c.b(this.f14205m, this.f14201h);
                                                    hashMapArr2[4].put("Compression", d6);
                                                    hashMapArr2[4].put("JPEGInterchangeFormat", b6);
                                                    hashMapArr2[4].put("JPEGInterchangeFormatLength", b7);
                                                    c1937f.b(readInt2);
                                                }
                                            }
                                            c1935d = c1935d2;
                                            j7 = j10;
                                            c1937f.b(readInt2);
                                        } else {
                                            j7 = j10;
                                            i8 = readUnsignedShort2;
                                            c1935d = c1935d2;
                                        }
                                        Integer num = (Integer) f14178N.get(Integer.valueOf(i8));
                                        if (z3) {
                                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j6);
                                        }
                                        if (num != null) {
                                            if (readUnsignedShort3 != 3) {
                                                if (readUnsignedShort3 != 4) {
                                                    if (readUnsignedShort3 != 8) {
                                                        if (readUnsignedShort3 != 9 && readUnsignedShort3 != 13) {
                                                            j8 = -1;
                                                        } else {
                                                            readUnsignedShort = c1937f.readInt();
                                                        }
                                                    } else {
                                                        readUnsignedShort = c1937f.readShort();
                                                    }
                                                } else {
                                                    j8 = c1937f.readInt() & 4294967295L;
                                                }
                                                if (z3) {
                                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c1935d.f14160b));
                                                }
                                                if (j8 > 0 || (i11 != -1 && j8 >= i11)) {
                                                    hashSet2 = hashSet;
                                                    if (z3) {
                                                        String str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                                        if (i11 != -1) {
                                                            str2 = str2 + " (total length: " + i11 + ")";
                                                        }
                                                        Log.d("ExifInterface", str2);
                                                    }
                                                } else {
                                                    hashSet2 = hashSet;
                                                    if (!hashSet2.contains(Integer.valueOf((int) j8))) {
                                                        c1937f.b(j8);
                                                        u(c1937f, num.intValue());
                                                    } else if (z3) {
                                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j8 + ")");
                                                    }
                                                }
                                                c1937f.b(j7);
                                            } else {
                                                readUnsignedShort = c1937f.readUnsignedShort();
                                            }
                                            j8 = readUnsignedShort;
                                            if (z3) {
                                            }
                                            if (j8 > 0) {
                                            }
                                            hashSet2 = hashSet;
                                            if (z3) {
                                            }
                                            c1937f.b(j7);
                                        } else {
                                            hashSet2 = hashSet;
                                            long j11 = j7;
                                            int i13 = c1937f.f14151L + this.j;
                                            byte[] bArr = new byte[(int) j6];
                                            c1937f.readFully(bArr);
                                            C1934c c1934c = new C1934c(i13, bArr, readUnsignedShort3, readInt);
                                            HashMap hashMap = hashMapArr2[i6];
                                            String str3 = c1935d.f14160b;
                                            hashMap.put(str3, c1934c);
                                            if ("DNGVersion".equals(str3)) {
                                                this.f14197d = 3;
                                            }
                                            if ((("Make".equals(str3) || "Model".equals(str3)) && c1934c.g(this.f14201h).contains("PENTAX")) || ("Compression".equals(str3) && c1934c.f(this.f14201h) == 65535)) {
                                                this.f14197d = 8;
                                            }
                                            if (c1937f.f14151L != j11) {
                                                c1937f.b(j11);
                                            }
                                        }
                                    }
                                    s7 = (short) (s6 + 1);
                                    i9 = i6;
                                    hashSet3 = hashSet2;
                                    readShort = s8;
                                    z6 = z3;
                                }
                            }
                        }
                    }
                    j = j9;
                    if (z3) {
                        Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                    }
                    j6 = 0;
                    z4 = false;
                    if (z4) {
                    }
                    s7 = (short) (s6 + 1);
                    i9 = i6;
                    hashSet3 = hashSet2;
                    readShort = s8;
                    z6 = z3;
                }
                j = j9;
                j6 = 0;
                z4 = false;
                if (z4) {
                }
                s7 = (short) (s6 + 1);
                i9 = i6;
                hashSet3 = hashSet2;
                readShort = s8;
                z6 = z3;
            }
            HashSet hashSet4 = hashSet3;
            boolean z7 = z6;
            int readInt3 = c1937f.readInt();
            if (z7) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
            }
            long j12 = readInt3;
            if (j12 > 0) {
                if (!hashSet4.contains(Integer.valueOf(readInt3))) {
                    c1937f.b(j12);
                    if (hashMapArr[4].isEmpty()) {
                        u(c1937f, 4);
                        return;
                    } else {
                        if (hashMapArr[5].isEmpty()) {
                            u(c1937f, 5);
                            return;
                        }
                        return;
                    }
                }
                if (z7) {
                    Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + readInt3);
                    return;
                }
                return;
            }
            if (z7) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + readInt3);
            }
        }
    }

    public final void v(String str, int i6, String str2) {
        HashMap[] hashMapArr = this.f14199f;
        if (!hashMapArr[i6].isEmpty() && hashMapArr[i6].get(str) != null) {
            HashMap hashMap = hashMapArr[i6];
            hashMap.put(str2, (C1934c) hashMap.get(str));
            hashMapArr[i6].remove(str);
        }
    }

    public final void w(C1933b c1933b) {
        C1934c c1934c;
        int f2;
        HashMap hashMap = this.f14199f[4];
        C1934c c1934c2 = (C1934c) hashMap.get("Compression");
        if (c1934c2 != null) {
            int f6 = c1934c2.f(this.f14201h);
            if (f6 != 1) {
                if (f6 != 6) {
                    if (f6 != 7) {
                        return;
                    }
                } else {
                    o(c1933b, hashMap);
                    return;
                }
            }
            C1934c c1934c3 = (C1934c) hashMap.get("BitsPerSample");
            if (c1934c3 != null) {
                int[] iArr = (int[]) c1934c3.h(this.f14201h);
                int[] iArr2 = f14183p;
                if (Arrays.equals(iArr2, iArr) || (this.f14197d == 3 && (c1934c = (C1934c) hashMap.get("PhotometricInterpretation")) != null && (((f2 = c1934c.f(this.f14201h)) == 1 && Arrays.equals(iArr, f14184q)) || (f2 == 6 && Arrays.equals(iArr, iArr2))))) {
                    C1934c c1934c4 = (C1934c) hashMap.get("StripOffsets");
                    C1934c c1934c5 = (C1934c) hashMap.get("StripByteCounts");
                    if (c1934c4 != null && c1934c5 != null) {
                        long[] a6 = r.a(c1934c4.h(this.f14201h));
                        long[] a7 = r.a(c1934c5.h(this.f14201h));
                        if (a6 != null && a6.length != 0) {
                            if (a7 != null && a7.length != 0) {
                                if (a6.length != a7.length) {
                                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                                    return;
                                }
                                long j = 0;
                                for (long j6 : a7) {
                                    j += j6;
                                }
                                byte[] bArr = new byte[(int) j];
                                this.f14202i = true;
                                int i6 = 0;
                                int i7 = 0;
                                for (int i8 = 0; i8 < a6.length; i8++) {
                                    int i9 = (int) a6[i8];
                                    int i10 = (int) a7[i8];
                                    if (i8 < a6.length - 1 && i9 + i10 != a6[i8 + 1]) {
                                        this.f14202i = false;
                                    }
                                    int i11 = i9 - i6;
                                    if (i11 < 0) {
                                        Log.d("ExifInterface", "Invalid strip offset value");
                                        return;
                                    }
                                    try {
                                        c1933b.a(i11);
                                        int i12 = i6 + i11;
                                        byte[] bArr2 = new byte[i10];
                                        try {
                                            c1933b.readFully(bArr2);
                                            i6 = i12 + i10;
                                            System.arraycopy(bArr2, 0, bArr, i7, i10);
                                            i7 += i10;
                                        } catch (EOFException unused) {
                                            Log.d("ExifInterface", "Failed to read " + i10 + " bytes.");
                                            return;
                                        }
                                    } catch (EOFException unused2) {
                                        Log.d("ExifInterface", "Failed to skip " + i11 + " bytes.");
                                        return;
                                    }
                                }
                                if (this.f14202i) {
                                    long j7 = a6[0];
                                    return;
                                }
                                return;
                            }
                            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                            return;
                        }
                        Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                        return;
                    }
                    return;
                }
            }
            if (f14182o) {
                Log.d("ExifInterface", "Unsupported data type value");
                return;
            }
            return;
        }
        o(c1933b, hashMap);
    }

    public final void x(int i6, int i7) {
        HashMap[] hashMapArr = this.f14199f;
        boolean isEmpty = hashMapArr[i6].isEmpty();
        boolean z3 = f14182o;
        if (!isEmpty && !hashMapArr[i7].isEmpty()) {
            C1934c c1934c = (C1934c) hashMapArr[i6].get("ImageLength");
            C1934c c1934c2 = (C1934c) hashMapArr[i6].get("ImageWidth");
            C1934c c1934c3 = (C1934c) hashMapArr[i7].get("ImageLength");
            C1934c c1934c4 = (C1934c) hashMapArr[i7].get("ImageWidth");
            if (c1934c != null && c1934c2 != null) {
                if (c1934c3 != null && c1934c4 != null) {
                    int f2 = c1934c.f(this.f14201h);
                    int f6 = c1934c2.f(this.f14201h);
                    int f7 = c1934c3.f(this.f14201h);
                    int f8 = c1934c4.f(this.f14201h);
                    if (f2 < f7 && f6 < f8) {
                        HashMap hashMap = hashMapArr[i6];
                        hashMapArr[i6] = hashMapArr[i7];
                        hashMapArr[i7] = hashMap;
                        return;
                    }
                    return;
                }
                if (z3) {
                    Log.d("ExifInterface", "Second image does not contain valid size information");
                    return;
                }
                return;
            }
            if (z3) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (z3) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    public final void y(C1937f c1937f, int i6) {
        C1934c d6;
        C1934c d7;
        HashMap[] hashMapArr = this.f14199f;
        C1934c c1934c = (C1934c) hashMapArr[i6].get("DefaultCropSize");
        C1934c c1934c2 = (C1934c) hashMapArr[i6].get("SensorTopBorder");
        C1934c c1934c3 = (C1934c) hashMapArr[i6].get("SensorLeftBorder");
        C1934c c1934c4 = (C1934c) hashMapArr[i6].get("SensorBottomBorder");
        C1934c c1934c5 = (C1934c) hashMapArr[i6].get("SensorRightBorder");
        if (c1934c != null) {
            if (c1934c.f14155a == 5) {
                C1936e[] c1936eArr = (C1936e[]) c1934c.h(this.f14201h);
                if (c1936eArr != null && c1936eArr.length == 2) {
                    d6 = C1934c.c(new C1936e[]{c1936eArr[0]}, this.f14201h);
                    d7 = C1934c.c(new C1936e[]{c1936eArr[1]}, this.f14201h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c1936eArr));
                    return;
                }
            } else {
                int[] iArr = (int[]) c1934c.h(this.f14201h);
                if (iArr != null && iArr.length == 2) {
                    d6 = C1934c.d(iArr[0], this.f14201h);
                    d7 = C1934c.d(iArr[1], this.f14201h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
            }
            hashMapArr[i6].put("ImageWidth", d6);
            hashMapArr[i6].put("ImageLength", d7);
            return;
        }
        if (c1934c2 != null && c1934c3 != null && c1934c4 != null && c1934c5 != null) {
            int f2 = c1934c2.f(this.f14201h);
            int f6 = c1934c4.f(this.f14201h);
            int f7 = c1934c5.f(this.f14201h);
            int f8 = c1934c3.f(this.f14201h);
            if (f6 > f2 && f7 > f8) {
                C1934c d8 = C1934c.d(f6 - f2, this.f14201h);
                C1934c d9 = C1934c.d(f7 - f8, this.f14201h);
                hashMapArr[i6].put("ImageLength", d8);
                hashMapArr[i6].put("ImageWidth", d9);
                return;
            }
            return;
        }
        C1934c c1934c6 = (C1934c) hashMapArr[i6].get("ImageLength");
        C1934c c1934c7 = (C1934c) hashMapArr[i6].get("ImageWidth");
        if (c1934c6 == null || c1934c7 == null) {
            C1934c c1934c8 = (C1934c) hashMapArr[i6].get("JPEGInterchangeFormat");
            C1934c c1934c9 = (C1934c) hashMapArr[i6].get("JPEGInterchangeFormatLength");
            if (c1934c8 != null && c1934c9 != null) {
                int f9 = c1934c8.f(this.f14201h);
                int f10 = c1934c8.f(this.f14201h);
                c1937f.b(f9);
                byte[] bArr = new byte[f10];
                c1937f.readFully(bArr);
                f(new C1933b(bArr), f9, i6);
            }
        }
    }

    public final void z() {
        x(0, 5);
        x(0, 4);
        x(5, 4);
        HashMap[] hashMapArr = this.f14199f;
        C1934c c1934c = (C1934c) hashMapArr[1].get("PixelXDimension");
        C1934c c1934c2 = (C1934c) hashMapArr[1].get("PixelYDimension");
        if (c1934c != null && c1934c2 != null) {
            hashMapArr[0].put("ImageWidth", c1934c);
            hashMapArr[0].put("ImageLength", c1934c2);
        }
        if (hashMapArr[4].isEmpty() && p(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!p(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        v("ThumbnailOrientation", 0, "Orientation");
        v("ThumbnailImageLength", 0, "ImageLength");
        v("ThumbnailImageWidth", 0, "ImageWidth");
        v("ThumbnailOrientation", 5, "Orientation");
        v("ThumbnailImageLength", 5, "ImageLength");
        v("ThumbnailImageWidth", 5, "ImageWidth");
        v("Orientation", 4, "ThumbnailOrientation");
        v("ImageLength", 4, "ThumbnailImageLength");
        v("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
