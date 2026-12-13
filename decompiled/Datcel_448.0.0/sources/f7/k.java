package f7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class k extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final k f12040d = new k();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        if (b9 != -127) {
            if (b9 != -126) {
                return super.f(b9, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            g gVar = new g();
            String str = (String) arrayList.get(0);
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            gVar.f12034a = str;
            f fVar = (f) arrayList.get(1);
            if (fVar == null) {
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            gVar.f12035b = fVar;
            gVar.f12036c = (Boolean) arrayList.get(2);
            Map map = (Map) arrayList.get(3);
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
            }
            gVar.f12037d = map;
            return gVar;
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        f fVar2 = new f();
        String str2 = (String) arrayList2.get(0);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        fVar2.f12022a = str2;
        String str3 = (String) arrayList2.get(1);
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        fVar2.f12023b = str3;
        String str4 = (String) arrayList2.get(2);
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        fVar2.f12024c = str4;
        String str5 = (String) arrayList2.get(3);
        if (str5 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        fVar2.f12025d = str5;
        fVar2.f12026e = (String) arrayList2.get(4);
        fVar2.f12027f = (String) arrayList2.get(5);
        fVar2.f12028g = (String) arrayList2.get(6);
        fVar2.f12029h = (String) arrayList2.get(7);
        fVar2.f12030i = (String) arrayList2.get(8);
        fVar2.f12031j = (String) arrayList2.get(9);
        fVar2.f12032k = (String) arrayList2.get(10);
        fVar2.l = (String) arrayList2.get(11);
        fVar2.m = (String) arrayList2.get(12);
        fVar2.f12033n = (String) arrayList2.get(13);
        return fVar2;
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (!(obj instanceof f)) {
            if (!(obj instanceof g)) {
                super.k(byteArrayOutputStream, obj);
                return;
            }
            byteArrayOutputStream.write(130);
            g gVar = (g) obj;
            gVar.getClass();
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(gVar.f12034a);
            arrayList.add(gVar.f12035b);
            arrayList.add(gVar.f12036c);
            arrayList.add(gVar.f12037d);
            k(byteArrayOutputStream, arrayList);
            return;
        }
        byteArrayOutputStream.write(129);
        f fVar = (f) obj;
        fVar.getClass();
        ArrayList arrayList2 = new ArrayList(14);
        arrayList2.add(fVar.f12022a);
        arrayList2.add(fVar.f12023b);
        arrayList2.add(fVar.f12024c);
        arrayList2.add(fVar.f12025d);
        arrayList2.add(fVar.f12026e);
        arrayList2.add(fVar.f12027f);
        arrayList2.add(fVar.f12028g);
        arrayList2.add(fVar.f12029h);
        arrayList2.add(fVar.f12030i);
        arrayList2.add(fVar.f12031j);
        arrayList2.add(fVar.f12032k);
        arrayList2.add(fVar.l);
        arrayList2.add(fVar.m);
        arrayList2.add(fVar.f12033n);
        k(byteArrayOutputStream, arrayList2);
    }
}
