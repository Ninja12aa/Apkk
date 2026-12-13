package org.apache.tika.exception;

import U4.e;

/* loaded from: classes.dex */
public class TikaMemoryLimitException extends TikaException {
    public TikaMemoryLimitException(String str) {
        super(str);
    }

    private static String msg(long j9, long j10) {
        StringBuilder sb = new StringBuilder("Tried to allocate ");
        sb.append(j9);
        sb.append(" bytes, but ");
        return e.j(sb, j10, " is the maximum allowed. Please open an issue https://issues.apache.org/jira/projects/TIKA if you believe this file is not corrupt.");
    }

    public TikaMemoryLimitException(long j9, long j10) {
        super(msg(j9, j10));
    }
}
