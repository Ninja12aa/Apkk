package R4;

import B.C0036y;
import B.InterfaceC0007d0;
import B.K;
import B.z0;
import O2.AbstractC0186d1;
import O2.D5;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import q4.InterfaceC1622a;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements b3.e, K {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ m f3929H;

    public /* synthetic */ g(m mVar) {
        this.f3929H = mVar;
    }

    @Override // b3.e
    public void P(Exception exc) {
        n nVar = this.f3929H.f3952d;
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = exc.toString();
        }
        nVar.invoke(localizedMessage);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // B.K
    public void i(z0 z0Var) {
        boolean z3;
        C1853a c1853a;
        int limit;
        C1853a c1853a2;
        boolean z4;
        Bitmap createBitmap;
        InterfaceC0007d0 interfaceC0007d0 = z0Var.f344X;
        Image w6 = z0Var.f139L.w();
        if (w6 != null) {
            m mVar = this.f3929H;
            S4.c cVar = mVar.f3965r;
            S4.c cVar2 = S4.c.NORMAL;
            if (cVar == cVar2 && mVar.f3960m) {
                z0Var.close();
                return;
            }
            if (cVar == cVar2) {
                mVar.f3960m = true;
            }
            ?? obj = new Object();
            if (mVar.f3964q) {
                Bitmap a6 = AbstractC0186d1.a(z0Var);
                obj.f11428H = D5.a(a6);
                a6.recycle();
                Bitmap bitmap = (Bitmap) obj.f11428H;
                int e5 = interfaceC0007d0.e();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                c1853a2 = new C1853a(bitmap, e5);
                C1853a.d(-1, 1, elapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), e5);
            } else {
                int e6 = interfaceC0007d0.e();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                C1853a.c(e6);
                if (w6.getFormat() == 256 || w6.getFormat() == 35) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2.v.a("Only JPEG and YUV_420_888 are supported now", z3);
                Image.Plane[] planes = w6.getPlanes();
                if (w6.getFormat() == 256) {
                    int limit2 = w6.getPlanes()[0].getBuffer().limit();
                    if (w6.getFormat() == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    v2.v.a("Only JPEG is supported now", z4);
                    Image.Plane[] planes2 = w6.getPlanes();
                    if (planes2 != null && planes2.length == 1) {
                        ByteBuffer buffer = planes2[0].getBuffer();
                        buffer.rewind();
                        int remaining = buffer.remaining();
                        byte[] bArr = new byte[remaining];
                        buffer.get(bArr);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining);
                        int width = decodeByteArray.getWidth();
                        int height = decodeByteArray.getHeight();
                        if (e6 == 0) {
                            createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height);
                        } else {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(e6);
                            createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height, matrix, true);
                        }
                        limit = limit2;
                        c1853a = new C1853a(createBitmap, 0);
                    } else {
                        throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
                    }
                } else {
                    for (Image.Plane plane : planes) {
                        if (plane.getBuffer() != null) {
                            plane.getBuffer().rewind();
                        }
                    }
                    c1853a = new C1853a(w6, w6.getWidth(), w6.getHeight(), e6);
                    limit = (w6.getPlanes()[0].getBuffer().limit() * 3) / 2;
                }
                C1853a.d(w6.getFormat(), 5, elapsedRealtime2, w6.getHeight(), w6.getWidth(), limit, e6);
                c1853a2 = c1853a;
            }
            InterfaceC1622a interfaceC1622a = mVar.f3958k;
            if (interfaceC1622a != null) {
                b3.o b6 = ((u4.c) interfaceC1622a).b(c1853a2);
                b6.b(b3.k.f6234a, new C0036y(12, new f(mVar, z0Var, c1853a2, obj)));
                b6.j(new g(mVar));
            }
            if (mVar.f3965r == S4.c.NORMAL) {
                new Handler(Looper.getMainLooper()).postDelayed(new A.d(25, mVar), mVar.f3966s);
            }
        }
    }
}
