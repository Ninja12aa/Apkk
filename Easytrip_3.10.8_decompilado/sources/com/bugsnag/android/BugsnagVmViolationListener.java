package com.bugsnag.android;

import android.os.StrictMode$OnVmViolationListener;
import android.os.strictmode.Violation;

/* loaded from: classes3.dex */
public class BugsnagVmViolationListener implements StrictMode$OnVmViolationListener {
    private final Client client;
    private final StrictMode$OnVmViolationListener listener;

    public BugsnagVmViolationListener() {
        this(Bugsnag.getClient(), null);
    }

    public BugsnagVmViolationListener(Client client) {
        this(client, null);
    }

    public BugsnagVmViolationListener(Client client, StrictMode$OnVmViolationListener strictMode$OnVmViolationListener) {
        this.client = client;
        this.listener = strictMode$OnVmViolationListener;
    }

    public void onVmViolation(Violation violation) {
        Client client = this.client;
        if (client != null) {
            client.notify(violation, new StrictModeOnErrorCallback("StrictMode policy violation detected: VmPolicy"));
        }
        StrictMode$OnVmViolationListener strictMode$OnVmViolationListener = this.listener;
        if (strictMode$OnVmViolationListener != null) {
            strictMode$OnVmViolationListener.onVmViolation(violation);
        }
    }
}
