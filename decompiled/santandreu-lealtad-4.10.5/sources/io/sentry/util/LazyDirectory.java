package io.sentry.util;

import java.io.File;

/* loaded from: classes4.dex */
public final class LazyDirectory {
    private final File file;

    public LazyDirectory(String str) {
        this.file = new File(str);
    }

    public File getFile() {
        return this.file;
    }

    public File getOrCreate() {
        FileUtils.createDirectory(this.file);
        return this.file;
    }
}
