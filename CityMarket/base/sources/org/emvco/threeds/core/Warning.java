package org.emvco.threeds.core;

/* JADX INFO: loaded from: classes3.dex */
public final class Warning {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34121a;

    public enum Severity {
        LOW,
        MEDIUM,
        HIGH
    }

    public Warning(String str, String str2, Severity severity) {
        this.f34121a = str;
    }
}
