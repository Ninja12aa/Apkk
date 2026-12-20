package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28078a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28079b = new byte[128];

    public X() {
        byte[] bArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            bArr = this.f28079b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.f28078a;
            if (i10 >= bArr2.length) {
                bArr[65] = bArr[97];
                bArr[66] = bArr[98];
                bArr[67] = bArr[99];
                bArr[68] = bArr[100];
                bArr[69] = bArr[101];
                bArr[70] = bArr[102];
                return;
            }
            bArr[bArr2[i10]] = (byte) i10;
            i10++;
        }
    }
}
