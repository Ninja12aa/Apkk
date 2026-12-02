package com.drew.metadata.photoshop;

import com.drew.lang.ByteArrayReader;
import com.drew.lang.Charsets;
import com.drew.metadata.TagDescriptor;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.Typography;

/* loaded from: classes.dex */
public class PhotoshopDescriptor extends TagDescriptor<PhotoshopDirectory> {
    public PhotoshopDescriptor(PhotoshopDirectory photoshopDirectory) {
        super(photoshopDirectory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int i) {
        if (i != 1002) {
            if (i == 1005) {
                return getResolutionInfoDescription();
            }
            if (i == 1028) {
                return getBinaryDataString(i);
            }
            if (i != 1030) {
                if (i != 1044 && i != 1054) {
                    if (i == 1057) {
                        return getVersionDescription();
                    }
                    if (i == 1062) {
                        return getPrintScaleDescription();
                    }
                    if (i == 1064) {
                        return getPixelAspectRatioString();
                    }
                    if (i == 2999) {
                        return getClippingPathNameString(i);
                    }
                    if (i != 1049) {
                        if (i != 1050) {
                            switch (i) {
                                case PhotoshopDirectory.TAG_THUMBNAIL_OLD /* 1033 */:
                                case PhotoshopDirectory.TAG_THUMBNAIL /* 1036 */:
                                    return getThumbnailDescription(i);
                                case PhotoshopDirectory.TAG_COPYRIGHT /* 1034 */:
                                    return getBooleanString(i);
                                case PhotoshopDirectory.TAG_URL /* 1035 */:
                                    break;
                                case 1037:
                                    break;
                                default:
                                    if (i >= 2000 && i <= 2998) {
                                        return getPathString(i);
                                    }
                                    return super.getDescription(i);
                            }
                        } else {
                            return getSlicesDescription();
                        }
                    }
                }
                return get32BitNumberString(i);
            }
            return getJpegQualityString();
        }
        return getSimpleString(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getJpegQualityString() {
        String str;
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(1030);
            if (byteArray == null) {
                return ((PhotoshopDirectory) this._directory).getString(1030);
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            int uInt16 = byteArrayReader.getUInt16(0);
            int uInt162 = byteArrayReader.getUInt16(2);
            int uInt163 = byteArrayReader.getUInt16(4);
            int i = (uInt16 > 65535 || uInt16 < 65533) ? uInt16 <= 8 ? uInt16 + 4 : uInt16 : uInt16 - 65532;
            switch (uInt16) {
                case 0:
                    str = "Low";
                    break;
                case 1:
                case 2:
                case 3:
                    str = "Medium";
                    break;
                case 4:
                case 5:
                    str = "High";
                    break;
                case 6:
                case 7:
                case 8:
                    str = "Maximum";
                    break;
                default:
                    switch (uInt16) {
                        case 65533:
                        case 65534:
                        case 65535:
                            break;
                        default:
                            str = "Unknown";
                            break;
                    }
            }
            return String.format("%d (%s), %s format, %s scans", Integer.valueOf(i), str, uInt162 != 0 ? uInt162 != 1 ? uInt162 != 257 ? String.format("Unknown 0x%04X", Integer.valueOf(uInt162)) : "Progressive" : "Optimised" : "Standard", (uInt163 < 1 || uInt163 > 3) ? String.format("Unknown 0x%04X", Integer.valueOf(uInt163)) : String.format("%d", Integer.valueOf(uInt163 + 2)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getPixelAspectRatioString() {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_PIXEL_ASPECT_RATIO);
            if (byteArray == null) {
                return null;
            }
            return Double.toString(new ByteArrayReader(byteArray).getDouble64(4));
        } catch (Exception unused) {
            return null;
        }
    }

    public String getPrintScaleDescription() {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_PRINT_SCALE);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            int int32 = byteArrayReader.getInt32(0);
            float float32 = byteArrayReader.getFloat32(2);
            float float322 = byteArrayReader.getFloat32(6);
            float float323 = byteArrayReader.getFloat32(10);
            if (int32 != 0) {
                return int32 != 1 ? int32 != 2 ? String.format("Unknown %04X, X:%s Y:%s, Scale:%s", Integer.valueOf(int32), Float.valueOf(float32), Float.valueOf(float322), Float.valueOf(float323)) : String.format("User defined, X:%s Y:%s, Scale:%s", Float.valueOf(float32), Float.valueOf(float322), Float.valueOf(float323)) : "Size to fit";
            }
            return "Centered, Scale " + float323;
        } catch (Exception unused) {
            return null;
        }
    }

    public String getResolutionInfoDescription() {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_RESOLUTION_INFO);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            float s15Fixed16 = byteArrayReader.getS15Fixed16(0);
            float s15Fixed162 = byteArrayReader.getS15Fixed16(8);
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            return decimalFormat.format(s15Fixed16) + "x" + decimalFormat.format(s15Fixed162) + " DPI";
        } catch (Exception unused) {
            return null;
        }
    }

    public String getVersionDescription() {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_VERSION);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            int int32 = byteArrayReader.getInt32(0);
            int int322 = byteArrayReader.getInt32(5) * 2;
            String string = byteArrayReader.getString(9, int322, "UTF-16");
            int i = 9 + int322;
            int int323 = byteArrayReader.getInt32(i);
            int i2 = i + 4;
            int i3 = int323 * 2;
            return String.format("%d (%s, %s) %d", Integer.valueOf(int32), string, byteArrayReader.getString(i2, i3, "UTF-16"), Integer.valueOf(byteArrayReader.getInt32(i2 + i3)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getSlicesDescription() {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_SLICES);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            int int32 = byteArrayReader.getInt32(20) * 2;
            return String.format("%s (%d,%d,%d,%d) %d Slices", byteArrayReader.getString(24, int32, "UTF-16"), Integer.valueOf(byteArrayReader.getInt32(4)), Integer.valueOf(byteArrayReader.getInt32(8)), Integer.valueOf(byteArrayReader.getInt32(12)), Integer.valueOf(byteArrayReader.getInt32(16)), Integer.valueOf(byteArrayReader.getInt32(int32 + 24)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getThumbnailDescription(int i) {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            int int32 = byteArrayReader.getInt32(0);
            int int322 = byteArrayReader.getInt32(4);
            int int323 = byteArrayReader.getInt32(8);
            int int324 = byteArrayReader.getInt32(16);
            int int325 = byteArrayReader.getInt32(20);
            int int326 = byteArrayReader.getInt32(24);
            Object[] objArr = new Object[6];
            objArr[0] = int32 == 1 ? "JpegRGB" : "RawRGB";
            objArr[1] = Integer.valueOf(int322);
            objArr[2] = Integer.valueOf(int323);
            objArr[3] = Integer.valueOf(int324);
            objArr[4] = Integer.valueOf(int326);
            objArr[5] = Integer.valueOf(int325);
            return String.format("%s, %dx%d, Decomp %d bytes, %d bpp, %d bytes", objArr);
        } catch (IOException unused) {
            return null;
        }
    }

    private String getBooleanString(int i) {
        byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
        if (byteArray == null || byteArray.length == 0) {
            return null;
        }
        return byteArray[0] == 0 ? "No" : "Yes";
    }

    private String get32BitNumberString(int i) {
        byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
        if (byteArray == null) {
            return null;
        }
        try {
            return String.format("%d", Integer.valueOf(new ByteArrayReader(byteArray).getInt32(0)));
        } catch (IOException unused) {
            return null;
        }
    }

    private String getSimpleString(int i) {
        byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
        if (byteArray == null) {
            return null;
        }
        return new String(byteArray);
    }

    private String getBinaryDataString(int i) {
        byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
        if (byteArray == null) {
            return null;
        }
        return String.format("%d bytes binary data", Integer.valueOf(byteArray.length));
    }

    public String getClippingPathNameString(int i) {
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader = new ByteArrayReader(byteArray);
            return new String(byteArrayReader.getBytes(1, byteArrayReader.getByte(0)), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    public String getPathString(int i) {
        String str;
        String str2;
        int i2;
        int i3;
        Knot knot;
        ByteArrayReader byteArrayReader;
        Subpath subpath;
        Knot knot2;
        String str3 = ")";
        String str4 = ",";
        try {
            byte[] byteArray = ((PhotoshopDirectory) this._directory).getByteArray(i);
            if (byteArray == null) {
                return null;
            }
            ByteArrayReader byteArrayReader2 = new ByteArrayReader(byteArray);
            short s = 1;
            int length = ((int) ((byteArrayReader2.getLength() - byteArrayReader2.getByte(((int) byteArrayReader2.getLength()) - 1)) - 1)) / 26;
            Subpath subpath2 = new Subpath();
            Subpath subpath3 = new Subpath();
            ArrayList arrayList = new ArrayList();
            String str5 = null;
            int i4 = 0;
            while (i4 < length) {
                int i5 = i4 * 26;
                try {
                    short int16 = byteArrayReader2.getInt16(i5);
                    if (int16 != 0) {
                        i3 = i4;
                        if (int16 == s || int16 == 2) {
                            str = str3;
                            str2 = str4;
                            i2 = length;
                            ByteArrayReader byteArrayReader3 = byteArrayReader2;
                            Subpath subpath4 = subpath2;
                            if (int16 == 1) {
                                knot = new Knot("Linked");
                            } else {
                                knot = new Knot("Unlinked");
                            }
                            int i6 = 0;
                            while (i6 < 6) {
                                int i7 = i6 * 4;
                                knot.setPoint(i6, r6.getInt8(i7 + 2 + i5) + (r6.getInt24((i7 + 3) + i5) / Math.pow(2.0d, 24.0d)));
                                i6++;
                                i5 = i5;
                                byteArrayReader3 = byteArrayReader3;
                            }
                            byteArrayReader2 = byteArrayReader3;
                            subpath2 = subpath4;
                            subpath2.add(knot);
                        } else {
                            if (int16 == 3) {
                                str = str3;
                                str2 = str4;
                                i2 = length;
                                byteArrayReader = byteArrayReader2;
                                subpath = subpath2;
                                if (subpath3.size() != 0) {
                                    arrayList.add(subpath3);
                                }
                                subpath3 = new Subpath("Open Subpath");
                            } else {
                                short s2 = 4;
                                if (int16 != 4) {
                                    if (int16 != 5) {
                                        if (int16 == 8) {
                                            str5 = byteArrayReader2.getInt16(i5 + 2) == 1 ? "with all pixels" : "without all pixels";
                                        }
                                        str = str3;
                                        str2 = str4;
                                        i2 = length;
                                    } else {
                                        s2 = 4;
                                    }
                                }
                                if (int16 == s2) {
                                    knot2 = new Knot("Linked");
                                } else {
                                    knot2 = new Knot("Unlinked");
                                }
                                int i8 = 0;
                                while (i8 < 6) {
                                    int i9 = i8 * 4;
                                    knot2.setPoint(i8, byteArrayReader2.getInt8(i9 + 2 + i5) + (byteArrayReader2.getInt24((i9 + 3) + i5) / Math.pow(2.0d, 24.0d)));
                                    i8++;
                                    length = length;
                                    str3 = str3;
                                    str4 = str4;
                                    byteArrayReader2 = byteArrayReader2;
                                    subpath2 = subpath2;
                                }
                                str = str3;
                                str2 = str4;
                                i2 = length;
                                byteArrayReader = byteArrayReader2;
                                subpath = subpath2;
                                subpath3.add(knot2);
                            }
                            byteArrayReader2 = byteArrayReader;
                            subpath2 = subpath;
                        }
                    } else {
                        str = str3;
                        str2 = str4;
                        i2 = length;
                        i3 = i4;
                        if (subpath2.size() != 0) {
                            arrayList.add(subpath2);
                        }
                        subpath2 = new Subpath("Closed Subpath");
                    }
                    i4 = i3 + 1;
                    length = i2;
                    str3 = str;
                    str4 = str2;
                    s = 1;
                } catch (Exception unused) {
                    return null;
                }
            }
            String str6 = str3;
            String str7 = str4;
            if (subpath2.size() != 0) {
                arrayList.add(subpath2);
            }
            if (subpath3.size() != 0) {
                arrayList.add(subpath3);
            }
            byte b = byteArrayReader2.getByte(((int) byteArrayReader2.getLength()) - 1);
            String string = byteArrayReader2.getString((((int) byteArrayReader2.getLength()) - b) - 1, b, Charsets.ASCII);
            StringBuilder sb = new StringBuilder();
            sb.append(Typography.quote);
            sb.append(string);
            sb.append(Typography.quote);
            sb.append(" having ");
            if (str5 != null) {
                sb.append("initial fill rule \"");
                sb.append(str5);
                sb.append("\" and ");
            }
            sb.append(arrayList.size());
            sb.append(arrayList.size() == 1 ? " subpath:" : " subpaths:");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Subpath subpath5 = (Subpath) it.next();
                sb.append("\n- ");
                sb.append(subpath5.getType());
                sb.append(" with ");
                sb.append(arrayList.size());
                sb.append(arrayList.size() == 1 ? " knot:" : " knots:");
                for (Knot knot3 : subpath5.getKnots()) {
                    sb.append("\n  - ");
                    sb.append(knot3.getType());
                    sb.append(" (");
                    sb.append(knot3.getPoint(0));
                    String str8 = str7;
                    sb.append(str8);
                    sb.append(knot3.getPoint(1));
                    String str9 = str6;
                    sb.append(str9);
                    sb.append(" (");
                    sb.append(knot3.getPoint(2));
                    sb.append(str8);
                    sb.append(knot3.getPoint(3));
                    sb.append(str9);
                    sb.append(" (");
                    sb.append(knot3.getPoint(4));
                    sb.append(str8);
                    sb.append(knot3.getPoint(5));
                    sb.append(str9);
                    str7 = str8;
                    str6 = str9;
                }
            }
            return sb.toString();
        } catch (Exception unused2) {
            return null;
        }
    }
}
