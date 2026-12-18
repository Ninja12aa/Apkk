package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Vector;

/* loaded from: classes.dex */
public final class ActionThreadLocal {
    private static final String LOGTAG = Global.LOG_PREFIX + "ActionThreadLocal";
    private static final ThreadLocal tlVector = new ThreadLocal() { // from class: com.dynatrace.android.agent.ActionThreadLocal.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Vector initialValue() {
            return new Vector();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean addAction(DTXActionImpl dTXActionImpl) {
        trim();
        if (dTXActionImpl == null || dTXActionImpl.isFinalized()) {
            return false;
        }
        return ((Vector) tlVector.get()).add(dTXActionImpl);
    }

    static final synchronized void trim() {
        synchronized (ActionThreadLocal.class) {
            try {
                Vector vector = new Vector((Collection) tlVector.get());
                for (int i = 0; i < vector.size(); i++) {
                    try {
                        ThreadLocal threadLocal = tlVector;
                        DTXActionImpl dTXActionImpl = (DTXActionImpl) ((Vector) threadLocal.get()).get(i);
                        if (dTXActionImpl != null && dTXActionImpl.isFinalized()) {
                            ((Vector) threadLocal.get()).remove(dTXActionImpl);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
                vector.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean removeAction(DTXActionImpl dTXActionImpl) {
        boolean remove = ((Vector) tlVector.get()).remove(dTXActionImpl);
        trim();
        return remove;
    }

    public static final DTXActionImpl getCurrentAction() {
        trim();
        try {
            return (DTXActionImpl) ((Vector) tlVector.get()).lastElement();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    public static final synchronized void closeAll() {
        Vector vector;
        synchronized (ActionThreadLocal.class) {
            try {
                ThreadLocal threadLocal = tlVector;
                synchronized (threadLocal) {
                    vector = new Vector((Collection) threadLocal.get());
                }
                for (int i = 0; i < vector.size(); i++) {
                    DTXActionImpl dTXActionImpl = (DTXActionImpl) vector.get(i);
                    if (dTXActionImpl != null && !dTXActionImpl.isFinalized()) {
                        dTXActionImpl.leaveAction();
                    }
                }
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Expected exception? It depends on what you expect!", e);
                }
            }
        }
    }
}
