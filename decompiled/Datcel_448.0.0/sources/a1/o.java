package a1;

import H1.C0043a;
import H1.C0045c;
import H1.C0046d;
import H1.C0048f;
import S0.f0;
import android.net.Uri;
import b1.C0421a;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import e1.C0673a;
import g1.C0750b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import p7.C1073K;
import s1.C1231d;
import t1.C1263d;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.C1526u;

/* loaded from: classes.dex */
public final class o implements t {

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f8372u = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: v, reason: collision with root package name */
    public static final R2.C f8373v = new R2.C(new f0(9));

    /* renamed from: w, reason: collision with root package name */
    public static final R2.C f8374w = new R2.C(new f0(10));

    /* renamed from: a, reason: collision with root package name */
    public boolean f8375a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8376b;

    /* renamed from: c, reason: collision with root package name */
    public int f8377c;

    /* renamed from: d, reason: collision with root package name */
    public i0 f8378d;

    /* renamed from: t, reason: collision with root package name */
    public int f8381t;

    /* renamed from: f, reason: collision with root package name */
    public C1073K f8380f = new C1073K();

    /* renamed from: e, reason: collision with root package name */
    public boolean f8379e = true;

    public final void a(int i9, ArrayList arrayList) {
        switch (i9) {
            case 0:
                arrayList.add(new C0043a());
                break;
            case 1:
                arrayList.add(new C0045c());
                break;
            case 2:
                arrayList.add(new C0046d((this.f8375a ? 1 : 0) | (this.f8376b ? 2 : 0)));
                break;
            case 3:
                arrayList.add(new C0421a((this.f8375a ? 1 : 0) | (this.f8376b ? 2 : 0)));
                break;
            case 4:
                q m = f8373v.m(0);
                if (m == null) {
                    arrayList.add(new f1.b());
                    break;
                } else {
                    arrayList.add(m);
                    break;
                }
            case 5:
                arrayList.add(new C0750b());
                break;
            case 6:
                arrayList.add(new C1231d(this.f8380f, this.f8379e ? 0 : 2));
                break;
            case 7:
                arrayList.add(new C1263d(this.f8377c | (this.f8375a ? 1 : 0) | (this.f8376b ? 2 : 0)));
                break;
            case 8:
                C1073K c1073k = this.f8380f;
                int i10 = this.f8379e ? 0 : 32;
                C1448I c1448i = AbstractC1451L.f17499b;
                arrayList.add(new u1.i(c1073k, i10, null, null, i0.f17552e, null));
                arrayList.add(new u1.l(this.f8380f, this.f8379e ? 0 : 16));
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                arrayList.add(new v1.d());
                break;
            case 10:
                arrayList.add(new H1.B());
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (this.f8378d == null) {
                    C1448I c1448i2 = AbstractC1451L.f17499b;
                    this.f8378d = i0.f17552e;
                }
                arrayList.add(new H1.F(1, !this.f8379e ? 1 : 0, this.f8380f, new C1526u(0L), new C0048f(0, this.f8378d)));
                break;
            case 12:
                arrayList.add(new I1.d());
                break;
            case 14:
                arrayList.add(new C0673a(this.f8381t));
                break;
            case 15:
                q m2 = f8374w.m(new Object[0]);
                if (m2 != null) {
                    arrayList.add(m2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new c1.b(1 ^ (this.f8379e ? 1 : 0), this.f8380f));
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                arrayList.add(new C0673a(1, (byte) 0));
                break;
            case 18:
                arrayList.add(new J1.a(0));
                break;
            case 19:
                arrayList.add(new C0673a(0, (byte) 0));
                break;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                arrayList.add(new J1.a(2));
                break;
            case 21:
                arrayList.add(new J1.a(1));
                break;
        }
    }

    @Override // a1.t
    public final synchronized q[] d() {
        return e(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x002e, B:15:0x0036, B:18:0x003c, B:21:0x0042, B:23:0x0045, B:27:0x004a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x002e, B:15:0x0036, B:18:0x003c, B:21:0x0042, B:23:0x0045, B:27:0x004a), top: B:2:0x0001 }] */
    @Override // a1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized q[] e(Uri uri, Map map) {
        ArrayList arrayList;
        String str;
        int n2;
        int o8;
        int i9;
        try {
            int[] iArr = f8372u;
            arrayList = new ArrayList(21);
            List list = (List) map.get(HttpHeaders.CONTENT_TYPE);
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
                n2 = P7.i.n(str);
                if (n2 != -1) {
                    a(n2, arrayList);
                }
                o8 = P7.i.o(uri);
                if (o8 != -1 && o8 != n2) {
                    a(o8, arrayList);
                }
                for (i9 = 0; i9 < 21; i9++) {
                    int i10 = iArr[i9];
                    if (i10 != n2 && i10 != o8) {
                        a(i10, arrayList);
                    }
                }
            }
            str = null;
            n2 = P7.i.n(str);
            if (n2 != -1) {
            }
            o8 = P7.i.o(uri);
            if (o8 != -1) {
                a(o8, arrayList);
            }
            while (i9 < 21) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return (q[]) arrayList.toArray(new q[0]);
    }
}
