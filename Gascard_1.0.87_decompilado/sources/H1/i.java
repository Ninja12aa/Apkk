package H1;

import O2.U7;
import android.text.TextUtils;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f1413a = new Object();

    public static final int a(int[] iArr) {
        boolean z3;
        int i6;
        if (iArr.length != 0) {
            int i7 = iArr[0];
            int i8 = 1;
            L5.d dVar = new L5.d(1, iArr.length - 1, 1);
            int i9 = dVar.f1944L;
            int i10 = dVar.f1945M;
            if (i10 <= 0 ? 1 >= i9 : 1 <= i9) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                i8 = i9;
            }
            while (z3) {
                if (i8 == i9) {
                    if (z3) {
                        z3 = false;
                        i6 = i8;
                    } else {
                        throw new NoSuchElementException();
                    }
                } else {
                    i6 = i8 + i10;
                }
                i7 *= iArr[i8];
                i8 = i6;
            }
            return i7;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final File b() {
        if (R1.a.b(i.class)) {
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
            R1.a.a(th, i.class);
            return null;
        }
    }

    public String c(String str) {
        List list;
        int i6;
        boolean z3;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            G5.i.f("str", str);
            int length = str.length() - 1;
            int i7 = 0;
            boolean z4 = false;
            while (i7 <= length) {
                if (!z4) {
                    i6 = i7;
                } else {
                    i6 = length;
                }
                if (G5.i.g(str.charAt(i6), 32) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z4) {
                    if (!z3) {
                        z4 = true;
                    } else {
                        i7++;
                    }
                } else {
                    if (!z3) {
                        break;
                    }
                    length--;
                }
            }
            String obj = str.subSequence(i7, length + 1).toString();
            Pattern compile = Pattern.compile("\\s+");
            G5.i.e("compile(...)", compile);
            G5.i.f("input", obj);
            O5.h.p(0);
            Matcher matcher = compile.matcher(obj);
            if (!matcher.find()) {
                list = U7.a(obj.toString());
            } else {
                ArrayList arrayList = new ArrayList(10);
                int i8 = 0;
                do {
                    arrayList.add(obj.subSequence(i8, matcher.start()).toString());
                    i8 = matcher.end();
                } while (matcher.find());
                arrayList.add(obj.subSequence(i8, obj.length()).toString());
                list = arrayList;
            }
            String join = TextUtils.join(" ", (String[]) list.toArray(new String[0]));
            G5.i.e("join(\" \", strArray)", join);
            return join;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public int[] d(String str) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            G5.i.f("texts", str);
            int[] iArr = new int[RecognitionOptions.ITF];
            String c6 = c(str);
            Charset forName = Charset.forName("UTF-8");
            G5.i.e("forName(\"UTF-8\")", forName);
            byte[] bytes = c6.getBytes(forName);
            G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
            for (int i6 = 0; i6 < 128; i6++) {
                if (i6 < bytes.length) {
                    iArr[i6] = bytes[i6] & 255;
                } else {
                    iArr[i6] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
