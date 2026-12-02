package u5;

import B.AbstractC0025m0;
import G5.i;
import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1820f implements Externalizable {

    /* renamed from: H, reason: collision with root package name */
    public C1817c f13641H;

    private final Object readResolve() {
        return this.f13641H;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        i.f("input", objectInput);
        byte readByte = objectInput.readByte();
        if (readByte == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                C1817c c1817c = new C1817c(readInt);
                for (int i6 = 0; i6 < readInt; i6++) {
                    c1817c.put(objectInput.readObject(), objectInput.readObject());
                }
                this.f13641H = s.a(c1817c);
                return;
            }
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        throw new InvalidObjectException(AbstractC0025m0.i(readByte, "Unsupported flags value: "));
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        i.f("output", objectOutput);
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.f13641H.f13633b0);
        Iterator it = ((C1818d) this.f13641H.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }
}
