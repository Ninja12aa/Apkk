package j$.time.zone;

import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* renamed from: a, reason: collision with root package name */
    public byte f10731a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10732b;

    public a() {
    }

    public a(byte b6, Object obj) {
        this.f10731a = b6;
        this.f10732b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b6 = this.f10731a;
        Object obj = this.f10732b;
        objectOutput.writeByte(b6);
        if (b6 != 1) {
            if (b6 == 2) {
                b bVar = (b) obj;
                c(bVar.f10734a, objectOutput);
                d(bVar.f10736c, objectOutput);
                d(bVar.f10737d, objectOutput);
                return;
            }
            if (b6 == 3) {
                ((e) obj).b(objectOutput);
                return;
            } else {
                if (b6 != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((f) obj).f10758g.getID());
                return;
            }
        }
        f fVar = (f) obj;
        objectOutput.writeInt(fVar.f10752a.length);
        for (long j : fVar.f10752a) {
            c(j, objectOutput);
        }
        for (ZoneOffset zoneOffset : fVar.f10753b) {
            d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(fVar.f10754c.length);
        for (long j6 : fVar.f10754c) {
            c(j6, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : fVar.f10756e) {
            d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(fVar.f10757f.length);
        for (e eVar : fVar.f10757f) {
            eVar.b(objectOutput);
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object fVar;
        byte readByte = objectInput.readByte();
        this.f10731a = readByte;
        if (readByte == 1) {
            long[] jArr = f.f10749i;
            int readInt = objectInput.readInt();
            long[] jArr2 = readInt == 0 ? jArr : new long[readInt];
            for (int i6 = 0; i6 < readInt; i6++) {
                jArr2[i6] = a(objectInput);
            }
            int i7 = readInt + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                zoneOffsetArr[i8] = b(objectInput);
            }
            int readInt2 = objectInput.readInt();
            if (readInt2 != 0) {
                jArr = new long[readInt2];
            }
            long[] jArr3 = jArr;
            for (int i9 = 0; i9 < readInt2; i9++) {
                jArr3[i9] = a(objectInput);
            }
            int i10 = readInt2 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                zoneOffsetArr2[i11] = b(objectInput);
            }
            int readByte2 = objectInput.readByte();
            e[] eVarArr = readByte2 == 0 ? f.j : new e[readByte2];
            for (int i12 = 0; i12 < readByte2; i12++) {
                eVarArr[i12] = e.a(objectInput);
            }
            fVar = new f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
        } else if (readByte == 2) {
            int i13 = b.f10733e;
            long a6 = a(objectInput);
            ZoneOffset b6 = b(objectInput);
            ZoneOffset b7 = b(objectInput);
            if (b6.equals(b7)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            fVar = new b(a6, b6, b7);
        } else if (readByte == 3) {
            fVar = e.a(objectInput);
        } else {
            if (readByte != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            fVar = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f10732b = fVar;
    }

    private Object readResolve() {
        return this.f10732b;
    }

    public static ZoneOffset b(DataInput dataInput) {
        byte readByte = dataInput.readByte();
        return readByte == Byte.MAX_VALUE ? ZoneOffset.Y(dataInput.readInt()) : ZoneOffset.Y(readByte * 900);
    }

    public static void c(long j, DataOutput dataOutput) {
        if (j >= -4575744000L && j < 10413792000L && j % 900 == 0) {
            int i6 = (int) ((j + 4575744000L) / 900);
            dataOutput.writeByte((i6 >>> 16) & 255);
            dataOutput.writeByte((i6 >>> 8) & 255);
            dataOutput.writeByte(i6 & 255);
            return;
        }
        dataOutput.writeByte(255);
        dataOutput.writeLong(j);
    }

    public static long a(DataInput dataInput) {
        if ((dataInput.readByte() & 255) == 255) {
            return dataInput.readLong();
        }
        return ((((r0 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255)) * 900) - 4575744000L;
    }

    public static void d(ZoneOffset zoneOffset, DataOutput dataOutput) {
        int i6 = zoneOffset.f10512b;
        int i7 = i6 % 900 == 0 ? i6 / 900 : 127;
        dataOutput.writeByte(i7);
        if (i7 == 127) {
            dataOutput.writeInt(i6);
        }
    }
}
