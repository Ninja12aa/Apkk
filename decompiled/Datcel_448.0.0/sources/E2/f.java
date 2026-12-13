package E2;

import P7.h;
import android.text.TextUtils;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;
import q2.s;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f2051a = new f();

    public static final int a(int[] iArr) {
        int i9;
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int i10 = iArr[0];
        M7.f fVar = new M7.f(1, iArr.length - 1, 1);
        int i11 = fVar.f4413c;
        int i12 = fVar.f4412b;
        boolean z8 = i11 <= 0 ? 1 >= i12 : 1 <= i12;
        int i13 = z8 ? 1 : i12;
        while (z8) {
            if (i13 != i12) {
                i9 = i13 + i11;
            } else {
                if (!z8) {
                    throw new NoSuchElementException();
                }
                z8 = false;
                i9 = i13;
            }
            i10 *= iArr[i13];
            i13 = i9;
        }
        return i10;
    }

    public static final File b() {
        if (O2.a.b(f.class)) {
            return null;
        }
        try {
            File file = new File(s.a().getFilesDir(), "facebook_ml/");
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
            return file;
        } catch (Throwable th) {
            O2.a.a(th, f.class);
            return null;
        }
    }

    public String c(String str) {
        List list;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            k.f(str, "str");
            int length = str.length() - 1;
            int i9 = 0;
            boolean z8 = false;
            while (i9 <= length) {
                boolean z9 = k.h(str.charAt(!z8 ? i9 : length), 32) <= 0;
                if (z8) {
                    if (!z9) {
                        break;
                    }
                    length--;
                } else if (z9) {
                    i9++;
                } else {
                    z8 = true;
                }
            }
            String input = str.subSequence(i9, length + 1).toString();
            Pattern compile = Pattern.compile("\\s+");
            k.e(compile, "compile(...)");
            k.f(input, "input");
            h.M(0);
            Matcher matcher = compile.matcher(input);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i10 = 0;
                do {
                    arrayList.add(input.subSequence(i10, matcher.start()).toString());
                    i10 = matcher.end();
                } while (matcher.find());
                arrayList.add(input.subSequence(i10, input.length()).toString());
                list = arrayList;
            } else {
                list = AbstractC1198l.m(input.toString());
            }
            String join = TextUtils.join(StringUtils.SPACE, (String[]) list.toArray(new String[0]));
            k.e(join, "join(\" \", strArray)");
            return join;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public int[] d(String texts) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            k.f(texts, "texts");
            int[] iArr = new int[128];
            String c3 = c(texts);
            Charset forName = Charset.forName("UTF-8");
            k.e(forName, "forName(\"UTF-8\")");
            byte[] bytes = c3.getBytes(forName);
            k.e(bytes, "this as java.lang.String).getBytes(charset)");
            for (int i9 = 0; i9 < 128; i9++) {
                if (i9 < bytes.length) {
                    iArr[i9] = bytes[i9] & ForkServer.ERROR;
                } else {
                    iArr[i9] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
