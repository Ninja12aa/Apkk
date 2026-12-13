package R0;

import a1.AbstractC0350b;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.xmlpull.v1.XmlPullParser;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1508c;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: e, reason: collision with root package name */
    public C1372o f5691e;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            byte[] s5 = AbstractC1527v.s(str);
            byte[] bArr2 = AbstractC1508c.f17675a;
            if (s5.length > 4) {
                for (int i9 = 0; i9 < 4; i9++) {
                    if (s5[i9] == AbstractC1508c.f17675a[i9]) {
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int i10 = 0;
                do {
                    arrayList2.add(Integer.valueOf(i10));
                    i10 += 4;
                    int length = s5.length - 4;
                    while (true) {
                        if (i10 > length) {
                            i10 = -1;
                            break;
                        }
                        if (s5.length - i10 > 4) {
                            for (int i11 = 0; i11 < 4; i11++) {
                                if (s5[i10 + i11] != AbstractC1508c.f17675a[i11]) {
                                    break;
                                }
                            }
                            break;
                        }
                        i10++;
                    }
                } while (i10 != -1);
                byte[][] bArr3 = new byte[arrayList2.size()][];
                int i12 = 0;
                while (i12 < arrayList2.size()) {
                    int intValue = ((Integer) arrayList2.get(i12)).intValue();
                    int intValue2 = (i12 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i12 + 1)).intValue() : s5.length) - intValue;
                    byte[] bArr4 = new byte[intValue2];
                    System.arraycopy(s5, intValue, bArr4, 0, intValue2);
                    bArr3[i12] = bArr4;
                    i12++;
                }
                bArr = bArr3;
                if (bArr != null) {
                    arrayList.add(s5);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArr);
            }
            bArr = null;
            if (bArr != null) {
            }
        }
        return arrayList;
    }

    @Override // R0.d
    public final Object b() {
        return this.f5691e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    @Override // R0.d
    public final void j(XmlPullParser xmlPullParser) {
        int i9 = 0;
        C1371n c1371n = new C1371n();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new e("FourCC", 0);
        }
        String str = (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) ? "video/avc" : (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) ? "audio/mp4a-latm" : (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) ? "application/ttml+xml" : (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) ? "audio/ac3" : (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) ? "audio/eac3" : attributeValue.equalsIgnoreCase("dtsc") ? "audio/vnd.dts" : (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) ? "audio/vnd.dts.hd" : attributeValue.equalsIgnoreCase("dtse") ? "audio/vnd.dts.hd;profile=lbr" : attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        int intValue = ((Integer) c("Type")).intValue();
        if (intValue == 2) {
            ArrayList m = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            c1371n.l = AbstractC1341D.n("video/mp4");
            c1371n.f16937t = d.i(xmlPullParser, "MaxWidth");
            c1371n.f16938u = d.i(xmlPullParser, "MaxHeight");
            c1371n.f16933p = m;
        } else if (intValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int i10 = d.i(xmlPullParser, "Channels");
            int i11 = d.i(xmlPullParser, "SamplingRate");
            ArrayList m2 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean isEmpty = m2.isEmpty();
            ArrayList arrayList = m2;
            if (isEmpty) {
                arrayList = m2;
                if ("audio/mp4a-latm".equals(str)) {
                    arrayList = Collections.singletonList(AbstractC0350b.a(i11, i10));
                }
            }
            c1371n.l = AbstractC1341D.n("audio/mp4");
            c1371n.f16910E = i10;
            c1371n.f16911F = i11;
            c1371n.f16933p = arrayList;
        } else if (intValue == 3) {
            String str2 = (String) c("Subtype");
            if (str2 != null) {
                if (str2.equals("CAPT")) {
                    i9 = 64;
                } else if (str2.equals("DESC")) {
                    i9 = 1024;
                }
            }
            c1371n.l = AbstractC1341D.n("application/mp4");
            c1371n.f16925f = i9;
        } else {
            c1371n.l = AbstractC1341D.n("application/mp4");
        }
        c1371n.f16920a = xmlPullParser.getAttributeValue(null, "Index");
        c1371n.f16921b = (String) c("Name");
        c1371n.m = AbstractC1341D.n(str);
        c1371n.f16927h = d.i(xmlPullParser, "Bitrate");
        c1371n.f16923d = (String) c("Language");
        this.f5691e = new C1372o(c1371n);
    }
}
