package u6;

import com.genexus.SdtMessages_Message;
import h2.d0;

/* loaded from: classes.dex */
public class r implements l6.r {
    @Override // l6.r
    public void a(Object obj, Object obj2) {
        SdtMessages_Message sdtMessages_Message = (SdtMessages_Message) obj;
        b2.d dVar = (b2.d) obj2;
        dVar.b("Id", h2.g.E2(sdtMessages_Message.getgxTv_SdtMessages_Message_Id()));
        dVar.b("Type", h2.g.E2(d0.str(sdtMessages_Message.getgxTv_SdtMessages_Message_Type(), 2, 0)));
        dVar.b("Description", h2.g.E2(sdtMessages_Message.getgxTv_SdtMessages_Message_Description()));
    }
}
