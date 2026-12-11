package F;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final h f1432b = new h(0);

    /* renamed from: c, reason: collision with root package name */
    public static final h f1433c = new h(1);

    /* renamed from: d, reason: collision with root package name */
    public static final h f1434d = new h(2);

    /* renamed from: e, reason: collision with root package name */
    public static final List f1435e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");

    /* renamed from: f, reason: collision with root package name */
    public static final List f1436f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* renamed from: a, reason: collision with root package name */
    public final K0.g f1437a;

    public i(K0.g gVar) {
        this.f1437a = gVar;
    }

    public final void a(i iVar) {
        ArrayList arrayList = new ArrayList(f1435e);
        arrayList.removeAll(f1436f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String d4 = this.f1437a.d(str);
            K0.g gVar = iVar.f1437a;
            String d6 = gVar.d(str);
            if (d4 != null && !d4.equals(d6)) {
                gVar.H(str, d4);
            }
        }
    }

    public final int b() {
        switch (this.f1437a.e(0, "Orientation")) {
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

    public final void c(int i5) {
        int i6 = i5 % 90;
        K0.g gVar = this.f1437a;
        if (i6 != 0) {
            Locale locale = Locale.US;
            B5.a.h("i", "Can only rotate in right angles (eg. 0, 90, 180, 270). " + i5 + " is unsupported.");
            gVar.H("Orientation", String.valueOf(0));
            return;
        }
        int i7 = i5 % 360;
        int e6 = gVar.e(0, "Orientation");
        while (i7 < 0) {
            i7 += 90;
            switch (e6) {
                case 2:
                    e6 = 5;
                    break;
                case 3:
                case 8:
                    e6 = 6;
                    break;
                case 4:
                    e6 = 7;
                    break;
                case 5:
                    e6 = 4;
                    break;
                case 6:
                    e6 = 1;
                    break;
                case 7:
                    e6 = 2;
                    break;
                default:
                    e6 = 8;
                    break;
            }
        }
        while (i7 > 0) {
            i7 -= 90;
            switch (e6) {
                case 2:
                    e6 = 7;
                    break;
                case 3:
                    e6 = 8;
                    break;
                case 4:
                    e6 = 5;
                    break;
                case 5:
                    e6 = 2;
                    break;
                case 6:
                    e6 = 3;
                    break;
                case 7:
                    e6 = 4;
                    break;
                case 8:
                    e6 = 1;
                    break;
                default:
                    e6 = 6;
                    break;
            }
        }
        gVar.H("Orientation", String.valueOf(e6));
    }

    public final void d() {
        long currentTimeMillis = System.currentTimeMillis();
        h hVar = f1434d;
        String format = ((SimpleDateFormat) hVar.get()).format(new Date(currentTimeMillis));
        K0.g gVar = this.f1437a;
        gVar.H("DateTime", format);
        try {
            gVar.H("SubSecTime", Long.toString(currentTimeMillis - ((SimpleDateFormat) hVar.get()).parse(format).getTime()));
        } catch (ParseException unused) {
        }
        gVar.D();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:0|1|(1:139)(1:7)|8|(1:10)(1:138)|11|(1:137)(29:16|17|18|19|20|21|(22:127|128|24|(1:126)(2:(1:28)(1:125)|29)|30|(15:121|122|33|(1:35)|36|(11:105|(1:107)(1:(1:111)(12:112|(11:116|117|115|(1:41)(9:(1:68)(1:104)|69|70|(1:72)|73|(2:75|(2:77|(7:79|(5:83|84|(3:86|(1:88)(1:90)|89)|91|92)|93|84|(0)|91|92)(7:94|(5:96|84|(0)|91|92)|93|84|(0)|91|92))(7:97|(5:99|84|(0)|91|92)|93|84|(0)|91|92))|100|(1:102)|103)|42|(6:63|64|45|(3:47|(5:50|51|(3:54|56|52)|57|58)|49)|60|61)|44|45|(0)|60|61)|114|115|(0)(0)|42|(0)|44|45|(0)|60|61))|108|(0)(0)|42|(0)|44|45|(0)|60|61)|39|(0)(0)|42|(0)|44|45|(0)|60|61)|32|33|(0)|36|(0)|105|(0)(0)|108|(0)(0)|42|(0)|44|45|(0)|60|61)|23|24|(0)|126|30|(0)|32|33|(0)|36|(0)|105|(0)(0)|108|(0)(0)|42|(0)|44|45|(0)|60|61)|134|21|(0)|23|24|(0)|126|30|(0)|32|33|(0)|36|(0)|105|(0)(0)|108|(0)(0)|42|(0)|44|45|(0)|60|61|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0121 A[Catch: ParseException -> 0x0119, TRY_ENTER, TryCatch #6 {ParseException -> 0x0119, blocks: (B:107:0x0121, B:111:0x013b), top: B:105:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e2  */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.i.toString():java.lang.String");
    }
}
