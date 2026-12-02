package com.drew.imaging.mp4;

import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.Mp4Directory;
import com.drew.metadata.mp4.boxes.Box;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class Mp4Handler<T extends Mp4Directory> {
    protected T directory;
    protected Metadata metadata;

    protected abstract T getDirectory();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Mp4Handler processBox(Box box, byte[] bArr) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean shouldAcceptBox(Box box);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean shouldAcceptContainer(Box box);

    public Mp4Handler(Metadata metadata) {
        this.metadata = metadata;
        T directory = getDirectory();
        this.directory = directory;
        metadata.addDirectory(directory);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Mp4Handler processContainer(Box box) throws IOException {
        return processBox(box, null);
    }

    public void addError(String str) {
        this.directory.addError(str);
    }
}
