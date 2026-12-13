package o2;

import B.j;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.v;
import a7.C0363a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import h.e;
import java.util.Vector;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import w6.AbstractC1421a;

/* loaded from: classes.dex */
public class d implements V6.b, p, v {

    /* renamed from: a, reason: collision with root package name */
    public r f14559a;

    /* renamed from: b, reason: collision with root package name */
    public final C0363a f14560b;

    public d() {
        C0363a c0363a = new C0363a(28, false);
        c0363a.f8461b = null;
        c0363a.f8461b = new Vector();
        this.f14560b = c0363a;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        r rVar = new r(aVar.f7108c, "bluetooth_print_plus_tsc");
        this.f14559a = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14559a.b(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        char c3;
        char c9;
        String str;
        char c10;
        float f9;
        int i9;
        Integer num = (Integer) oVar.a("x");
        Integer num2 = (Integer) oVar.a("y");
        String str2 = (String) oVar.a("content");
        Integer num3 = (Integer) oVar.a("width");
        Integer num4 = (Integer) oVar.a("height");
        Integer num5 = (Integer) oVar.a("rotation");
        String str3 = oVar.f8214a;
        str3.getClass();
        C0363a c0363a = this.f14560b;
        switch (str3.hashCode()) {
            case -1749693246:
                if (str3.equals("cleanCommand")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -952485970:
                if (str3.equals("qrCode")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -334537568:
                if (str3.equals("barCode")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 97299:
                if (str3.equals("bar")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 97739:
                if (str3.equals("box")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 98602:
                if (str3.equals("cls")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 102102:
                if (str3.equals("gap")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 3530753:
                if (str3.equals("size")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 3556653:
                if (str3.equals("text")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 100313435:
                if (str3.equals("image")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 106934957:
                if (str3.equals("print")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 109641799:
                if (str3.equals("speed")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 1192034814:
                if (str3.equals("selfTest")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 1552717032:
                if (str3.equals("density")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            case 1987255061:
                if (str3.equals("getCommand")) {
                    c3 = 14;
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
                ((Vector) c0363a.f8461b).clear();
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 1:
                Integer num6 = (Integer) oVar.a("cellWidth");
                int intValue = num.intValue();
                int intValue2 = num2.intValue();
                int intValue3 = num6.intValue();
                int v9 = e.v("ROTATION_" + num5);
                c0363a.getClass();
                StringBuilder o8 = B2.v.o("QRCODE ", intValue, ",", intValue2, ",M,");
                o8.append(intValue3);
                o8.append(",A,");
                o8.append(e.h(v9));
                o8.append(",\"");
                o8.append(str2);
                o8.append("\"\r\n");
                c0363a.l(o8.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 2:
                String str4 = (String) oVar.a("codeType");
                Boolean bool = (Boolean) oVar.a("readable");
                Integer num7 = (Integer) oVar.a("narrow");
                Integer num8 = (Integer) oVar.a("wide");
                int intValue4 = num.intValue();
                int intValue5 = num2.intValue();
                str4.getClass();
                switch (str4) {
                    case "39":
                        c9 = 6;
                        break;
                    case "93":
                        c9 = '\t';
                        break;
                    case "ITF":
                        c9 = 28;
                        break;
                    case "EAN8":
                        c9 = '\r';
                        break;
                    case "UPCA":
                        c9 = 18;
                        break;
                    case "UPCE":
                        c9 = 21;
                        break;
                    case "EAN13":
                        c9 = '\n';
                        break;
                    case "CODABAR":
                        c9 = 16;
                        break;
                    default:
                        c9 = 1;
                        break;
                }
                int intValue6 = num4.intValue();
                Boolean bool2 = Boolean.TRUE;
                int i10 = bool2.equals(bool) ? 2 : 1;
                int v10 = e.v("ROTATION_" + num5);
                int intValue7 = num7.intValue();
                int intValue8 = num8.intValue();
                c0363a.getClass();
                StringBuilder sb = new StringBuilder("BARCODE ");
                sb.append(intValue4);
                sb.append(",");
                sb.append(intValue5);
                sb.append(",\"");
                switch (c9) {
                    case 1:
                        str = "128";
                        break;
                    case 2:
                        str = "128M";
                        break;
                    case 3:
                        str = "EAN128";
                        break;
                    case 4:
                        str = "25";
                        break;
                    case 5:
                        str = "25C";
                        break;
                    case 6:
                        str = "39";
                        break;
                    case 7:
                        str = "39C";
                        break;
                    case '\b':
                        str = "39S";
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        str = "93";
                        break;
                    case '\n':
                        str = "EAN13";
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        str = "EAN13+2";
                        break;
                    case '\f':
                        str = "EAN13+5";
                        break;
                    case '\r':
                        str = "EAN8";
                        break;
                    case 14:
                        str = "EAN8+2";
                        break;
                    case 15:
                        str = "EAN8+5";
                        break;
                    case 16:
                        str = "CODA";
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        str = "POST";
                        break;
                    case 18:
                        str = "UPCA";
                        break;
                    case 19:
                        str = "UPCA+2";
                        break;
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        str = "UPCA+5";
                        break;
                    case 21:
                        str = "UPCE13";
                        break;
                    case 22:
                        str = "UPCE13+2";
                        break;
                    case 23:
                        str = "UPCE13+5";
                        break;
                    case 24:
                        str = "CPOST";
                        break;
                    case 25:
                        str = "MSI";
                        break;
                    case 26:
                        str = "MSIC";
                        break;
                    case 27:
                        str = "PLESSEY";
                        break;
                    case 28:
                        str = "ITF14";
                        break;
                    case 29:
                        str = "EAN14";
                        break;
                    default:
                        throw null;
                }
                sb.append(str);
                sb.append("\",");
                sb.append(intValue6);
                sb.append(",");
                sb.append(j.d(i10));
                sb.append(",");
                sb.append(e.h(v10));
                sb.append(",");
                sb.append(intValue7);
                sb.append(",");
                sb.append(intValue8);
                sb.append(",\"");
                sb.append(str2);
                sb.append("\"\r\n");
                c0363a.l(sb.toString());
                ((i) qVar).c(bool2);
                return;
            case 3:
                int intValue9 = num.intValue();
                int intValue10 = num2.intValue();
                int intValue11 = num3.intValue();
                int intValue12 = num4.intValue();
                c0363a.getClass();
                c0363a.l("BAR " + intValue9 + "," + intValue10 + "," + intValue11 + "," + intValue12 + "\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 4:
                Integer num9 = (Integer) oVar.a("endX");
                Integer num10 = (Integer) oVar.a("endY");
                Integer num11 = (Integer) oVar.a("linThickness");
                int intValue13 = num.intValue();
                int intValue14 = num2.intValue();
                int intValue15 = num9.intValue();
                int intValue16 = num10.intValue();
                int intValue17 = num11.intValue();
                c0363a.getClass();
                c0363a.l("BOX " + intValue13 + "," + intValue14 + "," + intValue15 + "," + intValue16 + "," + intValue17 + "\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 5:
                c0363a.l("CLS\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 6:
                int intValue18 = ((Integer) oVar.a("gap")).intValue();
                c0363a.getClass();
                c0363a.l("GAP " + intValue18 + " mm,0 mm\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 7:
                int intValue19 = num3.intValue();
                int intValue20 = num4.intValue();
                c0363a.getClass();
                c0363a.l("SIZE " + intValue19 + " mm," + intValue20 + " mm\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case '\b':
                Integer num12 = (Integer) oVar.a("xMulti");
                Integer num13 = (Integer) oVar.a("yMulti");
                int intValue21 = num.intValue();
                int intValue22 = num2.intValue();
                int v11 = e.v("ROTATION_" + num5);
                int u6 = e.u("MUL_" + num12);
                int u9 = e.u("MUL_" + num13);
                c0363a.getClass();
                StringBuilder o9 = B2.v.o("TEXT ", intValue21, ",", intValue22, ",\"TSS24.BF2\",");
                o9.append(e.h(v11));
                o9.append(",");
                o9.append(e.g(u6));
                o9.append(",");
                o9.append(e.g(u9));
                o9.append(",\"");
                o9.append(str2);
                o9.append("\"\r\n");
                c0363a.l(o9.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                byte[] bArr = (byte[]) oVar.a("image");
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                int intValue23 = num.intValue();
                int intValue24 = num2.intValue();
                int width = decodeByteArray.getWidth();
                c0363a.getClass();
                int i11 = ((width + 7) / 8) * 8;
                int height = (decodeByteArray.getHeight() * i11) / decodeByteArray.getWidth();
                Log.d("BMP", "bmp.getWidth() " + decodeByteArray.getWidth());
                Bitmap a2 = AbstractC1421a.a(AbstractC1421a.b(decodeByteArray), i11, height);
                int[] iArr = new int[a2.getHeight() * a2.getWidth()];
                int height2 = a2.getHeight() * a2.getWidth();
                byte[] bArr2 = new byte[height2];
                Bitmap b9 = AbstractC1421a.b(a2);
                b9.getPixels(iArr, 0, a2.getWidth(), 0, 0, a2.getWidth(), a2.getHeight());
                int width2 = b9.getWidth();
                int height3 = b9.getHeight();
                int i12 = 0;
                int i13 = 0;
                while (i12 < height3) {
                    int i14 = i13;
                    for (int i15 = 0; i15 < width2; i15++) {
                        if ((iArr[i14] & 255) > AbstractC1421a.f17334h[i15 & 15][i12 & 15]) {
                            bArr2[i14] = 0;
                        } else {
                            bArr2[i14] = 1;
                        }
                        i14++;
                    }
                    i12++;
                    i13 = i14;
                }
                StringBuilder o10 = B2.v.o("BITMAP ", intValue23, ",", intValue24, ",");
                o10.append(i11 / 8);
                o10.append(",");
                o10.append(height2 / i11);
                o10.append(",0,");
                c0363a.l(o10.toString());
                int i16 = height2 / 8;
                byte[] bArr3 = new byte[i16];
                int i17 = 0;
                for (int i18 = 0; i18 < i16; i18++) {
                    bArr3[i18] = (byte) (~((byte) (AbstractC1421a.f17327a[bArr2[i17]] + AbstractC1421a.f17328b[bArr2[i17 + 1]] + AbstractC1421a.f17329c[bArr2[i17 + 2]] + AbstractC1421a.f17330d[bArr2[i17 + 3]] + AbstractC1421a.f17331e[bArr2[i17 + 4]] + AbstractC1421a.f17332f[bArr2[i17 + 5]] + AbstractC1421a.f17333g[bArr2[i17 + 6]] + bArr2[i17 + 7])));
                    i17 += 8;
                }
                for (int i19 = 0; i19 < i16; i19++) {
                    ((Vector) c0363a.f8461b).add(Byte.valueOf(bArr3[i19]));
                }
                Log.d("LabelCommand", "codecontent" + bArr3);
                ((i) qVar).c(Boolean.TRUE);
                return;
            case '\n':
                int intValue25 = ((Integer) oVar.a("copies")).intValue();
                c0363a.getClass();
                c0363a.l("PRINT 1," + intValue25 + "\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                String str5 = "SPEED" + ((Integer) oVar.a("speed"));
                if (str5 == null) {
                    throw new NullPointerException("Name is null");
                }
                if (str5.equals("SPEED1DIV5")) {
                    c10 = 1;
                } else if (str5.equals("SPEED2")) {
                    c10 = 2;
                } else if (str5.equals("SPEED3")) {
                    c10 = 3;
                } else if (str5.equals("SPEED4")) {
                    c10 = 4;
                } else if (str5.equals("SPEED5")) {
                    c10 = 5;
                } else if (str5.equals("SPEED6")) {
                    c10 = 6;
                } else if (str5.equals("SPEED7")) {
                    c10 = 7;
                } else if (str5.equals("SPEED8")) {
                    c10 = '\b';
                } else if (str5.equals("SPEED9")) {
                    c10 = '\t';
                } else if (str5.equals("SPEED10")) {
                    c10 = '\n';
                } else if (str5.equals("SPEED11")) {
                    c10 = 11;
                } else {
                    if (!str5.equals("SPEED12")) {
                        throw new IllegalArgumentException("No enum constant com.gprinter.command.LabelCommand.SPEED.".concat(str5));
                    }
                    c10 = '\f';
                }
                c0363a.getClass();
                StringBuilder sb2 = new StringBuilder("SPEED ");
                switch (c10) {
                    case 1:
                        f9 = 1.5f;
                        break;
                    case 2:
                        f9 = 2.0f;
                        break;
                    case 3:
                        f9 = 3.0f;
                        break;
                    case 4:
                        f9 = 4.0f;
                        break;
                    case 5:
                        f9 = 5.0f;
                        break;
                    case 6:
                        f9 = 6.0f;
                        break;
                    case 7:
                        f9 = 7.0f;
                        break;
                    case '\b':
                        f9 = 8.0f;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        f9 = 9.0f;
                        break;
                    case '\n':
                        f9 = 10.0f;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        f9 = 11.0f;
                        break;
                    case '\f':
                        f9 = 12.0f;
                        break;
                    default:
                        throw null;
                }
                sb2.append(f9);
                sb2.append("\r\n");
                c0363a.l(sb2.toString());
                ((i) qVar).c(Boolean.TRUE);
                return;
            case '\f':
                c0363a.l("SELFTEST\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case '\r':
                String str6 = "DNESITY" + ((Integer) oVar.a("density"));
                if (str6 == null) {
                    throw new NullPointerException("Name is null");
                }
                if (str6.equals("DNESITY0")) {
                    i9 = 1;
                } else if (str6.equals("DNESITY1")) {
                    i9 = 2;
                } else if (str6.equals("DNESITY2")) {
                    i9 = 3;
                } else if (str6.equals("DNESITY3")) {
                    i9 = 4;
                } else if (str6.equals("DNESITY4")) {
                    i9 = 5;
                } else if (str6.equals("DNESITY5")) {
                    i9 = 6;
                } else if (str6.equals("DNESITY6")) {
                    i9 = 7;
                } else if (str6.equals("DNESITY7")) {
                    i9 = 8;
                } else if (str6.equals("DNESITY8")) {
                    i9 = 9;
                } else if (str6.equals("DNESITY9")) {
                    i9 = 10;
                } else if (str6.equals("DNESITY10")) {
                    i9 = 11;
                } else if (str6.equals("DNESITY11")) {
                    i9 = 12;
                } else if (str6.equals("DNESITY12")) {
                    i9 = 13;
                } else if (str6.equals("DNESITY13")) {
                    i9 = 14;
                } else if (str6.equals("DNESITY14")) {
                    i9 = 15;
                } else {
                    if (!str6.equals("DNESITY15")) {
                        throw new IllegalArgumentException("No enum constant com.gprinter.command.LabelCommand.DENSITY.".concat(str6));
                    }
                    i9 = 16;
                }
                c0363a.getClass();
                c0363a.l("DENSITY " + j.d(i9) + "\r\n");
                ((i) qVar).c(Boolean.TRUE);
                return;
            case 14:
                Object[] array = ((Vector) c0363a.f8461b).toArray();
                byte[] bArr4 = new byte[array.length];
                for (int i20 = 0; i20 < array.length; i20++) {
                    bArr4[i20] = ((Byte) array[i20]).byteValue();
                }
                ((i) qVar).c(bArr4);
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
