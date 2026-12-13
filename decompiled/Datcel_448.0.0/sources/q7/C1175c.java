package q7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: q7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175c extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final C1175c f15636d = new C1175c();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        if (b9 != -127) {
            if (b9 != -126) {
                return super.f(b9, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            C1173a c1173a = new C1173a();
            Boolean bool = (Boolean) arrayList.get(0);
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
            }
            c1173a.f15634a = bool;
            return c1173a;
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        C1177e c1177e = new C1177e();
        Boolean bool2 = (Boolean) arrayList2.get(0);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
        }
        c1177e.f15639a = bool2;
        Boolean bool3 = (Boolean) arrayList2.get(1);
        if (bool3 == null) {
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        c1177e.f15640b = bool3;
        Map map = (Map) arrayList2.get(2);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"headers\" is null.");
        }
        c1177e.f15641c = map;
        return c1177e;
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof C1177e) {
            byteArrayOutputStream.write(129);
            C1177e c1177e = (C1177e) obj;
            c1177e.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c1177e.f15639a);
            arrayList.add(c1177e.f15640b);
            arrayList.add(c1177e.f15641c);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        if (!(obj instanceof C1173a)) {
            super.k(byteArrayOutputStream, obj);
            return;
        }
        byteArrayOutputStream.write(130);
        C1173a c1173a = (C1173a) obj;
        c1173a.getClass();
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(c1173a.f15634a);
        k(byteArrayOutputStream, arrayList2);
    }
}
