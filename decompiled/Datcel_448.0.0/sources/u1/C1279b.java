package u1;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.Vector;
import org.apache.tika.utils.StringUtils;

/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279b {

    /* renamed from: a, reason: collision with root package name */
    public Object f16337a;

    public void a(int i9) {
        if (i9 < 0) {
            i9 = 0;
        }
        if (i9 > 5) {
            i9 = 5;
        }
        b("SETBOLD " + i9 + "\r\n");
    }

    public void b(String str) {
        byte[] bArr;
        if (str.equals(StringUtils.EMPTY)) {
            return;
        }
        try {
            bArr = str.getBytes("GB18030");
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
            bArr = null;
        }
        for (byte b9 : bArr) {
            ((Vector) this.f16337a).add(Byte.valueOf(b9));
        }
    }

    public C1279b(Field field) {
        this.f16337a = field;
        field.setAccessible(true);
    }
}
