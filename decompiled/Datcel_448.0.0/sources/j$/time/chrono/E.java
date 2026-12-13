package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes2.dex */
final class E implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* renamed from: a, reason: collision with root package name */
    private byte f13032a;

    /* renamed from: b, reason: collision with root package name */
    private Object f13033b;

    public E() {
    }

    E(byte b9, Object obj) {
        this.f13032a = b9;
        this.f13033b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b9 = this.f13032a;
        Object obj = this.f13033b;
        objectOutput.writeByte(b9);
        switch (b9) {
            case 1:
                objectOutput.writeUTF(((AbstractC0836a) obj).t());
                return;
            case 2:
                ((C0842g) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((k) obj).writeExternal(objectOutput);
                return;
            case 4:
                x xVar = (x) obj;
                xVar.getClass();
                objectOutput.writeInt(xVar.i(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(xVar.i(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(xVar.i(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                ((y) obj).D(objectOutput);
                return;
            case 6:
                ((q) obj).writeExternal(objectOutput);
                return;
            case 7:
                C c3 = (C) obj;
                c3.getClass();
                objectOutput.writeInt(c3.i(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(c3.i(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(c3.i(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                I i9 = (I) obj;
                i9.getClass();
                objectOutput.writeInt(i9.i(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(i9.i(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(i9.i(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                ((C0843h) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object s5;
        byte readByte = objectInput.readByte();
        this.f13032a = readByte;
        switch (readByte) {
            case 1:
                int i9 = AbstractC0836a.f13041c;
                s5 = AbstractC0836a.s(objectInput.readUTF());
                break;
            case 2:
                s5 = ((InterfaceC0837b) objectInput.readObject()).L((j$.time.l) objectInput.readObject());
                break;
            case 3:
                s5 = ((InterfaceC0840e) objectInput.readObject()).I((ZoneOffset) objectInput.readObject()).J((ZoneId) objectInput.readObject());
                break;
            case 4:
                j$.time.h hVar = x.f13076d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                v.f13074d.getClass();
                s5 = new x(j$.time.h.l0(readInt, readByte2, readByte3));
                break;
            case 5:
                y yVar = y.f13080d;
                s5 = y.x(objectInput.readByte());
                break;
            case 6:
                o oVar = (o) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                oVar.getClass();
                s5 = q.d0(oVar, readInt2, readByte4, readByte5);
                break;
            case 7:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                A.f13028d.getClass();
                s5 = new C(j$.time.h.l0(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                G.f13035d.getClass();
                s5 = new I(j$.time.h.l0(readInt4 - 543, readByte8, readByte9));
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int i10 = C0843h.f13046e;
                s5 = new C0843h(AbstractC0836a.s(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f13033b = s5;
    }

    private Object readResolve() {
        return this.f13033b;
    }
}
