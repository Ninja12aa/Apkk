package dd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class c extends g {

    /* renamed from: b, reason: collision with root package name */
    private final int f26434b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f26435c;

    /* renamed from: d, reason: collision with root package name */
    private List f26436d;

    /* renamed from: e, reason: collision with root package name */
    private List f26437e;

    /* renamed from: f, reason: collision with root package name */
    private final long f26438f;

    /* renamed from: g, reason: collision with root package name */
    private long f26439g;

    private c(int i10, List list, List list2, long j10, long j11, boolean z10) {
        super(true);
        this.f26439g = 0L;
        this.f26434b = i10;
        this.f26436d = Collections.unmodifiableList(list);
        this.f26437e = Collections.unmodifiableList(list2);
        this.f26439g = j10;
        this.f26438f = j11;
        this.f26435c = z10;
    }

    public static c a(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int readInt = dataInputStream.readInt();
            long readLong = dataInputStream.readLong();
            long readLong2 = dataInputStream.readLong();
            boolean readBoolean = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < readInt; i10++) {
                arrayList.add(h.e(obj));
            }
            for (int i11 = 0; i11 < readInt - 1; i11++) {
                arrayList2.add(j.a(obj));
            }
            return new c(readInt, arrayList, arrayList2, readLong, readLong2, readBoolean);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(zd.a.b((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                c a10 = a(dataInputStream3);
                dataInputStream3.close();
                return a10;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static c e(c cVar) {
        try {
            return a(cVar.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public int b() {
        return this.f26434b;
    }

    public synchronized d c() {
        return new d(this.f26434b, d().i());
    }

    protected Object clone() {
        return e(this);
    }

    h d() {
        return (h) this.f26436d.get(0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f26434b == cVar.f26434b && this.f26435c == cVar.f26435c && this.f26438f == cVar.f26438f && this.f26439g == cVar.f26439g && this.f26436d.equals(cVar.f26436d)) {
            return this.f26437e.equals(cVar.f26437e);
        }
        return false;
    }

    @Override // dd.g, xd.c
    public synchronized byte[] getEncoded() {
        a a10;
        try {
            a10 = a.f().i(0).i(this.f26434b).j(this.f26439g).j(this.f26438f).a(this.f26435c);
            Iterator it = this.f26436d.iterator();
            while (it.hasNext()) {
                a10.c((h) it.next());
            }
            Iterator it2 = this.f26437e.iterator();
            while (it2.hasNext()) {
                a10.c((j) it2.next());
            }
        } catch (Throwable th) {
            throw th;
        }
        return a10.b();
    }

    public int hashCode() {
        int hashCode = ((((((this.f26434b * 31) + (this.f26435c ? 1 : 0)) * 31) + this.f26436d.hashCode()) * 31) + this.f26437e.hashCode()) * 31;
        long j10 = this.f26438f;
        int i10 = (hashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f26439g;
        return i10 + ((int) (j11 ^ (j11 >>> 32)));
    }
}
