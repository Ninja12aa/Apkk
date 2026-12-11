package H4;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j implements Externalizable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public AbstractCollection f2053S;

    /* renamed from: T, reason: collision with root package name */
    public final int f2054T;

    public j(AbstractCollection abstractCollection, int i5) {
        this.f2053S = abstractCollection;
        this.f2054T = i5;
    }

    private final Object readResolve() {
        return this.f2053S;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        AbstractCollection abstractCollection;
        kotlin.jvm.internal.l.f(input, "input");
        byte readByte = input.readByte();
        int i5 = readByte & 1;
        if ((readByte & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) readByte) + '.');
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        int i6 = 0;
        if (i5 == 0) {
            c cVar = new c(readInt);
            while (i6 < readInt) {
                cVar.add(input.readObject());
                i6++;
            }
            abstractCollection = G4.l.b(cVar);
        } else {
            if (i5 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i5 + '.');
            }
            l lVar = new l(new g(readInt));
            while (i6 < readInt) {
                lVar.add(input.readObject());
                i6++;
            }
            g gVar = lVar.f2057S;
            gVar.b();
            abstractCollection = lVar;
            if (gVar.f2045a0 <= 0) {
                abstractCollection = l.f2056T;
            }
        }
        this.f2053S = abstractCollection;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        kotlin.jvm.internal.l.f(output, "output");
        output.writeByte(this.f2054T);
        output.writeInt(this.f2053S.size());
        Iterator it = this.f2053S.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }
}
