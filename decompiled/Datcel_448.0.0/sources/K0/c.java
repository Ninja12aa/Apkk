package K0;

import B0.j;
import B2.x;
import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import v0.C1342E;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: n, reason: collision with root package name */
    public final Context f4029n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4030o;

    public c(Context context) {
        super(new B0.g[1], new a[1]);
        this.f4029n = context;
        this.f4030o = -1;
    }

    @Override // B0.j
    public final B0.g f() {
        return new B0.g(1);
    }

    @Override // B0.j
    public final B0.h g() {
        return new a(this);
    }

    @Override // B0.j
    public final B0.e h(Throwable th) {
        return new d("Unexpected decode error", th);
    }

    @Override // B0.j
    public final B0.e i(B0.g gVar, B0.h hVar, boolean z8) {
        a aVar = (a) hVar;
        ByteBuffer byteBuffer = gVar.f253e;
        byteBuffer.getClass();
        AbstractC1506a.i(byteBuffer.hasArray());
        AbstractC1506a.c(byteBuffer.arrayOffset() == 0);
        try {
            int i9 = this.f4030o;
            if (i9 == -1) {
                Context context = this.f4029n;
                if (context != null) {
                    Point v9 = AbstractC1527v.v(context);
                    int i10 = v9.x;
                    int i11 = v9.y;
                    C1372o c1372o = gVar.f251c;
                    if (c1372o != null) {
                        int i12 = c1372o.f16956M;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = c1372o.f16957N;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    i9 = (Math.max(i10, i11) * 2) - 1;
                } else {
                    i9 = 4096;
                }
            }
            aVar.f4026e = x.h(byteBuffer.array(), byteBuffer.remaining(), i9);
            aVar.f258c = gVar.f255t;
            return null;
        } catch (C1342E e9) {
            return new d("Could not decode image data with BitmapFactory.", e9);
        } catch (IOException e10) {
            return new d(e10);
        }
    }
}
