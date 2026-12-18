package com.dynatrace.android.agent;

import java.net.HttpURLConnection;

/* loaded from: classes.dex */
final class NullAction implements DTXAction {
    static final DTXAction INSTANCE = new NullAction();

    @Override // com.dynatrace.android.agent.DTXAction
    public void cancel() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public boolean isFinished() {
        return true;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void leaveAction() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportError(String str, int i) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportError(String str, Throwable th) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportEvent(String str) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportValue(String str, double d) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportValue(String str, int i) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportValue(String str, long j) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void reportValue(String str, String str2) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void tagRequest(HttpURLConnection httpURLConnection) {
    }

    private NullAction() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public String getRequestTagHeader() {
        return Dynatrace.getRequestTagHeader();
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public String getRequestTag() {
        return "";
    }
}
