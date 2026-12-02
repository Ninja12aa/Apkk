package zendesk.messaging;

import java.io.File;

/* loaded from: classes3.dex */
public class Attachment {
    private final File file;
    private final String name;
    private final long size;
    private final String url;

    public Attachment(String str, long j, String str2, File file) {
        this.name = str;
        this.size = j;
        this.url = str2;
        this.file = file;
    }

    public String getName() {
        return this.name;
    }

    public long getSize() {
        return this.size;
    }

    public String getUrl() {
        return this.url;
    }

    public File getFile() {
        return this.file;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attachment attachment = (Attachment) obj;
        if (this.size != attachment.size) {
            return false;
        }
        String str = this.name;
        if (str == null ? attachment.name != null : !str.equals(attachment.name)) {
            return false;
        }
        String str2 = this.url;
        if (str2 == null ? attachment.url != null : !str2.equals(attachment.url)) {
            return false;
        }
        File file = this.file;
        File file2 = attachment.file;
        return file != null ? file.equals(file2) : file2 == null;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = str != null ? str.hashCode() : 0;
        long j = this.size;
        int i = ((hashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.url;
        int hashCode2 = (i + (str2 != null ? str2.hashCode() : 0)) * 31;
        File file = this.file;
        return hashCode2 + (file != null ? file.hashCode() : 0);
    }
}
