package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import r3.InterfaceC1721z;

/* renamed from: com.google.android.gms.internal.measurement.s7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0954s7 implements InterfaceC1721z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0981v7 f7563b;

    public /* synthetic */ C0954s7(C0981v7 c0981v7, int i5) {
        this.f7562a = i5;
        this.f7563b = c0981v7;
    }

    @Override // r3.InterfaceC1721z
    public final ListenableFuture apply(Object obj) {
        ListenableFuture listenableFuture;
        switch (this.f7562a) {
            case 0:
                C0981v7 c0981v7 = this.f7563b;
                synchronized (c0981v7.f7623i) {
                    listenableFuture = (ListenableFuture) c0981v7.f7617c;
                }
                return listenableFuture;
            case 1:
                C0981v7 c0981v72 = this.f7563b;
                return r3.K.d(c0981v72.d((Uri) r3.K.b((ListenableFuture) c0981v72.f7616b)));
            case 2:
                C0981v7 c0981v73 = this.f7563b;
                c0981v73.e((Uri) r3.K.b((ListenableFuture) c0981v73.f7616b), obj);
                return r3.N.f11627T;
            default:
                Uri uri = (Uri) obj;
                C0981v7 c0981v74 = this.f7563b;
                Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".bak")).build();
                try {
                    Y6 y6 = (Y6) c0981v74.f7620f;
                    W6 b2 = y6.b(build);
                    if (b2.f7176a.b(b2.f7179d)) {
                        W6 b4 = y6.b(build);
                        W6 b6 = y6.b(uri);
                        InterfaceC0910n7 interfaceC0910n7 = b6.f7176a;
                        InterfaceC0910n7 interfaceC0910n72 = b4.f7176a;
                        if (interfaceC0910n72 != interfaceC0910n7) {
                            throw new P4.c("Cannot rename file across backends");
                        }
                        interfaceC0910n72.e(b4.f7179d, b6.f7179d);
                    }
                    return r3.N.f11627T;
                } catch (IOException e6) {
                    return r3.K.c(e6);
                }
        }
    }
}
