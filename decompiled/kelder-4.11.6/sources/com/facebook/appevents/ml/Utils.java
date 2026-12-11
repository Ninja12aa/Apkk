package com.facebook.appevents.ml;

import H1.w;
import S1.a;
import a5.AbstractC0617a;
import a5.o;
import android.text.TextUtils;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Utils {
    private static final String DIR_NAME = "facebook_ml/";
    public static final Utils INSTANCE = new Utils();

    private Utils() {
    }

    public static final File getMlDir() {
        if (a.b(Utils.class)) {
            return null;
        }
        try {
            File file = new File(w.a().getFilesDir(), DIR_NAME);
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
            return file;
        } catch (Throwable th) {
            a.a(Utils.class, th);
            return null;
        }
    }

    public static final Map<String, MTensor> parseModelWeights(File file) {
        Map<String, MTensor> map;
        Map<String, MTensor> map2 = null;
        if (a.b(Utils.class)) {
            return null;
        }
        try {
            l.f(file, "file");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int available = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                byte[] bArr = new byte[available];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                if (available < 4) {
                    return null;
                }
                ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, 4);
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                int i5 = wrap.getInt();
                int i6 = i5 + 4;
                if (available < i6) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(new String(bArr, 4, i5, AbstractC0617a.f5265a));
                JSONArray names = jSONObject.names();
                int length = names.length();
                String[] strArr = new String[length];
                for (int i7 = 0; i7 < length; i7++) {
                    strArr[i7] = names.getString(i7);
                }
                int i8 = 1;
                if (length > 1) {
                    Arrays.sort(strArr);
                }
                HashMap hashMap = new HashMap();
                int i9 = 0;
                while (i9 < length) {
                    String str = strArr[i9];
                    if (str == null) {
                        map = map2;
                    } else {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        int length2 = jSONArray.length();
                        int[] iArr = new int[length2];
                        map = map2;
                        for (int i10 = 0; i10 < length2; i10++) {
                            try {
                                int i11 = jSONArray.getInt(i10);
                                iArr[i10] = i11;
                                i8 *= i11;
                            } catch (Exception unused) {
                                return map;
                            } catch (Throwable th) {
                                th = th;
                                a.a(Utils.class, th);
                                return map;
                            }
                        }
                        int i12 = i8 * 4;
                        int i13 = i6 + i12;
                        if (i13 > available) {
                            return map;
                        }
                        ByteBuffer wrap2 = ByteBuffer.wrap(bArr, i6, i12);
                        wrap2.order(ByteOrder.LITTLE_ENDIAN);
                        MTensor mTensor = new MTensor(iArr);
                        wrap2.asFloatBuffer().get(mTensor.getData(), 0, i8);
                        hashMap.put(str, mTensor);
                        i6 = i13;
                    }
                    i9++;
                    map2 = map;
                    i8 = 1;
                }
                return hashMap;
            } catch (Exception unused2) {
                return map2;
            }
        } catch (Throwable th2) {
            th = th2;
            map = map2;
        }
    }

    public final String normalizeString(String str) {
        List list;
        if (a.b(this)) {
            return null;
        }
        try {
            l.f(str, "str");
            int length = str.length() - 1;
            int i5 = 0;
            boolean z2 = false;
            while (i5 <= length) {
                boolean z6 = l.h(str.charAt(!z2 ? i5 : length), 32) <= 0;
                if (z2) {
                    if (!z6) {
                        break;
                    }
                    length--;
                } else if (z6) {
                    i5++;
                } else {
                    z2 = true;
                }
            }
            String input = str.subSequence(i5, length + 1).toString();
            Pattern compile = Pattern.compile("\\s+");
            l.e(compile, "compile(...)");
            l.f(input, "input");
            o.l(0);
            Matcher matcher = compile.matcher(input);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i6 = 0;
                do {
                    arrayList.add(input.subSequence(i6, matcher.start()).toString());
                    i6 = matcher.end();
                } while (matcher.find());
                arrayList.add(input.subSequence(i6, input.length()).toString());
                list = arrayList;
            } else {
                list = G4.l.e(input.toString());
            }
            String join = TextUtils.join(" ", (String[]) list.toArray(new String[0]));
            l.e(join, "join(\" \", strArray)");
            return join;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final int[] vectorize(String texts, int i5) {
        if (a.b(this)) {
            return null;
        }
        try {
            l.f(texts, "texts");
            int[] iArr = new int[i5];
            String normalizeString = normalizeString(texts);
            Charset forName = Charset.forName("UTF-8");
            l.e(forName, "forName(\"UTF-8\")");
            byte[] bytes = normalizeString.getBytes(forName);
            l.e(bytes, "this as java.lang.String).getBytes(charset)");
            for (int i6 = 0; i6 < i5; i6++) {
                if (i6 < bytes.length) {
                    iArr[i6] = bytes[i6] & 255;
                } else {
                    iArr[i6] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }
}
