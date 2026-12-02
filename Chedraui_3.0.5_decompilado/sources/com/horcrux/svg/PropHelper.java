package com.horcrux.svg;

import com.drew.metadata.exif.makernotes.NikonType2MakernoteDirectory;
import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.SVGLength;

/* loaded from: classes2.dex */
class PropHelper {
    private static final int inputMatrixDataSize = 6;

    PropHelper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toMatrixData(ReadableArray value, float[] sRawMatrix, float mScale) {
        int size = value.size();
        if (size != 6) {
            return size;
        }
        sRawMatrix[0] = (float) value.getDouble(0);
        sRawMatrix[1] = (float) value.getDouble(2);
        sRawMatrix[2] = ((float) value.getDouble(4)) * mScale;
        sRawMatrix[3] = (float) value.getDouble(1);
        sRawMatrix[4] = (float) value.getDouble(3);
        sRawMatrix[5] = ((float) value.getDouble(5)) * mScale;
        return 6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double fromRelative(String length, double relative, double scale, double fontSize) {
        double doubleValue;
        String trim = length.trim();
        int length2 = trim.length();
        int i = length2 - 1;
        if (length2 == 0 || trim.equals("normal")) {
            return 0.0d;
        }
        if (trim.codePointAt(i) == 37) {
            return (Double.valueOf(trim.substring(0, i)).doubleValue() / 100.0d) * relative;
        }
        int i2 = length2 - 2;
        if (i2 > 0) {
            String substring = trim.substring(i2);
            substring.hashCode();
            char c = 65535;
            switch (substring.hashCode()) {
                case 3178:
                    if (substring.equals("cm")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (substring.equals("em")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3365:
                    if (substring.equals("in")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3488:
                    if (substring.equals("mm")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3571:
                    if (substring.equals("pc")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3588:
                    if (substring.equals("pt")) {
                        c = 5;
                        break;
                    }
                    break;
                case NikonType2MakernoteDirectory.TAG_UNKNOWN_53 /* 3592 */:
                    if (substring.equals("px")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    fontSize = 35.43307d;
                    length2 = i2;
                    break;
                case 1:
                    length2 = i2;
                    break;
                case 2:
                    fontSize = 90.0d;
                    length2 = i2;
                    break;
                case 3:
                    fontSize = 3.543307d;
                    length2 = i2;
                    break;
                case 4:
                    fontSize = 15.0d;
                    length2 = i2;
                    break;
                case 5:
                    fontSize = 1.25d;
                    length2 = i2;
                    break;
                case 6:
                    length2 = i2;
                    fontSize = 1.0d;
                    break;
                default:
                    fontSize = 1.0d;
                    break;
            }
            doubleValue = Double.valueOf(trim.substring(0, length2)).doubleValue() * fontSize;
        } else {
            doubleValue = Double.valueOf(trim).doubleValue();
        }
        return doubleValue * scale;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double fromRelative(SVGLength length, double relative, double offset, double scale, double fontSize) {
        double d;
        if (length == null) {
            return offset;
        }
        SVGLength.UnitType unitType = length.unit;
        double d2 = length.value;
        switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$SVGLength$UnitType[unitType.ordinal()]) {
            case 1:
            case 2:
                fontSize = 1.0d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 3:
                d = (d2 / 100.0d) * relative;
                break;
            case 4:
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 5:
                fontSize /= 2.0d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 6:
                fontSize = 35.43307d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 7:
                fontSize = 3.543307d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 8:
                fontSize = 90.0d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 9:
                fontSize = 1.25d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            case 10:
                fontSize = 15.0d;
                d2 *= fontSize;
                d = d2 * scale;
                break;
            default:
                d = d2 * scale;
                break;
        }
        return d + offset;
    }

    /* renamed from: com.horcrux.svg.PropHelper$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$SVGLength$UnitType;

        static {
            int[] iArr = new int[SVGLength.UnitType.values().length];
            $SwitchMap$com$horcrux$svg$SVGLength$UnitType = iArr;
            try {
                iArr[SVGLength.UnitType.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PERCENTAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.EMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.EXS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.CM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.MM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }
}
