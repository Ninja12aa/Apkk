package j$.time;

import j$.util.Objects;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* loaded from: classes2.dex */
public final class r implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a, reason: collision with root package name */
    public byte f12279a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12280b;

    public r() {
    }

    public r(byte b7, Object obj) {
        this.f12279a = b7;
        this.f12280b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b7 = this.f12279a;
        Object obj = this.f12280b;
        objectOutput.writeByte(b7);
        switch (b7) {
            case 1:
                d dVar = (d) obj;
                objectOutput.writeLong(dVar.f12193a);
                objectOutput.writeInt(dVar.f12194b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f12115a);
                objectOutput.writeInt(instant.f12116b);
                return;
            case 3:
                g gVar = (g) obj;
                objectOutput.writeInt(gVar.f12250a);
                objectOutput.writeByte(gVar.f12251b);
                objectOutput.writeByte(gVar.f12252c);
                return;
            case 4:
                ((j) obj).Q(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                g gVar2 = localDateTime.f12119a;
                objectOutput.writeInt(gVar2.f12250a);
                objectOutput.writeByte(gVar2.f12251b);
                objectOutput.writeByte(gVar2.f12252c);
                localDateTime.f12120b.Q(objectOutput);
                return;
            case 6:
                y yVar = (y) obj;
                LocalDateTime localDateTime2 = yVar.f12325a;
                g gVar3 = localDateTime2.f12119a;
                objectOutput.writeInt(gVar3.f12250a);
                objectOutput.writeByte(gVar3.f12251b);
                objectOutput.writeByte(gVar3.f12252c);
                localDateTime2.f12120b.Q(objectOutput);
                yVar.f12326b.L(objectOutput);
                yVar.f12327c.F(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((w) obj).f12322b);
                return;
            case 8:
                ((ZoneOffset) obj).L(objectOutput);
                return;
            case 9:
                p pVar = (p) obj;
                pVar.f12273a.Q(objectOutput);
                pVar.f12274b.L(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f12122a;
                g gVar4 = localDateTime3.f12119a;
                objectOutput.writeInt(gVar4.f12250a);
                objectOutput.writeByte(gVar4.f12251b);
                objectOutput.writeByte(gVar4.f12252c);
                localDateTime3.f12120b.Q(objectOutput);
                offsetDateTime.f12123b.L(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((t) obj).f12284a);
                return;
            case 12:
                v vVar = (v) obj;
                objectOutput.writeInt(vVar.f12319a);
                objectOutput.writeByte(vVar.f12320b);
                return;
            case 13:
                n nVar = (n) obj;
                objectOutput.writeByte(nVar.f12269a);
                objectOutput.writeByte(nVar.f12270b);
                return;
            case 14:
                q qVar = (q) obj;
                objectOutput.writeInt(qVar.f12276a);
                objectOutput.writeInt(qVar.f12277b);
                objectOutput.writeInt(qVar.f12278c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.f12279a = readByte;
        this.f12280b = a(readByte, objectInput);
    }

    public static Object a(byte b7, ObjectInput objectInput) {
        switch (b7) {
            case 1:
                d dVar = d.f12192c;
                long readLong = objectInput.readLong();
                long readInt = objectInput.readInt();
                return d.h(j$.com.android.tools.r8.a.A(readLong, j$.com.android.tools.r8.a.E(readInt, 1000000000L)), (int) j$.com.android.tools.r8.a.D(readInt, 1000000000L));
            case 2:
                Instant instant = Instant.f12114c;
                return Instant.C(objectInput.readLong(), objectInput.readInt());
            case 3:
                g gVar = g.f12248d;
                return g.J(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return j.L(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f12117c;
                g gVar2 = g.f12248d;
                return LocalDateTime.E(g.J(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.L(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.f12117c;
                g gVar3 = g.f12248d;
                LocalDateTime E = LocalDateTime.E(g.J(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.L(objectInput));
                ZoneOffset K = ZoneOffset.K(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(E, "localDateTime");
                Objects.requireNonNull(K, "offset");
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || K.equals(zoneId)) {
                    return new y(E, zoneId, K);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i6 = w.f12321d;
                return ZoneId.C(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.K(objectInput);
            case 9:
                int i7 = p.f12272c;
                return new p(j.L(objectInput), ZoneOffset.K(objectInput));
            case 10:
                int i8 = OffsetDateTime.f12121c;
                g gVar4 = g.f12248d;
                return new OffsetDateTime(LocalDateTime.E(g.J(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.L(objectInput)), ZoneOffset.K(objectInput));
            case 11:
                int i9 = t.f12283b;
                return t.B(objectInput.readInt());
            case 12:
                int i10 = v.f12318c;
                int readInt2 = objectInput.readInt();
                byte readByte = objectInput.readByte();
                j$.time.temporal.a.YEAR.r(readInt2);
                j$.time.temporal.a.MONTH_OF_YEAR.r(readByte);
                return new v(readInt2, readByte);
            case 13:
                int i11 = n.f12268c;
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                l E2 = l.E(readByte2);
                Objects.requireNonNull(E2, "month");
                j$.time.temporal.a.DAY_OF_MONTH.r(readByte3);
                if (readByte3 <= E2.D()) {
                    return new n(E2.getValue(), readByte3);
                }
                throw new RuntimeException("Illegal value for DayOfMonth field, value " + ((int) readByte3) + " is not valid for month " + E2.name());
            case 14:
                q qVar = q.f12275d;
                int readInt3 = objectInput.readInt();
                int readInt4 = objectInput.readInt();
                int readInt5 = objectInput.readInt();
                return ((readInt3 | readInt4) | readInt5) == 0 ? q.f12275d : new q(readInt3, readInt4, readInt5);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f12280b;
    }
}
