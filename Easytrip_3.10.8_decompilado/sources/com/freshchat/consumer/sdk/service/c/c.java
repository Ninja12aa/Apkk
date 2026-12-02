package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.JwtTokenStatus;
import com.freshchat.consumer.sdk.beans.User;
import com.freshchat.consumer.sdk.beans.reqres.UserRequest;
import com.freshchat.consumer.sdk.beans.reqres.UserResponse;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.by;
import com.freshchat.consumer.sdk.service.e.d;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class c extends a<com.freshchat.consumer.sdk.service.e.a, com.freshchat.consumer.sdk.service.e.k> {
    public static final String TAG = "com.freshchat.consumer.sdk.service.c.c";

    private static User a(Context context, com.freshchat.consumer.sdk.service.e.a aVar, com.freshchat.consumer.sdk.c.k kVar) {
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(context);
        a(context, aVar.getUser(), kVar, false);
        if (kVar.bV() && !aVar.cY()) {
            return null;
        }
        User a = kVar.a(false, true);
        String C = com.freshchat.consumer.sdk.j.d.C(context);
        a.setAlias(C);
        String jwtIdToken = kVar.a(true, true).getJwtIdToken();
        if (as.a(jwtIdToken)) {
            return new User().setAlias(C).setJwtIdToken(jwtIdToken);
        }
        if (as.isEmpty(i.bI()) && as.isEmpty(a.getExternalId()) && as.a(i.bk())) {
            a.setExternalId(i.bk());
        }
        return a;
    }

    private User a(User user, String str) throws DeletedException {
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(getContext());
        try {
            UserRequest userRequest = new UserRequest();
            userRequest.setUser(user.setJwtIdToken(null));
            userRequest.setJwtIdToken(str);
            UserResponse a = new com.freshchat.consumer.sdk.e.a(getContext()).a(userRequest);
            if (a == null) {
                return null;
            }
            if (a.getStatusCode() == 409) {
                com.freshchat.consumer.sdk.j.d.bG(getContext());
                return null;
            }
            if (a.getUser() == null) {
                return null;
            }
            User user2 = a.getUser();
            f(user2);
            return user2;
        } catch (Exception e) {
            i.c(false);
            i.t(user.getAlias());
            throw new RuntimeException(e);
        }
    }

    private User a(User user, String str, com.freshchat.consumer.sdk.c.k kVar) throws DeletedException {
        UserResponse n;
        boolean a = as.a(str);
        User user2 = null;
        if (a) {
            UserRequest userRequest = new UserRequest();
            userRequest.setUser(user.setJwtIdToken(null));
            userRequest.setJwtIdToken(str);
            n = new com.freshchat.consumer.sdk.e.a(getContext()).c(userRequest);
        } else {
            n = new com.freshchat.consumer.sdk.e.a(getContext()).n(user.getExternalId(), user.getRestoreId());
        }
        if (n.getStatusCode() == 200) {
            user2 = n.getUser();
            if (user2 != null) {
                if (as.a(str)) {
                    user2.setJwtIdToken(str);
                }
                f(user2);
                Context context = getContext();
                if (a) {
                    com.freshchat.consumer.sdk.b.a.cn(context);
                } else {
                    com.freshchat.consumer.sdk.j.b.u(context);
                }
                com.freshchat.consumer.sdk.j.b.a(getContext(), 1, d.a.IMMEDIATE);
            }
        } else if ((!a && n.getStatusCode() == 418) || (a && n.getStatusCode() == 404)) {
            if (a) {
                com.freshchat.consumer.sdk.j.o.a(getContext(), JwtTokenStatus.TOKEN_VALID, str);
            }
            user.setAlias(null);
            user.setRestoreId(null);
            dw().is();
            kVar.iu();
            com.freshchat.consumer.sdk.j.b.a(getContext(), user, com.freshchat.consumer.sdk.j.w.aB(getContext()));
        }
        return user2;
    }

    private static void a(Context context, User user, com.freshchat.consumer.sdk.c.k kVar, boolean z) {
        if (user == null) {
            user = com.freshchat.consumer.sdk.j.d.bF(context);
        }
        com.freshchat.consumer.sdk.j.d.a(com.freshchat.consumer.sdk.b.e.i(context), user);
        if (z) {
            kVar.b(user);
        } else {
            kVar.a(user);
        }
    }

    private static void a(Context context, com.freshchat.consumer.sdk.service.e.a aVar) {
        com.freshchat.consumer.sdk.j.ab abVar = new com.freshchat.consumer.sdk.j.ab(new ab.a());
        com.freshchat.consumer.sdk.service.a.a m = com.freshchat.consumer.sdk.service.a.c.m(context, 1);
        com.freshchat.consumer.sdk.service.a.a aVar2 = new com.freshchat.consumer.sdk.service.a.a(1);
        if (m != null) {
            Map<String, String> meta = m.getMeta();
            com.freshchat.consumer.sdk.service.e.a aVar3 = (com.freshchat.consumer.sdk.service.e.a) abVar.fromJson(com.freshchat.consumer.sdk.j.k.d(meta) ? meta.get("fc_create_or_update_user") : "{}", com.freshchat.consumer.sdk.service.e.a.class);
            if (aVar3 != null) {
                if (aVar3.cN()) {
                    aVar.n(true);
                }
                if (aVar3.cY()) {
                    aVar.o(true);
                }
            }
        }
        String json = abVar.toJson(aVar);
        HashMap hashMap = new HashMap();
        hashMap.put("fc_create_or_update_user", json);
        aVar2.b(hashMap);
        com.freshchat.consumer.sdk.j.aa.c(context, aVar2);
    }

    public static boolean a(JwtTokenStatus jwtTokenStatus, String str, String str2, boolean z) {
        if (!z && as.a(str2) && com.freshchat.consumer.sdk.j.o.ba(str2) && jwtTokenStatus == JwtTokenStatus.TOKEN_NOT_PROCESSED) {
            return (com.freshchat.consumer.sdk.j.o.bc(str) && com.freshchat.consumer.sdk.j.o.bc(str2)) ? com.freshchat.consumer.sdk.j.o.u(str, str2) : as.p(str, str2);
        }
        return false;
    }

    private boolean a(com.freshchat.consumer.sdk.service.e.a aVar, User user) {
        boolean bl = dw().bl();
        if (!as.a(user.getJwtIdToken())) {
            return !bl && aVar.cN();
        }
        if (com.freshchat.consumer.sdk.j.o.bz(getContext()) == JwtTokenStatus.TOKEN_VALID || com.freshchat.consumer.sdk.j.o.bz(getContext()) == JwtTokenStatus.TOKEN_NOT_PROCESSED) {
            return !bl && aVar.cN();
        }
        return false;
    }

    private boolean a(String str, User user) {
        if (user == null) {
            return false;
        }
        return a(com.freshchat.consumer.sdk.j.o.bz(getContext()), str, user.getJwtIdToken(), dw().bl());
    }

    private boolean a(String str, String str2, User user) {
        if (user == null) {
            return false;
        }
        String externalId = user.getExternalId();
        String restoreId = user.getRestoreId();
        boolean z = as.a(externalId) && as.a(restoreId);
        if (z && as.o(str, externalId) && as.o(str2, restoreId)) {
            return false;
        }
        return z;
    }

    private User b(User user, String str) throws DeletedException {
        JwtTokenStatus bz;
        if (as.a(str) && (bz = com.freshchat.consumer.sdk.j.o.bz(getContext())) != JwtTokenStatus.TOKEN_NOT_PROCESSED) {
            if (bz != JwtTokenStatus.TOKEN_VALID) {
                com.freshchat.consumer.sdk.j.ai.e("FreshchatTest", "Stopping user update");
                return null;
            }
            if (com.freshchat.consumer.sdk.j.o.P(getContext(), str)) {
                return null;
            }
        }
        UserRequest userRequest = new UserRequest();
        userRequest.setUser(user.setJwtIdToken(null));
        userRequest.setJwtIdToken(str);
        UserResponse b = new com.freshchat.consumer.sdk.e.a(getContext()).b(userRequest);
        if (b.getStatusCode() == 409) {
            com.freshchat.consumer.sdk.j.o.bA(getContext());
        } else if (b.getUser() != null) {
            if (com.freshchat.consumer.sdk.service.a.c.bd(getContext())) {
                com.freshchat.consumer.sdk.j.b.M(getContext());
            }
            if (as.a(str)) {
                com.freshchat.consumer.sdk.j.b.bJ(getContext());
            }
        }
        return b.getUser();
    }

    private void c(com.freshchat.consumer.sdk.service.e.a aVar) {
        com.freshchat.consumer.sdk.service.a.a m = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1);
        if (m != null) {
            com.freshchat.consumer.sdk.j.ab abVar = new com.freshchat.consumer.sdk.j.ab(new ab.a());
            Map<String, String> meta = m.getMeta();
            com.freshchat.consumer.sdk.service.e.a aVar2 = (com.freshchat.consumer.sdk.service.e.a) abVar.fromJson(com.freshchat.consumer.sdk.j.k.d(meta) ? meta.get("fc_create_or_update_user") : "{}", com.freshchat.consumer.sdk.service.e.a.class);
            if (aVar2 != null) {
                if (aVar2.cN()) {
                    aVar.n(true);
                }
                if (aVar2.cY()) {
                    aVar.o(true);
                }
            }
        }
    }

    private void f(User user) {
        if (user == null) {
            return;
        }
        String alias = user.getAlias();
        com.freshchat.consumer.sdk.j.ai.d(TAG, "Result for create user is " + alias);
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(getContext());
        i.t(alias);
        i.c(true);
        com.freshchat.consumer.sdk.j.b.Q(getContext(), i.bP());
        com.freshchat.consumer.sdk.j.b.U(getContext());
        com.freshchat.consumer.sdk.j.b.T(getContext());
        com.freshchat.consumer.sdk.j.b.S(getContext());
        if (com.freshchat.consumer.sdk.service.a.c.s(getContext())) {
            com.freshchat.consumer.sdk.j.b.M(getContext());
        }
    }

    private void g(User user) {
        if (com.freshchat.consumer.sdk.j.k.c(user.getAndroidDeviceMeta())) {
            return;
        }
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(getContext());
        Map<String, String> androidDeviceMeta = user.getAndroidDeviceMeta();
        if (androidDeviceMeta.containsKey(User.DEVICE_META_APP_VERSION_CODE)) {
            String str = androidDeviceMeta.get(User.DEVICE_META_APP_VERSION_CODE);
            String bm = i.bm();
            if (as.a(str) && !str.equals(bm)) {
                i.v(str);
            }
        }
        if (androidDeviceMeta.containsKey(User.DEVICE_META_SDK_VERSION_CODE)) {
            i.k(Integer.parseInt(androidDeviceMeta.get(User.DEVICE_META_SDK_VERSION_CODE)));
        }
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.a aVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext()) && com.freshchat.consumer.sdk.j.w.aA(getContext()) && com.freshchat.consumer.sdk.b.e.i(getContext()).bl();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0185, code lost:
    
        if (com.freshchat.consumer.sdk.j.as.a(r12.dr()) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0187, code lost:
    
        com.freshchat.consumer.sdk.j.aa.l(getContext(), r12.dr());
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c9, code lost:
    
        if (com.freshchat.consumer.sdk.j.as.a(r12.dr()) != false) goto L73;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x01d3: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:89:0x01d3 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6  */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.a aVar) {
        com.freshchat.consumer.sdk.service.a.a m;
        boolean z;
        com.freshchat.consumer.sdk.service.a.a m2;
        String bk;
        String bI;
        String jwtIdToken;
        User a;
        boolean z2;
        boolean z3;
        com.freshchat.consumer.sdk.service.a.a m3;
        com.freshchat.consumer.sdk.service.a.a m4;
        com.freshchat.consumer.sdk.c.k kVar = new com.freshchat.consumer.sdk.c.k(getContext());
        boolean z4 = false;
        try {
            try {
                com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(getContext());
                c(aVar);
                bk = i.bk();
                bI = i.bI();
                jwtIdToken = kVar.a(true, false).getJwtIdToken();
                a = a(getContext(), aVar, kVar);
            } catch (Throwable th) {
                th = th;
                z4 = z;
                if (!z4) {
                    a(getContext(), aVar);
                } else if (kVar.bV() && com.freshchat.consumer.sdk.service.a.c.t(getContext()) && (m = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1)) != null && as.a(m.dr())) {
                    com.freshchat.consumer.sdk.j.aa.l(getContext(), m.dr());
                }
                throw th;
            }
        } catch (DeletedException e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            if (!z4) {
            }
            throw th;
        }
        if (a == null) {
            com.freshchat.consumer.sdk.service.e.h hVar = new com.freshchat.consumer.sdk.service.e.h(false);
            if (kVar.bV() && com.freshchat.consumer.sdk.service.a.c.t(getContext()) && (m4 = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1)) != null && as.a(m4.dr())) {
                com.freshchat.consumer.sdk.j.aa.l(getContext(), m4.dr());
            }
            return hVar;
        }
        a.setAndroidDeviceMeta(com.freshchat.consumer.sdk.j.p.av(getContext()));
        a.setLocale(com.freshchat.consumer.sdk.j.ah.bc(getContext()));
        boolean a2 = a(aVar, a);
        if (!a(bk, bI, a) && !a(jwtIdToken, a)) {
            z2 = false;
            z3 = !a2 || z2 || a(aVar);
            boolean z5 = !z3;
            if (z3) {
                if (z3) {
                    if (kVar.bV()) {
                        if (com.freshchat.consumer.sdk.service.a.c.t(getContext())) {
                            m2 = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1);
                            if (m2 != null) {
                            }
                        }
                    }
                    return new com.freshchat.consumer.sdk.service.e.h(false);
                }
                a(getContext(), aVar);
                return new com.freshchat.consumer.sdk.service.e.h(false);
            }
            try {
                User a3 = z2 ? a(a, a.getJwtIdToken(), kVar) : a2 ? a(a, a.getJwtIdToken()) : b(a, a.getJwtIdToken());
                if (a3 != null) {
                    a(getContext(), a3, kVar, true);
                    g(a3);
                    by.gN().d(getContext(), true);
                    if (as.a(a3.getJwtIdToken())) {
                        com.freshchat.consumer.sdk.j.o.a(getContext(), JwtTokenStatus.TOKEN_VALID, a3.getJwtIdToken());
                    }
                    if (as.a(a.getExternalId()) && as.a(a3.getRestoreId())) {
                        com.freshchat.consumer.sdk.b.a.ai(getContext());
                    }
                }
                com.freshchat.consumer.sdk.j.ai.d(TAG, "Updated user " + a3);
                com.freshchat.consumer.sdk.service.e.h hVar2 = new com.freshchat.consumer.sdk.service.e.h(true);
                if (!z3) {
                    a(getContext(), aVar);
                } else if (kVar.bV() && com.freshchat.consumer.sdk.service.a.c.t(getContext()) && (m3 = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1)) != null && as.a(m3.dr())) {
                    com.freshchat.consumer.sdk.j.aa.l(getContext(), m3.dr());
                }
                return hVar2;
            } catch (DeletedException e3) {
                e = e3;
                com.freshchat.consumer.sdk.j.q.a(e);
                if (kVar.bV()) {
                    if (com.freshchat.consumer.sdk.service.a.c.t(getContext())) {
                        m2 = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 1);
                        if (m2 != null) {
                        }
                    }
                }
                return new com.freshchat.consumer.sdk.service.e.h(false);
            } catch (Exception e4) {
                e = e4;
                com.freshchat.consumer.sdk.j.q.a(e);
                a(getContext(), aVar);
                return new com.freshchat.consumer.sdk.service.e.h(false);
            }
        }
        z2 = true;
        if (a2) {
        }
        boolean z52 = !z3;
        if (z3) {
        }
    }
}
