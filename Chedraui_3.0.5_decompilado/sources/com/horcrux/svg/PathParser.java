package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* loaded from: classes2.dex */
class PathParser {
    static ArrayList<PathElement> elements;
    private static int i;
    private static int l;
    private static Path mPath;
    private static boolean mPenDown;
    private static float mPenDownX;
    private static float mPenDownY;
    private static float mPenX;
    private static float mPenY;
    private static float mPivotX;
    private static float mPivotY;
    static float mScale;
    private static String s;

    private static boolean is_cmd(char c) {
        switch (c) {
            case 'A':
            case 'C':
            case 'H':
            case 'L':
            case 'M':
            case 'Q':
            case 'S':
            case 'T':
            case 'V':
            case 'Z':
            case 'a':
            case 'c':
            case 'h':
            case 'l':
            case 'm':
            case 'q':
            case 's':
            case 't':
            case 'v':
            case 'z':
                return true;
            default:
                return false;
        }
    }

    private static boolean is_number_start(char c) {
        return (c >= '0' && c <= '9') || c == '.' || c == '-' || c == '+';
    }

    PathParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x020b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x002f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Path parse(String d) {
        boolean z;
        elements = new ArrayList<>();
        Path path = new Path();
        mPath = path;
        if (d == null) {
            return path;
        }
        l = d.length();
        s = d;
        i = 0;
        mPenX = 0.0f;
        mPenY = 0.0f;
        mPivotX = 0.0f;
        mPivotY = 0.0f;
        mPenDownX = 0.0f;
        mPenDownY = 0.0f;
        mPenDown = false;
        char c = ' ';
        while (i < l) {
            skip_spaces();
            int i2 = i;
            if (i2 < l) {
                boolean z2 = c != ' ';
                char charAt = s.charAt(i2);
                if (!z2 && charAt != 'M' && charAt != 'm') {
                    throw new Error(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(i), s));
                }
                if (is_cmd(charAt)) {
                    i++;
                    c = charAt;
                } else {
                    if (!is_number_start(charAt) || !z2) {
                        throw new Error(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(i), s));
                    }
                    if (c == 'Z' || c == 'z') {
                        throw new Error(String.format("Unexpected number after 'z' (s=%s)", s));
                    }
                    if (c == 'M' || c == 'm') {
                        c = is_absolute(c) ? 'L' : 'l';
                        z = true;
                        boolean is_absolute = is_absolute(c);
                        switch (c) {
                            case 'A':
                                arcTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                                break;
                            case 'C':
                                curveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 'H':
                                lineTo(parse_list_number(), mPenY);
                                break;
                            case 'L':
                                lineTo(parse_list_number(), parse_list_number());
                                break;
                            case 'M':
                                moveTo(parse_list_number(), parse_list_number());
                                break;
                            case 'Q':
                                quadraticBezierCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 'S':
                                smoothCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 'T':
                                smoothQuadraticBezierCurveTo(parse_list_number(), parse_list_number());
                                break;
                            case 'V':
                                lineTo(mPenX, parse_list_number());
                                break;
                            case 'Z':
                            case 'z':
                                close();
                                break;
                            case 'a':
                                arc(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                                break;
                            case 'c':
                                curve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 'h':
                                line(parse_list_number(), 0.0f);
                                break;
                            case 'l':
                                line(parse_list_number(), parse_list_number());
                                break;
                            case 'm':
                                move(parse_list_number(), parse_list_number());
                                break;
                            case 'q':
                                quadraticBezierCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 's':
                                smoothCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                                break;
                            case 't':
                                smoothQuadraticBezierCurve(parse_list_number(), parse_list_number());
                                break;
                            case 'v':
                                line(0.0f, parse_list_number());
                                break;
                            default:
                                throw new Error(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c), s));
                        }
                        if (z) {
                            c = is_absolute ? 'M' : 'm';
                        }
                    }
                }
                z = false;
                boolean is_absolute2 = is_absolute(c);
                switch (c) {
                    case 'A':
                        break;
                    case 'C':
                        break;
                    case 'H':
                        break;
                    case 'L':
                        break;
                    case 'M':
                        break;
                    case 'Q':
                        break;
                    case 'S':
                        break;
                    case 'T':
                        break;
                    case 'V':
                        break;
                    case 'Z':
                    case 'z':
                        break;
                    case 'a':
                        break;
                    case 'c':
                        break;
                    case 'h':
                        break;
                    case 'l':
                        break;
                    case 'm':
                        break;
                    case 'q':
                        break;
                    case 's':
                        break;
                    case 't':
                        break;
                    case 'v':
                        break;
                }
                if (z) {
                }
            } else {
                return mPath;
            }
        }
        return mPath;
    }

    private static void move(float x, float y) {
        moveTo(x + mPenX, y + mPenY);
    }

    private static void moveTo(float x, float y) {
        mPenX = x;
        mPivotX = x;
        mPenDownX = x;
        mPenY = y;
        mPivotY = y;
        mPenDownY = y;
        Path path = mPath;
        float f = mScale;
        path.moveTo(x * f, f * y);
        elements.add(new PathElement(ElementType.kCGPathElementMoveToPoint, new Point[]{new Point(x, y)}));
    }

    private static void line(float x, float y) {
        lineTo(x + mPenX, y + mPenY);
    }

    private static void lineTo(float x, float y) {
        setPenDown();
        mPenX = x;
        mPivotX = x;
        mPenY = y;
        mPivotY = y;
        Path path = mPath;
        float f = mScale;
        path.lineTo(x * f, f * y);
        elements.add(new PathElement(ElementType.kCGPathElementAddLineToPoint, new Point[]{new Point(x, y)}));
    }

    private static void curve(float c1x, float c1y, float c2x, float c2y, float ex, float ey) {
        float f = mPenX;
        float f2 = mPenY;
        curveTo(c1x + f, c1y + f2, c2x + f, c2y + f2, ex + f, ey + f2);
    }

    private static void curveTo(float c1x, float c1y, float c2x, float c2y, float ex, float ey) {
        mPivotX = c2x;
        mPivotY = c2y;
        cubicTo(c1x, c1y, c2x, c2y, ex, ey);
    }

    private static void cubicTo(float c1x, float c1y, float c2x, float c2y, float ex, float ey) {
        setPenDown();
        mPenX = ex;
        mPenY = ey;
        Path path = mPath;
        float f = mScale;
        path.cubicTo(c1x * f, c1y * f, c2x * f, c2y * f, ex * f, ey * f);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(c1x, c1y), new Point(c2x, c2y), new Point(ex, ey)}));
    }

    private static void smoothCurve(float c1x, float c1y, float ex, float ey) {
        float f = mPenX;
        float f2 = mPenY;
        smoothCurveTo(c1x + f, c1y + f2, ex + f, ey + f2);
    }

    private static void smoothCurveTo(float c1x, float c1y, float ex, float ey) {
        float f = (mPenX * 2.0f) - mPivotX;
        float f2 = (mPenY * 2.0f) - mPivotY;
        mPivotX = c1x;
        mPivotY = c1y;
        cubicTo(f, f2, c1x, c1y, ex, ey);
    }

    private static void quadraticBezierCurve(float c1x, float c1y, float c2x, float c2y) {
        float f = mPenX;
        float f2 = mPenY;
        quadraticBezierCurveTo(c1x + f, c1y + f2, c2x + f, c2y + f2);
    }

    private static void quadraticBezierCurveTo(float c1x, float c1y, float c2x, float c2y) {
        mPivotX = c1x;
        mPivotY = c1y;
        float f = c1x * 2.0f;
        float f2 = c1y * 2.0f;
        cubicTo((mPenX + f) / 3.0f, (mPenY + f2) / 3.0f, (c2x + f) / 3.0f, (c2y + f2) / 3.0f, c2x, c2y);
    }

    private static void smoothQuadraticBezierCurve(float c1x, float c1y) {
        smoothQuadraticBezierCurveTo(c1x + mPenX, c1y + mPenY);
    }

    private static void smoothQuadraticBezierCurveTo(float c1x, float c1y) {
        quadraticBezierCurveTo((mPenX * 2.0f) - mPivotX, (mPenY * 2.0f) - mPivotY, c1x, c1y);
    }

    private static void arc(float rx, float ry, float rotation, boolean outer, boolean clockwise, float x, float y) {
        arcTo(rx, ry, rotation, outer, clockwise, x + mPenX, y + mPenY);
    }

    private static void arcTo(float rx, float ry, float rotation, boolean outer, boolean clockwise, float x, float y) {
        float f;
        float f2;
        float f3;
        float f4 = mPenX;
        float f5 = mPenY;
        float abs = Math.abs(ry == 0.0f ? rx == 0.0f ? y - f5 : rx : ry);
        float abs2 = Math.abs(rx == 0.0f ? x - f4 : rx);
        if (abs2 == 0.0f || abs == 0.0f || (x == f4 && y == f5)) {
            lineTo(x, y);
            return;
        }
        float radians = (float) Math.toRadians(rotation);
        double d = radians;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f6 = x - f4;
        float f7 = y - f5;
        float f8 = ((cos * f6) / 2.0f) + ((sin * f7) / 2.0f);
        float f9 = -sin;
        float f10 = ((f9 * f6) / 2.0f) + ((cos * f7) / 2.0f);
        float f11 = abs2 * abs2;
        float f12 = f11 * abs * abs;
        float f13 = (f12 - ((f11 * f10) * f10)) - (((abs * abs) * f8) * f8);
        if (f13 < 0.0f) {
            float f14 = 1.0f - (f13 / f12);
            f = f9;
            float sqrt = (float) Math.sqrt(f14);
            abs2 *= sqrt;
            abs *= sqrt;
            f2 = f6 / 2.0f;
            f3 = f7 / 2.0f;
        } else {
            f = f9;
            float sqrt2 = (float) Math.sqrt(f13 / (r16 + r18));
            if (outer == clockwise) {
                sqrt2 = -sqrt2;
            }
            float f15 = (((-sqrt2) * f10) * abs2) / abs;
            float f16 = ((sqrt2 * f8) * abs) / abs2;
            float f17 = ((cos * f15) - (sin * f16)) + (f6 / 2.0f);
            float f18 = (f7 / 2.0f) + (f15 * sin) + (f16 * cos);
            f2 = f17;
            f3 = f18;
        }
        float f19 = cos / abs2;
        float f20 = sin / abs2;
        float f21 = f / abs;
        float f22 = cos / abs;
        float f23 = -f2;
        float f24 = -f3;
        float f25 = abs;
        float f26 = abs2;
        float atan2 = (float) Math.atan2((f21 * f23) + (f22 * f24), (f23 * f19) + (f24 * f20));
        float f27 = f6 - f2;
        float f28 = f7 - f3;
        float atan22 = (float) Math.atan2((f21 * f27) + (f22 * f28), (f19 * f27) + (f20 * f28));
        float f29 = f2 + f4;
        float f30 = f3 + f5;
        float f31 = f6 + f4;
        float f32 = f7 + f5;
        setPenDown();
        mPivotX = f31;
        mPenX = f31;
        mPivotY = f32;
        mPenY = f32;
        if (f26 != f25 || radians != 0.0f) {
            arcToBezier(f29, f30, f26, f25, atan2, atan22, clockwise, radians);
            return;
        }
        float degrees = (float) Math.toDegrees(atan2);
        float abs3 = Math.abs((degrees - ((float) Math.toDegrees(atan22))) % 360.0f);
        if (!outer ? abs3 > 180.0f : abs3 < 180.0f) {
            abs3 = 360.0f - abs3;
        }
        if (!clockwise) {
            abs3 = -abs3;
        }
        float f33 = mScale;
        mPath.arcTo(new RectF((f29 - f26) * f33, (f30 - f26) * f33, (f29 + f26) * f33, (f30 + f26) * f33), degrees, abs3);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f31, f32)}));
    }

    private static void close() {
        if (mPenDown) {
            mPenX = mPenDownX;
            mPenY = mPenDownY;
            mPenDown = false;
            mPath.close();
            elements.add(new PathElement(ElementType.kCGPathElementCloseSubpath, new Point[]{new Point(mPenX, mPenY)}));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0068 A[LOOP:0: B:7:0x0066->B:8:0x0068, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void arcToBezier(float cx, float cy, float rx, float ry, float sa, float ea, boolean clockwise, float rad) {
        double d;
        int ceil;
        int i2;
        float f = sa;
        double d2 = rad;
        float cos = (float) Math.cos(d2);
        float sin = (float) Math.sin(d2);
        float f2 = cos * rx;
        float f3 = (-sin) * ry;
        float f4 = sin * rx;
        float f5 = cos * ry;
        float f6 = ea - f;
        if (f6 >= 0.0f || !clockwise) {
            if (f6 > 0.0f && !clockwise) {
                d = f6 - 6.283185307179586d;
            }
            ceil = (int) Math.ceil(Math.abs(round(f6 / 1.5707963267948966d)));
            float f7 = f6 / ceil;
            float tan = (float) (Math.tan(f7 / 4.0f) * 1.3333333333333333d);
            double d3 = f;
            float cos2 = (float) Math.cos(d3);
            float sin2 = (float) Math.sin(d3);
            i2 = 0;
            while (i2 < ceil) {
                float f8 = cos2 - (tan * sin2);
                float f9 = sin2 + (cos2 * tan);
                float f10 = f + f7;
                double d4 = f10;
                float cos3 = (float) Math.cos(d4);
                float sin3 = (float) Math.sin(d4);
                float f11 = (tan * sin3) + cos3;
                float f12 = sin3 - (tan * cos3);
                float f13 = cx + (f2 * f8) + (f3 * f9);
                float f14 = cy + (f8 * f4) + (f9 * f5);
                float f15 = cx + (f2 * f11) + (f3 * f12);
                float f16 = cy + (f11 * f4) + (f12 * f5);
                float f17 = cx + (f2 * cos3) + (f3 * sin3);
                float f18 = cy + (f4 * cos3) + (f5 * sin3);
                Path path = mPath;
                float f19 = mScale;
                path.cubicTo(f13 * f19, f14 * f19, f15 * f19, f16 * f19, f17 * f19, f18 * f19);
                elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f13, f14), new Point(f15, f16), new Point(f17, f18)}));
                i2++;
                f = f10;
                f7 = f7;
                f4 = f4;
                cos2 = cos3;
                f2 = f2;
                f5 = f5;
                f3 = f3;
                ceil = ceil;
                tan = tan;
                sin2 = sin3;
            }
        }
        d = f6 + 6.283185307179586d;
        f6 = (float) d;
        ceil = (int) Math.ceil(Math.abs(round(f6 / 1.5707963267948966d)));
        float f72 = f6 / ceil;
        float tan2 = (float) (Math.tan(f72 / 4.0f) * 1.3333333333333333d);
        double d32 = f;
        float cos22 = (float) Math.cos(d32);
        float sin22 = (float) Math.sin(d32);
        i2 = 0;
        while (i2 < ceil) {
        }
    }

    private static void setPenDown() {
        if (mPenDown) {
            return;
        }
        mPenDownX = mPenX;
        mPenDownY = mPenY;
        mPenDown = true;
    }

    private static double round(double val) {
        return Math.round(val * r0) / Math.pow(10.0d, 4.0d);
    }

    private static void skip_spaces() {
        while (true) {
            int i2 = i;
            if (i2 >= l || !Character.isWhitespace(s.charAt(i2))) {
                return;
            } else {
                i++;
            }
        }
    }

    private static boolean is_absolute(char c) {
        return Character.isUpperCase(c);
    }

    private static boolean parse_flag() {
        skip_spaces();
        char charAt = s.charAt(i);
        if (charAt == '0' || charAt == '1') {
            int i2 = i + 1;
            i = i2;
            if (i2 < l && s.charAt(i2) == ',') {
                i++;
            }
            skip_spaces();
            return charAt == '1';
        }
        throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(i), s));
    }

    private static float parse_list_number() {
        if (i == l) {
            throw new Error(String.format("Unexpected end (s=%s)", s));
        }
        float parse_number = parse_number();
        skip_spaces();
        parse_list_separator();
        return parse_number;
    }

    private static float parse_number() {
        char charAt;
        skip_spaces();
        int i2 = i;
        if (i2 == l) {
            throw new Error(String.format("Unexpected end (s=%s)", s));
        }
        char charAt2 = s.charAt(i2);
        if (charAt2 == '-' || charAt2 == '+') {
            int i3 = i + 1;
            i = i3;
            charAt2 = s.charAt(i3);
        }
        if (charAt2 >= '0' && charAt2 <= '9') {
            skip_digits();
            int i4 = i;
            if (i4 < l) {
                charAt2 = s.charAt(i4);
            }
        } else if (charAt2 != '.') {
            throw new Error(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(charAt2), Integer.valueOf(i), s));
        }
        if (charAt2 == '.') {
            i++;
            skip_digits();
            int i5 = i;
            if (i5 < l) {
                charAt2 = s.charAt(i5);
            }
        }
        if (charAt2 == 'e' || charAt2 == 'E') {
            int i6 = i;
            if (i6 + 1 < l && (charAt = s.charAt(i6 + 1)) != 'm' && charAt != 'x') {
                int i7 = i + 1;
                i = i7;
                char charAt3 = s.charAt(i7);
                if (charAt3 == '+' || charAt3 == '-') {
                    i++;
                    skip_digits();
                } else if (charAt3 >= '0' && charAt3 <= '9') {
                    skip_digits();
                } else {
                    throw new Error(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(charAt3), Integer.valueOf(i), s));
                }
            }
        }
        String substring = s.substring(i2, i);
        float parseFloat = Float.parseFloat(substring);
        if (Float.isInfinite(parseFloat) || Float.isNaN(parseFloat)) {
            throw new Error(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", substring, Integer.valueOf(i2), Integer.valueOf(i), s));
        }
        return parseFloat;
    }

    private static void parse_list_separator() {
        int i2 = i;
        if (i2 >= l || s.charAt(i2) != ',') {
            return;
        }
        i++;
    }

    private static void skip_digits() {
        while (true) {
            int i2 = i;
            if (i2 >= l || !Character.isDigit(s.charAt(i2))) {
                return;
            } else {
                i++;
            }
        }
    }
}
