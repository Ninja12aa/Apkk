package G0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import v0.C1348K;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class c implements N0.a {

    /* renamed from: a, reason: collision with root package name */
    public final long f2303a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2304b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2305c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2306d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2307e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2308f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2309g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2310h;

    /* renamed from: i, reason: collision with root package name */
    public final u f2311i;

    /* renamed from: j, reason: collision with root package name */
    public final t f2312j;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f2313k;
    public final i l;
    public final List m;

    public c(long j9, long j10, long j11, boolean z8, long j12, long j13, long j14, long j15, i iVar, u uVar, t tVar, Uri uri, ArrayList arrayList) {
        this.f2303a = j9;
        this.f2304b = j10;
        this.f2305c = j11;
        this.f2306d = z8;
        this.f2307e = j12;
        this.f2308f = j13;
        this.f2309g = j14;
        this.f2310h = j15;
        this.l = iVar;
        this.f2311i = uVar;
        this.f2313k = uri;
        this.f2312j = tVar;
        this.m = arrayList;
    }

    @Override // N0.a
    public final Object a(List list) {
        long j9;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C1348K());
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= this.m.size()) {
                break;
            }
            if (((C1348K) linkedList.peek()).f16777a != i9) {
                long c3 = c(i9);
                if (c3 != -9223372036854775807L) {
                    j10 += c3;
                }
            } else {
                h b9 = b(i9);
                List list2 = b9.f2337c;
                C1348K c1348k = (C1348K) linkedList.poll();
                int i10 = c1348k.f16777a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i11 = c1348k.f16778b;
                    a aVar = (a) list2.get(i11);
                    List list3 = aVar.f2295c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((m) list3.get(c1348k.f16779c));
                        c1348k = (C1348K) linkedList.poll();
                        if (c1348k.f16777a != i10) {
                            break;
                        }
                    } while (c1348k.f16778b == i11);
                    j9 = j10;
                    arrayList2.add(new a(aVar.f2293a, aVar.f2294b, arrayList3, aVar.f2296d, aVar.f2297e, aVar.f2298f));
                    if (c1348k.f16777a != i10) {
                        break;
                    }
                    j10 = j9;
                }
                linkedList.addFirst(c1348k);
                arrayList.add(new h(b9.f2335a, b9.f2336b - j9, arrayList2, b9.f2338d));
                j10 = j9;
            }
            i9++;
        }
        long j11 = j10;
        long j12 = this.f2304b;
        return new c(this.f2303a, j12 != -9223372036854775807L ? j12 - j11 : -9223372036854775807L, this.f2305c, this.f2306d, this.f2307e, this.f2308f, this.f2309g, this.f2310h, this.l, this.f2311i, this.f2312j, this.f2313k, arrayList);
    }

    public final h b(int i9) {
        return (h) this.m.get(i9);
    }

    public final long c(int i9) {
        long j9;
        long j10;
        List list = this.m;
        if (i9 == list.size() - 1) {
            j9 = this.f2304b;
            if (j9 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j10 = ((h) list.get(i9)).f2336b;
        } else {
            j9 = ((h) list.get(i9 + 1)).f2336b;
            j10 = ((h) list.get(i9)).f2336b;
        }
        return j9 - j10;
    }

    public final long d(int i9) {
        return AbstractC1527v.M(c(i9));
    }
}
