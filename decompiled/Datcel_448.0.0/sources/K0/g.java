package K0;

import O0.A;
import O0.z;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import v0.C1342E;
import x4.AbstractC1451L;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f4035a;

    /* renamed from: b, reason: collision with root package name */
    public long f4036b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4037c;

    public g(int i9, URL url, long j9) {
        this.f4035a = i9;
        this.f4037c = url;
        this.f4036b = j9;
    }

    public static byte[] b(byte b9, DataInputStream dataInputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b9, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte readByte = dataInputStream.readByte();
            bArr[1] = readByte;
            byteArrayOutputStream.write(readByte);
        }
    }

    public AbstractC1451L a(byte[] bArr) {
        long j9;
        AbstractC1506a.c(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, z.f4966t);
        ArrayList arrayList = (ArrayList) this.f4037c;
        arrayList.add(str);
        int i9 = this.f4035a;
        if (i9 == 1) {
            if (!A.f4767a.matcher(str).matches() && !A.f4768b.matcher(str).matches()) {
                return null;
            }
            this.f4035a = 2;
            return null;
        }
        if (i9 != 2) {
            throw new IllegalStateException();
        }
        try {
            Matcher matcher = A.f4769c.matcher(str);
            if (matcher.find()) {
                String group = matcher.group(1);
                group.getClass();
                j9 = Long.parseLong(group);
            } else {
                j9 = -1;
            }
            if (j9 != -1) {
                this.f4036b = j9;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f4036b > 0) {
                this.f4035a = 3;
                return null;
            }
            AbstractC1451L D8 = AbstractC1451L.D(arrayList);
            arrayList.clear();
            this.f4035a = 1;
            this.f4036b = 0L;
            return D8;
        } catch (NumberFormatException e9) {
            throw C1342E.b(str, e9);
        }
    }
}
