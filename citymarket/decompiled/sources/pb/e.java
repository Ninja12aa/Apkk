package pb;

/* loaded from: classes3.dex */
public class e extends l {
    @Override // pb.l
    protected void E() {
        if (this.f32787d || this.f32789f) {
            super.E();
            try {
                this.O = this.f32798o.getBuiltInDV("XML11ID");
                this.P = this.f32798o.getBuiltInDV("XML11IDREF");
                this.Q = this.f32798o.getBuiltInDV("XML11IDREFS");
                this.T = this.f32798o.getBuiltInDV("XML11NMTOKEN");
                this.U = this.f32798o.getBuiltInDV("XML11NMTOKENS");
            } catch (Exception e10) {
                e10.printStackTrace(System.err);
            }
        }
    }

    @Override // pb.l, kc.a
    public void r(kc.b bVar) {
        l lVar = (l) bVar.a("http://apache.org/xml/properties/internal/validator/dtd");
        if (lVar != null && lVar != this) {
            this.f32795l = lVar.x();
        }
        super.r(bVar);
    }
}
