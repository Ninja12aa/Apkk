package j$.time;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes2.dex */
final class u implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a, reason: collision with root package name */
    private byte f13228a;

    /* renamed from: b, reason: collision with root package name */
    private Object f13229b;

    public u() {
    }

    u(byte b9, Object obj) {
        this.f13228a = b9;
        this.f13229b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b9 = this.f13228a;
        Object obj = this.f13229b;
        objectOutput.writeByte(b9);
        switch (b9) {
            case 1:
                ((e) obj).writeExternal(objectOutput);
                return;
            case 2:
                ((Instant) obj).g0(objectOutput);
                return;
            case 3:
                ((h) obj).z0(objectOutput);
                return;
            case 4:
                ((l) obj).s0(objectOutput);
                return;
            case 5:
                ((LocalDateTime) obj).t0(objectOutput);
                return;
            case 6:
                ((ZonedDateTime) obj).f0(objectOutput);
                return;
            case 7:
                ((z) obj).d0(objectOutput);
                return;
            case 8:
                ((ZoneOffset) obj).k0(objectOutput);
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                ((s) obj).writeExternal(objectOutput);
                return;
            case 10:
                ((OffsetDateTime) obj).writeExternal(objectOutput);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                ((w) obj).V(objectOutput);
                return;
            case 12:
                ((y) obj).d0(objectOutput);
                return;
            case 13:
                ((p) obj).C(objectOutput);
                return;
            case 14:
                ((t) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.f13228a = readByte;
        this.f13229b = b(readByte, objectInput);
    }

    static Serializable a(ObjectInput objectInput) {
        return b(objectInput.readByte(), objectInput);
    }

    private static Serializable b(byte b9, ObjectInput objectInput) {
        switch (b9) {
            case 1:
                e eVar = e.f13086c;
                return e.V(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.f13007c;
                return Instant.c0(objectInput.readLong(), objectInput.readInt());
            case 3:
                h hVar = h.f13164d;
                return h.l0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return l.n0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f13010c;
                h hVar2 = h.f13164d;
                return LocalDateTime.k0(h.l0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.n0(objectInput));
            case 6:
                return ZonedDateTime.Y(objectInput);
            case 7:
                int i9 = z.f13239d;
                return ZoneId.K(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.j0(objectInput);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return s.K(objectInput);
            case 10:
                return OffsetDateTime.U(objectInput);
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int i10 = w.f13232b;
                return w.s(objectInput.readInt());
            case 12:
                int i11 = y.f13236c;
                return y.C(objectInput.readInt(), objectInput.readByte());
            case 13:
                return p.s(objectInput);
            case 14:
                return t.c(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f13229b;
    }
}
