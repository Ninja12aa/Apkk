package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<MessageType extends p> implements r<MessageType> {
    static {
        int i10 = f.f32456b;
    }

    public static void b(p pVar) throws j {
        if (pVar == null || pVar.a()) {
            return;
        }
        j jVar = new j((pVar instanceof a ? new v((a) pVar) : new v(pVar)).getMessage());
        jVar.f32485a = pVar;
        throw jVar;
    }

    public final p c(InputStream inputStream, f fVar) throws j {
        MessageType messagetype;
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                messagetype = null;
            } else {
                if ((i10 & 128) != 0) {
                    i10 &= 127;
                    int i11 = 7;
                    while (true) {
                        if (i11 < 32) {
                            int i12 = inputStream.read();
                            if (i12 == -1) {
                                throw j.a();
                            }
                            i10 |= (i12 & 127) << i11;
                            if ((i12 & 128) == 0) {
                                break;
                            }
                            i11 += 7;
                        } else {
                            while (true) {
                                if (i11 >= 64) {
                                    throw new j("CodedInputStream encountered a malformed varint.");
                                }
                                int i13 = inputStream.read();
                                if (i13 == -1) {
                                    throw j.a();
                                }
                                if ((i13 & 128) == 0) {
                                    break;
                                }
                                i11 += 7;
                            }
                        }
                    }
                }
                d dVarC = d.c(new a.AbstractC0404a.C0405a(inputStream, i10));
                MessageType messagetypeA = a(dVarC, fVar);
                try {
                    dVarC.a(0);
                    messagetype = messagetypeA;
                } catch (j e10) {
                    e10.f32485a = messagetypeA;
                    throw e10;
                }
            }
            b(messagetype);
            return messagetype;
        } catch (IOException e11) {
            throw new j(e11.getMessage());
        }
    }
}
