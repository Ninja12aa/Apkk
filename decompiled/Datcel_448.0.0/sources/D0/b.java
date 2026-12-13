package D0;

import A0.C;
import A0.u;
import A0.v;
import A0.w;
import C0.C0023p;
import C0.L;
import D4.B;
import J2.C0094v;
import J2.G;
import J2.N;
import J5.C0132j;
import L0.q;
import S0.J;
import S0.P;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import b3.EnumC0438c;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.internal.r;
import com.google.firebase.FirebaseCommonRegistrar;
import f3.C0722a;
import g3.InterfaceC0754b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import n7.C1012c;
import n7.EnumC1015f;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import q2.I;
import q2.s;
import r2.RunnableC1205s;
import v0.AbstractC1343F;
import v0.AbstractC1352O;
import v0.AbstractC1363f;
import v0.C1342E;
import v0.C1369l;
import v0.C1370m;
import v0.C1372o;
import v0.V;
import v0.W;
import x.C1427e;
import x4.C1448I;
import y0.AbstractC1527v;
import y0.C1520o;
import y0.InterfaceC1511f;
import y0.InterfaceC1514i;
import y0.InterfaceC1515j;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements InterfaceC1515j, InterfaceC1514i, D2.l, Continuation, Z4.c, G, InterfaceC1511f, B5.a, InterfaceC0754b, f3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1248a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1249b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1250c;

    public /* synthetic */ b(int i9, Object obj, Object obj2) {
        this.f1248a = i9;
        this.f1249b = obj;
        this.f1250c = obj2;
    }

    @Override // B5.a
    public void a(B5.b bVar) {
        ((B5.a) this.f1249b).a(bVar);
        ((B5.a) this.f1250c).a(bVar);
    }

    @Override // y0.InterfaceC1511f
    public void accept(Object obj) {
        H0.f fVar = (H0.f) this.f1249b;
        ((P) obj).u(fVar.f2487a, fVar.f2488b, (P0.g) this.f1250c);
    }

    @Override // f3.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        f3.h hVar = (f3.h) this.f1249b;
        C0722a c0722a = hVar.f11960d;
        int i9 = c0722a.f11945b;
        Y2.i iVar = (Y2.i) this.f1250c;
        ArrayList d4 = hVar.d(sQLiteDatabase, iVar, i9);
        for (V2.d dVar : V2.d.values()) {
            if (dVar != iVar.f7866c) {
                int size = c0722a.f11945b - d4.size();
                if (size <= 0) {
                    break;
                }
                p2.b a2 = Y2.i.a();
                a2.C(iVar.f7864a);
                if (dVar == null) {
                    throw new NullPointerException("Null priority");
                }
                a2.f14914d = dVar;
                a2.f14913c = iVar.f7865b;
                d4.addAll(hVar.d(sQLiteDatabase, a2.j(), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < d4.size(); i10++) {
            sb.append(((f3.b) d4.get(i10)).f11949a);
            if (i10 < d4.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j9 = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j9));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j9), set);
                }
                set.add(new f3.g(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d4.listIterator();
        while (listIterator.hasNext()) {
            f3.b bVar = (f3.b) listIterator.next();
            if (hashMap.containsKey(Long.valueOf(bVar.f11949a))) {
                r c3 = bVar.f11951c.c();
                long j10 = bVar.f11949a;
                for (f3.g gVar : (Set) hashMap.get(Long.valueOf(j10))) {
                    c3.a(gVar.f11954a, gVar.f11955b);
                }
                listIterator.set(new f3.b(j10, bVar.f11950b, c3.d()));
            }
        }
        return d4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x070e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x052b  */
    @Override // y0.InterfaceC1515j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Object obj, C1370m c1370m) {
        boolean z8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        j jVar;
        j jVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis;
        PlaybackErrorEvent.Builder errorCode;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build;
        int i19;
        boolean z9;
        int i20;
        int i21;
        k kVar;
        int i22;
        int i23;
        boolean z10;
        l lVar;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis2;
        PlaybackStateEvent build2;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis3;
        NetworkEvent build3;
        C1372o c1372o;
        int i24;
        int i25;
        C1369l c1369l;
        int i26;
        f fVar = (f) this.f1249b;
        L l = (L) this.f1250c;
        l lVar2 = (l) obj;
        SparseArray sparseArray = fVar.f1260e;
        SparseArray sparseArray2 = new SparseArray(c1370m.f16905a.size());
        for (int i27 = 0; i27 < c1370m.f16905a.size(); i27++) {
            int a2 = c1370m.a(i27);
            a aVar = (a) sparseArray.get(a2);
            aVar.getClass();
            sparseArray2.append(a2, aVar);
        }
        lVar2.getClass();
        if (c1370m.f16905a.size() == 0) {
            return;
        }
        int i28 = 0;
        while (true) {
            boolean z11 = true;
            if (i28 >= c1370m.f16905a.size()) {
                break;
            }
            int a4 = c1370m.a(i28);
            a aVar2 = (a) sparseArray2.get(a4);
            aVar2.getClass();
            if (a4 == 0) {
                h hVar = lVar2.f1291c;
                synchronized (hVar) {
                    try {
                        hVar.f1277d.getClass();
                        AbstractC1352O abstractC1352O = hVar.f1278e;
                        hVar.f1278e = aVar2.f1239b;
                        Iterator it = hVar.f1276c.values().iterator();
                        while (it.hasNext()) {
                            g gVar = (g) it.next();
                            if (gVar.b(abstractC1352O, hVar.f1278e) && !gVar.a(aVar2)) {
                            }
                            it.remove();
                            if (gVar.f1269e) {
                                if (gVar.f1265a.equals(hVar.f1279f)) {
                                    hVar.a(gVar);
                                }
                                hVar.f1277d.d(aVar2, gVar.f1265a);
                            }
                        }
                        hVar.d(aVar2);
                    } finally {
                    }
                }
            } else if (a4 == 11) {
                h hVar2 = lVar2.f1291c;
                int i29 = lVar2.l;
                synchronized (hVar2) {
                    try {
                        hVar2.f1277d.getClass();
                        if (i29 != 0) {
                            z11 = false;
                        }
                        Iterator it2 = hVar2.f1276c.values().iterator();
                        while (it2.hasNext()) {
                            g gVar2 = (g) it2.next();
                            if (gVar2.a(aVar2)) {
                                it2.remove();
                                if (gVar2.f1269e) {
                                    boolean equals = gVar2.f1265a.equals(hVar2.f1279f);
                                    if (z11 && equals) {
                                        boolean z12 = gVar2.f1270f;
                                    }
                                    if (equals) {
                                        hVar2.a(gVar2);
                                    }
                                    hVar2.f1277d.d(aVar2, gVar2.f1265a);
                                }
                            }
                        }
                        hVar2.d(aVar2);
                    } finally {
                    }
                }
            } else {
                lVar2.f1291c.e(aVar2);
            }
            i28++;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c1370m.f16905a.get(0)) {
            a aVar3 = (a) sparseArray2.get(0);
            aVar3.getClass();
            if (lVar2.f1299k != null) {
                lVar2.c(aVar3.f1239b, aVar3.f1241d);
            }
        }
        if (c1370m.f16905a.get(2) && lVar2.f1299k != null) {
            l.Y();
            C1448I listIterator = l.f673e0.f969i.f7022d.f16855a.listIterator(0);
            loop4: while (true) {
                if (!listIterator.hasNext()) {
                    c1369l = null;
                    break;
                }
                V v9 = (V) listIterator.next();
                for (int i30 = 0; i30 < v9.f16849a; i30++) {
                    if (v9.f16853e[i30] && (c1369l = v9.f16850b.f16807d[i30].f16974r) != null) {
                        break loop4;
                    }
                }
            }
            if (c1369l != null) {
                PlaybackMetrics.Builder j9 = B3.g.j(lVar2.f1299k);
                int i31 = 0;
                while (true) {
                    if (i31 >= c1369l.f16904d) {
                        i26 = 1;
                        break;
                    }
                    UUID uuid = c1369l.f16901a[i31].f16897b;
                    if (uuid.equals(AbstractC1363f.f16882d)) {
                        i26 = 3;
                        break;
                    } else if (uuid.equals(AbstractC1363f.f16883e)) {
                        i26 = 2;
                        break;
                    } else {
                        if (uuid.equals(AbstractC1363f.f16881c)) {
                            i26 = 6;
                            break;
                        }
                        i31++;
                    }
                }
                j9.setDrmType(i26);
            }
        }
        if (c1370m.f16905a.get(1011)) {
            lVar2.f1287A++;
        }
        AbstractC1343F abstractC1343F = lVar2.f1301o;
        int i32 = 5;
        if (abstractC1343F == null) {
            i11 = 4;
            i14 = 13;
            i10 = 7;
            i12 = 6;
            i13 = 9;
        } else {
            boolean z13 = lVar2.f1309w == 4;
            int i33 = abstractC1343F.f16761a;
            if (i33 == 1001) {
                jVar = new j(20, 0, 0);
            } else {
                if (abstractC1343F instanceof C0023p) {
                    C0023p c0023p = (C0023p) abstractC1343F;
                    z8 = c0023p.f979c == 1;
                    i9 = c0023p.f983t;
                } else {
                    z8 = false;
                    i9 = 0;
                }
                Throwable cause = abstractC1343F.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    int i34 = 27;
                    i10 = 7;
                    i11 = 4;
                    i12 = 6;
                    i13 = 9;
                    if (z8 && (i9 == 0 || i9 == 1)) {
                        jVar = new j(35, 0, 0);
                    } else if (z8 && i9 == 3) {
                        jVar = new j(15, 0, 0);
                    } else if (z8 && i9 == 2) {
                        jVar = new j(23, 0, 0);
                    } else {
                        if (cause instanceof q) {
                            i14 = 13;
                            jVar = new j(13, AbstractC1527v.x(((q) cause).f4200d), 0);
                        } else {
                            i14 = 13;
                            if (cause instanceof L0.n) {
                                jVar2 = new j(14, ((L0.n) cause).f4185a, 0);
                            } else if (cause instanceof OutOfMemoryError) {
                                jVar2 = new j(14, 0, 0);
                            } else if (cause instanceof E0.k) {
                                jVar = new j(17, ((E0.k) cause).f1932a, 0);
                            } else if (cause instanceof E0.m) {
                                jVar = new j(18, ((E0.m) cause).f1934a, 0);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode2 = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (AbstractC1527v.w(errorCode2)) {
                                    case 6002:
                                        i34 = 24;
                                        break;
                                    case 6003:
                                        i34 = 28;
                                        break;
                                    case 6004:
                                        i34 = 25;
                                        break;
                                    case 6005:
                                        i34 = 26;
                                        break;
                                }
                                jVar = new j(i34, errorCode2, 0);
                            } else {
                                jVar = new j(22, 0, 0);
                            }
                            jVar = jVar2;
                        }
                        timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                        errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                        subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                        exception = subErrorCode.setException(abstractC1343F);
                        build = exception.build();
                        lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                        lVar2.f1288B = true;
                        lVar2.f1301o = null;
                    }
                    i14 = 13;
                    timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                    errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                    subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                    exception = subErrorCode.setException(abstractC1343F);
                    build = exception.build();
                    lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                    lVar2.f1288B = true;
                    lVar2.f1301o = null;
                } else if (cause instanceof w) {
                    jVar = new j(5, ((w) cause).f88d, 0);
                } else {
                    if ((cause instanceof v) || (cause instanceof C1342E)) {
                        i15 = 4;
                        i16 = 9;
                        i17 = 6;
                        i10 = 7;
                        jVar = new j(z13 ? 10 : 11, 0, 0);
                    } else {
                        boolean z14 = cause instanceof u;
                        if (z14 || (cause instanceof C)) {
                            i16 = 9;
                            if (C1520o.a(lVar2.f1289a).b() == 1) {
                                jVar = new j(3, 0, 0);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    jVar = new j(6, 0, 0);
                                    i13 = 9;
                                    i12 = 6;
                                    i14 = 13;
                                    i10 = 7;
                                } else {
                                    i17 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        jVar = new j(7, 0, 0);
                                        i10 = 7;
                                        i13 = 9;
                                        i12 = 6;
                                        i14 = 13;
                                    } else if (z14 && ((u) cause).f87c == 1) {
                                        i15 = 4;
                                        jVar = new j(4, 0, 0);
                                        i10 = 7;
                                    } else {
                                        jVar = new j(8, 0, 0);
                                        i11 = 4;
                                        i13 = 9;
                                        i12 = 6;
                                        i14 = 13;
                                        i10 = 7;
                                        timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                                        errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                                        subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                                        exception = subErrorCode.setException(abstractC1343F);
                                        build = exception.build();
                                        lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                                        lVar2.f1288B = true;
                                        lVar2.f1301o = null;
                                    }
                                }
                                i11 = 4;
                                timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                                errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                                subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                                exception = subErrorCode.setException(abstractC1343F);
                                build = exception.build();
                                lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                                lVar2.f1288B = true;
                                lVar2.f1301o = null;
                            }
                        } else if (i33 == 1002) {
                            jVar = new j(21, 0, 0);
                        } else if (cause instanceof H0.d) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int x8 = AbstractC1527v.x(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (AbstractC1527v.w(x8)) {
                                    case 6002:
                                        i18 = 24;
                                        break;
                                    case 6003:
                                        i18 = 28;
                                        break;
                                    case 6004:
                                        i18 = 25;
                                        break;
                                    case 6005:
                                        i18 = 26;
                                        break;
                                    default:
                                        i18 = 27;
                                        break;
                                }
                                jVar = new j(i18, x8, 0);
                            } else {
                                jVar = cause3 instanceof MediaDrmResetException ? new j(27, 0, 0) : cause3 instanceof NotProvisionedException ? new j(24, 0, 0) : cause3 instanceof DeniedByServerException ? new j(29, 0, 0) : cause3 instanceof H0.l ? new j(23, 0, 0) : cause3 instanceof H0.a ? new j(28, 0, 0) : new j(30, 0, 0);
                            }
                        } else if ((cause instanceof A0.r) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            jVar = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new j(32, 0, 0) : new j(31, 0, 0);
                        } else {
                            i16 = 9;
                            jVar = new j(9, 0, 0);
                        }
                        i13 = i16;
                        i14 = 13;
                        i10 = 7;
                        i11 = 4;
                        i12 = 6;
                        timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                        errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                        subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                        exception = subErrorCode.setException(abstractC1343F);
                        build = exception.build();
                        lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                        lVar2.f1288B = true;
                        lVar2.f1301o = null;
                    }
                    i11 = i15;
                    i13 = i16;
                    i12 = i17;
                    i14 = 13;
                    timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                    errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
                    subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
                    exception = subErrorCode.setException(abstractC1343F);
                    build = exception.build();
                    lVar2.f1290b.execute(new A6.l(5, lVar2, build));
                    lVar2.f1288B = true;
                    lVar2.f1301o = null;
                }
            }
            i14 = 13;
            i10 = 7;
            i11 = 4;
            i12 = 6;
            i13 = 9;
            timeSinceCreatedMillis = B3.g.f().setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
            errorCode = timeSinceCreatedMillis.setErrorCode(jVar.f1282b);
            subErrorCode = errorCode.setSubErrorCode(jVar.f1283c);
            exception = subErrorCode.setException(abstractC1343F);
            build = exception.build();
            lVar2.f1290b.execute(new A6.l(5, lVar2, build));
            lVar2.f1288B = true;
            lVar2.f1301o = null;
        }
        if (c1370m.f16905a.get(2)) {
            l.Y();
            W w9 = l.f673e0.f969i.f7022d;
            boolean a6 = w9.a(2);
            boolean a9 = w9.a(1);
            boolean a10 = w9.a(3);
            if (a6 || a9 || a10) {
                if (a6) {
                    i20 = 3;
                    i19 = i11;
                    c1372o = null;
                } else {
                    c1372o = null;
                    if (Objects.equals(lVar2.f1305s, null)) {
                        i20 = 3;
                        i19 = i11;
                    } else {
                        if (lVar2.f1305s == null) {
                            i24 = 3;
                            i25 = 1;
                        } else {
                            i24 = 3;
                            i25 = 0;
                        }
                        lVar2.f1305s = null;
                        i19 = i11;
                        i20 = i24;
                        i21 = 8;
                        lVar2.e(1, elapsedRealtime, null, i25);
                        if (!a9 && !Objects.equals(lVar2.f1306t, c1372o)) {
                            int i35 = lVar2.f1306t != null ? 1 : 0;
                            lVar2.f1306t = c1372o;
                            lVar2.e(0, elapsedRealtime, c1372o, i35);
                        }
                        if (!a10 && !Objects.equals(lVar2.f1307u, c1372o)) {
                            int i36 = lVar2.f1307u != null ? 1 : 0;
                            lVar2.f1307u = c1372o;
                            lVar2.e(2, elapsedRealtime, c1372o, i36);
                        }
                        kVar = c1372o;
                        if (lVar2.a(lVar2.f1302p)) {
                            k kVar2 = lVar2.f1302p;
                            C1372o c1372o2 = (C1372o) kVar2.f1285b;
                            if (c1372o2.f16978v != -1) {
                                int i37 = kVar2.f1284a;
                                if (!Objects.equals(lVar2.f1305s, c1372o2)) {
                                    int i38 = (lVar2.f1305s == null && i37 == 0) ? 1 : i37;
                                    lVar2.f1305s = c1372o2;
                                    lVar2.e(1, elapsedRealtime, c1372o2, i38);
                                }
                                lVar2.f1302p = kVar;
                            }
                        }
                        if (lVar2.a(lVar2.f1303q)) {
                            k kVar3 = lVar2.f1303q;
                            C1372o c1372o3 = (C1372o) kVar3.f1285b;
                            int i39 = kVar3.f1284a;
                            if (!Objects.equals(lVar2.f1306t, c1372o3)) {
                                int i40 = (lVar2.f1306t == null && i39 == 0) ? 1 : i39;
                                lVar2.f1306t = c1372o3;
                                lVar2.e(0, elapsedRealtime, c1372o3, i40);
                            }
                            lVar2.f1303q = kVar;
                        }
                        if (lVar2.a(lVar2.f1304r)) {
                            k kVar4 = lVar2.f1304r;
                            C1372o c1372o4 = (C1372o) kVar4.f1285b;
                            int i41 = kVar4.f1284a;
                            if (!Objects.equals(lVar2.f1307u, c1372o4)) {
                                int i42 = (lVar2.f1307u == null && i41 == 0) ? 1 : i41;
                                lVar2.f1307u = c1372o4;
                                lVar2.e(2, elapsedRealtime, c1372o4, i42);
                            }
                            lVar2.f1304r = kVar;
                        }
                        switch (C1520o.a(lVar2.f1289a).b()) {
                            case 0:
                                i22 = 0;
                                break;
                            case 1:
                                i22 = i13;
                                break;
                            case 2:
                                i22 = 2;
                                break;
                            case 3:
                                i22 = i19;
                                break;
                            case 4:
                                i22 = 5;
                                break;
                            case 5:
                                i22 = i12;
                                break;
                            case 6:
                            case 8:
                            default:
                                i22 = 1;
                                break;
                            case 7:
                                i22 = i20;
                                break;
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                i22 = i21;
                                break;
                            case 10:
                                i22 = i10;
                                break;
                        }
                        if (i22 != lVar2.f1300n) {
                            lVar2.f1300n = i22;
                            networkType = B3.g.b().setNetworkType(i22);
                            timeSinceCreatedMillis3 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                            build3 = timeSinceCreatedMillis3.build();
                            lVar2.f1290b.execute(new A6.l(4, lVar2, build3));
                        }
                        l.Y();
                        if (l.f673e0.f965e != 2) {
                            lVar2.f1308v = false;
                        }
                        l.Y();
                        if (l.f673e0.f966f == null) {
                            lVar2.f1310x = false;
                            i23 = 10;
                        } else {
                            i23 = 10;
                            if (c1370m.f16905a.get(10)) {
                                lVar2.f1310x = true;
                            }
                        }
                        l.Y();
                        int i43 = l.f673e0.f965e;
                        if (!lVar2.f1308v) {
                            if (!lVar2.f1310x) {
                                if (i43 == i19) {
                                    z10 = true;
                                    i32 = 11;
                                } else {
                                    i32 = 12;
                                    if (i43 == 2) {
                                        int i44 = lVar2.m;
                                        if (i44 == 0 || i44 == 2 || i44 == 12) {
                                            i32 = 2;
                                        } else if (l.z()) {
                                            l.Y();
                                            i32 = l.f673e0.f972n != 0 ? i23 : i12;
                                        } else {
                                            i32 = i10;
                                        }
                                    } else if (i43 != i20) {
                                        z10 = true;
                                        if (i43 != 1 || lVar2.m == 0) {
                                            i32 = lVar2.m;
                                        }
                                    } else if (l.z()) {
                                        l.Y();
                                        i32 = l.f673e0.f972n != 0 ? i13 : i20;
                                    } else {
                                        i32 = i19;
                                    }
                                }
                                if (lVar2.m != i32) {
                                    lVar2.m = i32;
                                    lVar2.f1288B = z10;
                                    state = i.i().setState(lVar2.m);
                                    timeSinceCreatedMillis2 = state.setTimeSinceCreatedMillis(elapsedRealtime - lVar2.f1293e);
                                    build2 = timeSinceCreatedMillis2.build();
                                    lVar2.f1290b.execute(new A6.l(7, lVar2, build2));
                                }
                                if (c1370m.f16905a.get(1028)) {
                                    return;
                                }
                                h hVar3 = lVar2.f1291c;
                                a aVar4 = (a) sparseArray2.get(1028);
                                aVar4.getClass();
                                synchronized (hVar3) {
                                    try {
                                        String str = hVar3.f1279f;
                                        if (str != null) {
                                            g gVar3 = (g) hVar3.f1276c.get(str);
                                            gVar3.getClass();
                                            hVar3.a(gVar3);
                                        }
                                        Iterator it3 = hVar3.f1276c.values().iterator();
                                        while (it3.hasNext()) {
                                            g gVar4 = (g) it3.next();
                                            it3.remove();
                                            if (gVar4.f1269e && (lVar = hVar3.f1277d) != null) {
                                                lVar.d(aVar4, gVar4.f1265a);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                return;
                            }
                            i32 = i14;
                        }
                        z10 = true;
                        if (lVar2.m != i32) {
                        }
                        if (c1370m.f16905a.get(1028)) {
                        }
                    }
                }
                i21 = 8;
                if (!a9) {
                    if (lVar2.f1306t != null) {
                    }
                    lVar2.f1306t = c1372o;
                    lVar2.e(0, elapsedRealtime, c1372o, i35);
                }
                if (!a10) {
                    if (lVar2.f1307u != null) {
                    }
                    lVar2.f1307u = c1372o;
                    lVar2.e(2, elapsedRealtime, c1372o, i36);
                }
                kVar = c1372o;
                if (lVar2.a(lVar2.f1302p)) {
                }
                if (lVar2.a(lVar2.f1303q)) {
                }
                if (lVar2.a(lVar2.f1304r)) {
                }
                switch (C1520o.a(lVar2.f1289a).b()) {
                }
                if (i22 != lVar2.f1300n) {
                }
                l.Y();
                if (l.f673e0.f965e != 2) {
                }
                l.Y();
                if (l.f673e0.f966f == null) {
                }
                l.Y();
                int i432 = l.f673e0.f965e;
                if (!lVar2.f1308v) {
                }
                z10 = true;
                if (lVar2.m != i32) {
                }
                if (c1370m.f16905a.get(1028)) {
                }
            } else {
                i20 = 3;
                i19 = i11;
                z9 = false;
            }
        } else {
            i19 = i11;
            z9 = false;
            i20 = 3;
        }
        i21 = 8;
        kVar = z9;
        if (lVar2.a(lVar2.f1302p)) {
        }
        if (lVar2.a(lVar2.f1303q)) {
        }
        if (lVar2.a(lVar2.f1304r)) {
        }
        switch (C1520o.a(lVar2.f1289a).b()) {
        }
        if (i22 != lVar2.f1300n) {
        }
        l.Y();
        if (l.f673e0.f965e != 2) {
        }
        l.Y();
        if (l.f673e0.f966f == null) {
        }
        l.Y();
        int i4322 = l.f673e0.f965e;
        if (!lVar2.f1308v) {
        }
        z10 = true;
        if (lVar2.m != i32) {
        }
        if (c1370m.f16905a.get(1028)) {
        }
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        switch (this.f1248a) {
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                f3.h hVar = (f3.h) ((e3.i) this.f1249b).f11561c;
                hVar.getClass();
                Iterable iterable = (Iterable) this.f1250c;
                if (iterable.iterator().hasNext()) {
                    hVar.a().compileStatement("DELETE FROM events WHERE _id in " + f3.h.g(iterable)).execute();
                    break;
                }
                break;
            default:
                e3.i iVar = (e3.i) this.f1249b;
                iVar.getClass();
                Iterator it = ((HashMap) this.f1250c).entrySet().iterator();
                while (it.hasNext()) {
                    ((f3.h) iVar.f11567i).e(((Integer) r2.getValue()).intValue(), EnumC0438c.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // D2.l
    public void d(File file) {
        E2.c slave = (E2.c) this.f1249b;
        kotlin.jvm.internal.k.f(slave, "$slave");
        kotlin.jvm.internal.k.f(file, "file");
        slave.f2043g = (E2.b) this.f1250c;
        slave.f2042f = file;
        Runnable runnable = slave.f2044h;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // J2.G
    public void e(Bundle bundle) {
        R2.l this$0 = (R2.l) this.f1249b;
        kotlin.jvm.internal.k.f(this$0, "this$0");
        R2.o request = (R2.o) this.f1250c;
        kotlin.jvm.internal.k.f(request, "$request");
        R2.k kVar = this$0.f5766c;
        if (kVar != null) {
            kVar.f3487c = null;
        }
        this$0.f5766c = null;
        L5.c cVar = this$0.d().f5801e;
        if (cVar != null) {
            View view = ((R2.r) cVar.f4340a).f5813o0;
            if (view == null) {
                kotlin.jvm.internal.k.k("progressBar");
                throw null;
            }
            view.setVisibility(8);
        }
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = y7.o.f17859a;
            }
            Set<String> set = request.f5777b;
            if (set == null) {
                set = y7.q.f17861a;
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (set.contains("openid") && (string == null || string.length() == 0)) {
                this$0.d().j();
                return;
            }
            if (stringArrayList.containsAll(set)) {
                String string2 = bundle.getString("com.facebook.platform.extra.USER_ID");
                if (string2 != null && string2.length() != 0) {
                    this$0.l(request, bundle);
                    return;
                }
                L5.c cVar2 = this$0.d().f5801e;
                if (cVar2 != null) {
                    View view2 = ((R2.r) cVar2.f4340a).f5813o0;
                    if (view2 == null) {
                        kotlin.jvm.internal.k.k("progressBar");
                        throw null;
                    }
                    view2.setVisibility(0);
                }
                String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                if (string3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                N.q(new s3.k(bundle, this$0, request, 16), string3);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                this$0.a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.f5777b = hashSet;
        }
        this$0.d().j();
    }

    public void f(EnumC1015f enumC1015f) {
        e7.w wVar = (e7.w) this.f1250c;
        if (((C1012c) this.f1249b).f14398c.compareAndSet(true, false)) {
            wVar.h(enumC1015f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0029 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g() {
        boolean z8;
        int i9 = 1;
        String str = (String) this.f1250c;
        if (O2.a.b(u2.d.class)) {
            return;
        }
        C0094v c0094v = (C0094v) this.f1249b;
        boolean z9 = false;
        if (c0094v != null) {
            try {
                if (c0094v.f3632g) {
                    z8 = true;
                    s sVar = s.f15565a;
                    I i10 = I.f15467a;
                    if (!O2.a.b(I.class)) {
                        try {
                            I.f15467a.e();
                            z9 = I.f15473g.a();
                        } catch (Throwable th) {
                            O2.a.a(th, I.class);
                        }
                    }
                    if (z8 || !z9) {
                    }
                    u2.d dVar = u2.d.f16494a;
                    if (O2.a.b(dVar)) {
                        return;
                    }
                    try {
                        if (u2.d.f16501h) {
                            return;
                        }
                        u2.d.f16501h = true;
                        s.c().execute(new RunnableC1205s(str, i9));
                        return;
                    } catch (Throwable th2) {
                        O2.a.a(th2, dVar);
                        return;
                    }
                }
            } catch (Throwable th3) {
                O2.a.a(th3, u2.d.class);
                return;
            }
        }
        z8 = false;
        s sVar2 = s.f15565a;
        I i102 = I.f15467a;
        if (!O2.a.b(I.class)) {
        }
        if (z8) {
        }
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        String str;
        switch (this.f1248a) {
            case 4:
                Context context = (Context) rVar.a(Context.class);
                switch (((B) this.f1250c).f1435a) {
                    case 24:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo == null) {
                            str = StringUtils.EMPTY;
                            break;
                        } else {
                            str = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                    case 25:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 == null) {
                            str = StringUtils.EMPTY;
                            break;
                        } else {
                            str = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        }
                    case 26:
                        int i9 = Build.VERSION.SDK_INT;
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                    if (i9 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                        str = "embedded";
                                        break;
                                    } else {
                                        str = StringUtils.EMPTY;
                                        break;
                                    }
                                } else {
                                    str = "auto";
                                    break;
                                }
                            } else {
                                str = "watch";
                                break;
                            }
                        } else {
                            str = "tv";
                            break;
                        }
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName == null) {
                            str = StringUtils.EMPTY;
                            break;
                        } else {
                            str = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                }
                return new L5.a((String) this.f1249b, str);
            default:
                String str2 = (String) this.f1249b;
                Z4.a aVar = (Z4.a) this.f1250c;
                try {
                    Trace.beginSection(str2);
                    return aVar.f8131f.i(rVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        a aVar = (a) this.f1249b;
        J j9 = aVar.f1241d;
        if (j9 == null) {
            return;
        }
        P0.g gVar = (P0.g) this.f1250c;
        C1372o c1372o = (C1372o) gVar.f5268f;
        c1372o.getClass();
        j9.getClass();
        k kVar = new k(c1372o, gVar.f5265c, lVar.f1291c.c(aVar.f1239b, j9));
        int i9 = gVar.f5264b;
        if (i9 != 0) {
            if (i9 == 1) {
                lVar.f1303q = kVar;
                return;
            } else if (i9 != 2) {
                if (i9 != 3) {
                    return;
                }
                lVar.f1304r = kVar;
                return;
            }
        }
        lVar.f1302p = kVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        C0132j c0132j = (C0132j) this.f1249b;
        String str = (String) this.f1250c;
        synchronized (c0132j) {
            ((C1427e) c0132j.f3927b).remove(str);
        }
        return task;
    }
}
