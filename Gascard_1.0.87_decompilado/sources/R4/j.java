package R4;

import B.z0;
import H.AbstractC0068c0;
import H.C;
import O2.AbstractC0186d1;
import O2.D5;
import O2.J7;
import P5.InterfaceC0599t;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f3940X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ z0 f3941Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ m f3942Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3943a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Ref$ObjectRef ref$ObjectRef, z0 z0Var, m mVar, ArrayList arrayList, v5.e eVar) {
        super(2, eVar);
        this.f3940X = ref$ObjectRef;
        this.f3941Y = z0Var;
        this.f3942Z = mVar;
        this.f3943a0 = arrayList;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        return new j(this.f3940X, this.f3941Y, this.f3942Z, this.f3943a0, eVar);
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        int i6;
        C a6;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        Bitmap bitmap = (Bitmap) this.f3940X.f11428H;
        z0 z0Var = this.f3941Y;
        if (bitmap == null) {
            bitmap = AbstractC0186d1.a(z0Var);
        }
        Bitmap bitmap2 = bitmap;
        m mVar = this.f3942Z;
        V.b bVar = mVar.f3956h;
        if (bVar != null && (a6 = bVar.a()) != null) {
            i6 = ((AbstractC0068c0) a6).f1278a.b();
        } else {
            i6 = 90;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i6);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, true);
        G5.i.e("createBitmap(...)", createBitmap);
        if (mVar.f3964q) {
            Bitmap a7 = D5.a(createBitmap);
            createBitmap.recycle();
            createBitmap = a7;
        }
        if (!bitmap2.equals(createBitmap)) {
            bitmap2.recycle();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        mVar.f3951c.c(this.f3943a0, byteArrayOutputStream.toByteArray(), new Integer(createBitmap.getWidth()), new Integer(createBitmap.getHeight()));
        createBitmap.recycle();
        z0Var.close();
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        j jVar = (j) e((InterfaceC0599t) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        jVar.h(c1686n);
        return c1686n;
    }
}
