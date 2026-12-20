package Z9;

import X9.C1277a;
import X9.o;
import com.onesignal.common.NetworkUtils;
import com.onesignal.core.internal.device.IDeviceService;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.P;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LZ9/m;", "LY9/b;", "LA9/b;", "_httpClient", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "Lda/a;", "_hydrator", "<init>", "(LA9/b;Lcom/onesignal/core/internal/device/IDeviceService;Lda/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class m implements Y9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A9.b f10303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final IDeviceService f10304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p058da.a f10305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10306d;

    public m(@NotNull A9.b _httpClient, @NotNull IDeviceService _deviceService, @NotNull p058da.a _hydrator) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_hydrator, "_hydrator");
        this.f10303a = _httpClient;
        this.f10304b = _deviceService;
        this.f10305c = _hydrator;
    }

    public static void k(int i10, String str, String str2) {
        S9.a.d("Encountered a " + i10 + " error while attempting in-app message " + str + " request: " + str2, null);
    }

    public static void l(String str, String str2) {
        S9.a.b("Successful post for in-app message " + str + " request: " + str2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // Y9.b
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull p057d9.b bVar, @NotNull o oVar, @NotNull p077ed.c cVar) throws p120h9.a {
        e eVar;
        m mVar;
        Function0 function0;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f10282h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f10282h = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        e eVar2 = eVar;
        Object objH = eVar2.f10280f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar2.f10282h;
        if (i11 != 0) {
            if (i11 == 1) {
                Function0 function1 = eVar2.f10279e;
                bVar = eVar2.f10278d;
                str2 = eVar2.f10277c;
                str = eVar2.f10276b;
                m mVar2 = eVar2.f10275a;
                q.b(objH);
                mVar = mVar2;
                function0 = function1;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objH);
            }
        }
        q.b(objH);
        Long l9 = bVar.f26576b;
        long jLongValue = l9 != null ? l9.longValue() : 500L;
        eVar2.f10275a = this;
        eVar2.f10276b = str;
        eVar2.f10277c = str2;
        eVar2.f10278d = bVar;
        eVar2.f10279e = oVar;
        eVar2.f10282h = 1;
        if (P.a(jLongValue, eVar2) == coroutineSingletons) {
            return coroutineSingletons;
        }
        mVar = this;
        function0 = oVar;
        p057d9.b bVar2 = bVar;
        Function0 function2 = function0;
        String strN = androidx.camera.camera2.pipe.internal.j.n("apps/", str, "/subscriptions/", str2, "/iams");
        eVar2.f10275a = null;
        eVar2.f10276b = null;
        eVar2.f10277c = null;
        eVar2.f10278d = null;
        eVar2.f10279e = null;
        eVar2.f10282h = 2;
        objH = mVar.h(strN, bVar2, function2, null, eVar2);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // Y9.b
    @Nullable
    public final Object b(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @NotNull p077ed.c cVar) throws p120h9.a {
        k kVar;
        m mVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f10302d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f10302d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        k kVar2 = kVar;
        Object objD = kVar2.f10300b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = kVar2.f10302d;
        if (i11 == 0) {
            q.b(objD);
            l lVar = new l(str, str2, str3, this, str5);
            String strK = android.support.v4.media.session.c.k("in_app_messages/", str4, "/pageImpression");
            kVar2.f10299a = this;
            kVar2.f10302d = 1;
            objD = this.f10303a.d(strK, lVar, null, kVar2);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = kVar2.f10299a;
            q.b(objD);
        }
        A9.a aVar = (A9.a) objD;
        boolean zA = aVar.a();
        String str6 = aVar.f179b;
        if (zA) {
            Intrinsics.c(str6);
            mVar.getClass();
            l("page impression", str6);
            return Unit.f31176a;
        }
        mVar.getClass();
        int i12 = aVar.f178a;
        k(i12, "page impression", str6);
        throw new p120h9.a(i12, str6, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // Y9.b
    @Nullable
    public final Object c(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, boolean z10, @NotNull p077ed.c cVar) throws p120h9.a {
        g gVar;
        m mVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f10294d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f10294d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        g gVar2 = gVar;
        Object objD = gVar2.f10292b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar2.f10294d;
        if (i11 == 0) {
            q.b(objD);
            h hVar = new h(str, this, str2, str5, str3, z10);
            String strK = android.support.v4.media.session.c.k("in_app_messages/", str4, "/click");
            gVar2.f10291a = this;
            gVar2.f10294d = 1;
            objD = this.f10303a.d(strK, hVar, null, gVar2);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = gVar2.f10291a;
            q.b(objD);
        }
        A9.a aVar = (A9.a) objD;
        boolean zA = aVar.a();
        String str6 = aVar.f179b;
        if (zA) {
            Intrinsics.c(str6);
            mVar.getClass();
            l("engagement", str6);
            return Unit.f31176a;
        }
        mVar.getClass();
        int i12 = aVar.f178a;
        k(i12, "engagement", str6);
        throw new p120h9.a(i12, str6, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Y9.b
    @Nullable
    public final Object d(@NotNull String str, @NotNull String str2, @NotNull p077ed.c cVar) {
        d dVar;
        m mVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f10274d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f10274d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objE = dVar.f10272b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f10274d;
        if (i11 == 0) {
            q.b(objE);
            dVar.f10271a = this;
            dVar.f10274d = 1;
            objE = this.f10303a.e("in_app_messages/device_preview?preview_id=" + str2 + "&app_id=" + str, null, dVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = dVar.f10271a;
            q.b(objE);
        }
        A9.a aVar = (A9.a) objE;
        boolean zA = aVar.a();
        String str3 = aVar.f179b;
        if (zA) {
            Intrinsics.c(str3);
            return mVar.f10305c.a(new JSONObject(str3));
        }
        mVar.getClass();
        k(aVar.f178a, "html", str3);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Y9.b
    @Nullable
    public final Object e(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable p057d9.b bVar, @NotNull o oVar, @Nullable String str5, @NotNull p077ed.c cVar) throws p120h9.a {
        f fVar;
        String str6;
        p057d9.b bVar2;
        Function0 function0;
        String str7;
        m mVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f10290h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f10290h = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objI = fVar.f10288f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f10290h;
        if (i11 == 0) {
            q.b(objI);
            String str8 = "apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions/" + str4 + "/iams";
            if (bVar == null) {
                fVar.f10290h = 1;
                objI = i(str8, oVar, str5, fVar);
                return objI == coroutineSingletons ? coroutineSingletons : objI;
            }
            Long l9 = bVar.f26576b;
            long jLongValue = l9 != null ? l9.longValue() : 500L;
            fVar.f10283a = this;
            fVar.f10284b = bVar;
            fVar.f10285c = oVar;
            fVar.f10286d = str5;
            fVar.f10287e = str8;
            fVar.f10290h = 2;
            if (P.a(jLongValue, fVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            str6 = str8;
            bVar2 = bVar;
            function0 = oVar;
            str7 = str5;
            mVar = this;
            fVar.f10283a = null;
            fVar.f10284b = null;
            fVar.f10285c = null;
            fVar.f10286d = null;
            fVar.f10287e = null;
            fVar.f10290h = 3;
            objI = mVar.h(str6, bVar2, function0, str7, fVar);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 == 1) {
                q.b(objI);
            }
            if (i11 == 2) {
                String str9 = fVar.f10287e;
                String str10 = fVar.f10286d;
                Function0 function1 = fVar.f10285c;
                p057d9.b bVar3 = fVar.f10284b;
                m mVar2 = fVar.f10283a;
                q.b(objI);
                bVar2 = bVar3;
                function0 = function1;
                str7 = str10;
                str6 = str9;
                mVar = mVar2;
                fVar.f10283a = null;
                fVar.f10284b = null;
                fVar.f10285c = null;
                fVar.f10286d = null;
                fVar.f10287e = null;
                fVar.f10290h = 3;
                objI = mVar.h(str6, bVar2, function0, str7, fVar);
                if (objI == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objI);
            }
        }
        return objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Y9.b
    @Nullable
    public final Object f(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @NotNull p077ed.c cVar) throws p120h9.a {
        i iVar;
        m mVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f10298d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f10298d = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objD = iVar.f10296b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f10298d;
        if (i11 == 0) {
            q.b(objD);
            j jVar = new j(str, str2, str3, this);
            String strK = android.support.v4.media.session.c.k("in_app_messages/", str4, "/impression");
            iVar.f10295a = this;
            iVar.f10298d = 1;
            objD = this.f10303a.d(strK, jVar, null, iVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = iVar.f10295a;
            q.b(objD);
        }
        A9.a aVar = (A9.a) objD;
        boolean zA = aVar.a();
        String str5 = aVar.f179b;
        if (zA) {
            Intrinsics.c(str5);
            mVar.getClass();
            l("impression", str5);
            return Unit.f31176a;
        }
        mVar.getClass();
        int i12 = aVar.f178a;
        k(i12, "impression", str5);
        throw new p120h9.a(i12, str5, aVar.f180c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Y9.b
    @Nullable
    public final Object g(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull p077ed.c cVar) {
        c cVar2;
        String string;
        m mVar;
        int i10;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i11 = cVar2.f10270d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar2.f10270d = i11 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objE = cVar2.f10268b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = cVar2.f10270d;
        if (i12 == 0) {
            q.b(objE);
            if (str3 == null) {
                S9.a.c("Unable to find a variant for in-app message " + str2, null);
                string = null;
            } else {
                StringBuilder sbM = B.l.m("in_app_messages/", str2, "/variants/", str3, "/html?app_id=");
                sbM.append(str);
                string = sbM.toString();
            }
            if (string == null) {
                return new Y9.a(null, false);
            }
            cVar2.f10267a = this;
            cVar2.f10270d = 1;
            objE = this.f10303a.e(string, null, cVar2);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = cVar2.f10267a;
            q.b(objE);
        }
        A9.a aVar = (A9.a) objE;
        boolean zA = aVar.a();
        String str4 = aVar.f179b;
        if (zA) {
            mVar.f10306d = 0;
            Intrinsics.c(str4);
            return new Y9.a(mVar.f10305c.a(new JSONObject(str4)), false);
        }
        mVar.getClass();
        int i13 = aVar.f178a;
        k(i13, "html", str4);
        NetworkUtils.f25603a.getClass();
        if (NetworkUtils.a(i13) != NetworkUtils.ResponseStatusType.RETRYABLE || (i10 = mVar.f10306d) >= NetworkUtils.f25604b) {
            mVar.f10306d = 0;
            return new Y9.a(null, false);
        }
        mVar.f10306d = i10 + 1;
        return new Y9.a(null, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:57:0x014e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x013d -> B:53:0x0140). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0148 -> B:53:0x0140). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r22, p057d9.b r23, p174kotlin.jvm.functions.Function0 r24, java.lang.String r25, p077ed.c r26) throws p120h9.a {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.m.h(java.lang.String, d9.b, kotlin.jvm.functions.Function0, java.lang.String, ed.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Serializable i(String str, Function0 function0, String str2, p077ed.c cVar) throws p120h9.a {
        b bVar;
        m mVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f10266d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f10266d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objE = bVar.f10264b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f10266d;
        if (i11 == 0) {
            q.b(objE);
            B9.i iVar = new B9.i(null, null, null, (Long) function0.invoke(), str2, 7, null);
            bVar.f10263a = this;
            bVar.f10266d = 1;
            objE = this.f10303a.e(str, iVar, bVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = bVar.f10263a;
            q.b(objE);
        }
        A9.a aVar = (A9.a) objE;
        boolean zA = aVar.a();
        String str3 = aVar.f179b;
        if (zA) {
            JSONObject jSONObject = str3 != null ? new JSONObject(str3) : null;
            if (jSONObject != null) {
                return mVar.j(jSONObject);
            }
            return null;
        }
        NetworkUtils.f25603a.getClass();
        int i12 = aVar.f178a;
        if (NetworkUtils.a(i12) != NetworkUtils.ResponseStatusType.UNAUTHORIZED) {
            return null;
        }
        throw new p120h9.a(i12, str3, aVar.f180c);
    }

    public final ArrayList j(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("in_app_messages")) {
            return null;
        }
        JSONArray jsonArray = jSONObject.getJSONArray("in_app_messages");
        Intrinsics.c(jsonArray);
        p058da.a aVar = this.f10305c;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jsonArray.getJSONObject(i10);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            C1277a c1277a = new C1277a(jSONObject2, aVar.f26577a);
            if (c1277a.f9625a != null) {
                arrayList.add(c1277a);
            }
        }
        return arrayList;
    }
}
