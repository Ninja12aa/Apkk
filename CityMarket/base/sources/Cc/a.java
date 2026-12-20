package Cc;

import N.C0909o;
import N.D;
import O.S;
import android.database.sqlite.SQLiteDatabase;
import android.os.Trace;
import android.util.Range;
import android.view.Surface;
import androidx.camera.core.l0;
import androidx.camera.core.r0;
import androidx.camera.core.y0;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader;
import io.flutter.view.TextureRegistry;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p069e5.n;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.m;
import p316te.M;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ElfBuildIdReader.StreamSource, S.a, h0.b.c, p261q7.d, f5.b.a, n.b, l0.c, N7.a.InterfaceC0071a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1050c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f1048a = i10;
        this.f1049b = obj;
        this.f1050c = obj2;
    }

    @Override // N7.a.InterfaceC0071a
    public void a(N7.b bVar) {
        ((N7.a.InterfaceC0071a) this.f1049b).a(bVar);
        ((N7.a.InterfaceC0071a) this.f1050c).a(bVar);
    }

    @Override // e5.n.b
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        n nVar = (n) this.f1049b;
        p069e5.e eVar = nVar.f26717d;
        int iC = eVar.c();
        X4.n nVar2 = (X4.n) this.f1050c;
        ArrayList arrayListM = nVar.m(sQLiteDatabase, nVar2, iC);
        for (Priority priority : Priority.values()) {
            if (priority != nVar2.d()) {
                int iC2 = eVar.c() - arrayListM.size();
                if (iC2 <= 0) {
                    break;
                }
                arrayListM.addAll(nVar.m(sQLiteDatabase, nVar2.e(priority), iC2));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < arrayListM.size(); i10++) {
            sb2.append(((p069e5.j) arrayListM.get(i10)).b());
            if (i10 < arrayListM.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        n.o(sQLiteDatabase.query("event_metadata", new String[]{"event_id", Constants.NAME, "value"}, sb2.toString(), null, null, null, null), new I9.a(map, 15));
        ListIterator listIterator = arrayListM.listIterator();
        while (listIterator.hasNext()) {
            p069e5.j jVar = (p069e5.j) listIterator.next();
            if (map.containsKey(Long.valueOf(jVar.b()))) {
                X4.b.C0127b c0127bO = jVar.a().o();
                for (n.c cVar : (Set) map.get(Long.valueOf(jVar.b()))) {
                    c0127bO.a(cVar.f26719a, cVar.f26720b);
                }
                listIterator.set(new p069e5.b(jVar.b(), jVar.c(), c0127bO.c()));
            }
        }
        return arrayListM;
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        String str = (String) this.f1049b;
        p261q7.a aVar = (p261q7.a) this.f1050c;
        try {
            Trace.beginSection(str);
            return aVar.f35210f.create(bVar);
        } finally {
            Trace.endSection();
        }
    }

    @Override // O.S.a
    public void d(S s10) {
        switch (this.f1048a) {
            case 1:
                D d10 = (D) this.f1049b;
                d10.getClass();
                ((S.a) this.f1050c).d(d10);
                break;
            default:
                r0 r0Var = (r0) this.f1049b;
                r0Var.getClass();
                ((S.a) this.f1050c).d(r0Var);
                break;
        }
    }

    @Override // androidx.camera.core.l0.c
    public void e(y0 request) {
        m.c cVar = m.f34041z;
        Intrinsics.checkNotNullParameter(request, "request");
        TextureRegistry.SurfaceProducer surfaceProducer = ((m) this.f1049b).f34052k;
        TextureRegistry.SurfaceProducer surfaceProducer2 = (TextureRegistry.SurfaceProducer) this.f1050c;
        if (surfaceProducer != surfaceProducer2) {
            request.b();
            return;
        }
        surfaceProducer2.setCallback(new p234oc.n(request));
        surfaceProducer2.setSize(request.f13979b.getWidth(), request.f13979b.getHeight());
        Surface surface = surfaceProducer2.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        request.a(surface, Executors.newSingleThreadExecutor(), new C0909o(surface, 2));
    }

    @Override // f5.b.a
    public Object execute() {
        p053d5.d dVar = (p053d5.d) this.f1049b;
        dVar.getClass();
        for (Map.Entry entry : ((HashMap) this.f1050c).entrySet()) {
            dVar.f26468i.e(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    @Override // h0.b.c
    public Object f(h0.b.a completer) {
        Object obj = this.f1050c;
        Object obj2 = this.f1049b;
        switch (this.f1048a) {
            case 3:
                Range<Integer> range = y0.f13977o;
                ((AtomicReference) obj2).set(completer);
                return p246p8.a.h((String) obj, "-status", new StringBuilder());
            default:
                Intrinsics.checkNotNullParameter(completer, "completer");
                M m10 = (M) obj2;
                m10.L(new Ce.c(7, completer, m10));
                return obj;
        }
    }

    @Override // io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader.StreamSource
    public InputStream open() {
        return ElfBuildIdReader.Companion.readBuildIdFromZip$lambda$0$0((ZipFile) this.f1049b, (ZipEntry) this.f1050c);
    }
}
