package Q;

import android.location.Location;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.camera.core.h0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6076b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6077c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f6078d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<String> f6079e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f6080f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0.a f6081a;

    /* JADX INFO: compiled from: Exif.java */
    public class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    public class b extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    public class c extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    private f(X0.a aVar) {
        this.f6081a = aVar;
    }

    public static f b(File file) {
        return new f(new X0.a(file.toString()));
    }

    public static f c(ByteArrayInputStream byteArrayInputStream) {
        return new f(new X0.a(byteArrayInputStream));
    }

    public final void a(f fVar) {
        ArrayList<String> arrayList = new ArrayList(f6079e);
        arrayList.removeAll(f6080f);
        for (String str : arrayList) {
            String strC = this.f6081a.c(str);
            X0.a aVar = fVar.f6081a;
            String strC2 = aVar.c(str);
            if (strC != null && !strC.equals(strC2)) {
                aVar.G(str, strC);
            }
        }
    }

    public final int d() {
        switch (this.f6081a.d(0, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public final void e(int i10) {
        int i11 = i10 % 90;
        X0.a aVar = this.f6081a;
        if (i11 != 0) {
            Locale locale = Locale.US;
            h0.f("f", "Can only rotate in right angles (eg. 0, 90, 180, 270). " + i10 + " is unsupported.");
            aVar.G("Orientation", String.valueOf(0));
            return;
        }
        int i12 = i10 % 360;
        int iD = aVar.d(0, "Orientation");
        while (i12 < 0) {
            i12 += 90;
            switch (iD) {
                case 2:
                    iD = 5;
                    break;
                case 3:
                case 8:
                    iD = 6;
                    break;
                case 4:
                    iD = 7;
                    break;
                case 5:
                    iD = 4;
                    break;
                case 6:
                    iD = 1;
                    break;
                case 7:
                    iD = 2;
                    break;
                default:
                    iD = 8;
                    break;
            }
        }
        while (i12 > 0) {
            i12 -= 90;
            switch (iD) {
                case 2:
                    iD = 7;
                    break;
                case 3:
                    iD = 8;
                    break;
                case 4:
                    iD = 5;
                    break;
                case 5:
                    iD = 2;
                    break;
                case 6:
                    iD = 3;
                    break;
                case 7:
                    iD = 4;
                    break;
                case 8:
                    iD = 1;
                    break;
                default:
                    iD = 6;
                    break;
            }
        }
        aVar.G("Orientation", String.valueOf(iD));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x012e A[Catch: all -> 0x0137, Exception -> 0x013a, TryCatch #16 {Exception -> 0x013a, all -> 0x0137, blocks: (B:82:0x012a, B:84:0x012e, B:91:0x014c, B:90:0x013d), top: B:141:0x012a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x013d A[Catch: all -> 0x0137, Exception -> 0x013a, TryCatch #16 {Exception -> 0x013a, all -> 0x0137, blocks: (B:82:0x012a, B:84:0x012e, B:91:0x014c, B:90:0x013d), top: B:141:0x012a }] */
    public final void f() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c cVar = f6078d;
        String str = cVar.get().format(new Date(jCurrentTimeMillis));
        X0.a aVar = this.f6081a;
        aVar.G("DateTime", str);
        try {
            aVar.G("SubSecTime", Long.toString(jCurrentTimeMillis - cVar.get().parse(str).getTime()));
        } catch (ParseException unused) {
        }
        int i10 = aVar.f9290d;
        if (i10 != 4 && i10 != 13 && i10 != 14) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (aVar.f9288b == null && aVar.f9287a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (aVar.f9295i && aVar.f9296j && !aVar.f9297k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i11 = aVar.f9301o;
        Closeable closeable = null;
        aVar.f9300n = (i11 == 6 || i11 == 7) ? aVar.o() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (aVar.f9287a != null) {
                fileInputStream = new FileInputStream(aVar.f9287a);
            } else {
                Os.lseek(aVar.f9288b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(aVar.f9288b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    X0.b.e(fileInputStream, fileOutputStream);
                    X0.b.b(fileInputStream);
                    X0.b.b(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (aVar.f9287a != null) {
                                        fileOutputStream2 = new FileOutputStream(aVar.f9287a);
                                    } else {
                                        Os.lseek(aVar.f9288b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(aVar.f9288b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i12 = aVar.f9290d;
                                                if (i12 == 4) {
                                                    aVar.D(bufferedInputStream, bufferedOutputStream);
                                                } else if (i12 == 13) {
                                                    aVar.E(bufferedInputStream, bufferedOutputStream);
                                                } else if (i12 == 14) {
                                                    aVar.F(bufferedInputStream, bufferedOutputStream);
                                                }
                                                X0.b.b(bufferedInputStream);
                                                X0.b.b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                aVar.f9300n = null;
                                            } catch (Exception e10) {
                                                e = e10;
                                                closeable = fileInputStream3;
                                                try {
                                                    try {
                                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            if (aVar.f9287a != null) {
                                                                fileOutputStream3 = new FileOutputStream(aVar.f9287a);
                                                            } else {
                                                                Os.lseek(aVar.f9288b, 0L, OsConstants.SEEK_SET);
                                                                fileOutputStream3 = new FileOutputStream(aVar.f9288b);
                                                            }
                                                            fileOutputStream2 = fileOutputStream3;
                                                            X0.b.e(fileInputStream2, fileOutputStream2);
                                                            X0.b.b(fileInputStream2);
                                                            X0.b.b(fileOutputStream2);
                                                            throw new IOException("Failed to save new file", e);
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            closeable = fileInputStream2;
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            closeable = fileInputStream2;
                                                            X0.b.b(closeable);
                                                            X0.b.b(fileOutputStream2);
                                                            throw th;
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable = bufferedInputStream;
                                            X0.b.b(closeable);
                                            X0.b.b(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e14) {
                                        e = e14;
                                        obj = null;
                                        closeable = fileInputStream3;
                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                        if (aVar.f9287a != null) {
                                            fileOutputStream3 = new FileOutputStream(aVar.f9287a);
                                        } else {
                                            Os.lseek(aVar.f9288b, 0L, OsConstants.SEEK_SET);
                                            fileOutputStream3 = new FileOutputStream(aVar.f9288b);
                                        }
                                        fileOutputStream2 = fileOutputStream3;
                                        X0.b.e(fileInputStream2, fileOutputStream2);
                                        X0.b.b(fileInputStream2);
                                        X0.b.b(fileOutputStream2);
                                        throw new IOException("Failed to save new file", e);
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    fileOutputStream2 = null;
                                    obj = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                X0.b.b(closeable);
                                X0.b.b(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e16) {
                            e = e16;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e17) {
                    e = e17;
                    closeable = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        X0.b.b(closeable);
                        X0.b.b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = fileInputStream;
                    X0.b.b(closeable);
                    X0.b.b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e19) {
            e = e19;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [long] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.location.Location] */
    public final String toString() {
        double[] dArr;
        double d10;
        double dH;
        long time;
        ?? r10;
        ?? r11;
        long time2;
        ?? r12;
        byte b10;
        double d11;
        long time3;
        Locale locale = Locale.ENGLISH;
        X0.a aVar = this.f6081a;
        Integer numValueOf = Integer.valueOf(aVar.d(0, "ImageWidth"));
        Integer numValueOf2 = Integer.valueOf(aVar.d(0, "ImageLength"));
        Integer numValueOf3 = Integer.valueOf(d());
        int iD = aVar.d(0, "Orientation");
        ?? ValueOf = Boolean.valueOf(iD == 4 || iD == 5 || iD == 7);
        Boolean boolValueOf = Boolean.valueOf(aVar.d(0, "Orientation") == 2);
        String strC = aVar.c("GPSProcessingMethod");
        String strC2 = aVar.c("GPSLatitude");
        String strC3 = aVar.c("GPSLatitudeRef");
        String strC4 = aVar.c("GPSLongitude");
        String strC5 = aVar.c("GPSLongitudeRef");
        if (strC2 == null || strC3 == null || strC4 == null || strC5 == null) {
            dArr = null;
        } else {
            try {
                dArr = new double[]{X0.a.b(strC2, strC3), X0.a.b(strC4, strC5)};
            } catch (IllegalArgumentException unused) {
                StringBuilder sbM = B.l.m("latValue=", strC2, ", latRef=", strC3, ", lngValue=");
                sbM.append(strC4);
                sbM.append(", lngRef=");
                sbM.append(strC5);
                Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(sbM.toString()));
                dArr = null;
            }
        }
        X0.a.d dVarE = aVar.e("GPSAltitude");
        double dH2 = -1.0d;
        if (dVarE != null) {
            try {
                dH2 = dVarE.h(aVar.f9294h);
            } catch (NumberFormatException unused2) {
            }
        }
        int iD2 = aVar.d(-1, "GPSAltitudeRef");
        if (dH2 < 0.0d || iD2 < 0) {
            d10 = 0.0d;
        } else {
            d10 = dH2 * ((double) (iD2 == 1 ? -1 : 1));
        }
        X0.a.d dVarE2 = aVar.e("GPSSpeed");
        if (dVarE2 == null) {
            dH = 0.0d;
        } else {
            try {
                dH = dVarE2.h(aVar.f9294h);
            } catch (NumberFormatException unused3) {
                dH = 0.0d;
            }
        }
        String strC6 = aVar.c("GPSSpeedRef");
        if (strC6 == null) {
            strC6 = "K";
        }
        String strC7 = aVar.c("GPSDateStamp");
        String strC8 = aVar.c("GPSTimeStamp");
        c cVar = f6078d;
        long j10 = -1;
        if (strC7 == null && strC8 == null) {
            r10 = ValueOf;
            r11 = -1;
        } else {
            try {
                if (strC8 == null) {
                    time2 = f6076b.get().parse(strC7).getTime();
                } else if (strC7 == null) {
                    time2 = f6077c.get().parse(strC8).getTime();
                } else {
                    String strL = Dc.a.l(strC7, " ", strC8);
                    if (strL == null) {
                        time = -1;
                    } else {
                        try {
                            time = cVar.get().parse(strL).getTime();
                        } catch (ParseException unused4) {
                            time = -1;
                        }
                    }
                    r10 = ValueOf;
                    r11 = time;
                }
                r10 = ValueOf;
                ValueOf = time2;
                r11 = ValueOf;
            } catch (ParseException unused5) {
                r10 = ValueOf;
                r11 = -1;
            }
        }
        if (dArr == null) {
            r12 = 0;
        } else {
            if (strC == null) {
                strC = "f";
            }
            ?? location = new Location(strC);
            location.setLatitude(dArr[0]);
            location.setLongitude(dArr[1]);
            if (d10 != 0.0d) {
                location.setAltitude(d10);
            }
            if (dH != 0.0d) {
                int iHashCode = strC6.hashCode();
                if (iHashCode != 75) {
                    if (iHashCode != 77) {
                        if (iHashCode == 78 && strC6.equals("N")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (strC6.equals("M")) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                } else if (strC6.equals("K")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
                if (b10 != 0) {
                    d11 = b10 != 1 ? new g(dH * 0.621371d).f6082a : new g(dH * 1.15078d).f6082a;
                } else {
                    d11 = new g(dH).f6082a;
                }
                location.setSpeed((float) (d11 / 2.23694d));
            }
            if (r11 != -1) {
                location.setTime(r11);
            }
            r12 = location;
        }
        String strC9 = aVar.c("DateTimeOriginal");
        if (strC9 == null) {
            time3 = -1;
        } else {
            try {
                time3 = cVar.get().parse(strC9).getTime();
            } catch (ParseException unused6) {
                time3 = -1;
            }
        }
        if (time3 != -1) {
            String strC10 = aVar.c("SubSecTimeOriginal");
            if (strC10 != null) {
                try {
                    long j11 = Long.parseLong(strC10);
                    while (j11 > 1000) {
                        j11 /= 10;
                    }
                    time3 += j11;
                } catch (NumberFormatException unused7) {
                }
            }
            j10 = time3;
        }
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", numValueOf, numValueOf2, numValueOf3, r10, boolValueOf, r12, Long.valueOf(j10), aVar.c("ImageDescription"));
    }
}
