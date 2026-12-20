package androidx.camera.core.impl.utils;

import D0.f;
import Q.h;
import Q.i;
import com.medallia.digital.mobilesdk.C2606t1;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f13805g = "Exif\u0000\u0000".getBytes(h.f6083d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExifData f13806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f13807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f13808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13811f;

    public b(OutputStream outputStream, ExifData exifData) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f13807b = new byte[1];
        this.f13808c = ByteBuffer.allocate(4);
        this.f13809d = 0;
        this.f13806a = exifData;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i10) throws IOException {
        byte b10 = (byte) (i10 & C2606t1.f25309c);
        byte[] bArr = this.f13807b;
        bArr[0] = b10;
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        ExifData exifData;
        int i12 = i10;
        int i13 = i11;
        while (true) {
            int i14 = this.f13810e;
            if ((i14 <= 0 && this.f13811f <= 0 && this.f13809d == 2) || i13 <= 0) {
                break;
            }
            if (i14 > 0) {
                int iMin = Math.min(i13, i14);
                i13 -= iMin;
                this.f13810e -= iMin;
                i12 += iMin;
            }
            int i15 = this.f13811f;
            if (i15 > 0) {
                int iMin2 = Math.min(i13, i15);
                ((FilterOutputStream) this).out.write(bArr, i12, iMin2);
                i13 -= iMin2;
                this.f13811f -= iMin2;
                i12 += iMin2;
            }
            if (i13 == 0) {
                return;
            }
            int i16 = this.f13809d;
            int i17 = 0;
            ByteBuffer byteBuffer = this.f13808c;
            if (i16 == 0) {
                int iMin3 = Math.min(i13, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i12, iMin3);
                i12 += iMin3;
                i13 -= iMin3;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                this.f13809d = 1;
                byteBuffer.rewind();
                Q.b bVar = new Q.b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                bVar.b((short) -31);
                i[][] iVarArr = ExifData.f13790d;
                int[] iArr = new int[iVarArr.length];
                int[] iArr2 = new int[iVarArr.length];
                i[] iVarArr2 = ExifData.f13789c;
                int length = iVarArr2.length;
                int i18 = 0;
                while (true) {
                    exifData = this.f13806a;
                    if (i18 >= length) {
                        break;
                    }
                    i iVar = iVarArr2[i18];
                    for (int i19 = i17; i19 < ExifData.f13790d.length; i19++) {
                        exifData.a(i19).remove(iVar.f6090b);
                    }
                    i18++;
                    i17 = 0;
                }
                boolean zIsEmpty = exifData.a(1).isEmpty();
                ByteOrder byteOrder = exifData.f13794b;
                if (!zIsEmpty) {
                    exifData.a(0).put(ExifData.f13789c[1].f6090b, h.a(0L, byteOrder));
                }
                if (!exifData.a(2).isEmpty()) {
                    exifData.a(0).put(ExifData.f13789c[2].f6090b, h.a(0L, byteOrder));
                }
                if (!exifData.a(3).isEmpty()) {
                    exifData.a(1).put(ExifData.f13789c[3].f6090b, h.a(0L, byteOrder));
                }
                for (int i20 = 0; i20 < ExifData.f13790d.length; i20++) {
                    Iterator<Map.Entry<String, h>> it = exifData.a(i20).entrySet().iterator();
                    int i21 = 0;
                    while (it.hasNext()) {
                        h value = it.next().getValue();
                        int i22 = h.f6085f[value.f6086a] * value.f6087b;
                        if (i22 > 4) {
                            i21 += i22;
                        }
                    }
                    iArr2[i20] = iArr2[i20] + i21;
                }
                int size = 8;
                for (int i23 = 0; i23 < ExifData.f13790d.length; i23++) {
                    if (!exifData.a(i23).isEmpty()) {
                        iArr[i23] = size;
                        size = (exifData.a(i23).size() * 12) + 6 + iArr2[i23] + size;
                    }
                }
                int i24 = size + 8;
                if (!exifData.a(1).isEmpty()) {
                    exifData.a(0).put(ExifData.f13789c[1].f6090b, h.a(iArr[1], byteOrder));
                }
                if (!exifData.a(2).isEmpty()) {
                    exifData.a(0).put(ExifData.f13789c[2].f6090b, h.a(iArr[2], byteOrder));
                }
                if (!exifData.a(3).isEmpty()) {
                    exifData.a(1).put(ExifData.f13789c[3].f6090b, h.a(iArr[3], byteOrder));
                }
                bVar.b((short) i24);
                bVar.write(f13805g);
                bVar.b(byteOrder == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                bVar.f6072b = byteOrder;
                bVar.b((short) 42);
                bVar.a((int) 8);
                for (int i25 = 0; i25 < ExifData.f13790d.length; i25++) {
                    if (!exifData.a(i25).isEmpty()) {
                        bVar.b((short) exifData.a(i25).size());
                        int size2 = (exifData.a(i25).size() * 12) + iArr[i25] + 2 + 4;
                        for (Map.Entry<String, h> entry : exifData.a(i25).entrySet()) {
                            i iVar2 = (i) ((HashMap) ExifData.b.f13799f.get(i25)).get(entry.getKey());
                            f.f(iVar2, "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.");
                            h value2 = entry.getValue();
                            int i26 = h.f6085f[value2.f6086a];
                            int i27 = value2.f6087b;
                            int i28 = i26 * i27;
                            bVar.b((short) iVar2.f6089a);
                            bVar.b((short) value2.f6086a);
                            bVar.a(i27);
                            if (i28 > 4) {
                                bVar.a(size2);
                                size2 += i28;
                            } else {
                                bVar.write(value2.f6088c);
                                if (i28 < 4) {
                                    for (int i29 = 4; i28 < i29; i29 = 4) {
                                        bVar.f6071a.write(0);
                                        i28++;
                                    }
                                }
                            }
                        }
                        bVar.a((int) 0);
                        Iterator<Map.Entry<String, h>> it2 = exifData.a(i25).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = it2.next().getValue().f6088c;
                            if (bArr2.length > 4) {
                                bVar.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                }
                bVar.f6072b = ByteOrder.BIG_ENDIAN;
            } else if (i16 != 1) {
                continue;
            } else {
                int iMin4 = Math.min(i13, 4 - byteBuffer.position());
                byteBuffer.put(bArr, i12, iMin4);
                i12 += iMin4;
                i13 -= iMin4;
                if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                    byteBuffer.rewind();
                }
                if (byteBuffer.position() < 4) {
                    return;
                }
                byteBuffer.rewind();
                short s10 = byteBuffer.getShort();
                if (s10 == -31) {
                    this.f13810e = (byteBuffer.getShort() & 65535) - 2;
                    this.f13809d = 2;
                } else if (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.f13811f = (byteBuffer.getShort() & 65535) - 2;
                } else {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.f13809d = 2;
                }
                byteBuffer.rewind();
            }
        }
        if (i13 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i12, i13);
        }
    }
}
