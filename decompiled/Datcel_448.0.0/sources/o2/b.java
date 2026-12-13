package o2;

import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.v;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.UnsupportedEncodingException;
import java.util.Vector;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import u1.C1279b;
import u7.AbstractC1330t;
import w6.AbstractC1421a;

/* loaded from: classes.dex */
public class b implements V6.b, p, v {

    /* renamed from: a, reason: collision with root package name */
    public r f14555a;

    /* renamed from: b, reason: collision with root package name */
    public final C1279b f14556b;

    public b() {
        C1279b c1279b = new C1279b();
        c1279b.f16337a = null;
        c1279b.f16337a = new Vector();
        this.f14556b = c1279b;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        r rVar = new r(aVar.f7108c, "bluetooth_print_plus_cpcl");
        this.f14555a = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14555a.b(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        char c3;
        char c9;
        String str;
        String str2;
        int i9;
        byte[] bArr;
        Integer num = (Integer) oVar.a("x");
        Integer num2 = (Integer) oVar.a("y");
        String str3 = (String) oVar.a("content");
        Integer num3 = (Integer) oVar.a("width");
        Integer num4 = (Integer) oVar.a("height");
        int i10 = 8;
        String str4 = oVar.f8214a;
        str4.getClass();
        byte[] bArr2 = null;
        int i11 = 1;
        C1279b c1279b = this.f14556b;
        switch (str4.hashCode()) {
            case -1749693246:
                if (str4.equals("cleanCommand")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -952485970:
                if (str4.equals("qrCode")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -334537568:
                if (str4.equals("barCode")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 3148996:
                if (str4.equals("form")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 3321844:
                if (str4.equals("line")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 3530753:
                if (str4.equals("size")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 3556653:
                if (str4.equals("text")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 100313435:
                if (str4.equals("image")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 106934957:
                if (str4.equals("print")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 1987255061:
                if (str4.equals("getCommand")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                ((Vector) c1279b.f16337a).clear();
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 1:
                int intValue = num.intValue();
                int intValue2 = num2.intValue();
                int intValue3 = num3.intValue();
                c1279b.getClass();
                int i12 = intValue3 > 32 ? 32 : intValue3 < 1 ? 1 : intValue3;
                StringBuilder o8 = B2.v.o("BARCODE QR ", intValue, StringUtils.SPACE, intValue2, " M 2 U ");
                o8.append(i12);
                o8.append("\r\nMA,");
                o8.append(str3);
                o8.append("\r\nENDQR\r\n");
                c1279b.b(o8.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 2:
                c9 = 16;
                String str5 = (String) oVar.a("codeType");
                char c10 = ((Boolean) oVar.a("vertical")).booleanValue() ? (char) 3 : (char) 1;
                str5.getClass();
                switch (str5) {
                    case "39":
                        c9 = 19;
                        break;
                    case "93":
                        c9 = 22;
                        break;
                    case "EAN8":
                        break;
                    case "UPCA":
                        c9 = 7;
                        break;
                    case "UPCE":
                        c9 = '\n';
                        break;
                    case "EAN13":
                        c9 = '\r';
                        break;
                    case "CODABAR":
                        c9 = 23;
                        break;
                    default:
                        c9 = 5;
                        break;
                }
                int intValue4 = num3.intValue();
                int intValue5 = num4.intValue();
                int intValue6 = num.intValue();
                int intValue7 = num2.intValue();
                c1279b.getClass();
                StringBuilder sb = new StringBuilder();
                if (c10 == 1) {
                    str = "BARCODE";
                } else if (c10 == 2) {
                    str = "B";
                } else if (c10 == 3) {
                    str = "VBARCODE";
                } else {
                    if (c10 != 4) {
                        throw null;
                    }
                    str = "VB";
                }
                sb.append(str);
                sb.append(StringUtils.SPACE);
                switch (c9) {
                    case 1:
                        str2 = "EAN128";
                        break;
                    case 2:
                        str2 = "UCCEAN128";
                        break;
                    case 3:
                        str2 = "I2OF5";
                        break;
                    case 4:
                        str2 = "I2OF5C";
                        break;
                    case 5:
                        str2 = "128";
                        break;
                    case 6:
                        str2 = "128M";
                        break;
                    case 7:
                        str2 = "UPCA";
                        break;
                    case '\b':
                        str2 = "UPCA2";
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        str2 = "UPCA5";
                        break;
                    case '\n':
                        str2 = "UPCE";
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        str2 = "UPCE2";
                        break;
                    case '\f':
                        str2 = "UPCE5";
                        break;
                    case '\r':
                        str2 = "EAN13";
                        break;
                    case 14:
                        str2 = "EAN132";
                        break;
                    case 15:
                        str2 = "EAN135";
                        break;
                    case 16:
                        str2 = "EAN8";
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        str2 = "EAN82";
                        break;
                    case 18:
                        str2 = "EAN85";
                        break;
                    case 19:
                        str2 = "39";
                        break;
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        str2 = "39C";
                        break;
                    case 21:
                        str2 = "39S";
                        break;
                    case 22:
                        str2 = "93";
                        break;
                    case 23:
                        str2 = "CODABAR";
                        break;
                    case 24:
                        str2 = "POSTNET";
                        break;
                    case 25:
                        str2 = "CPOST";
                        break;
                    case 26:
                        str2 = "MSI";
                        break;
                    case 27:
                        str2 = "MSIC";
                        break;
                    case 28:
                        str2 = "PLESSEY";
                        break;
                    case 29:
                        str2 = "ITF14";
                        break;
                    case 30:
                        str2 = "EAN14";
                        break;
                    default:
                        throw null;
                }
                sb.append(str2);
                sb.append(StringUtils.SPACE);
                sb.append(intValue4);
                sb.append(" 2 ");
                sb.append(intValue5);
                sb.append(StringUtils.SPACE);
                sb.append(intValue6);
                sb.append(StringUtils.SPACE);
                sb.append(intValue7);
                sb.append(StringUtils.SPACE);
                sb.append(str3);
                sb.append("\r\n");
                c1279b.b(sb.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 3:
                c1279b.b("FORM\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 4:
                Integer num5 = (Integer) oVar.a("endX");
                Integer num6 = (Integer) oVar.a("endY");
                int intValue8 = num.intValue();
                int intValue9 = num2.intValue();
                int intValue10 = num5.intValue();
                int intValue11 = num6.intValue();
                int intValue12 = num3.intValue();
                c1279b.getClass();
                c1279b.b("LINE " + intValue8 + StringUtils.SPACE + intValue9 + StringUtils.SPACE + intValue10 + StringUtils.SPACE + intValue11 + StringUtils.SPACE + intValue12 + "\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 5:
                Integer num7 = (Integer) oVar.a("copies");
                int intValue13 = num4.intValue();
                int intValue14 = num7.intValue();
                c1279b.getClass();
                c1279b.b("! 0 200 200 " + intValue13 + StringUtils.SPACE + intValue14 + "\r\n");
                int intValue15 = num3.intValue();
                StringBuilder sb2 = new StringBuilder("PAGE-WIDTH ");
                sb2.append(intValue15);
                sb2.append("\r\n");
                c1279b.b(sb2.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 6:
                Integer num8 = (Integer) oVar.a("xMulti");
                Integer num9 = (Integer) oVar.a("yMulti");
                Integer num10 = (Integer) oVar.a("size");
                Boolean bool = (Boolean) oVar.a("bold");
                if (bool.booleanValue()) {
                    c1279b.a(1);
                }
                int intValue16 = num8.intValue();
                int intValue17 = num9.intValue();
                c1279b.getClass();
                if (intValue16 > 16) {
                    intValue16 = 16;
                } else if (intValue16 < 1) {
                    intValue16 = 1;
                }
                if (intValue17 > 16) {
                    intValue17 = 16;
                } else if (intValue17 < 1) {
                    intValue17 = 1;
                }
                c1279b.b(AbstractC1330t.b("SETMAG ", intValue16, StringUtils.SPACE, intValue17, "\r\n"));
                int intValue18 = num10.intValue();
                int intValue19 = num.intValue();
                int intValue20 = num2.intValue();
                StringBuilder o9 = B2.v.o("TEXT 3 ", intValue18, StringUtils.SPACE, intValue19, StringUtils.SPACE);
                o9.append(intValue20);
                o9.append(StringUtils.SPACE);
                o9.append(str3);
                o9.append("\r\n");
                String sb3 = o9.toString();
                if (!sb3.equals(StringUtils.EMPTY)) {
                    try {
                        bArr2 = sb3.getBytes("gb18030");
                    } catch (UnsupportedEncodingException e9) {
                        e9.printStackTrace();
                    }
                    for (byte b9 : bArr2) {
                        ((Vector) c1279b.f16337a).add(Byte.valueOf(b9));
                    }
                }
                if (bool.booleanValue()) {
                    c1279b.a(0);
                }
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 7:
                byte[] bArr3 = (byte[]) oVar.a("image");
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr3, 0, bArr3.length);
                int intValue21 = num.intValue();
                int intValue22 = num2.intValue();
                int width = decodeByteArray.getWidth();
                c1279b.getClass();
                int i13 = ((width + 7) / 8) * 8;
                int height = (decodeByteArray.getHeight() * i13) / decodeByteArray.getWidth();
                Bitmap a2 = AbstractC1421a.a(AbstractC1421a.b(decodeByteArray), i13, height);
                if (a2 == null) {
                    i9 = i13;
                    bArr = null;
                } else {
                    int width2 = a2.getWidth();
                    int height2 = a2.getHeight();
                    int i14 = ((width2 - 1) / 8) + 1;
                    byte[] bArr4 = new byte[i14 * height2];
                    int width3 = a2.getWidth();
                    int height3 = a2.getHeight();
                    int i15 = width3 * height3;
                    byte[] bArr5 = new byte[i15];
                    int[] iArr = new int[i15];
                    a2.getPixels(iArr, 0, width3, 0, 0, width3, height3);
                    int i16 = width3;
                    int i17 = 0;
                    while (i17 < height3) {
                        int i18 = 0;
                        while (i18 < i16) {
                            int i19 = (i17 * i16) + i18;
                            int i20 = i13;
                            int i21 = iArr[i19];
                            byte[] bArr6 = bArr4;
                            int i22 = i16;
                            int i23 = i11;
                            byte b10 = (byte) i23;
                            i11 = i23;
                            byte b11 = (byte) 0;
                            if (((int) (((i21 & 255) * 0.114d) + (((i21 & 65280) >> 8) * 0.587d) + (((i21 & 16711680) >> 16) * 0.299d))) < 128) {
                                b11 = b10;
                            }
                            bArr5[i19] = b11;
                            i18++;
                            i13 = i20;
                            i16 = i22;
                            bArr4 = bArr6;
                        }
                        i17++;
                        i11 = 1;
                    }
                    i9 = i13;
                    byte[] bArr7 = bArr4;
                    int i24 = 0;
                    while (i24 < height2) {
                        int i25 = 0;
                        while (i25 < i14) {
                            int i26 = 0;
                            byte b12 = 0;
                            for (int i27 = i10; i26 < i27; i27 = 8) {
                                int i28 = i25 << 3;
                                if (i28 + i26 < width2) {
                                    b12 = (byte) (b12 | ((bArr5[((i24 * width2) + i28) + i26] & 1) << (7 - i26)));
                                }
                                i26++;
                            }
                            bArr7[(i24 * i14) + i25] = b12;
                            i25++;
                            i10 = 8;
                        }
                        i24++;
                        i10 = 8;
                    }
                    bArr = bArr7;
                }
                c1279b.b("CG " + (i9 / 8) + StringUtils.SPACE + height + StringUtils.SPACE + intValue21 + StringUtils.SPACE + intValue22 + StringUtils.SPACE);
                for (byte b13 : bArr) {
                    ((Vector) c1279b.f16337a).add(Byte.valueOf(b13));
                }
                c1279b.b("\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case '\b':
                c1279b.b("PRINT\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                Object[] array = ((Vector) c1279b.f16337a).toArray();
                byte[] bArr8 = new byte[array.length];
                for (int i29 = 0; i29 < array.length; i29++) {
                    bArr8[i29] = ((Byte) array[i29]).byteValue();
                }
                ((i) qVar).c(bArr8);
                return;
            default:
                ((i) qVar).b();
                return;
        }
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        return false;
    }
}
