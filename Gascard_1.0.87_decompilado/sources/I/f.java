package I;

import O2.AbstractC0212f7;
import android.os.Handler;
import android.os.Looper;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Handler f1440a;

    public static Handler a() {
        if (f1440a != null) {
            return f1440a;
        }
        synchronized (f.class) {
            try {
                if (f1440a == null) {
                    f1440a = AbstractC0212f7.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1440a;
    }

    public static final void b(FileOutputStream fileOutputStream, String str, Charset charset) {
        boolean z3;
        G5.i.f("charset", charset);
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            G5.i.e("getBytes(...)", bytes);
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        G5.i.c(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        G5.i.e("allocate(...)", allocate2);
        int i6 = 0;
        int i7 = 0;
        while (i6 < str.length()) {
            int min = Math.min(8192 - i7, str.length() - i6);
            int i8 = i6 + min;
            char[] array = allocate.array();
            G5.i.e("array(...)", array);
            str.getChars(i6, i8, array, i7);
            allocate.limit(min + i7);
            i7 = 1;
            if (i8 == str.length()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (onUnmappableCharacter.encode(allocate, allocate2, z3).isUnderflow()) {
                fileOutputStream.write(allocate2.array(), 0, allocate2.position());
                if (allocate.position() != allocate.limit()) {
                    allocate.put(0, allocate.get());
                } else {
                    i7 = 0;
                }
                allocate.clear();
                allocate2.clear();
                i6 = i8;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }
}
