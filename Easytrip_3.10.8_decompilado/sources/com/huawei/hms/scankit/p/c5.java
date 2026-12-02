package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Hashtable;
import java.util.Map;

/* compiled from: MultiFormatWriter.java */
/* loaded from: classes5.dex */
public final class c5 implements l8 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiFormatWriter.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.huawei.hms.scankit.p.l8
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<u2, ?> map) throws WriterException {
        l8 r2Var;
        switch (a.a[barcodeFormat.ordinal()]) {
            case 1:
                r2Var = new r2();
                break;
            case 2:
                r2Var = new t7();
                break;
            case 3:
                r2Var = new p2();
                break;
            case 4:
                r2Var = new m7();
                break;
            case 5:
                r2Var = new k6();
                break;
            case 6:
                r2Var = new u0();
                break;
            case 7:
                r2Var = new w0();
                break;
            case 8:
                r2Var = new s0();
                break;
            case 9:
                r2Var = new k4();
                break;
            case 10:
                r2Var = new u5();
                break;
            case 11:
                r2Var = new q0();
                break;
            case 12:
                r2Var = new j1();
                break;
            case 13:
                r2Var = new i();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return r2Var.a(str, barcodeFormat, i, i2, map);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:11|(5:(14:162|(1:164)(2:165|(1:183))|14|(8:16|(1:18)|19|(1:21)|22|(1:24)|25|(1:27)(1:28))|29|(1:31)(2:125|(1:127)(4:128|(1:130)(1:(1:133)(2:134|(1:136)(2:137|(1:139)(2:140|(1:142)(2:143|(1:145)(2:146|(1:148)(2:149|(1:151)(2:152|(1:154)(2:155|(1:157)(2:158|(1:160)(1:161)))))))))))|131|(6:41|42|43|(2:83|(1:85)(6:86|(4:88|(3:90|(2:92|93)(2:95|96)|94)|97|98)|99|100|(3:106|(1:108)(1:110)|109)|111))(4:48|49|50|(1:52)(4:53|(4:55|(3:57|(2:68|(2:70|71)(2:72|73))(2:65|66)|67)|74|75)|76|77))|(1:79)(1:81)|80)(2:38|39)))|32|(1:34)|41|42|43|(0)|83|(0)(0))|43|(0)|83|(0)(0))|13|14|(0)|29|(0)(0)|32|(0)|41|42) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a3, code lost:
    
        r17 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x028c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x028d, code lost:
    
        r17 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0209 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020a A[Catch: Exception -> 0x0288, IllegalArgumentException -> 0x028a, OutOfMemoryError -> 0x02b8, TryCatch #1 {OutOfMemoryError -> 0x02b8, blocks: (B:42:0x0126, B:46:0x012c, B:48:0x0130, B:50:0x014e, B:53:0x0155, B:57:0x01a8, B:59:0x01ac, B:61:0x01b0, B:63:0x01b4, B:65:0x01b8, B:67:0x01d9, B:68:0x01c8, B:70:0x01ce, B:72:0x01d4, B:75:0x01dc, B:77:0x01df, B:83:0x01f6, B:86:0x020a, B:90:0x021c, B:92:0x0222, B:94:0x022d, B:95:0x0228, B:98:0x0230, B:100:0x0233, B:108:0x0265, B:110:0x026d, B:111:0x0274), top: B:41:0x0126 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap a(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        int i4;
        BarcodeFormat barcodeFormat;
        BarcodeFormat barcodeFormat2;
        BarcodeFormat barcodeFormat3;
        boolean z;
        BarcodeFormat barcodeFormat4;
        BarcodeFormat barcodeFormat5;
        s a2;
        Bitmap createBitmap;
        Bitmap a3;
        Bundle a4 = com.huawei.hms.hmsscankit.f.a(str, i, i2, i3, hmsBuildBitmapOption);
        if (i2 > 0 && i3 > 0 && i2 <= 5120 && i3 <= 5120) {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 2953) {
                    int i5 = HmsScanBase.QRCODE_SCAN_TYPE;
                    try {
                        try {
                            if (i != i5) {
                                if (i == HmsScanBase.PDF417_SCAN_TYPE) {
                                    i4 = i2 / 30;
                                } else if (i == HmsScanBase.EAN13_SCAN_TYPE || i == HmsScanBase.EAN8_SCAN_TYPE || i == HmsScanBase.CODE39_SCAN_TYPE || i == HmsScanBase.CODE93_SCAN_TYPE || i == HmsScanBase.CODE128_SCAN_TYPE || i == HmsScanBase.CODABAR_SCAN_TYPE || i == HmsScanBase.ITF14_SCAN_TYPE || i == HmsScanBase.UPCCODE_A_SCAN_TYPE || i == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                                    i4 = 6;
                                }
                                b3 b3Var = b3.L;
                                String str2 = b3Var.toString();
                                int i6 = ViewCompat.MEASURED_STATE_MASK;
                                if (hmsBuildBitmapOption != null) {
                                    int i7 = hmsBuildBitmapOption.margin;
                                    if (i7 != 1) {
                                        i4 = i7;
                                    }
                                    int i8 = hmsBuildBitmapOption.bimapColor;
                                    if (i8 != -1) {
                                        i6 = i8;
                                    }
                                    int i9 = hmsBuildBitmapOption.bitmapBackgroundColor;
                                    r12 = i9 != -1 ? i9 : -197381;
                                    HmsBuildBitmapOption.ErrorCorrectionLevel errorCorrectionLevel = hmsBuildBitmapOption.QRErrorCorrection;
                                    str2 = errorCorrectionLevel == null ? b3Var.toString() : errorCorrectionLevel.value;
                                }
                                int i10 = r12;
                                int i11 = i6;
                                int i12 = i4;
                                Hashtable hashtable = new Hashtable();
                                hashtable.put(u2.CHARACTER_SET, "utf-8");
                                hashtable.put(u2.MARGIN, Integer.valueOf(i12));
                                if (i != HmsScanBase.AZTEC_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.AZTEC;
                                } else if (i == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.DATA_MATRIX;
                                } else {
                                    if (i == HmsScanBase.PDF417_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.PDF_417;
                                        hashtable.put(u2.ERROR_CORRECTION, 2);
                                    } else if (i == i5) {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(u2.ERROR_CORRECTION, str2);
                                    } else if (i == HmsScanBase.CODABAR_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODABAR;
                                    } else if (i == HmsScanBase.CODE39_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_39;
                                    } else if (i == HmsScanBase.CODE93_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_93;
                                    } else if (i == HmsScanBase.CODE128_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_128;
                                    } else if (i == HmsScanBase.EAN8_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_8;
                                    } else if (i == HmsScanBase.EAN13_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_13;
                                    } else if (i == HmsScanBase.ITF14_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.ITF;
                                    } else if (i == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_A;
                                    } else if (i == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_E;
                                    } else {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(u2.ERROR_CORRECTION, str2);
                                    }
                                    barcodeFormat3 = barcodeFormat2;
                                    z = true;
                                    if (hmsBuildBitmapOption == null && hmsBuildBitmapOption.logoBitmap != null && barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                        throw new WriterException("Non-QR code should not contains logos");
                                    }
                                    if (barcodeFormat3 != BarcodeFormat.QR_CODE && hmsBuildBitmapOption != null && hmsBuildBitmapOption.logoBitmap != null) {
                                        hashtable.put(u2.ERROR_CORRECTION, b3.H.toString());
                                        hashtable.put(u2.LOGO, Boolean.TRUE);
                                        s a5 = a(str, barcodeFormat3, i2, i3, hashtable);
                                        if (a5 == null) {
                                            return null;
                                        }
                                        int e = (a5.e() - (i12 * 2)) / 8;
                                        int e2 = a5.e() / 2;
                                        int c = a5.c() / 2;
                                        Matrix matrix = new Matrix();
                                        float f = e * 2.0f;
                                        matrix.setScale(f / hmsBuildBitmapOption.logoBitmap.getWidth(), f / hmsBuildBitmapOption.logoBitmap.getHeight());
                                        Bitmap bitmap = hmsBuildBitmapOption.logoBitmap;
                                        Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), hmsBuildBitmapOption.logoBitmap.getHeight(), matrix, false);
                                        int[] iArr = new int[i2 * i2];
                                        for (int i13 = 0; i13 < i2; i13++) {
                                            for (int i14 = 0; i14 < i2; i14++) {
                                                if (i14 > e2 - e && i14 < e2 + e && i13 > c - e && i13 < c + e) {
                                                    iArr[(i13 * i2) + i14] = createBitmap2.getPixel((i14 - e2) + e, (i13 - c) + e);
                                                } else if (a5.b(i14, i13)) {
                                                    iArr[(i13 * i2) + i14] = i11;
                                                } else {
                                                    iArr[(i13 * i2) + i14] = i10;
                                                }
                                            }
                                        }
                                        createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                                        createBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i2);
                                    } else {
                                        a2 = a(str, barcodeFormat3, i2, i3, hashtable);
                                        if (a2 == null) {
                                            return null;
                                        }
                                        int e3 = a2.e();
                                        int c2 = a2.c();
                                        int[] iArr2 = new int[e3 * c2];
                                        for (int i15 = 0; i15 < c2; i15++) {
                                            for (int i16 = 0; i16 < e3; i16++) {
                                                if (a2.b(i16, i15)) {
                                                    iArr2[(i15 * e3) + i16] = i11;
                                                } else {
                                                    iArr2[(i15 * e3) + i16] = i10;
                                                }
                                            }
                                        }
                                        createBitmap = Bitmap.createBitmap(e3, c2, Bitmap.Config.ARGB_8888);
                                        createBitmap.setPixels(iArr2, 0, e3, 0, 0, e3, c2);
                                        float f2 = e3;
                                        float f3 = f2 / i2;
                                        float f4 = c2;
                                        float f5 = f4 / i3;
                                        if (f3 != 1.0f && f5 != 1.0f && z) {
                                            if (f3 > f5) {
                                                a3 = w7.a(createBitmap, i2, (int) (f4 / f3));
                                            } else {
                                                a3 = w7.a(createBitmap, (int) (f2 / f5), i3);
                                            }
                                            createBitmap = a3;
                                        }
                                        o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                    }
                                    if (createBitmap != null) {
                                        com.huawei.hms.hmsscankit.f.a(0, createBitmap, a4);
                                    } else {
                                        com.huawei.hms.hmsscankit.f.a(-1015, createBitmap, a4);
                                    }
                                    return createBitmap;
                                }
                                barcodeFormat3 = barcodeFormat;
                                z = false;
                                if (hmsBuildBitmapOption == null) {
                                }
                                if (barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                }
                                a2 = a(str, barcodeFormat3, i2, i3, hashtable);
                                if (a2 == null) {
                                }
                            }
                            if (barcodeFormat3 != BarcodeFormat.QR_CODE) {
                            }
                            a2 = a(str, barcodeFormat3, i2, i3, hashtable);
                            if (a2 == null) {
                            }
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            com.huawei.hms.hmsscankit.f.a(-1016, (Bitmap) null, a4);
                            throw new WriterException(e.getMessage(), barcodeFormat5.toString());
                        } catch (Exception e5) {
                            e = e5;
                            com.huawei.hms.hmsscankit.f.a(-1013, (Bitmap) null, a4);
                            throw new WriterException(e.getMessage(), barcodeFormat4.toString());
                        }
                    } catch (OutOfMemoryError e6) {
                        com.huawei.hms.hmsscankit.f.a(-1014, (Bitmap) null, a4);
                        throw new WriterException(e6.getMessage());
                    }
                    i4 = 1;
                    b3 b3Var2 = b3.L;
                    String str22 = b3Var2.toString();
                    int i62 = ViewCompat.MEASURED_STATE_MASK;
                    if (hmsBuildBitmapOption != null) {
                    }
                    int i102 = r12;
                    int i112 = i62;
                    int i122 = i4;
                    Hashtable hashtable2 = new Hashtable();
                    hashtable2.put(u2.CHARACTER_SET, "utf-8");
                    hashtable2.put(u2.MARGIN, Integer.valueOf(i122));
                    if (i != HmsScanBase.AZTEC_SCAN_TYPE) {
                    }
                    barcodeFormat3 = barcodeFormat;
                    z = false;
                    if (hmsBuildBitmapOption == null) {
                    }
                } else {
                    com.huawei.hms.hmsscankit.f.a(-1012, (Bitmap) null, a4);
                    throw new WriterException("IllegalArgumentException:contents.length > 2953");
                }
            } else {
                com.huawei.hms.hmsscankit.f.a(-1011, (Bitmap) null, a4);
                throw new WriterException("Content is empty");
            }
        } else {
            com.huawei.hms.hmsscankit.f.a(-1010, (Bitmap) null, a4);
            throw new WriterException("IllegalArgumentException:width & height should >0 & <5120");
        }
    }
}
