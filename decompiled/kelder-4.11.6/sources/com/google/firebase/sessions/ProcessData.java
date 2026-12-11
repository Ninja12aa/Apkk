package com.google.firebase.sessions;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import q5.k;
import q5.p;

/* loaded from: classes.dex */
public final class ProcessData {
    public static final Companion Companion = new Companion(null);
    private final int pid;
    private final String uuid;

    public static final class Companion {
        private Companion() {
        }

        public final m5.a serializer() {
            return ProcessData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public /* synthetic */ ProcessData(int i5, int i6, String str, p pVar) {
        if (3 != (i5 & 3)) {
            k.d(i5, 3, ProcessData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.pid = i6;
        this.uuid = str;
    }

    public static /* synthetic */ ProcessData copy$default(ProcessData processData, int i5, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = processData.pid;
        }
        if ((i6 & 2) != 0) {
            str = processData.uuid;
        }
        return processData.copy(i5, str);
    }

    public static final void write$Self$com_google_firebase_firebase_sessions(ProcessData processData, p5.a aVar, o5.d descriptor) {
        int i5 = processData.pid;
        Y0.b bVar = (Y0.b) aVar;
        bVar.getClass();
        l.f(descriptor, "descriptor");
        bVar.l(descriptor, 0);
        bVar.h(i5);
        bVar.o(descriptor, 1, processData.uuid);
    }

    public final int component1() {
        return this.pid;
    }

    public final String component2() {
        return this.uuid;
    }

    public final ProcessData copy(int i5, String uuid) {
        l.f(uuid, "uuid");
        return new ProcessData(i5, uuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessData)) {
            return false;
        }
        ProcessData processData = (ProcessData) obj;
        return this.pid == processData.pid && l.a(this.uuid, processData.uuid);
    }

    public final int getPid() {
        return this.pid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.uuid.hashCode() + (Integer.hashCode(this.pid) * 31);
    }

    public String toString() {
        return "ProcessData(pid=" + this.pid + ", uuid=" + this.uuid + ')';
    }

    public ProcessData(int i5, String uuid) {
        l.f(uuid, "uuid");
        this.pid = i5;
        this.uuid = uuid;
    }
}
