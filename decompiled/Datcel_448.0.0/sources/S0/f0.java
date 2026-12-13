package S0;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import b1.C0421a;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.database.DatabaseRegistrar;
import g1.C0750b;
import g7.C0774b;
import i3.AbstractC0810a;
import j7.C0880b;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import v0.C1353P;
import x1.C1436a;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements InterfaceC1511f, w4.d, B5.a, Z4.c, a1.t, com.google.firebase.storage.A, g8.a, f3.f, g8.c, g8.b, l4.z, o1.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6056a;

    public /* synthetic */ f0(int i9) {
        this.f6056a = i9;
    }

    @Override // B5.a
    public void a(B5.b bVar) {
    }

    @Override // y0.InterfaceC1511f
    public void accept(Object obj) {
        switch (this.f6056a) {
            case 0:
                ((g0) obj).f6058b.getClass();
                return;
            case 6:
                ((ExecutorService) obj).shutdown();
                return;
            case 19:
                throw new IllegalArgumentException(String.format("Cannot read more than %,d into a byte array", Integer.valueOf(com.google.android.gms.common.api.f.API_PRIORITY_OTHER)));
            default:
                throw ((IOException) obj);
        }
    }

    @Override // w4.d
    public Object apply(Object obj) {
        switch (this.f6056a) {
            case 1:
                return Integer.valueOf(((C1353P) obj).f16806c);
            case 2:
            case 3:
            default:
                Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rawQuery.moveToNext()) {
                        p2.b a2 = Y2.i.a();
                        a2.C(rawQuery.getString(1));
                        a2.f14914d = AbstractC0810a.b(rawQuery.getInt(2));
                        String string = rawQuery.getString(3);
                        a2.f14913c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(a2.j());
                    }
                    return arrayList;
                } finally {
                    rawQuery.close();
                }
            case 4:
                return Long.valueOf(((C1436a) obj).f17439b);
            case 5:
                return Long.valueOf(((C1436a) obj).f17440c);
        }
    }

    @Override // o1.g
    public boolean b(int i9, int i10, int i11, int i12, int i13) {
        return false;
    }

    @Override // com.google.firebase.storage.A
    public void c(Object obj, Object obj2) {
        switch (this.f6056a) {
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                j7.m mVar = (j7.m) obj;
                com.google.firebase.storage.s sVar = (com.google.firebase.storage.s) obj2;
                C0774b c0774b = mVar.f13456a;
                Z6.h hVar = mVar.f13457b;
                if (((C0880b) c0774b.f12289b).f13433k.booleanValue()) {
                    return;
                }
                HashMap c3 = c0774b.c(sVar, null);
                c3.put("taskState", 1);
                hVar.b(c3);
                C0880b c0880b = (C0880b) c0774b.f12289b;
                synchronized (c0880b.f13430h) {
                    c0880b.f13430h.notifyAll();
                }
                return;
            default:
                j7.n nVar = (j7.n) obj;
                com.google.firebase.storage.s sVar2 = (com.google.firebase.storage.s) obj2;
                C0774b c0774b2 = nVar.f13458a;
                Z6.h hVar2 = nVar.f13459b;
                if (((C0880b) c0774b2.f12289b).f13433k.booleanValue()) {
                    return;
                }
                HashMap c9 = c0774b2.c(sVar2, null);
                c9.put("taskState", 0);
                hVar2.b(c9);
                C0880b c0880b2 = (C0880b) c0774b2.f12289b;
                synchronized (c0880b2.f13429g) {
                    c0880b2.f13429g.notifyAll();
                }
                return;
        }
    }

    @Override // a1.t
    public a1.q[] d() {
        switch (this.f6056a) {
            case 15:
                return new a1.q[]{new C0421a(0)};
            case 21:
                return new a1.q[]{new f1.b()};
            default:
                return new a1.q[]{new C0750b()};
        }
    }

    public Constructor f() {
        switch (this.f6056a) {
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(a1.q.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(a1.q.class).getConstructor(new Class[0]);
        }
    }

    @Override // g8.b
    public Object g(i8.b bVar) {
        return i8.a.f12642a;
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        b5.j lambda$getComponents$0;
        switch (this.f6056a) {
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f10952a.get();
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.f10954c.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.f10953b.get();
            case 14:
                Z4.l lVar = ExecutorsRegistrar.f10952a;
                return a5.l.f8457a;
            default:
                lambda$getComponents$0 = DatabaseRegistrar.lambda$getComponents$0(rVar);
                return lambda$getComponents$0;
        }
    }
}
