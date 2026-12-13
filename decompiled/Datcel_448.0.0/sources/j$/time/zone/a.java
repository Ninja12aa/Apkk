package j$.time.zone;

import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.TimeZone;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes2.dex */
final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* renamed from: a, reason: collision with root package name */
    private byte f13242a;

    /* renamed from: b, reason: collision with root package name */
    private Serializable f13243b;

    public a() {
    }

    a(byte b9, Serializable serializable) {
        this.f13242a = b9;
        this.f13243b = serializable;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b9 = this.f13242a;
        Serializable serializable = this.f13243b;
        objectOutput.writeByte(b9);
        if (b9 == 1) {
            ((f) serializable).writeExternal(objectOutput);
            return;
        }
        if (b9 == 2) {
            ((b) serializable).writeExternal(objectOutput);
        } else if (b9 == 3) {
            ((e) serializable).writeExternal(objectOutput);
        } else {
            if (b9 == 100) {
                ((f) serializable).k(objectOutput);
                return;
            }
            throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Serializable j9;
        byte readByte = objectInput.readByte();
        this.f13242a = readByte;
        if (readByte == 1) {
            j9 = f.j(objectInput);
        } else if (readByte == 2) {
            long a2 = a(objectInput);
            ZoneOffset b9 = b(objectInput);
            ZoneOffset b10 = b(objectInput);
            if (b9.equals(b10)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            j9 = new b(a2, b9, b10);
        } else if (readByte == 3) {
            j9 = e.b(objectInput);
        } else {
            if (readByte != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            j9 = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f13243b = j9;
    }

    private Object readResolve() {
        return this.f13243b;
    }

    static void d(ZoneOffset zoneOffset, ObjectOutput objectOutput) {
        int e02 = zoneOffset.e0();
        int i9 = e02 % 900 == 0 ? e02 / 900 : 127;
        objectOutput.writeByte(i9);
        if (i9 == 127) {
            objectOutput.writeInt(e02);
        }
    }

    static ZoneOffset b(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        return readByte == Byte.MAX_VALUE ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0(readByte * 900);
    }

    static void c(long j9, ObjectOutput objectOutput) {
        if (j9 >= -4575744000L && j9 < 10413792000L && j9 % 900 == 0) {
            int i9 = (int) ((j9 + 4575744000L) / 900);
            objectOutput.writeByte((i9 >>> 16) & 255);
            objectOutput.writeByte((i9 >>> 8) & 255);
            objectOutput.writeByte(i9 & 255);
            return;
        }
        objectOutput.writeByte(255);
        objectOutput.writeLong(j9);
    }

    static long a(ObjectInput objectInput) {
        if ((objectInput.readByte() & ForkServer.ERROR) == 255) {
            return objectInput.readLong();
        }
        return ((((r0 << 16) + ((objectInput.readByte() & ForkServer.ERROR) << 8)) + (objectInput.readByte() & ForkServer.ERROR)) * 900) - 4575744000L;
    }
}
