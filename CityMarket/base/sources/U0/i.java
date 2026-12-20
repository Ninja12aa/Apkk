package U0;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TypefaceEmojiRasterizer.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<V0.a> f8257d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final androidx.emoji2.text.h f8259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f8260c = 0;

    public i(@NonNull androidx.emoji2.text.h hVar, int i10) {
        this.f8259b = hVar;
        this.f8258a = i10;
    }

    public final int a(int i10) {
        V0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarC.f8417b;
        int i11 = iA + aVarC.f8416a;
        return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
    }

    public final int b() {
        V0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i10 = iA + aVarC.f8416a;
        return aVarC.f8417b.getInt(aVarC.f8417b.getInt(i10) + i10);
    }

    public final V0.a c() {
        ThreadLocal<V0.a> threadLocal = f8257d;
        V0.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new V0.a();
            threadLocal.set(aVar);
        }
        V0.b bVar = this.f8259b.f14890a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i10 = iA + bVar.f8416a;
            int i11 = (this.f8258a * 4) + bVar.f8417b.getInt(i10) + i10 + 4;
            int i12 = bVar.f8417b.getInt(i11) + i11;
            ByteBuffer byteBuffer = bVar.f8417b;
            aVar.f8417b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f8416a = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                aVar.f8418c = i13;
                aVar.f8419d = aVar.f8417b.getShort(i13);
            } else {
                aVar.f8416a = 0;
                aVar.f8418c = 0;
                aVar.f8419d = 0;
            }
        }
        return aVar;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        V0.a aVarC = c();
        int iA = aVarC.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? aVarC.f8417b.getInt(iA + aVarC.f8416a) : 0));
        sb2.append(", codepoints:");
        int iB = b();
        for (int i10 = 0; i10 < iB; i10++) {
            sb2.append(Integer.toHexString(a(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
