package com.bugsnag.android;

import android.os.StrictMode$OnThreadViolationListener;
import android.os.strictmode.Violation;

/* loaded from: classes3.dex */
public class BugsnagThreadViolationListener implements StrictMode$OnThreadViolationListener {
    private final Client client;
    private final StrictMode$OnThreadViolationListener listener;

    public BugsnagThreadViolationListener() {
        this(Bugsnag.getClient(), null);
    }

    public BugsnagThreadViolationListener(Client client) {
        this(client, null);
    }

    public BugsnagThreadViolationListener(Client client, StrictMode$OnThreadViolationListener strictMode$OnThreadViolationListener) {
        this.client = client;
        this.listener = strictMode$OnThreadViolationListener;
    }

    public void onThreadViolation(Violation violation) {
        Client client = this.client;
        if (client != null) {
            client.notify(violation, new StrictModeOnErrorCallback("StrictMode policy violation detected: ThreadPolicy"));
        }
        StrictMode$OnThreadViolationListener strictMode$OnThreadViolationListener = this.listener;
        if (strictMode$OnThreadViolationListener != null) {
            strictMode$OnThreadViolationListener.onThreadViolation(violation);
        }
    }
}
