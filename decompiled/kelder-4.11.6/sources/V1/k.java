package V1;

import H1.C0144a;
import H1.C0155l;
import X2.AbstractC0268j3;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k extends t {
    public static final Parcelable.Creator<k> CREATOR = new U2.x(5);

    /* renamed from: U, reason: collision with root package name */
    public j f3460U;

    /* renamed from: V, reason: collision with root package name */
    public final String f3461V;

    public k(p pVar) {
        this.f3516T = pVar;
        this.f3461V = "get_token";
    }

    @Override // V1.t
    public final void b() {
        j jVar = this.f3460U;
        if (jVar != null) {
            jVar.f3453d = false;
            jVar.f3452c = null;
            this.f3460U = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3461V;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004c A[Catch: all -> 0x008b, TRY_ENTER, TryCatch #1 {, blocks: (B:7:0x001c, B:26:0x0025, B:32:0x004c, B:36:0x0056, B:43:0x0043, B:40:0x0033), top: B:6:0x001c, inners: #0 }] */
    @Override // V1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k(V1.n r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.f(r8, r0)
            V1.j r0 = new V1.j
            V1.p r1 = r7.d()
            androidx.fragment.app.M r1 = r1.e()
            if (r1 == 0) goto L12
            goto L16
        L12:
            android.content.Context r1 = H1.w.a()
        L16:
            r0.<init>(r1, r8)
            r7.f3460U = r0
            monitor-enter(r0)
            boolean r1 = r0.f3453d     // Catch: java.lang.Throwable -> L8b
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L25
            monitor-exit(r0)
        L23:
            r1 = r2
            goto L5f
        L25:
            int r1 = r0.j     // Catch: java.lang.Throwable -> L8b
            N1.D r4 = N1.D.f2577a     // Catch: java.lang.Throwable -> L8b
            java.lang.Class<N1.D> r4 = N1.D.class
            boolean r5 = S1.a.b(r4)     // Catch: java.lang.Throwable -> L8b
            if (r5 == 0) goto L33
        L31:
            r1 = r2
            goto L47
        L33:
            N1.D r5 = N1.D.f2577a     // Catch: java.lang.Throwable -> L42
            java.util.ArrayList r6 = N1.D.f2578b     // Catch: java.lang.Throwable -> L42
            int[] r1 = new int[]{r1}     // Catch: java.lang.Throwable -> L42
            N1.C r1 = r5.h(r6, r1)     // Catch: java.lang.Throwable -> L42
            int r1 = r1.f2576S     // Catch: java.lang.Throwable -> L42
            goto L47
        L42:
            r1 = move-exception
            S1.a.a(r4, r1)     // Catch: java.lang.Throwable -> L8b
            goto L31
        L47:
            r4 = -1
            if (r1 != r4) goto L4c
            monitor-exit(r0)
            goto L23
        L4c:
            android.content.Context r1 = r0.f3450a     // Catch: java.lang.Throwable -> L8b
            android.content.Intent r1 = N1.D.e(r1)     // Catch: java.lang.Throwable -> L8b
            if (r1 != 0) goto L56
            r1 = r2
            goto L5e
        L56:
            r0.f3453d = r3     // Catch: java.lang.Throwable -> L8b
            android.content.Context r4 = r0.f3450a     // Catch: java.lang.Throwable -> L8b
            r4.bindService(r1, r0, r3)     // Catch: java.lang.Throwable -> L8b
            r1 = r3
        L5e:
            monitor-exit(r0)
        L5f:
            if (r1 != 0) goto L62
            return r2
        L62:
            V1.p r0 = r7.d()
            U2.d r0 = r0.f3498W
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.f3142T
            V1.q r0 = (V1.q) r0
            android.view.View r0 = r0.f3510W
            if (r0 == 0) goto L76
            r0.setVisibility(r2)
            goto L7d
        L76:
            java.lang.String r8 = "progressBar"
            kotlin.jvm.internal.l.k(r8)
            r8 = 0
            throw r8
        L7d:
            A.f r0 = new A.f
            r1 = 12
            r0.<init>(r1, r7, r8)
            V1.j r8 = r7.f3460U
            if (r8 == 0) goto L8a
            r8.f3452c = r0
        L8a:
            return r3
        L8b:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.k.k(V1.n):int");
    }

    public final void l(n request, Bundle result) {
        o oVar;
        C0144a a3;
        String str;
        String string;
        C0155l c0155l;
        kotlin.jvm.internal.l.f(request, "request");
        kotlin.jvm.internal.l.f(result, "result");
        try {
            a3 = AbstractC0268j3.a(result, request.f3468V);
            str = request.f3483k0;
            string = result.getString("com.facebook.platform.extra.ID_TOKEN");
        } catch (H1.q e6) {
            n nVar = d().f3500Y;
            String message = e6.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            oVar = new o(nVar, 3, null, TextUtils.join(": ", arrayList), null);
        }
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                c0155l = new C0155l(string, str);
                oVar = new o(request, 1, a3, c0155l, null, null);
                d().d(oVar);
            } catch (Exception e7) {
                throw new H1.q(e7.getMessage());
            }
        }
        c0155l = null;
        oVar = new o(request, 1, a3, c0155l, null, null);
        d().d(oVar);
    }

    public k(Parcel parcel) {
        super(parcel);
        this.f3461V = "get_token";
    }
}
