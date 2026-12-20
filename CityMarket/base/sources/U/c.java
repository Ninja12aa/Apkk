package U;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import java.util.Locale;

/* JADX INFO: compiled from: InvalidJpegDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LargeJpegImageQuirk f8238a = (LargeJpegImageQuirk) T.b.f7904a.b(LargeJpegImageQuirk.class);

    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public final int a(byte[] bArr) {
        int i10;
        byte b10;
        if (this.f8238a == null || !(("Samsung".equalsIgnoreCase(Build.BRAND) && LargeJpegImageQuirk.f13859b.contains(Build.MODEL.toUpperCase(Locale.US))) || LargeJpegImageQuirk.c() || bArr.length > 10000000)) {
            return bArr.length;
        }
        int i11 = 2;
        while (i11 + 4 <= bArr.length && (b10 = bArr[i11]) == -1) {
            int i12 = i11 + 2;
            int i13 = ((bArr[i12] & 255) << 8) | (bArr[i11 + 3] & 255);
            if (b10 == -1 && bArr[i11 + 1] == -38) {
                while (true) {
                    i10 = i12 + 2;
                    if (i10 > bArr.length) {
                        break;
                    }
                    if (bArr[i12] != -1 || bArr[i12 + 1] != -39) {
                        i12++;
                    }
                    if (i10 != -1) {
                        return i10;
                    }
                    return bArr.length;
                }
            }
            i11 += i13 + 2;
        }
        i10 = -1;
        if (i10 != -1) {
            return i10;
        }
        return bArr.length;
    }
}
