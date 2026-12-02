package j$.time;

import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class s implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a, reason: collision with root package name */
    public byte f10685a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10686b;

    public s() {
    }

    public s(byte b6, Object obj) {
        this.f10685a = b6;
        this.f10686b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b6 = this.f10685a;
        Object obj = this.f10686b;
        objectOutput.writeByte(b6);
        switch (b6) {
            case 1:
                d dVar = (d) obj;
                objectOutput.writeLong(dVar.f10578a);
                objectOutput.writeInt(dVar.f10579b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f10498a);
                objectOutput.writeInt(instant.f10499b);
                return;
            case 3:
                g gVar = (g) obj;
                objectOutput.writeInt(gVar.f10655a);
                objectOutput.writeByte(gVar.f10656b);
                objectOutput.writeByte(gVar.f10657c);
                return;
            case 4:
                ((k) obj).h0(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                g gVar2 = localDateTime.f10502a;
                objectOutput.writeInt(gVar2.f10655a);
                objectOutput.writeByte(gVar2.f10656b);
                objectOutput.writeByte(gVar2.f10657c);
                localDateTime.f10503b.h0(objectOutput);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f10514a;
                g gVar3 = localDateTime2.f10502a;
                objectOutput.writeInt(gVar3.f10655a);
                objectOutput.writeByte(gVar3.f10656b);
                objectOutput.writeByte(gVar3.f10657c);
                localDateTime2.f10503b.h0(objectOutput);
                zonedDateTime.f10515b.b0(objectOutput);
                zonedDateTime.f10516c.P(objectOutput);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                objectOutput.writeUTF(((x) obj).f10728b);
                return;
            case 8:
                ((ZoneOffset) obj).b0(objectOutput);
                return;
            case 9:
                q qVar = (q) obj;
                qVar.f10679a.h0(objectOutput);
                qVar.f10680b.b0(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f10505a;
                g gVar4 = localDateTime3.f10502a;
                objectOutput.writeInt(gVar4.f10655a);
                objectOutput.writeByte(gVar4.f10656b);
                objectOutput.writeByte(gVar4.f10657c);
                localDateTime3.f10503b.h0(objectOutput);
                offsetDateTime.f10506b.b0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((u) obj).f10721a);
                return;
            case 12:
                w wVar = (w) obj;
                objectOutput.writeInt(wVar.f10725a);
                objectOutput.writeByte(wVar.f10726b);
                return;
            case 13:
                o oVar = (o) obj;
                objectOutput.writeByte(oVar.f10675a);
                objectOutput.writeByte(oVar.f10676b);
                return;
            case 14:
                r rVar = (r) obj;
                objectOutput.writeInt(rVar.f10682a);
                objectOutput.writeInt(rVar.f10683b);
                objectOutput.writeInt(rVar.f10684c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.f10685a = readByte;
        this.f10686b = a(readByte, objectInput);
    }

    public static Object a(byte b6, ObjectInput objectInput) {
        switch (b6) {
            case 1:
                d dVar = d.f10577c;
                long readLong = objectInput.readLong();
                long readInt = objectInput.readInt();
                return d.A(j$.com.android.tools.r8.a.a(readLong, j$.com.android.tools.r8.a.k(readInt, 1000000000L)), (int) j$.com.android.tools.r8.a.l(readInt, 1000000000L));
            case 2:
                Instant instant = Instant.f10497c;
                return Instant.A(objectInput.readLong(), objectInput.readInt());
            case 3:
                g gVar = g.f10653d;
                return g.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return k.c0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f10500c;
                g gVar2 = g.f10653d;
                return LocalDateTime.I(g.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.c0(objectInput));
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                LocalDateTime localDateTime2 = LocalDateTime.f10500c;
                g gVar3 = g.f10653d;
                LocalDateTime I4 = LocalDateTime.I(g.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.c0(objectInput));
                ZoneOffset a02 = ZoneOffset.a0(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || a02.equals(zoneId)) {
                    return new ZonedDateTime(I4, zoneId, a02);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                int i6 = x.f10727d;
                return ZoneId.A(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.a0(objectInput);
            case 9:
                int i7 = q.f10678c;
                return new q(k.c0(objectInput), ZoneOffset.a0(objectInput));
            case 10:
                int i8 = OffsetDateTime.f10504c;
                g gVar4 = g.f10653d;
                return new OffsetDateTime(LocalDateTime.I(g.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.c0(objectInput)), ZoneOffset.a0(objectInput));
            case 11:
                int i9 = u.f10720b;
                return u.s(objectInput.readInt());
            case 12:
                int i10 = w.f10724c;
                int readInt2 = objectInput.readInt();
                byte readByte = objectInput.readByte();
                j$.time.temporal.a.YEAR.X(readInt2);
                j$.time.temporal.a.MONTH_OF_YEAR.X(readByte);
                return new w(readInt2, readByte);
            case 13:
                int i11 = o.f10674c;
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                m I5 = m.I(readByte2);
                Objects.requireNonNull(I5, "month");
                j$.time.temporal.a.DAY_OF_MONTH.X(readByte3);
                if (readByte3 <= I5.F()) {
                    return new o(I5.getValue(), readByte3);
                }
                throw new RuntimeException("Illegal value for DayOfMonth field, value " + ((int) readByte3) + " is not valid for month " + I5.name());
            case 14:
                r rVar = r.f10681d;
                return r.a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f10686b;
    }
}
