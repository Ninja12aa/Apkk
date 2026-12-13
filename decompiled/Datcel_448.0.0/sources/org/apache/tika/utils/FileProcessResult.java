package org.apache.tika.utils;

import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class FileProcessResult {
    String stderr = StringUtils.EMPTY;
    String stdout = StringUtils.EMPTY;
    int exitValue = -1;
    long processTimeMillis = -1;
    boolean isTimeout = false;
    long stdoutLength = -1;
    long stderrLength = -1;
    boolean stderrTruncated = false;
    boolean stdoutTruncated = false;

    public int getExitValue() {
        return this.exitValue;
    }

    public long getProcessTimeMillis() {
        return this.processTimeMillis;
    }

    public String getStderr() {
        return this.stderr;
    }

    public long getStderrLength() {
        return this.stderrLength;
    }

    public String getStdout() {
        return this.stdout;
    }

    public long getStdoutLength() {
        return this.stdoutLength;
    }

    public boolean isStderrTruncated() {
        return this.stderrTruncated;
    }

    public boolean isStdoutTruncated() {
        return this.stdoutTruncated;
    }

    public boolean isTimeout() {
        return this.isTimeout;
    }

    public void setExitValue(int i9) {
        this.exitValue = i9;
    }

    public void setProcessTimeMillis(long j9) {
        this.processTimeMillis = j9;
    }

    public void setStderr(String str) {
        this.stderr = str;
    }

    public void setStderrLength(long j9) {
        this.stderrLength = j9;
    }

    public void setStderrTruncated(boolean z8) {
        this.stderrTruncated = z8;
    }

    public void setStdout(String str) {
        this.stdout = str;
    }

    public void setStdoutLength(long j9) {
        this.stdoutLength = j9;
    }

    public void setStdoutTruncated(boolean z8) {
        this.stdoutTruncated = z8;
    }

    public void setTimeout(boolean z8) {
        this.isTimeout = z8;
    }

    public String toString() {
        String str = this.stderr;
        String str2 = this.stdout;
        int i9 = this.exitValue;
        long j9 = this.processTimeMillis;
        boolean z8 = this.isTimeout;
        long j10 = this.stdoutLength;
        long j11 = this.stderrLength;
        boolean z9 = this.stderrTruncated;
        boolean z10 = this.stdoutTruncated;
        StringBuilder f9 = AbstractC1330t.f("FileProcessResult{stderr='", str, "', stdout='", str2, "', exitValue=");
        f9.append(i9);
        f9.append(", processTimeMillis=");
        f9.append(j9);
        f9.append(", isTimeout=");
        f9.append(z8);
        f9.append(", stdoutLength=");
        f9.append(j10);
        f9.append(", stderrLength=");
        f9.append(j11);
        f9.append(", stderrTruncated=");
        f9.append(z9);
        f9.append(", stdoutTruncated=");
        f9.append(z10);
        f9.append("}");
        return f9.toString();
    }
}
