package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;

/* loaded from: classes.dex */
public abstract class e {
    public boolean i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final h k() {
        if (this instanceof h) {
            return (h) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            U5.c cVar = new U5.c(stringWriter);
            cVar.f6833e = true;
            com.google.gson.internal.bind.h.f11224z.c(cVar, this);
            return stringWriter.toString();
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    public String v() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }
}
