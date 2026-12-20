package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2611u1 implements InterfaceC2616v1 {
    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public boolean a() {
        return C2638z3.b().a(C2638z3.a.IS_SDK_KILLED, false);
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public boolean a(KillStatus killStatus) {
        return !c(killStatus) && a();
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public void b(KillStatus killStatus) {
        if (killStatus == null || !killStatus.isKilled().booleanValue()) {
            return;
        }
        C2638z3.b().b(C2638z3.a.SDK_KILL_TIMESTAMP, System.currentTimeMillis());
        if (killStatus.getShouldCheckRestoreOnOsChange() != null) {
            C2638z3.b().b(C2638z3.a.SHOULD_CHECK_OS, killStatus.getShouldCheckRestoreOnOsChange().booleanValue());
        }
        if (killStatus.getRestorePollingInterval() != null) {
            if (killStatus.getRestorePollingInterval().longValue() == -1) {
                C2638z3.b().b(C2638z3.a.SDK_RECOVER_TIMESTAMP, killStatus.getRestorePollingInterval().longValue());
            } else {
                C2638z3.b().b(C2638z3.a.SDK_RECOVER_TIMESTAMP, killStatus.getRestorePollingInterval().longValue() + System.currentTimeMillis());
            }
        }
        if (killStatus.isKilled() != null) {
            C2638z3.b().b(C2638z3.a.IS_SDK_KILLED, killStatus.isKilled().booleanValue());
        }
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public boolean b() {
        boolean zA = C2638z3.b().a(C2638z3.a.IS_SDK_KILLED, false);
        boolean zA2 = C2638z3.b().a(C2638z3.a.SHOULD_CHECK_OS, false);
        long jA = C2638z3.b().a(C2638z3.a.SDK_RECOVER_TIMESTAMP, 0L);
        if (zA) {
            if (C2568m3.b()) {
                return true;
            }
            if (zA2 && C2568m3.a()) {
                return true;
            }
            if (jA != -1 && c() >= jA) {
                return true;
            }
        }
        return false;
    }

    public long c() {
        return System.currentTimeMillis();
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public boolean c(KillStatus killStatus) {
        return (killStatus == null || killStatus.isKilled() == null || !killStatus.isKilled().booleanValue()) ? false : true;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2616v1
    public void clear() {
        C2638z3.b().b(C2638z3.a.IS_SDK_KILLED, false);
        C2638z3.b().b(C2638z3.a.SDK_RECOVER_TIMESTAMP, 0L);
        C2638z3.b().b(C2638z3.a.SDK_KILL_TIMESTAMP, 0L);
    }
}
