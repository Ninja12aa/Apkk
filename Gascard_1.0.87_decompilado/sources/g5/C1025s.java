package g5;

import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025s implements InterfaceC1019m {

    /* renamed from: a, reason: collision with root package name */
    public static final C1025s f7650a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, g5.s] */
    static {
        C1024r c1024r = C1024r.f7647a;
        f7650a = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, g5.q] */
    @Override // g5.InterfaceC1019m
    public final ByteBuffer a(Object obj) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(0);
        C1024r.f7647a.k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, g5.q] */
    @Override // g5.InterfaceC1019m
    public final ByteBuffer b(String str, String str2) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        C1024r c1024r = C1024r.f7647a;
        c1024r.k(byteArrayOutputStream, "error");
        c1024r.k(byteArrayOutputStream, str);
        c1024r.k(byteArrayOutputStream, null);
        c1024r.k(byteArrayOutputStream, str2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, g5.q] */
    @Override // g5.InterfaceC1019m
    public final ByteBuffer c(String str, String str2, Object obj) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        C1024r c1024r = C1024r.f7647a;
        c1024r.k(byteArrayOutputStream, str);
        c1024r.k(byteArrayOutputStream, str2);
        if (obj instanceof Throwable) {
            c1024r.k(byteArrayOutputStream, Log.getStackTraceString((Throwable) obj));
        } else {
            c1024r.k(byteArrayOutputStream, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    @Override // g5.InterfaceC1019m
    public final MethodCall d(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        C1024r c1024r = C1024r.f7647a;
        Object e5 = c1024r.e(byteBuffer);
        Object e6 = c1024r.e(byteBuffer);
        if ((e5 instanceof String) && !byteBuffer.hasRemaining()) {
            return new MethodCall((String) e5, e6);
        }
        throw new IllegalArgumentException("Method call corrupted");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 == 1) goto L10;
     */
    @Override // g5.InterfaceC1019m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b6 = byteBuffer.get();
        if (b6 == 0) {
            Object e5 = C1024r.f7647a.e(byteBuffer);
            if (!byteBuffer.hasRemaining()) {
                return e5;
            }
        }
        C1024r c1024r = C1024r.f7647a;
        Object e6 = c1024r.e(byteBuffer);
        Object e7 = c1024r.e(byteBuffer);
        Object e8 = c1024r.e(byteBuffer);
        if ((e6 instanceof String) && ((e7 == null || (e7 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new C1015i((String) e6, (String) e7, e8);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, g5.q] */
    @Override // g5.InterfaceC1019m
    public final ByteBuffer f(MethodCall methodCall) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        C1024r c1024r = C1024r.f7647a;
        c1024r.k(byteArrayOutputStream, methodCall.f7810a);
        c1024r.k(byteArrayOutputStream, methodCall.f7811b);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }
}
