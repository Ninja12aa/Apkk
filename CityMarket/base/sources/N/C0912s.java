package N;

import O.AbstractC0961l;
import O.T;
import O.q0;
import android.util.Size;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.InterfaceC1416c0;
import androidx.camera.core.V;
import androidx.camera.core.h0;
import androidx.camera.core.r0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: N.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: classes.dex */
public class C0912s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r0 f4814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f4815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r0 f4816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0901g f4817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0896b f4818f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f4813a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D f4819g = null;

    /* JADX INFO: renamed from: N.s$a */
    /* JADX INFO: compiled from: CaptureNode.java */
    public class a implements R.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I f4820a;

        public a(I i10) {
            this.f4820a = i10;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            Q.q.a();
            C0912s c0912s = C0912s.this;
            if (this.f4820a == c0912s.f4813a) {
                h0.f("CaptureNode", "request aborted, id=" + c0912s.f4813a.f4732a);
                D d10 = c0912s.f4819g;
                if (d10 != null) {
                    d10.f4713b = null;
                }
                c0912s.f4813a = null;
            }
        }

        @Override // R.c
        public final /* bridge */ /* synthetic */ void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: N.s$b */
    /* JADX INFO: compiled from: CaptureNode.java */
    public static abstract class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AbstractC0961l f4823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f4824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f4825d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AbstractC0961l f4822a = new a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public T f4826e = null;

        /* JADX INFO: renamed from: N.s$b$a */
        /* JADX INFO: compiled from: CaptureNode.java */
        public class a extends AbstractC0961l {
            public a(b bVar) {
            }
        }

        public abstract W.i<O.a> a();

        public abstract InterfaceC1416c0 b();

        public abstract int c();

        public abstract List<Integer> d();

        public abstract E e();

        public abstract W.i<I> f();

        public abstract Size g();

        public abstract boolean h();
    }

    public final int a() {
        int iB;
        Q.q.a();
        D0.f.g("The ImageReader is not initialized.", this.f4814b != null);
        r0 r0Var = this.f4814b;
        synchronized (r0Var.f13940a) {
            iB = r0Var.f13943d.b() - r0Var.f13941b;
        }
        return iB;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0080  */
    public final void b(InterfaceC1414b0 interfaceC1414b0) {
        boolean z10;
        I i10;
        I i11;
        Q.q.a();
        if (this.f4813a == null) {
            h0.f("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC1414b0);
            interfaceC1414b0.close();
            return;
        }
        q0 q0VarA = interfaceC1414b0.p0().a();
        if (((Integer) q0VarA.f5405a.get(this.f4813a.f4741j)) == null) {
            h0.f("CaptureNode", "Discarding ImageProxy which was acquired for another request, mCurrentRequest id = " + this.f4813a.f4732a + ", ImageProxy tagBundle keys = " + q0VarA.f5405a.keySet());
            interfaceC1414b0.close();
            return;
        }
        Q.q.a();
        C0901g c0901g = this.f4817e;
        Objects.requireNonNull(c0901g);
        c0901g.f4793a.accept(new C0902h(this.f4813a, interfaceC1414b0));
        I i12 = this.f4813a;
        C0896b c0896b = this.f4818f;
        if (c0896b != null) {
            z10 = c0896b.f4778h.size() > 1;
        }
        if (z10 && (i11 = this.f4813a) != null) {
            i11.f4733b.n(interfaceC1414b0.getFormat());
        }
        if (!z10 || ((i10 = this.f4813a) != null && i10.f4733b.l())) {
            this.f4813a = null;
        }
        h0.d("ProcessingRequest", "onImageCaptured: request ID = " + i12.f4732a);
        if (i12.f4744m != -1) {
            i12.a(100);
        }
        J j10 = (J) i12.f4740i;
        j10.getClass();
        Q.q.a();
        if (j10.f4751g) {
            return;
        }
        if (!j10.f4752h) {
            j10.b();
        }
        j10.f4749e.a(null);
    }

    public final void c(I i10) {
        Q.q.a();
        D0.f.g("only one capture stage is supported.", i10.f4742k.size() == 1);
        D0.f.g("Too many acquire images. Close image to be able to process next.", a() > 0);
        this.f4813a = i10;
        a aVar = new a(i10);
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        R.g.a aVar2 = R.g.f6424a;
        ListenableFuture<Void> listenableFuture = i10.f4743l;
        listenableFuture.c(new R.g.b(listenableFuture, aVar), bVarA);
    }

    public final void d(O.a aVar) {
        boolean z10;
        Q.q.a();
        I i10 = this.f4813a;
        if (i10 != null) {
            if (i10.f4732a == aVar.b()) {
                I i11 = this.f4813a;
                V vA = aVar.a();
                h0.g("ProcessingRequest", "onCaptureFailure: request ID = " + i11.f4732a, vA);
                J j10 = (J) i11.f4740i;
                j10.getClass();
                Q.q.a();
                if (j10.f4751g) {
                    return;
                }
                S s10 = j10.f4745a;
                s10.getClass();
                Q.q.a();
                int i12 = s10.f4772a;
                if (i12 > 0) {
                    z10 = true;
                    s10.f4772a = i12 - 1;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    Q.q.a();
                    s10.a().execute(new F6.m(6, s10, vA));
                }
                j10.a();
                j10.f4749e.c(vA);
                if (z10) {
                    Q q10 = (Q) j10.f4746b;
                    q10.getClass();
                    Q.q.a();
                    h0.a("TakePictureManagerImpl", "Add a new request for retrying.");
                    q10.f4766a.addFirst(s10);
                    q10.c();
                }
            }
        }
    }
}
