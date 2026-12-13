package Z6;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class x implements s {

    /* renamed from: b, reason: collision with root package name */
    public static final x f8223b = new x(w.f8220a);

    /* renamed from: a, reason: collision with root package name */
    public final w f8224a;

    public x(w wVar) {
        this.f8224a = wVar;
    }

    @Override // Z6.s
    public final ByteBuffer a(Object obj) {
        G7.a aVar = new G7.a();
        aVar.write(0);
        this.f8224a.k(aVar, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // Z6.s
    public final ByteBuffer b(String str, String str2) {
        G7.a aVar = new G7.a();
        aVar.write(1);
        w wVar = this.f8224a;
        wVar.k(aVar, "error");
        wVar.k(aVar, str);
        wVar.k(aVar, null);
        wVar.k(aVar, str2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // Z6.s
    public final ByteBuffer c(Object obj, String str, String str2) {
        G7.a aVar = new G7.a();
        aVar.write(1);
        w wVar = this.f8224a;
        wVar.k(aVar, str);
        wVar.k(aVar, str2);
        if (obj instanceof Throwable) {
            wVar.k(aVar, Log.getStackTraceString((Throwable) obj));
        } else {
            wVar.k(aVar, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // Z6.s
    public final ByteBuffer d(o oVar) {
        G7.a aVar = new G7.a();
        w wVar = this.f8224a;
        wVar.k(aVar, oVar.f8214a);
        wVar.k(aVar, oVar.f8215b);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // Z6.s
    public final o e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        w wVar = this.f8224a;
        Object e9 = wVar.e(byteBuffer);
        Object e10 = wVar.e(byteBuffer);
        if (!(e9 instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new o((String) e9, e10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0 == 1) goto L10;
     */
    @Override // Z6.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b9 = byteBuffer.get();
        w wVar = this.f8224a;
        if (b9 == 0) {
            Object e9 = wVar.e(byteBuffer);
            if (!byteBuffer.hasRemaining()) {
                return e9;
            }
        }
        Object e10 = wVar.e(byteBuffer);
        Object e11 = wVar.e(byteBuffer);
        Object e12 = wVar.e(byteBuffer);
        if ((e10 instanceof String) && ((e11 == null || (e11 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new k(e12, (String) e10, (String) e11);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}
