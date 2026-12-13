package org.apache.tika.exception;

import U4.e;
import java.io.IOException;

/* loaded from: classes.dex */
public class FileTooLongException extends IOException {
    public FileTooLongException(String str) {
        super(str);
    }

    private static String msg(long j9, long j10) {
        StringBuilder sb = new StringBuilder("File is ");
        sb.append(j9);
        sb.append(" bytes, but ");
        return e.j(sb, j10, " is the maximum length allowed.  You can modify maxLength via the setter on the fetcher.");
    }

    public FileTooLongException(long j9, long j10) {
        super(msg(j9, j10));
    }
}
