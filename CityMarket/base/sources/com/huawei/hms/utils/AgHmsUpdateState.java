package com.huawei.hms.utils;

import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes3.dex */
public class AgHmsUpdateState {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f23006c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile AgHmsUpdateState f23007d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HmsCheckedState f23008a = HmsCheckedState.UNCHECKED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23009b = 0;

    private AgHmsUpdateState() {
    }

    public static AgHmsUpdateState getInstance() {
        if (f23007d == null) {
            synchronized (f23006c) {
                try {
                    if (f23007d == null) {
                        f23007d = new AgHmsUpdateState();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23007d;
    }

    public HmsCheckedState getCheckedState() {
        return this.f23008a;
    }

    public int getTargetVersionCode() {
        return this.f23009b;
    }

    public boolean isUpdateHms() {
        return getCheckedState() == HmsCheckedState.NEED_UPDATE && this.f23009b != 0;
    }

    public void resetUpdateState() {
        if (getCheckedState() != HmsCheckedState.NEED_UPDATE) {
            return;
        }
        setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
        setTargetVersionCode(0);
    }

    public void setCheckedState(HmsCheckedState hmsCheckedState) {
        if (hmsCheckedState == null) {
            HMSLog.e("AgHmsUpdateState", "para invalid: checkedState is null");
        } else {
            this.f23008a = hmsCheckedState;
        }
    }

    public void setTargetVersionCode(int i10) {
        this.f23009b = i10;
    }
}
