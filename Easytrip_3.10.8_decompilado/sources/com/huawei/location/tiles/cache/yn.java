package com.huawei.location.tiles.cache;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes5.dex */
class yn implements Comparator<File> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public yn(Vw vw) {
    }

    @Override // java.util.Comparator
    public int compare(File file, File file2) {
        long lastModified = file.lastModified() - file2.lastModified();
        if (lastModified > 0) {
            return -1;
        }
        return lastModified == 0 ? 0 : 1;
    }
}
