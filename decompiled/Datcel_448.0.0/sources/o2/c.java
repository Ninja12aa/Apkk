package o2;

import B.j;
import Y6.f;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.v;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Vector;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import w6.AbstractC1421a;

/* loaded from: classes.dex */
public class c implements V6.b, p, v {

    /* renamed from: a, reason: collision with root package name */
    public r f14557a;

    /* renamed from: b, reason: collision with root package name */
    public f f14558b;

    public final f a() {
        if (this.f14558b == null) {
            f fVar = new f(29);
            fVar.f8065b = null;
            fVar.f8065b = new Vector(4096, 1024);
            this.f14558b = fVar;
            fVar.k(new byte[64]);
            fVar.k(new byte[]{27, 64});
        }
        return this.f14558b;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        r rVar = new r(aVar.f7108c, "bluetooth_print_plus_esc");
        this.f14557a = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14557a.b(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0082  */
    @Override // Z6.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(o oVar, q qVar) {
        int i9;
        String str;
        char c3;
        byte[] bytes;
        char c9;
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        byte b9;
        int i14;
        int i15;
        byte[] bArr2;
        String str2 = (String) oVar.a("content");
        Integer num = (Integer) oVar.a("width");
        Integer num2 = (Integer) oVar.a("height");
        Integer num3 = (Integer) oVar.a("alignment");
        int i16 = 1;
        if (num3 != null) {
            int intValue = num3.intValue();
            if (intValue == 1) {
                i9 = 2;
            } else if (intValue == 2) {
                i9 = 3;
            }
            str = oVar.f8214a;
            str.getClass();
            switch (str.hashCode()) {
                case -1749693246:
                    if (str.equals("cleanCommand")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -952485970:
                    if (str.equals("qrCode")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3556653:
                    if (str.equals("text")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 100313435:
                    if (str.equals("image")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 106934957:
                    if (str.equals("print")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 109627663:
                    if (str.equals("sound")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 601143402:
                    if (str.equals("cutPaper")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 941796650:
                    if (str.equals("code128")) {
                        c3 = 7;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1845922196:
                    if (str.equals("newline")) {
                        c3 = '\b';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1987255061:
                    if (str.equals("getCommand")) {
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
                    this.f14558b = null;
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 1:
                    Integer num4 = (Integer) oVar.a("size");
                    a().m(i9);
                    f a2 = a();
                    a2.getClass();
                    byte[] bArr3 = {29, 40, 107, 3, 0, 49, 69, 0};
                    bArr3[7] = 49;
                    a2.k(bArr3);
                    f a4 = a();
                    byte intValue2 = (byte) num4.intValue();
                    a4.getClass();
                    byte[] bArr4 = {29, 40, 107, 3, 0, 49, 67, 3};
                    bArr4[7] = intValue2;
                    a4.k(bArr4);
                    f a6 = a();
                    a6.getClass();
                    byte[] bArr5 = {29, 40, 107, 0, 0, 49, 80, 48};
                    bArr5[3] = (byte) ((str2.getBytes().length + 3) % 256);
                    bArr5[4] = (byte) ((str2.getBytes().length + 3) / 256);
                    a6.k(bArr5);
                    if (!str2.equals(StringUtils.EMPTY) && (bytes = str2.getBytes(StandardCharsets.UTF_8)) != null) {
                        for (byte b10 : bytes) {
                            ((Vector) a6.f8065b).add(Byte.valueOf(b10));
                        }
                    }
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 2:
                    Integer num5 = (Integer) oVar.a("printMode");
                    Integer num6 = (Integer) oVar.a("size");
                    a().m(i9);
                    f a9 = a();
                    String str3 = "MUL_" + (num6.intValue() + 1);
                    if (str3 == null) {
                        throw new NullPointerException("Name is null");
                    }
                    if (str3.equals("MUL_1")) {
                        c9 = 1;
                    } else if (str3.equals("MUL_2")) {
                        c9 = 2;
                    } else if (str3.equals("MUL_3")) {
                        c9 = 3;
                    } else if (str3.equals("MUL_4")) {
                        c9 = 4;
                    } else if (str3.equals("MUL_5")) {
                        c9 = 5;
                    } else if (str3.equals("MUL_6")) {
                        c9 = 6;
                    } else if (str3.equals("MUL_7")) {
                        c9 = 7;
                    } else {
                        if (!str3.equals("MUL_8")) {
                            throw new IllegalArgumentException("No enum constant com.gprinter.command.EscCommand.WIDTH_ZOOM.".concat(str3));
                        }
                        c9 = '\b';
                    }
                    String str4 = "MUL_" + (num6.intValue() + 1);
                    if (str4 == null) {
                        throw new NullPointerException("Name is null");
                    }
                    if (str4.equals("MUL_1")) {
                        i10 = 1;
                    } else if (str4.equals("MUL_2")) {
                        i10 = 2;
                    } else if (str4.equals("MUL_3")) {
                        i10 = 3;
                    } else if (str4.equals("MUL_4")) {
                        i10 = 4;
                    } else if (str4.equals("MUL_5")) {
                        i10 = 5;
                    } else if (str4.equals("MUL_6")) {
                        i10 = 6;
                    } else if (str4.equals("MUL_7")) {
                        i10 = 7;
                    } else {
                        if (!str4.equals("MUL_8")) {
                            throw new IllegalArgumentException("No enum constant com.gprinter.command.EscCommand.HEIGHT_ZOOM.".concat(str4));
                        }
                        i10 = 8;
                    }
                    a9.getClass();
                    byte[] bArr6 = {29, 33, 0};
                    switch (c9) {
                        case 1:
                            i11 = 0;
                            break;
                        case 2:
                            i11 = 16;
                            break;
                        case 3:
                            i11 = 32;
                            break;
                        case 4:
                            i11 = 48;
                            break;
                        case 5:
                            i11 = 64;
                            break;
                        case 6:
                            i11 = 80;
                            break;
                        case 7:
                            i11 = 96;
                            break;
                        case '\b':
                            i11 = 112;
                            break;
                        default:
                            throw null;
                    }
                    bArr6[2] = (byte) (((byte) i11) | ((byte) j.d(i10)));
                    a9.k(bArr6);
                    int intValue3 = num5.intValue();
                    if (intValue3 == 8) {
                        a().n(2, 1);
                    } else if (intValue3 == 128) {
                        a().n(1, 2);
                    } else if (intValue3 == 136) {
                        a().n(2, 2);
                    }
                    f a10 = a();
                    a10.getClass();
                    if (!str2.equals(StringUtils.EMPTY)) {
                        try {
                            bArr = str2.getBytes("GB18030");
                        } catch (UnsupportedEncodingException e9) {
                            e9.printStackTrace();
                            bArr = null;
                        }
                        if (bArr != null) {
                            for (byte b11 : bArr) {
                                ((Vector) a10.f8065b).add(Byte.valueOf(b11));
                            }
                        }
                    }
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 3:
                    byte[] bArr7 = (byte[]) oVar.a("image");
                    a().m(i9);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr7, 0, bArr7.length);
                    f a11 = a();
                    int width = decodeByteArray.getWidth();
                    a11.getClass();
                    int i17 = ((width + 7) / 8) * 8;
                    Bitmap a12 = AbstractC1421a.a(decodeByteArray, i17, (decodeByteArray.getHeight() * i17) / decodeByteArray.getWidth());
                    int width2 = a12.getWidth();
                    int height = a12.getHeight();
                    int i18 = width2 / 8;
                    byte[] bArr8 = new byte[i18];
                    byte[] bArr9 = new byte[(i18 * height) + 8];
                    bArr9[0] = 29;
                    bArr9[1] = 118;
                    bArr9[2] = 48;
                    bArr9[3] = 0;
                    bArr9[4] = (byte) i18;
                    bArr9[5] = 0;
                    bArr9[6] = (byte) (height % 256);
                    bArr9[7] = (byte) (height / 256);
                    int i19 = 7;
                    int i20 = 0;
                    while (i20 < height) {
                        int i21 = 0;
                        while (i21 < i18) {
                            int i22 = i21 * 8;
                            int pixel = a12.getPixel(i22, i20);
                            int i23 = (pixel == -1 || pixel == 0) ? 0 : i16;
                            int i24 = a12.getPixel(i22 + 1, i20) == -1 ? 0 : i16;
                            int i25 = a12.getPixel(i22 + 2, i20) == -1 ? 0 : i16;
                            if (a12.getPixel(i22 + 3, i20) == -1) {
                                i13 = i16;
                                i12 = 0;
                            } else {
                                i12 = i16;
                                i13 = i12;
                            }
                            int i26 = height;
                            bArr8[i21] = (byte) (((a12.getPixel(i22 + 6, i20) == -1 ? 0 : i13) * 2) + ((a12.getPixel(i22 + 5, i20) == -1 ? 0 : i13) * 4) + ((a12.getPixel(i22 + 4, i20) == -1 ? 0 : i13) * 8) + (i12 * 16) + (i25 * 32) + (i24 * 64) + (i23 * 128) + (a12.getPixel(i22 + 7, i20) == -1 ? 0 : i13));
                            i21++;
                            height = i26;
                            i16 = i13;
                        }
                        int i27 = height;
                        int i28 = i16;
                        for (int i29 = 0; i29 < i18; i29++) {
                            i19++;
                            bArr9[i19] = bArr8[i29];
                        }
                        i20++;
                        height = i27;
                        i16 = i28;
                    }
                    a11.k(bArr9);
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 4:
                    Integer num7 = (Integer) oVar.a("feedLines");
                    f a13 = a();
                    byte intValue4 = (byte) num7.intValue();
                    a13.getClass();
                    byte[] bArr10 = {27, 100, 0};
                    bArr10[2] = intValue4;
                    a13.k(bArr10);
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 5:
                    Integer num8 = (Integer) oVar.a("number");
                    Integer num9 = (Integer) oVar.a("time");
                    f a14 = a();
                    byte intValue5 = (byte) num8.intValue();
                    byte intValue6 = (byte) num9.intValue();
                    a14.getClass();
                    byte[] bArr11 = {27, 66, 0, 0};
                    if (intValue5 < 0) {
                        intValue5 = 1;
                        b9 = 9;
                    } else {
                        b9 = 9;
                        if (intValue5 > 9) {
                            intValue5 = 9;
                        }
                    }
                    byte b12 = intValue6 < 0 ? (byte) 1 : intValue6 > b9 ? b9 : intValue6;
                    bArr11[2] = intValue5;
                    bArr11[3] = b12;
                    a14.k(bArr11);
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 6:
                    a().k(new byte[]{29, 86, 1});
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case 7:
                    Integer num10 = (Integer) oVar.a("hri");
                    a().m(i9);
                    f a15 = a();
                    byte byteValue = num.byteValue();
                    a15.getClass();
                    byte[] bArr12 = {29, 119, 0};
                    if (byteValue > 6) {
                        byteValue = 6;
                    }
                    if (byteValue < 2) {
                        byteValue = 1;
                    }
                    bArr12[2] = byteValue;
                    a15.k(bArr12);
                    f a16 = a();
                    byte byteValue2 = num2.byteValue();
                    a16.getClass();
                    byte[] bArr13 = {29, 104, 0};
                    bArr13[2] = byteValue2;
                    a16.k(bArr13);
                    int intValue7 = num10.intValue();
                    if (intValue7 == 1) {
                        i14 = 3;
                        i15 = 2;
                    } else if (intValue7 != 2) {
                        i14 = 3;
                        i15 = intValue7 != 3 ? 1 : 4;
                    } else {
                        i14 = 3;
                        i15 = 3;
                    }
                    f a17 = a();
                    a17.getClass();
                    byte[] bArr14 = new byte[i14];
                    bArr14[0] = 29;
                    bArr14[1] = 72;
                    bArr14[2] = 0;
                    bArr14[2] = (byte) j.d(i15);
                    a17.k(bArr14);
                    f a18 = a();
                    a18.getClass();
                    byte[] bArr15 = {29, 107, 73, (byte) str2.length()};
                    a18.k(bArr15);
                    int i30 = bArr15[3];
                    if (!str2.equals(StringUtils.EMPTY)) {
                        try {
                            bArr2 = str2.getBytes("GB18030");
                        } catch (UnsupportedEncodingException e10) {
                            e10.printStackTrace();
                            bArr2 = null;
                        }
                        if (bArr2 != null) {
                            if (i30 > bArr2.length) {
                                i30 = bArr2.length;
                            }
                            for (int i31 = 0; i31 < i30; i31++) {
                                ((Vector) a18.f8065b).add(Byte.valueOf(bArr2[i31]));
                            }
                        }
                    }
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case '\b':
                    a().k(new byte[]{10});
                    ((i) qVar).c(Boolean.TRUE);
                    return;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object[] array = ((Vector) a().f8065b).toArray();
                    byte[] bArr16 = new byte[array.length];
                    for (int i32 = 0; i32 < array.length; i32++) {
                        bArr16[i32] = ((Byte) array[i32]).byteValue();
                    }
                    ((i) qVar).c(bArr16);
                    return;
                default:
                    ((i) qVar).b();
                    return;
            }
        }
        i9 = 1;
        str = oVar.f8214a;
        str.getClass();
        switch (str.hashCode()) {
            case -1749693246:
                break;
            case -952485970:
                break;
            case 3556653:
                break;
            case 100313435:
                break;
            case 106934957:
                break;
            case 109627663:
                break;
            case 601143402:
                break;
            case 941796650:
                break;
            case 1845922196:
                break;
            case 1987255061:
                break;
        }
        switch (c3) {
        }
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        return false;
    }
}
