package x5;

import Y2.U4;
import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class b implements Serializable, Comparable {

    /* renamed from: V, reason: collision with root package name */
    public static final b f12617V = new b(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: S, reason: collision with root package name */
    public final byte[] f12618S;

    /* renamed from: T, reason: collision with root package name */
    public transient int f12619T;

    /* renamed from: U, reason: collision with root package name */
    public transient String f12620U;

    public b(byte[] data) {
        l.f(data, "data");
        this.f12618S = data;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(readInt, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[readInt];
        int i5 = 0;
        while (i5 < readInt) {
            int read = objectInputStream.read(bArr, i5, readInt - i5);
            if (read == -1) {
                throw new EOFException();
            }
            i5 += read;
        }
        b bVar = new b(bArr);
        Field declaredField = b.class.getDeclaredField("S");
        declaredField.setAccessible(true);
        declaredField.set(this, bVar.f12618S);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.f12618S.length);
        objectOutputStream.write(this.f12618S);
    }

    public int a() {
        return this.f12618S.length;
    }

    public String b() {
        byte[] bArr = this.f12618S;
        char[] cArr = new char[bArr.length * 2];
        int i5 = 0;
        for (byte b2 : bArr) {
            int i6 = i5 + 1;
            char[] cArr2 = y5.b.f12672a;
            cArr[i5] = cArr2[(b2 >> 4) & 15];
            i5 += 2;
            cArr[i6] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public byte[] c() {
        return this.f12618S;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b other = (b) obj;
        l.f(other, "other");
        int a3 = a();
        int a6 = other.a();
        int min = Math.min(a3, a6);
        for (int i5 = 0; i5 < min; i5++) {
            int d4 = d(i5) & 255;
            int d6 = other.d(i5) & 255;
            if (d4 != d6) {
                return d4 < d6 ? -1 : 1;
            }
        }
        if (a3 == a6) {
            return 0;
        }
        return a3 < a6 ? -1 : 1;
    }

    public byte d(int i5) {
        return this.f12618S[i5];
    }

    public boolean e(int i5, byte[] other, int i6, int i7) {
        l.f(other, "other");
        if (i5 < 0) {
            return false;
        }
        byte[] bArr = this.f12618S;
        return i5 <= bArr.length - i7 && i6 >= 0 && i6 <= other.length - i7 && U4.a(i5, i6, i7, bArr, other);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            int a3 = bVar.a();
            byte[] bArr = this.f12618S;
            if (a3 == bArr.length && bVar.e(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(b bVar, int i5) {
        return bVar.e(0, this.f12618S, 0, i5);
    }

    public int hashCode() {
        int i5 = this.f12619T;
        if (i5 != 0) {
            return i5;
        }
        int hashCode = Arrays.hashCode(this.f12618S);
        this.f12619T = hashCode;
        return hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x00ee, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0128, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x012c, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00ce, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x016b, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0172, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0164, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01a2, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01a5, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01a8, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0138, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01ab, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008e, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x007d, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00f6, code lost:
    
        if (r6 == 64) goto L183;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.b.toString():java.lang.String");
    }
}
