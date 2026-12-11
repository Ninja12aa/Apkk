package io.sentry.android.core.anr;

import io.sentry.util.StringUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class AnrStackTrace implements Comparable<AnrStackTrace> {
    private static final int MAX_STACK_LENGTH = 1000;
    public final StackTraceElement[] stack;
    public final long timestampMs;

    public AnrStackTrace(long j, StackTraceElement[] stackTraceElementArr) {
        this.timestampMs = j;
        this.stack = stackTraceElementArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(AnrStackTrace anrStackTrace) {
        return Long.compare(this.timestampMs, anrStackTrace.timestampMs);
    }

    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(1);
        dataOutputStream.writeLong(this.timestampMs);
        dataOutputStream.writeInt(this.stack.length);
        for (StackTraceElement stackTraceElement : this.stack) {
            dataOutputStream.writeUTF(StringUtils.getOrEmpty(stackTraceElement.getClassName()));
            dataOutputStream.writeUTF(StringUtils.getOrEmpty(stackTraceElement.getMethodName()));
            String fileName = stackTraceElement.getFileName();
            dataOutputStream.writeBoolean(fileName == null);
            if (fileName == null) {
                fileName = "";
            }
            dataOutputStream.writeUTF(fileName);
            dataOutputStream.writeInt(stackTraceElement.getLineNumber());
        }
    }

    public static AnrStackTrace deserialize(DataInputStream dataInputStream) throws IOException {
        try {
            if (dataInputStream.readShort() == 1) {
                long readLong = dataInputStream.readLong();
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 1000) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[readInt];
                    for (int i = 0; i < readInt; i++) {
                        String readUTF = dataInputStream.readUTF();
                        String readUTF2 = dataInputStream.readUTF();
                        boolean readBoolean = dataInputStream.readBoolean();
                        String readUTF3 = dataInputStream.readUTF();
                        if (readBoolean) {
                            readUTF3 = null;
                        }
                        stackTraceElementArr[i] = new StackTraceElement(readUTF, readUTF2, readUTF3, dataInputStream.readInt());
                    }
                    return new AnrStackTrace(readLong, stackTraceElementArr);
                }
            }
        } catch (EOFException unused) {
        }
        return null;
    }
}
