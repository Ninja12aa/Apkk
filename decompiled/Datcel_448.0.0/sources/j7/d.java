package j7;

import J5.B;
import J5.C0129g;
import L0.w;
import R2.C;
import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.RunnableC0612c;
import com.google.firebase.storage.y;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1192f;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public interface d {
    static void a(Z6.f fVar, final C0879a c0879a) {
        e eVar = e.f13436d;
        Object obj = null;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.getReferencebyPath", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.setMaxOperationRetryTime", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.setMaxUploadRetryTime", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.setMaxDownloadRetryTime", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.useStorageEmulator", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i13 = 4;
            b13.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceDelete", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i14 = 5;
            b14.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i14) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b14.F(null);
        }
        B b15 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceGetDownloadURL", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i15 = 6;
            b15.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i15) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b15.F(null);
        }
        B b16 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceGetMetaData", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i16 = 7;
            b16.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i16) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b16.F(null);
        }
        B b17 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceList", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i17 = 8;
            b17.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i17) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b17.F(null);
        }
        B b18 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceListAll", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i18 = 9;
            b18.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i18) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b18.F(null);
        }
        B b19 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceGetData", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i19 = 10;
            b19.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i19) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b19.F(null);
        }
        B b20 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referencePutData", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i20 = 11;
            b20.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i20) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b20.F(null);
        }
        B b21 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referencePutString", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i21 = 12;
            b21.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i21) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b21.F(null);
        }
        B b22 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referencePutFile", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i22 = 13;
            b22.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i22) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b22.F(null);
        }
        B b23 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceDownloadFile", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i23 = 14;
            b23.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i23) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b23.F(null);
        }
        B b24 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.referenceUpdateMetadata", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i24 = 15;
            b24.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i24) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b24.F(null);
        }
        B b25 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.taskPause", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i25 = 16;
            b25.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i25) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b25.F(null);
        }
        B b26 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.taskResume", (Object) eVar, obj, 16);
        if (c0879a != null) {
            final int i26 = 17;
            b26.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i26) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        } else {
            b26.F(null);
        }
        B b27 = new B((Object) fVar, "dev.flutter.pigeon.firebase_storage_platform_interface.FirebaseStorageHostApi.taskCancel", (Object) eVar, obj, 16);
        if (c0879a == null) {
            b27.F(null);
        } else {
            final int i27 = 18;
            b27.F(new Z6.b() { // from class: j7.c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    Task c9;
                    switch (i27) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            k kVar = (k) arrayList2.get(0);
                            String str = (String) arrayList2.get(1);
                            c0879a.getClass();
                            arrayList.add(0, C0879a.c(C0879a.e(kVar).d(str)));
                            c3.h(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            k kVar2 = (k) arrayList4.get(0);
                            Number number = (Number) arrayList4.get(1);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar2).f11015g = valueOf.longValue();
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            return;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            k kVar3 = (k) arrayList6.get(0);
                            Number number2 = (Number) arrayList6.get(1);
                            Long valueOf2 = number2 == null ? null : Long.valueOf(number2.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar3).f11013e = valueOf2.longValue();
                            arrayList5.add(0, null);
                            c3.h(arrayList5);
                            return;
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            k kVar4 = (k) arrayList8.get(0);
                            Number number3 = (Number) arrayList8.get(1);
                            Long valueOf3 = number3 == null ? null : Long.valueOf(number3.longValue());
                            c0879a.getClass();
                            C0879a.e(kVar4).f11014f = valueOf3.longValue();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 4:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            k kVar5 = (k) arrayList10.get(0);
                            String str2 = (String) arrayList10.get(1);
                            Number number4 = (Number) arrayList10.get(2);
                            Long valueOf4 = number4 == null ? null : Long.valueOf(number4.longValue());
                            c0879a.getClass();
                            try {
                                C0879a.e(kVar5).f11016h = new w(str2, valueOf4.intValue());
                                arrayList9.add(0, null);
                                c3.h(arrayList9);
                                return;
                            } catch (Exception e9) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e9)));
                                return;
                            }
                        case 5:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            k kVar6 = (k) arrayList12.get(0);
                            l lVar = (l) arrayList12.get(1);
                            e7.w wVar = new e7.w(arrayList11, c3, 14);
                            c0879a.getClass();
                            com.google.firebase.storage.n d4 = C0879a.e(kVar6).d(lVar.f13454b);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c = new RunnableC0612c(0);
                            runnableC0612c.f10997b = d4;
                            runnableC0612c.f10998c = taskCompletionSource;
                            com.google.firebase.storage.f fVar2 = d4.f11047b;
                            Q4.i iVar = fVar2.f11009a;
                            iVar.b();
                            runnableC0612c.f10999d = new M5.e(iVar.f5448a, fVar2.b(), fVar2.a(), fVar2.f11014f);
                            AbstractC1032b.f14624b.execute(runnableC0612c);
                            taskCompletionSource.getTask().addOnCompleteListener(new f7.c(wVar, 1));
                            return;
                        case 6:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            k kVar7 = (k) arrayList14.get(0);
                            l lVar2 = (l) arrayList14.get(1);
                            e7.w wVar2 = new e7.w(arrayList13, c3, 15);
                            c0879a.getClass();
                            com.google.firebase.storage.n d7 = C0879a.e(kVar7).d(lVar2.f13454b);
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            RunnableC0612c runnableC0612c2 = new RunnableC0612c(1);
                            runnableC0612c2.f10997b = d7;
                            runnableC0612c2.f10998c = taskCompletionSource2;
                            Uri build = d7.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build != null);
                            com.google.firebase.storage.f fVar3 = d7.f11047b;
                            D.a("FirebaseApp cannot be null", fVar3 != null);
                            String path = build.getPath();
                            int lastIndexOf = path.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                path = path.substring(lastIndexOf + 1);
                            }
                            if (path.equals(d7.a())) {
                                throw new IllegalArgumentException("getDownloadUrl() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar2 = fVar3.f11009a;
                            iVar2.b();
                            runnableC0612c2.f10999d = new M5.e(iVar2.f5448a, fVar3.b(), fVar3.a(), fVar3.f11015g);
                            AbstractC1032b.f14624b.execute(runnableC0612c2);
                            taskCompletionSource2.getTask().addOnCompleteListener(new f7.c(wVar2, 3));
                            return;
                        case 7:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            k kVar8 = (k) arrayList16.get(0);
                            l lVar3 = (l) arrayList16.get(1);
                            e7.w wVar3 = new e7.w(arrayList15, c3, 16);
                            C0879a c0879a2 = c0879a;
                            c0879a2.getClass();
                            com.google.firebase.storage.n d9 = C0879a.e(kVar8).d(lVar3.f13454b);
                            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                            D6.n nVar = new D6.n();
                            nVar.f1580b = d9;
                            nVar.f1581c = taskCompletionSource3;
                            Uri build2 = d9.f11046a.buildUpon().path(StringUtils.EMPTY).build();
                            D.a("storageUri cannot be null", build2 != null);
                            com.google.firebase.storage.f fVar4 = d9.f11047b;
                            D.a("FirebaseApp cannot be null", fVar4 != null);
                            String path2 = build2.getPath();
                            int lastIndexOf2 = path2.lastIndexOf(47);
                            if (lastIndexOf2 != -1) {
                                path2 = path2.substring(lastIndexOf2 + 1);
                            }
                            if (path2.equals(d9.a())) {
                                throw new IllegalArgumentException("getMetadata() is not supported at the root of the bucket.");
                            }
                            Q4.i iVar3 = fVar4.f11009a;
                            iVar3.b();
                            nVar.f1583e = new M5.e(iVar3.f5448a, fVar4.b(), fVar4.a(), fVar4.f11014f);
                            AbstractC1032b.f14624b.execute(nVar);
                            taskCompletionSource3.getTask().addOnCompleteListener(new C0129g(7, c0879a2, wVar3));
                            return;
                        case 8:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            k kVar9 = (k) arrayList18.get(0);
                            l lVar4 = (l) arrayList18.get(1);
                            h hVar = (h) arrayList18.get(2);
                            e7.w wVar4 = new e7.w(arrayList17, c3, 17);
                            C0879a c0879a3 = c0879a;
                            c0879a3.getClass();
                            com.google.firebase.storage.n d10 = C0879a.e(kVar9).d(lVar4.f13454b);
                            if (hVar.f13440b != null) {
                                int intValue = hVar.f13439a.intValue();
                                String str3 = hVar.f13440b;
                                D.a("maxResults must be greater than zero", intValue > 0);
                                D.a("maxResults must be at most 1000", intValue <= 1000);
                                D.a("pageToken must be non-null to resume a previous list() operation", str3 != null);
                                c9 = d10.c(Integer.valueOf(intValue), str3);
                            } else {
                                int intValue2 = hVar.f13439a.intValue();
                                D.a("maxResults must be greater than zero", intValue2 > 0);
                                D.a("maxResults must be at most 1000", intValue2 <= 1000);
                                c9 = d10.c(Integer.valueOf(intValue2), null);
                            }
                            c9.addOnCompleteListener(new C0129g(8, c0879a3, wVar4));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            k kVar10 = (k) arrayList20.get(0);
                            l lVar5 = (l) arrayList20.get(1);
                            e7.w wVar5 = new e7.w(arrayList19, c3, 11);
                            C0879a c0879a4 = c0879a;
                            c0879a4.getClass();
                            com.google.firebase.storage.n d11 = C0879a.e(kVar10).d(lVar5.f13454b);
                            TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = new ArrayList();
                            a5.j jVar = AbstractC1032b.f14624b;
                            Task c10 = d11.c(null, null);
                            C4.k kVar11 = new C4.k();
                            kVar11.f1100e = d11;
                            kVar11.f1098c = arrayList21;
                            kVar11.f1096a = arrayList22;
                            kVar11.f1097b = jVar;
                            kVar11.f1099d = taskCompletionSource4;
                            c10.continueWithTask(jVar, kVar11);
                            taskCompletionSource4.getTask().addOnCompleteListener(new C0129g(6, c0879a4, wVar5));
                            return;
                        case 10:
                            C0879a c0879a5 = c0879a;
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            k kVar12 = (k) arrayList24.get(0);
                            l lVar6 = (l) arrayList24.get(1);
                            Number number5 = (Number) arrayList24.get(2);
                            e7.w wVar6 = new e7.w(arrayList23, c3, 12);
                            Long valueOf5 = number5 == null ? null : Long.valueOf(number5.longValue());
                            c0879a5.getClass();
                            com.google.firebase.storage.n d12 = C0879a.e(kVar12).d(lVar6.f13454b);
                            long longValue = valueOf5.longValue();
                            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                            y yVar = new y();
                            yVar.f11083n = null;
                            yVar.f11084o = 0;
                            yVar.l = d12;
                            com.google.firebase.storage.f fVar5 = d12.f11047b;
                            Q4.i iVar4 = fVar5.f11009a;
                            iVar4.b();
                            yVar.m = new M5.e(iVar4.f5448a, fVar5.b(), fVar5.a(), fVar5.f11014f);
                            F0.l lVar7 = new F0.l(longValue, taskCompletionSource5, 3);
                            if (yVar.f11085p != null) {
                                throw new IllegalStateException();
                            }
                            yVar.f11085p = lVar7;
                            yVar.f11063b.d(null, null, new com.google.firebase.storage.m(taskCompletionSource5));
                            yVar.f11064c.d(null, null, new com.google.firebase.storage.l(taskCompletionSource5));
                            yVar.h();
                            taskCompletionSource5.getTask().addOnCompleteListener(new f7.c(wVar6, 2));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            k kVar13 = (k) arrayList26.get(0);
                            l lVar8 = (l) arrayList26.get(1);
                            byte[] bArr = (byte[]) arrayList26.get(2);
                            j jVar2 = (j) arrayList26.get(3);
                            Number number6 = (Number) arrayList26.get(4);
                            Long valueOf6 = number6 == null ? null : Long.valueOf(number6.longValue());
                            C0879a c0879a6 = c0879a;
                            c0879a6.getClass();
                            C0880b c0880b = new C0880b(2, valueOf6.intValue(), C0879a.e(kVar13).d(lVar8.f13454b), bArr, null, C0879a.d(jVar2));
                            try {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a6.g(lowerCase, c0880b.e(lowerCase));
                                arrayList25.add(0, lowerCase);
                                c3.h(arrayList25);
                                return;
                            } catch (Exception e10) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e10)));
                                return;
                            }
                        case 12:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj2;
                            k kVar14 = (k) arrayList28.get(0);
                            l lVar9 = (l) arrayList28.get(1);
                            String str4 = (String) arrayList28.get(2);
                            Number number7 = (Number) arrayList28.get(3);
                            j jVar3 = (j) arrayList28.get(4);
                            Number number8 = (Number) arrayList28.get(5);
                            byte[] bArr2 = null;
                            Long valueOf7 = number7 == null ? null : Long.valueOf(number7.longValue());
                            Long valueOf8 = number8 == null ? null : Long.valueOf(number8.longValue());
                            C0879a c0879a7 = c0879a;
                            c0879a7.getClass();
                            com.google.firebase.storage.n d13 = C0879a.e(kVar14).d(lVar9.f13454b);
                            com.google.firebase.storage.k d14 = C0879a.d(jVar3);
                            int intValue3 = valueOf8.intValue();
                            int intValue4 = valueOf7.intValue();
                            if (intValue4 == 1) {
                                bArr2 = Base64.decode(str4, 0);
                            } else if (intValue4 == 2) {
                                bArr2 = Base64.decode(str4, 8);
                            }
                            C0880b c0880b2 = new C0880b(2, intValue3, d13, bArr2, null, d14);
                            try {
                                String lowerCase2 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a7.g(lowerCase2, c0880b2.e(lowerCase2));
                                arrayList27.add(0, lowerCase2);
                                c3.h(arrayList27);
                                return;
                            } catch (Exception e11) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e11)));
                                return;
                            }
                        case 13:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj2;
                            k kVar15 = (k) arrayList30.get(0);
                            l lVar10 = (l) arrayList30.get(1);
                            String str5 = (String) arrayList30.get(2);
                            j jVar4 = (j) arrayList30.get(3);
                            Number number9 = (Number) arrayList30.get(4);
                            Long valueOf9 = number9 == null ? null : Long.valueOf(number9.longValue());
                            C0879a c0879a8 = c0879a;
                            c0879a8.getClass();
                            C0880b c0880b3 = new C0880b(1, valueOf9.intValue(), C0879a.e(kVar15).d(lVar10.f13454b), null, Uri.fromFile(new File(str5)), jVar4 != null ? C0879a.d(jVar4) : null);
                            try {
                                String lowerCase3 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a8.g(lowerCase3, c0880b3.e(lowerCase3));
                                arrayList29.add(0, lowerCase3);
                                c3.h(arrayList29);
                                return;
                            } catch (Exception e12) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e12)));
                                return;
                            }
                        case 14:
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = (ArrayList) obj2;
                            k kVar16 = (k) arrayList32.get(0);
                            l lVar11 = (l) arrayList32.get(1);
                            String str6 = (String) arrayList32.get(2);
                            Number number10 = (Number) arrayList32.get(3);
                            Long valueOf10 = number10 == null ? null : Long.valueOf(number10.longValue());
                            C0879a c0879a9 = c0879a;
                            c0879a9.getClass();
                            C0880b c0880b4 = new C0880b(3, valueOf10.intValue(), C0879a.e(kVar16).d(lVar11.f13454b), null, Uri.fromFile(new File(str6)), null);
                            try {
                                String lowerCase4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
                                c0879a9.g(lowerCase4, c0880b4.e(lowerCase4));
                                arrayList31.add(0, lowerCase4);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e13)));
                                return;
                            }
                        case 15:
                            ArrayList arrayList33 = new ArrayList();
                            ArrayList arrayList34 = (ArrayList) obj2;
                            k kVar17 = (k) arrayList34.get(0);
                            l lVar12 = (l) arrayList34.get(1);
                            j jVar5 = (j) arrayList34.get(2);
                            e7.w wVar7 = new e7.w(arrayList33, c3, 13);
                            C0879a c0879a10 = c0879a;
                            c0879a10.getClass();
                            com.google.firebase.storage.n d15 = C0879a.e(kVar17).d(lVar12.f13454b);
                            com.google.firebase.storage.k d16 = C0879a.d(jVar5);
                            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                            AbstractC1032b.f14624b.execute(new com.google.firebase.storage.i(d15, taskCompletionSource6, d16));
                            taskCompletionSource6.getTask().addOnCompleteListener(new C0129g(5, c0879a10, wVar7));
                            return;
                        case 16:
                            ArrayList arrayList35 = new ArrayList();
                            ArrayList arrayList36 = (ArrayList) obj2;
                            Number number11 = (Number) arrayList36.get(1);
                            Long valueOf11 = number11 == null ? null : Long.valueOf(number11.longValue());
                            c0879a.getClass();
                            C0880b c11 = C0880b.c(valueOf11.intValue());
                            if (c11 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Pause operation was called on a task which does not exist.")));
                                return;
                            }
                            HashMap hashMap = new HashMap();
                            try {
                                boolean g2 = c11.f13432j.g();
                                hashMap.put("status", Boolean.valueOf(g2));
                                if (g2) {
                                    hashMap.put("snapshot", C0880b.d(c11.f13432j.m()));
                                }
                                arrayList35.add(0, hashMap);
                                c3.h(arrayList35);
                                return;
                            } catch (Exception e14) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e14)));
                                return;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = (ArrayList) obj2;
                            Number number12 = (Number) arrayList38.get(1);
                            Long valueOf12 = number12 == null ? null : Long.valueOf(number12.longValue());
                            c0879a.getClass();
                            C0880b c12 = C0880b.c(valueOf12.intValue());
                            if (c12 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Resume operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean j9 = c12.f13432j.j();
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("status", Boolean.valueOf(j9));
                                if (j9) {
                                    hashMap2.put("snapshot", C0880b.d(c12.f13432j.m()));
                                }
                                arrayList37.add(0, hashMap2);
                                c3.h(arrayList37);
                                return;
                            } catch (Exception e15) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e15)));
                                return;
                            }
                        default:
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = (ArrayList) obj2;
                            Number number13 = (Number) arrayList40.get(1);
                            Long valueOf13 = number13 == null ? null : Long.valueOf(number13.longValue());
                            c0879a.getClass();
                            C0880b c13 = C0880b.c(valueOf13.intValue());
                            if (c13 == null) {
                                c3.h(AbstractC1195i.v(new f("unknown", "Cancel operation was called on a task which does not exist.")));
                                return;
                            }
                            try {
                                boolean p9 = c13.f13432j.p(new int[]{256, 32}, true);
                                HashMap hashMap3 = new HashMap();
                                hashMap3.put("status", Boolean.valueOf(p9));
                                if (p9) {
                                    hashMap3.put("snapshot", C0880b.d(c13.f13432j.m()));
                                }
                                arrayList39.add(0, hashMap3);
                                c3.h(arrayList39);
                                return;
                            } catch (Exception e16) {
                                c3.h(AbstractC1195i.v(AbstractC1192f.m(e16)));
                                return;
                            }
                    }
                }
            });
        }
    }
}
