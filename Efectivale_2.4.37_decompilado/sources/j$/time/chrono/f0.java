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
public final class f0 implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* renamed from: a, reason: collision with root package name */
    public byte f12145a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12146b;

    public f0() {
    }

    public f0(byte b7, Object obj) {
        this.f12145a = b7;
        this.f12146b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b7 = this.f12145a;
        Object obj = this.f12146b;
        objectOutput.writeByte(b7);
        switch (b7) {
            case 1:
                objectOutput.writeUTF(((a) obj).getId());
                return;
            case 2:
                g gVar = (g) obj;
                objectOutput.writeObject(gVar.f12147a);
                objectOutput.writeObject(gVar.f12148b);
                return;
            case 3:
                l lVar = (l) obj;
                objectOutput.writeObject(lVar.f12161a);
                objectOutput.writeObject(lVar.f12162b);
                objectOutput.writeObject(lVar.f12163c);
                return;
            case 4:
                y yVar = (y) obj;
                yVar.getClass();
                objectOutput.writeInt(j$.time.temporal.r.a(yVar, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(yVar, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(yVar, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((z) obj).f12192a);
                return;
            case 6:
                r rVar = (r) obj;
                objectOutput.writeObject(rVar.f12176a);
                objectOutput.writeInt(j$.time.temporal.r.a(rVar, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(rVar, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(rVar, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 7:
                d0 d0Var = (d0) obj;
                d0Var.getClass();
                objectOutput.writeInt(j$.time.temporal.r.a(d0Var, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(d0Var, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(d0Var, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                j0 j0Var = (j0) obj;
                j0Var.getClass();
                objectOutput.writeInt(j$.time.temporal.r.a(j0Var, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(j0Var, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.r.a(j0Var, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                h hVar = (h) obj;
                objectOutput.writeUTF(hVar.f12151a.getId());
                objectOutput.writeInt(hVar.f12152b);
                objectOutput.writeInt(hVar.f12153c);
                objectOutput.writeInt(hVar.f12154d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object H;
        byte readByte = objectInput.readByte();
        this.f12145a = readByte;
        switch (readByte) {
            case 1:
                ConcurrentHashMap concurrentHashMap = a.f12136a;
                H = j$.com.android.tools.r8.a.H(objectInput.readUTF());
                break;
            case 2:
                H = ((b) objectInput.readObject()).x((j$.time.j) objectInput.readObject());
                break;
            case 3:
                H = ((e) objectInput.readObject()).l((ZoneOffset) objectInput.readObject()).q((ZoneId) objectInput.readObject());
                break;
            case 4:
                j$.time.g gVar = y.f12186d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                w.f12184c.getClass();
                H = new y(j$.time.g.J(readInt, readByte2, readByte3));
                break;
            case 5:
                z zVar = z.f12190d;
                H = z.s(objectInput.readByte());
                break;
            case 6:
                p pVar = (p) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                pVar.getClass();
                H = new r(pVar, readInt2, readByte4, readByte5);
                break;
            case 7:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                b0.f12139c.getClass();
                H = new d0(j$.time.g.J(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                h0.f12155c.getClass();
                H = new j0(j$.time.g.J(readInt4 - 543, readByte8, readByte9));
                break;
            case 9:
                int i6 = h.f12150e;
                H = new h(j$.com.android.tools.r8.a.H(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f12146b = H;
    }

    private Object readResolve() {
        return this.f12146b;
    }
}
