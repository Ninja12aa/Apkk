package R0;

import B2.v;
import android.util.Base64;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import u1.o;
import u1.q;

/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: e, reason: collision with root package name */
    public boolean f5688e;

    /* renamed from: f, reason: collision with root package name */
    public UUID f5689f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f5690g;

    @Override // R0.d
    public final Object b() {
        UUID uuid = this.f5689f;
        byte[] a2 = o.a(uuid, null, this.f5690g);
        byte[] bArr = this.f5690g;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < bArr.length; i9 += 2) {
            sb.append((char) bArr[i9]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        byte b9 = decode[0];
        decode[0] = decode[3];
        decode[3] = b9;
        byte b10 = decode[1];
        decode[1] = decode[2];
        decode[2] = b10;
        byte b11 = decode[4];
        decode[4] = decode[5];
        decode[5] = b11;
        byte b12 = decode[6];
        decode[6] = decode[7];
        decode[7] = b12;
        return new a(uuid, a2, new q[]{new q(true, null, 8, decode, 0, 0, null)});
    }

    @Override // R0.d
    public final boolean d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // R0.d
    public final void f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f5688e = false;
        }
    }

    @Override // R0.d
    public final void j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f5688e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = v.j(1, 1, attributeValue);
            }
            this.f5689f = UUID.fromString(attributeValue);
        }
    }

    @Override // R0.d
    public final void k(XmlPullParser xmlPullParser) {
        if (this.f5688e) {
            this.f5690g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}
