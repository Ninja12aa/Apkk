package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* loaded from: classes2.dex */
public final class E implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* renamed from: a, reason: collision with root package name */
    public byte f10523a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10524b;

    public E() {
    }

    public E(byte b6, Object obj) {
        this.f10523a = b6;
        this.f10524b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b6 = this.f10523a;
        Object obj = this.f10524b;
        objectOutput.writeByte(b6);
        switch (b6) {
            case 1:
                objectOutput.writeUTF(((AbstractC1193a) obj).q());
                return;
            case 2:
                C1199g c1199g = (C1199g) obj;
                objectOutput.writeObject(c1199g.f10534a);
                objectOutput.writeObject(c1199g.f10535b);
                return;
            case 3:
                k kVar = (k) obj;
                objectOutput.writeObject(kVar.f10543a);
                objectOutput.writeObject(kVar.f10544b);
                objectOutput.writeObject(kVar.f10545c);
                return;
            case 4:
                x xVar = (x) obj;
                xVar.getClass();
                objectOutput.writeInt(xVar.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(xVar.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(xVar.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((y) obj).f10573a);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                q qVar = (q) obj;
                objectOutput.writeObject(qVar.f10557a);
                objectOutput.writeInt(qVar.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(qVar.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(qVar.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                C c6 = (C) obj;
                c6.getClass();
                objectOutput.writeInt(c6.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(c6.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(c6.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                I i6 = (I) obj;
                i6.getClass();
                objectOutput.writeInt(i6.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(i6.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(i6.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                C1200h c1200h = (C1200h) obj;
                objectOutput.writeUTF(c1200h.f10537a.q());
                objectOutput.writeInt(c1200h.f10538b);
                objectOutput.writeInt(c1200h.f10539c);
                objectOutput.writeInt(c1200h.f10540d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object of;
        byte readByte = objectInput.readByte();
        this.f10523a = readByte;
        switch (readByte) {
            case 1:
                ConcurrentHashMap concurrentHashMap = AbstractC1193a.f10530a;
                of = l.of(objectInput.readUTF());
                break;
            case 2:
                of = ((InterfaceC1194b) objectInput.readObject()).L((j$.time.k) objectInput.readObject());
                break;
            case 3:
                of = ((InterfaceC1197e) objectInput.readObject()).E((ZoneOffset) objectInput.readObject()).D((ZoneId) objectInput.readObject());
                break;
            case 4:
                j$.time.g gVar = x.f10567d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                v.f10565c.getClass();
                of = new x(j$.time.g.b0(readInt, readByte2, readByte3));
                break;
            case 5:
                y yVar = y.f10571d;
                of = y.r(objectInput.readByte());
                break;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                o oVar = (o) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                oVar.getClass();
                of = new q(oVar, readInt2, readByte4, readByte5);
                break;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                A.f10519c.getClass();
                of = new C(j$.time.g.b0(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                G.f10526c.getClass();
                of = new I(j$.time.g.b0(readInt4 - 543, readByte8, readByte9));
                break;
            case 9:
                int i6 = C1200h.f10536e;
                of = new C1200h(l.of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f10524b = of;
    }

    private Object readResolve() {
        return this.f10524b;
    }
}
