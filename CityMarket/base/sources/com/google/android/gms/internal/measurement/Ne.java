package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ExecutionSequencer;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SequentialExecutor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ne implements Ze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListenableFuture f17604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1987ze f17605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SequentialExecutor f17606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Dd f17607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.m f17608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ff f17609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f17610h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutionSequencer f17611i = ExecutionSequencer.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ListenableFuture f17612j = null;

    public Ne(String str, ListenableFuture listenableFuture, InterfaceC1987ze interfaceC1987ze, Executor executor, Dd dd2, com.google.common.base.m mVar, Ff ff) {
        this.f17603a = str;
        this.f17604b = com.google.common.util.concurrent.t.d(listenableFuture);
        this.f17605c = interfaceC1987ze;
        this.f17606d = new SequentialExecutor(executor);
        this.f17607e = dd2;
        this.f17608f = mVar;
        this.f17609g = ff;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:13:0x0016, B:14:0x0018, B:16:0x001c, B:17:0x0033, B:18:0x0035), top: B:25:0x0003, inners: #0 }] */
    public final ListenableFuture a(final com.google.common.util.concurrent.j jVar, final Executor executor) {
        final ListenableFuture listenableFuture;
        synchronized (this.f17610h) {
            ListenableFuture listenableFuture2 = this.f17612j;
            if (listenableFuture2 == null || !listenableFuture2.isDone()) {
                if (this.f17612j == null) {
                    this.f17612j = com.google.common.util.concurrent.t.d(this.f17611i.b(dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Ge
                        @Override // com.google.common.util.concurrent.i
                        public final ListenableFuture call() {
                            final Ne ne2 = this.f17451a;
                            try {
                                return com.google.common.util.concurrent.t.c(ne2.b((Uri) com.google.common.util.concurrent.t.b(ne2.f17604b)));
                            } catch (IOException e10) {
                                Ce ce2 = new Ce(ne2, null);
                                com.google.common.base.m mVar = ne2.f17608f;
                                if (mVar.b()) {
                                    return ((e10 instanceof Pd) || (e10.getCause() instanceof Pd)) ? new com.google.common.util.concurrent.x.b(e10) : com.google.common.util.concurrent.t.f(((AbstractC1750le) mVar.a()).a(e10, ce2), dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Je
                                        @Override // com.google.common.util.concurrent.j
                                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                                            Ne ne3 = ne2;
                                            return com.google.common.util.concurrent.t.c(ne3.b((Uri) com.google.common.util.concurrent.t.b(ne3.f17604b)));
                                        }
                                    }), ne2.f17606d);
                                }
                                return new com.google.common.util.concurrent.x.b(e10);
                            }
                        }
                    }), this.f17606d));
                }
                listenableFuture = this.f17612j;
            } else {
                try {
                    com.google.common.util.concurrent.t.b(this.f17612j);
                } catch (ExecutionException unused) {
                    this.f17612j = null;
                }
                if (this.f17612j == null) {
                    this.f17612j = com.google.common.util.concurrent.t.d(this.f17611i.b(dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Ge
                        @Override // com.google.common.util.concurrent.i
                        public final ListenableFuture call() {
                            final Ne ne2 = this.f17451a;
                            try {
                                return com.google.common.util.concurrent.t.c(ne2.b((Uri) com.google.common.util.concurrent.t.b(ne2.f17604b)));
                            } catch (IOException e10) {
                                Ce ce2 = new Ce(ne2, null);
                                com.google.common.base.m mVar = ne2.f17608f;
                                if (mVar.b()) {
                                    return ((e10 instanceof Pd) || (e10.getCause() instanceof Pd)) ? new com.google.common.util.concurrent.x.b(e10) : com.google.common.util.concurrent.t.f(((AbstractC1750le) mVar.a()).a(e10, ce2), dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Je
                                        @Override // com.google.common.util.concurrent.j
                                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                                            Ne ne3 = ne2;
                                            return com.google.common.util.concurrent.t.c(ne3.b((Uri) com.google.common.util.concurrent.t.b(ne3.f17604b)));
                                        }
                                    }), ne2.f17606d);
                                }
                                return new com.google.common.util.concurrent.x.b(e10);
                            }
                        }
                    }), this.f17606d));
                }
                listenableFuture = this.f17612j;
            }
            throw th;
        }
        return this.f17611i.b(dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Ee
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture call() {
                final Ne ne2 = this.f17387a;
                final com.google.common.util.concurrent.g.a aVarF = com.google.common.util.concurrent.t.f(listenableFuture, new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Fe
                    @Override // com.google.common.util.concurrent.j
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        ListenableFuture listenableFuture3;
                        Ne ne3 = ne2;
                        synchronized (ne3.f17610h) {
                            listenableFuture3 = ne3.f17612j;
                        }
                        return listenableFuture3;
                    }
                }, com.google.common.util.concurrent.C.a());
                final com.google.common.util.concurrent.g.a aVarF2 = com.google.common.util.concurrent.t.f(aVarF, jVar, executor);
                return com.google.common.util.concurrent.t.f(aVarF2, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.He
                    @Override // com.google.common.util.concurrent.j
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        final Ne ne3 = ne2;
                        ListenableFuture listenableFuture3 = aVarF;
                        final ListenableFuture listenableFuture4 = aVarF2;
                        ne3.getClass();
                        if (com.google.common.util.concurrent.t.b(listenableFuture3).equals(com.google.common.util.concurrent.t.b(listenableFuture4))) {
                            return com.google.common.util.concurrent.t.c(obj);
                        }
                        com.google.common.util.concurrent.g.a aVarF3 = com.google.common.util.concurrent.t.f(listenableFuture4, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Ie
                            @Override // com.google.common.util.concurrent.j
                            public final /* synthetic */ ListenableFuture apply(Object obj2) throws IOException {
                                Ne ne4 = ne3;
                                ListenableFuture listenableFuture5 = listenableFuture4;
                                ne4.c((Uri) com.google.common.util.concurrent.t.b(ne4.f17604b), obj2);
                                synchronized (ne4.f17610h) {
                                    ne4.f17612j = listenableFuture5;
                                }
                                return com.google.common.util.concurrent.t.c(obj2);
                            }
                        }), ne3.f17606d);
                        synchronized (ne3.f17610h) {
                        }
                        return aVarF3;
                    }
                }), com.google.common.util.concurrent.C.a());
            }
        }), com.google.common.util.concurrent.C.a());
    }

    public final Object b(Uri uri) throws IOException {
        InterfaceC1987ze interfaceC1987ze = this.f17605c;
        String str = this.f17603a;
        Dd dd2 = this.f17607e;
        try {
            try {
                Ff ff = this.f17609g;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5);
                sb2.append("Read ");
                sb2.append(str);
                Mf mfA = ff.a(sb2.toString(), zzze.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    C1564ae c1564aeA = C1564ae.a();
                    Cd cdA = dd2.a(uri);
                    c1564aeA.getClass();
                    InputStream inputStreamB = C1564ae.b(cdA);
                    try {
                        O1 o1A = ((AbstractC1684hf) interfaceC1987ze).a().h().a(inputStreamB, ((AbstractC1684hf) interfaceC1987ze).b());
                        if (inputStreamB != null) {
                            inputStreamB.close();
                        }
                        mfA.close();
                        return o1A;
                    } catch (Throwable th) {
                        if (inputStreamB != null) {
                            try {
                                inputStreamB.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        mfA.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e10) {
                throw C1582bf.a(dd2, uri, e10, str);
            }
        } catch (FileNotFoundException e11) {
            Cd cdA2 = dd2.a(uri);
            if (cdA2.f17325a.b(cdA2.f17328d)) {
                throw e11;
            }
            return interfaceC1987ze.zza();
        }
    }

    public final void c(Uri uri, Object obj) throws IOException {
        String str = this.f17603a;
        Dd dd2 = this.f17607e;
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".tmp")).build();
        try {
            Ff ff = this.f17609g;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
            sb2.append("Write ");
            sb2.append(str);
            Mf mfA = ff.a(sb2.toString(), zzze.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                Nd nd2 = new Nd();
                try {
                    C1581be c1581beB = C1581be.b();
                    c1581beB.f17917a = new Nd[]{nd2};
                    OutputStream outputStream = (OutputStream) c1581beB.a(dd2.a(uriBuild));
                    try {
                        ((InterfaceC1806p2) obj).c(outputStream);
                        if (nd2.f17602b == null) {
                            throw new Td("Cannot sync underlying stream");
                        }
                        nd2.f17601a.flush();
                        nd2.f17602b.f17783a.getFD().sync();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        mfA.close();
                        Cd cdA = dd2.a(uriBuild);
                        Cd cdA2 = dd2.a(uri);
                        InterfaceC1598ce interfaceC1598ce = cdA.f17325a;
                        if (interfaceC1598ce != cdA2.f17325a) {
                            throw new Td("Cannot rename file across backends");
                        }
                        interfaceC1598ce.f(cdA.f17328d, cdA2.f17328d);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    throw C1582bf.a(dd2, uri, e10, str);
                }
            } catch (Throwable th3) {
                try {
                    mfA.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e11) {
            Cd cdA3 = dd2.a(uriBuild);
            if (cdA3.f17325a.b(cdA3.f17328d)) {
                try {
                    Cd cdA4 = dd2.a(uriBuild);
                    cdA4.f17325a.e(cdA4.f17328d);
                } catch (IOException e12) {
                    e11.addSuppressed(e12);
                }
            }
            throw e11;
        }
    }
}
