package m4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import l4.C1561c;

/* loaded from: classes.dex */
public final class c implements Serializable {

    /* renamed from: Z, reason: collision with root package name */
    public static final AtomicLong f10951Z = new AtomicLong(new Date().getTime());
    private static final long serialVersionUID = 2;

    /* renamed from: S, reason: collision with root package name */
    public ArrayList f10952S;

    /* renamed from: T, reason: collision with root package name */
    public b f10953T;

    /* renamed from: U, reason: collision with root package name */
    public String f10954U;

    /* renamed from: V, reason: collision with root package name */
    public Date f10955V;

    /* renamed from: W, reason: collision with root package name */
    public String f10956W;

    /* renamed from: X, reason: collision with root package name */
    public Long f10957X;

    /* renamed from: Y, reason: collision with root package name */
    public u f10958Y;

    static {
        C1561c c1561c = C1561c.f10722a;
    }

    public final String toString() {
        return "TTAppEvent{eventName='" + this.f10954U + "', timeStamp=" + this.f10955V + ", propertiesJson='" + this.f10956W + "', eventId='null', uniqueId=" + this.f10957X + ", tiktokAppIds=" + this.f10952S + '}';
    }
}
