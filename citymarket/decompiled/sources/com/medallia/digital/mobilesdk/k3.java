package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;

/* loaded from: classes3.dex */
class k3 implements l3 {
    k3() {
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public boolean a() {
        boolean a10 = c7.b().a(c7.a.IS_SDK_KILLED, false);
        boolean a11 = c7.b().a(c7.a.SHOULD_CHECK_OS, false);
        long a12 = c7.b().a(c7.a.SDK_RECOVER_TIMESTAMP, 0L);
        if (a10) {
            return r6.b() || (a11 && r6.a()) || (a12 != -1 && c() >= a12);
        }
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public void b(KillStatus killStatus) {
        if (killStatus == null || !killStatus.isKilled().booleanValue()) {
            return;
        }
        c7.b().b(c7.a.SDK_KILL_TIMESTAMP, System.currentTimeMillis());
        if (killStatus.getShouldCheckRestoreOnOsChange() != null) {
            c7.b().b(c7.a.SHOULD_CHECK_OS, killStatus.getShouldCheckRestoreOnOsChange().booleanValue());
        }
        if (killStatus.getRestorePollingInterval() != null) {
            c7.b().b(c7.a.SDK_RECOVER_TIMESTAMP, killStatus.getRestorePollingInterval().longValue() == -1 ? killStatus.getRestorePollingInterval().longValue() : System.currentTimeMillis() + killStatus.getRestorePollingInterval().longValue());
        }
        if (killStatus.isKilled() != null) {
            c7.b().b(c7.a.IS_SDK_KILLED, killStatus.isKilled().booleanValue());
        }
    }

    public long c() {
        return System.currentTimeMillis();
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public void clear() {
        c7.b().b(c7.a.IS_SDK_KILLED, false);
        c7.b().b(c7.a.SDK_RECOVER_TIMESTAMP, 0L);
        c7.b().b(c7.a.SDK_KILL_TIMESTAMP, 0L);
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public boolean a(KillStatus killStatus) {
        return (killStatus == null || killStatus.isKilled() == null || !killStatus.isKilled().booleanValue()) ? false : true;
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public boolean b() {
        return c7.b().a(c7.a.IS_SDK_KILLED, false);
    }

    @Override // com.medallia.digital.mobilesdk.l3
    public boolean c(KillStatus killStatus) {
        return !a(killStatus) && b();
    }
}
