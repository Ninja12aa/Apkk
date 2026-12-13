package n1;

import j1.C0856a;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import s8.k;
import v0.C1340C;

/* renamed from: n1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1003a extends android.support.v4.media.session.b {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f14333g = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: e, reason: collision with root package name */
    public final CharsetDecoder f14334e = StandardCharsets.UTF_8.newDecoder();

    /* renamed from: f, reason: collision with root package name */
    public final CharsetDecoder f14335f = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // android.support.v4.media.session.b
    public final C1340C j(C0856a c0856a, ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder = this.f14335f;
        CharsetDecoder charsetDecoder2 = this.f14334e;
        String str2 = null;
        try {
            str = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = charBuffer;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new C1340C(new C1005c(bArr, null, null));
        }
        Matcher matcher = f14333g.matcher(str);
        String str3 = null;
        for (int i9 = 0; matcher.find(i9); i9 = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String v9 = k.v(group);
                v9.getClass();
                if (v9.equals("streamurl")) {
                    str3 = group2;
                } else if (v9.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new C1340C(new C1005c(bArr, str2, str3));
    }
}
