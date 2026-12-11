package com.abovevacant.epitaph.core;

/* loaded from: classes2.dex */
public final class FD {
    public final int fd;
    public final String owner;
    public final String path;
    public final long tag;

    public FD(final int fd, final String path, final String owner, final long tag) {
        this.fd = fd;
        this.path = path;
        this.owner = owner;
        this.tag = tag;
    }
}
