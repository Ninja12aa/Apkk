package O0;

import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.TreeSet;
import org.apache.tika.fork.ContentHandlerProxy;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: O0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0196g implements a1.q {

    /* renamed from: a, reason: collision with root package name */
    public final P0.i f4853a;

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f4854b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f4855c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4856d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4857e;

    /* renamed from: f, reason: collision with root package name */
    public final k f4858f;

    /* renamed from: g, reason: collision with root package name */
    public a1.s f4859g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4860h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f4861i;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f4862j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4863k;
    public long l;
    public long m;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C0196g(l lVar, int i9) {
        char c3;
        P0.i dVar;
        P0.i iVar;
        this.f4856d = i9;
        String str = lVar.f4885c.f16970n;
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                dVar = new P0.d(lVar, 0);
                iVar = dVar;
                break;
            case 1:
                dVar = new P0.e(lVar, 1);
                iVar = dVar;
                break;
            case 2:
            case '\b':
                dVar = new P0.c(lVar);
                iVar = dVar;
                break;
            case 3:
                dVar = lVar.f4887e.equals("MP4A-LATM") ? new P0.f(lVar) : new P0.a(lVar);
                iVar = dVar;
                break;
            case 4:
                dVar = new P0.b(lVar);
                iVar = dVar;
                break;
            case 5:
            case '\f':
            case '\r':
                dVar = new P0.j(lVar);
                iVar = dVar;
                break;
            case 6:
                dVar = new P0.g(lVar);
                iVar = dVar;
                break;
            case 7:
                dVar = new P0.e(lVar, 0);
                iVar = dVar;
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                dVar = new P0.h(lVar);
                iVar = dVar;
                break;
            case '\n':
                dVar = new P0.k(lVar);
                iVar = dVar;
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                dVar = new P0.d(lVar, 1);
                iVar = dVar;
                break;
            default:
                iVar = null;
                break;
        }
        iVar.getClass();
        this.f4853a = iVar;
        this.f4854b = new C1521p(65507);
        this.f4855c = new C1521p();
        this.f4857e = new Object();
        this.f4858f = new k();
        this.f4861i = -9223372036854775807L;
        this.f4862j = -1;
        this.l = -9223372036854775807L;
        this.m = -9223372036854775807L;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        synchronized (this.f4857e) {
            try {
                if (!this.f4863k) {
                    this.f4863k = true;
                }
                this.l = j9;
                this.m = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cc  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(a1.r rVar, a1.u uVar) {
        boolean z8;
        this.f4859g.getClass();
        int read = rVar.read(this.f4854b.f17717a, 0, 65507);
        if (read == -1) {
            return -1;
        }
        if (read == 0) {
            return 0;
        }
        this.f4854b.J(0);
        this.f4854b.I(read);
        C1521p c1521p = this.f4854b;
        C0198i c0198i = null;
        if (c1521p.a() >= 12) {
            int x8 = c1521p.x();
            byte b9 = (byte) (x8 >> 6);
            byte b10 = (byte) (x8 & 15);
            boolean z9 = ((x8 >> 4) & 1) == 1;
            if (b9 == 2) {
                int x9 = c1521p.x();
                boolean z10 = ((x9 >> 7) & 1) == 1;
                byte b11 = (byte) (x9 & 127);
                int D8 = c1521p.D();
                long z11 = c1521p.z();
                int k2 = c1521p.k();
                byte[] bArr = C0198i.f4870g;
                if (b10 > 0) {
                    byte[] bArr2 = new byte[b10 * 4];
                    z8 = true;
                    for (int i9 = 0; i9 < b10; i9++) {
                        c1521p.i(bArr2, i9 * 4, 4);
                    }
                } else {
                    z8 = true;
                }
                if (z9) {
                    c1521p.K(2);
                    short u6 = c1521p.u();
                    if (u6 != 0) {
                        c1521p.K(u6 * 4);
                    }
                }
                byte[] bArr3 = new byte[c1521p.a()];
                c1521p.i(bArr3, 0, c1521p.a());
                C0197h c0197h = new C0197h();
                c0197h.f4869f = bArr;
                c0197h.f4864a = z10;
                c0197h.f4865b = b11;
                AbstractC1506a.c((D8 < 0 || D8 > 65535) ? false : z8);
                c0197h.f4866c = 65535 & D8;
                c0197h.f4867d = z11;
                c0197h.f4868e = k2;
                c0197h.f4869f = bArr3;
                c0198i = new C0198i(c0197h);
                if (c0198i != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j9 = elapsedRealtime - 30;
                    k kVar = this.f4858f;
                    synchronized (kVar) {
                        if (((TreeSet) kVar.f4882d).size() >= 5000) {
                            throw new IllegalStateException("Queue size limit of 5000 reached.");
                        }
                        int i10 = c0198i.f4873c;
                        if (!kVar.f4881c) {
                            kVar.d();
                            kVar.f4880b = B2.x.r(i10 - 1);
                            kVar.f4881c = z8;
                            kVar.a(new C0199j(c0198i, elapsedRealtime));
                        } else if (Math.abs(k.b(i10, C0198i.a(kVar.f4879a))) >= 1000) {
                            kVar.f4880b = B2.x.r(i10 - 1);
                            ((TreeSet) kVar.f4882d).clear();
                            kVar.a(new C0199j(c0198i, elapsedRealtime));
                        } else if (k.b(i10, kVar.f4880b) > 0) {
                            kVar.a(new C0199j(c0198i, elapsedRealtime));
                        }
                    }
                    C0198i c3 = this.f4858f.c(j9);
                    if (c3 != null) {
                        if (!this.f4860h) {
                            if (this.f4861i == -9223372036854775807L) {
                                this.f4861i = c3.f4874d;
                            }
                            if (this.f4862j == -1) {
                                this.f4862j = c3.f4873c;
                            }
                            this.f4853a.b(this.f4861i);
                            this.f4860h = true;
                        }
                        synchronized (this.f4857e) {
                            try {
                                if (!this.f4863k) {
                                    do {
                                        C1521p c1521p2 = this.f4855c;
                                        byte[] bArr4 = c3.f4876f;
                                        c1521p2.getClass();
                                        c1521p2.H(bArr4, bArr4.length);
                                        this.f4853a.c(this.f4855c, c3.f4874d, c3.f4873c, c3.f4871a);
                                        c3 = this.f4858f.c(j9);
                                    } while (c3 != null);
                                } else if (this.l != -9223372036854775807L && this.m != -9223372036854775807L) {
                                    this.f4858f.d();
                                    this.f4853a.a(this.l, this.m);
                                    this.f4863k = false;
                                    this.l = -9223372036854775807L;
                                    this.m = -9223372036854775807L;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return 0;
                    }
                }
                return 0;
            }
        }
        z8 = true;
        if (c0198i != null) {
        }
        return 0;
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        this.f4853a.d(sVar, this.f4856d);
        sVar.j();
        sVar.h(new a1.v(-9223372036854775807L));
        this.f4859g = sVar;
    }

    @Override // a1.q
    public final void release() {
    }
}
