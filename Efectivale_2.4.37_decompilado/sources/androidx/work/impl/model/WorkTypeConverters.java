package androidx.work.impl.model;

import android.net.Uri;
import android.os.Build;
import androidx.work.c;
import androidx.work.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class WorkTypeConverters {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface BackoffPolicyIds {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface NetworkTypeIds {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OutOfPolicyIds {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface StateIds {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5133a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5134b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f5135c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f5136d;

        static {
            int[] iArr = new int[androidx.work.l.values().length];
            f5136d = iArr;
            try {
                iArr[androidx.work.l.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5136d[androidx.work.l.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[androidx.work.j.values().length];
            f5135c = iArr2;
            try {
                iArr2[androidx.work.j.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5135c[androidx.work.j.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5135c[androidx.work.j.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5135c[androidx.work.j.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5135c[androidx.work.j.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[androidx.work.a.values().length];
            f5134b = iArr3;
            try {
                iArr3[androidx.work.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5134b[androidx.work.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[o.values().length];
            f5133a = iArr4;
            try {
                iArr4[o.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5133a[o.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5133a[o.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5133a[o.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5133a[o.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5133a[o.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public static int a(androidx.work.a aVar) {
        int i6 = a.f5134b[aVar.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return 1;
            }
            throw new IllegalArgumentException("Could not convert " + aVar + " to int");
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r2 == null) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.work.c b(byte[] bArr) {
        Throwable th;
        ObjectInputStream objectInputStream;
        IOException e6;
        androidx.work.c cVar = new androidx.work.c();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int readInt = objectInputStream.readInt(); readInt > 0; readInt--) {
                            cVar.a(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean());
                        }
                    } catch (IOException e7) {
                        e6 = e7;
                        e6.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e9) {
                        e9.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e10) {
                objectInputStream = null;
                e6 = e10;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                }
                byteArrayInputStream.close();
                throw th;
            }
            try {
                objectInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        return cVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:5|6|7|8|(5:10|11|(2:14|12)|15|16)|17|19|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r4.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] c(androidx.work.c cVar) {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        if (cVar.c() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (IOException e6) {
                    e = e6;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        try {
            objectOutputStream.writeInt(cVar.c());
            for (c.a aVar : cVar.b()) {
                objectOutputStream.writeUTF(aVar.a().toString());
                objectOutputStream.writeBoolean(aVar.b());
            }
            objectOutputStream.close();
        } catch (IOException e8) {
            e = e8;
            objectOutputStream2 = objectOutputStream;
            e.printStackTrace();
            if (objectOutputStream2 != null) {
                objectOutputStream2.close();
            }
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException e10) {
                e10.printStackTrace();
                throw th;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static androidx.work.a d(int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return androidx.work.a.LINEAR;
            }
            throw new IllegalArgumentException("Could not convert " + i6 + " to BackoffPolicy");
        }
        return androidx.work.a.EXPONENTIAL;
    }

    public static androidx.work.j e(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (Build.VERSION.SDK_INT >= 30 && i6 == 5) {
                                return androidx.work.j.TEMPORARILY_UNMETERED;
                            }
                            throw new IllegalArgumentException("Could not convert " + i6 + " to NetworkType");
                        }
                        return androidx.work.j.METERED;
                    }
                    return androidx.work.j.NOT_ROAMING;
                }
                return androidx.work.j.UNMETERED;
            }
            return androidx.work.j.CONNECTED;
        }
        return androidx.work.j.NOT_REQUIRED;
    }

    public static androidx.work.l f(int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return androidx.work.l.DROP_WORK_REQUEST;
            }
            throw new IllegalArgumentException("Could not convert " + i6 + " to OutOfQuotaPolicy");
        }
        return androidx.work.l.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
    }

    public static o g(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 == 5) {
                                return o.CANCELLED;
                            }
                            throw new IllegalArgumentException("Could not convert " + i6 + " to State");
                        }
                        return o.BLOCKED;
                    }
                    return o.FAILED;
                }
                return o.SUCCEEDED;
            }
            return o.RUNNING;
        }
        return o.ENQUEUED;
    }

    public static int h(androidx.work.j jVar) {
        int i6 = a.f5135c[jVar.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return 1;
            }
            if (i6 == 3) {
                return 2;
            }
            if (i6 == 4) {
                return 3;
            }
            if (i6 == 5) {
                return 4;
            }
            if (Build.VERSION.SDK_INT >= 30 && jVar == androidx.work.j.TEMPORARILY_UNMETERED) {
                return 5;
            }
            throw new IllegalArgumentException("Could not convert " + jVar + " to int");
        }
        return 0;
    }

    public static int i(androidx.work.l lVar) {
        int i6 = a.f5136d[lVar.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return 1;
            }
            throw new IllegalArgumentException("Could not convert " + lVar + " to int");
        }
        return 0;
    }

    public static int j(o oVar) {
        switch (a.f5133a[oVar.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new IllegalArgumentException("Could not convert " + oVar + " to int");
        }
    }
}
