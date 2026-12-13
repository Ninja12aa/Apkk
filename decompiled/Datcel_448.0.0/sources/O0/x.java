package O0;

import android.os.Handler;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import x4.AbstractC1451L;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class x implements W0.k {

    /* renamed from: a, reason: collision with root package name */
    public final DataInputStream f4958a;

    /* renamed from: b, reason: collision with root package name */
    public final K0.g f4959b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f4960c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f4961d;

    public x(z zVar, InputStream inputStream) {
        this.f4961d = zVar;
        this.f4958a = new DataInputStream(inputStream);
        K0.g gVar = new K0.g();
        gVar.f4037c = new ArrayList();
        gVar.f4035a = 1;
        this.f4959b = gVar;
    }

    @Override // W0.k
    public final void a() {
        String str;
        while (!this.f4960c) {
            byte readByte = this.f4958a.readByte();
            if (readByte == 36) {
                int readUnsignedByte = this.f4958a.readUnsignedByte();
                int readUnsignedShort = this.f4958a.readUnsignedShort();
                byte[] bArr = new byte[readUnsignedShort];
                this.f4958a.readFully(bArr, 0, readUnsignedShort);
                H h9 = (H) this.f4961d.f4969c.get(Integer.valueOf(readUnsignedByte));
                if (h9 != null && !this.f4961d.f4972f) {
                    h9.f4812e.add(bArr);
                }
            } else if (this.f4961d.f4972f) {
                continue;
            } else {
                A0.l lVar = this.f4961d.f4967a;
                K0.g gVar = this.f4959b;
                DataInputStream dataInputStream = this.f4958a;
                gVar.getClass();
                AbstractC1451L a2 = gVar.a(K0.g.b(readByte, dataInputStream));
                while (a2 == null) {
                    if (gVar.f4035a == 3) {
                        long j9 = gVar.f4036b;
                        if (j9 <= 0) {
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        int l = D3.c.l(j9);
                        AbstractC1506a.i(l != -1);
                        byte[] bArr2 = new byte[l];
                        dataInputStream.readFully(bArr2, 0, l);
                        AbstractC1506a.i(gVar.f4035a == 3);
                        if (l > 0) {
                            int i9 = l - 1;
                            if (bArr2[i9] == 10) {
                                if (l > 1) {
                                    int i10 = l - 2;
                                    if (bArr2[i10] == 13) {
                                        str = new String(bArr2, 0, i10, z.f4966t);
                                        ArrayList arrayList = (ArrayList) gVar.f4037c;
                                        arrayList.add(str);
                                        a2 = AbstractC1451L.D(arrayList);
                                        ((ArrayList) gVar.f4037c).clear();
                                        gVar.f4035a = 1;
                                        gVar.f4036b = 0L;
                                    }
                                }
                                str = new String(bArr2, 0, i9, z.f4966t);
                                ArrayList arrayList2 = (ArrayList) gVar.f4037c;
                                arrayList2.add(str);
                                a2 = AbstractC1451L.D(arrayList2);
                                ((ArrayList) gVar.f4037c).clear();
                                gVar.f4035a = 1;
                                gVar.f4036b = 0L;
                            }
                        }
                        throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                    }
                    a2 = gVar.a(K0.g.b(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) lVar.f50b).post(new A6.l(19, lVar, a2));
            }
        }
    }

    @Override // W0.k
    public final void b() {
        this.f4960c = true;
    }
}
