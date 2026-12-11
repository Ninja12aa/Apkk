package H4;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class k implements Externalizable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public g f2055S;

    private final Object readResolve() {
        return this.f2055S;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        kotlin.jvm.internal.l.f(input, "input");
        byte readByte = input.readByte();
        if (readByte != 0) {
            throw new InvalidObjectException(android.support.v4.media.session.a.l(readByte, "Unsupported flags value: "));
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        g gVar = new g(readInt);
        for (int i5 = 0; i5 < readInt; i5++) {
            gVar.put(input.readObject(), input.readObject());
        }
        this.f2055S = gVar.b();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        kotlin.jvm.internal.l.f(output, "output");
        output.writeByte(0);
        output.writeInt(this.f2055S.f2045a0);
        Iterator it = ((h) this.f2055S.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }
}
