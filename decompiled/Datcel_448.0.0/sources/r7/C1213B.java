package r7;

import C0.B0;
import C0.L;
import X4.AbstractC0301a;
import a7.C0363a;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import s7.C1244b;
import s7.C1246d;
import s7.C1247e;
import t7.C1272b;
import u7.AbstractC1330t;

/* renamed from: r7.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1213B implements V6.b, InterfaceC1216c {

    /* renamed from: b, reason: collision with root package name */
    public C4.k f15750b;

    /* renamed from: a, reason: collision with root package name */
    public final LongSparseArray f15749a = new LongSparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final B0 f15751c = new B0(4);

    /* renamed from: d, reason: collision with root package name */
    public long f15752d = 1;

    public static AbstractC0301a e(C1219f c1219f) {
        String str = c1219f.f15767a;
        if (str.startsWith("asset:")) {
            if (str.startsWith("asset:///")) {
                return new l(str, 0);
            }
            throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
        }
        if (str.startsWith("rtsp:")) {
            if (str.startsWith("rtsp://")) {
                return new l(str, 1);
            }
            throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
        }
        int i9 = 1;
        q qVar = c1219f.f15768b;
        if (qVar != null) {
            int ordinal = qVar.ordinal();
            if (ordinal == 0) {
                i9 = 3;
            } else if (ordinal == 1) {
                i9 = 4;
            } else if (ordinal == 2) {
                i9 = 2;
            }
        }
        return new i(str, i9, new HashMap(c1219f.f15769c), c1219f.f15770d);
    }

    public final long a(C1219f c1219f) {
        AbstractC0301a e9 = e(c1219f);
        long j9 = this.f15752d;
        this.f15752d = 1 + j9;
        String l = Long.toString(j9);
        C4.k kVar = this.f15750b;
        Context context = (Context) kVar.f1096a;
        C1247e c1247e = new C1247e(C0363a.m((Z6.f) kVar.f1097b, l), e9.b(), this.f15751c, null, new C1246d(context, e9, 0));
        Z6.f fVar = (Z6.f) this.f15750b.f1097b;
        String l8 = Long.toString(j9);
        z.f15821a.getClass();
        y.b(fVar, c1247e, l8);
        c1247e.f15814d = new D0.b(15, fVar, l8);
        this.f15749a.put(j9, c1247e);
        return j9;
    }

    public final v b(C1219f c1219f) {
        AbstractC0301a e9 = e(c1219f);
        long j9 = this.f15752d;
        this.f15752d = 1 + j9;
        String l = Long.toString(j9);
        io.flutter.embedding.engine.renderer.j jVar = (io.flutter.embedding.engine.renderer.j) this.f15750b.f1100e;
        jVar.getClass();
        TextureRegistry$SurfaceProducer d4 = jVar.d(1);
        C4.k kVar = this.f15750b;
        C1272b c1272b = new C1272b(C0363a.m((Z6.f) kVar.f1097b, l), e9.b(), this.f15751c, d4, new C1246d((Context) kVar.f1096a, e9, 1));
        c1272b.f16325g = true;
        d4.setCallback(c1272b);
        Surface surface = d4.getSurface();
        ((L) c1272b.f15815e).R(surface);
        c1272b.f16325g = surface == null;
        Z6.f fVar = (Z6.f) this.f15750b.f1097b;
        String l8 = Long.toString(j9);
        z.f15821a.getClass();
        y.b(fVar, c1272b, l8);
        c1272b.f15814d = new D0.b(15, fVar, l8);
        this.f15749a.put(j9, c1272b);
        return new v(j9, d4.id());
    }

    public final void c(long j9) {
        LongSparseArray longSparseArray = this.f15749a;
        w wVar = (w) longSparseArray.get(j9);
        if (wVar != null) {
            wVar.b();
            longSparseArray.remove(j9);
            return;
        }
        String str = "No player found with playerId <" + j9 + ">";
        if (longSparseArray.size() == 0) {
            str = AbstractC1330t.c(str, " and no active players created by the plugin.");
        }
        throw new IllegalStateException(str);
    }

    public final String d(String str, String str2) {
        if (str2 == null) {
            return ((C1212A) this.f15750b.f1098c).f15748a.b(str);
        }
        T6.e eVar = ((C1212A) this.f15750b.f1099d).f15748a;
        StringBuilder sb = new StringBuilder("packages");
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(str);
        return eVar.b(sb.toString());
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        p2.b v9 = p2.b.v();
        Context context = aVar.f7106a;
        T6.e eVar = (T6.e) v9.f14912b;
        C1212A c1212a = new C1212A(eVar);
        C1212A c1212a2 = new C1212A(eVar);
        io.flutter.embedding.engine.renderer.j jVar = aVar.f7109d;
        Z6.f fVar = aVar.f7108c;
        this.f15750b = new C4.k(context, fVar, c1212a, c1212a2, jVar);
        InterfaceC1216c.f15757r.getClass();
        C1215b.b(fVar, this);
        LongSparseArray longSparseArray = this.f15749a;
        Objects.requireNonNull(longSparseArray);
        C1244b c1244b = new C1244b(new e3.g(longSparseArray, 7));
        HashMap hashMap = (HashMap) aVar.f7110e.f12802b;
        if (hashMap.containsKey("plugins.flutter.dev/video_player_android")) {
            return;
        }
        hashMap.put("plugins.flutter.dev/video_player_android", c1244b);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        if (this.f15750b == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        C4.k kVar = this.f15750b;
        Z6.f fVar = aVar.f7108c;
        kVar.getClass();
        InterfaceC1216c.f15757r.getClass();
        C1215b.b(fVar, null);
        this.f15750b = null;
        int i9 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.f15749a;
            if (i9 >= longSparseArray.size()) {
                longSparseArray.clear();
                return;
            } else {
                ((w) longSparseArray.valueAt(i9)).b();
                i9++;
            }
        }
    }
}
